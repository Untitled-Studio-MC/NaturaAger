package net.us.naturaager.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.us.naturaager.NaturaAger;
import net.us.naturaager.item.NaturaAgerItems;

import java.util.function.Function;

public class NaturaAgerBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(NaturaAger.MOD_ID);

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function){
        DeferredBlock<T> block = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, block);
        return block;
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        NaturaAgerItems.ITEMS.registerItem(name, (properties) -> new BlockItem(block.get(), properties));
    }
}
