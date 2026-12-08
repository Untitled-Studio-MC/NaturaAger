package net.us.naturaager.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.item.Item;
import net.us.naturaager.register.NaturaAgerItems;

public class NaturaAgerModelProvider extends FabricModelProvider {
    public NaturaAgerModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(NaturaAgerItems.STONE_SCYTHE, Models.HANDHELD);
        itemModelGenerator.register(NaturaAgerItems.IRON_SCYTHE, Models.HANDHELD);
        itemModelGenerator.register(NaturaAgerItems.GOLD_SCYTHE, Models.HANDHELD);
        itemModelGenerator.register(NaturaAgerItems.DIAMOND_SCYTHE, Models.HANDHELD);
        itemModelGenerator.register(NaturaAgerItems.NETHERITE_SCYTHE, Models.HANDHELD);
    }
}
