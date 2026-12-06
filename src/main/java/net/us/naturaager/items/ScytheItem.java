package net.us.naturaager.items;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.us.naturaager.NaturaAger;
import net.us.naturaager.util.NaturaAgerTags;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScytheItem extends ToolItem {
    public int xRadius;
    public int zRadius;

    public ScytheItem(ToolMaterial toolMaterial, Settings settings, int xRadius, int zRadius) {
        super(toolMaterial, settings);
        this.xRadius = xRadius;
        this.zRadius = zRadius;
    }

    public void breakCropsNearby(World world, BlockPos pos, PlayerEntity player) {
        if (!world.isClient) {
            for (int x = -xRadius; x <= xRadius; x++) {
                for (int z = -zRadius; z <= zRadius; z++) {
                    BlockPos blockPos = pos.add(x, 0, z);

                    BlockState blockState = world.getBlockState(blockPos);

                    if (blockState.isIn(BlockTags.CROPS)) {
                        CropBlock cropBlock = (CropBlock) blockState.getBlock();
                        int cropAge = cropBlock.getAge(blockState);
                        int cropMaxAge = cropBlock.getMaxAge();

                        if (!blockState.isAir() && cropAge == cropMaxAge) {
                            world.breakBlock(blockPos, true, player);
                        }
                    }

                }
            }
        }
    }


    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();

        if (!world.isClient) {
            for (int x = -xRadius; x <= xRadius; x++) {
                for (int z = -zRadius; z <= zRadius; z++) {
                    BlockPos blockPos = pos.add(x, 0, z);
                    BlockState blockState = world.getBlockState(blockPos);

                    if (blockState.isIn(NaturaAgerTags.Blocks.TILLABLES)) {
                        BlockState newState = Blocks.FARMLAND.getDefaultState();
                        world.setBlockState(blockPos, newState, 11);
                        world.emitGameEvent(GameEvent.BLOCK_CHANGE, blockPos, GameEvent.Emitter.of(player, newState));
                    }
                }
            }
        }
        return ActionResult.SUCCESS;
    }
}
