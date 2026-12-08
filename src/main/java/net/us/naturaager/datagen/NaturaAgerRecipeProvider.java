package net.us.naturaager.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.us.naturaager.register.NaturaAgerItems;

import java.util.concurrent.CompletableFuture;

public class NaturaAgerRecipeProvider extends FabricRecipeProvider {
    public NaturaAgerRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, NaturaAgerItems.STONE_SCYTHE)
                .input('c', Items.COBBLESTONE)
                .input('s', Items.STICK)
                .pattern("c  ")
                .pattern(" c ")
                .pattern("s  ")
                .criterion(hasItem(Items.COBBLESTONE), conditionsFromItem(Items.COBBLESTONE))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, NaturaAgerItems.IRON_SCYTHE)
                .input('c', Items.IRON_INGOT)
                .input('s', Items.STICK)
                .pattern("c  ")
                .pattern(" c ")
                .pattern("s  ")
                .criterion(hasItem(Items.IRON_INGOT), conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, NaturaAgerItems.GOLD_SCYTHE)
                .input('c', Items.GOLD_INGOT)
                .input('s', Items.STICK)
                .pattern("c  ")
                .pattern(" c ")
                .pattern("s  ")
                .criterion(hasItem(Items.GOLD_INGOT), conditionsFromItem(Items.GOLD_INGOT))
                .offerTo(exporter);

        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, NaturaAgerItems.DIAMOND_SCYTHE)
                .input('c', Items.DIAMOND)
                .input('s', Items.STICK)
                .pattern("c  ")
                .pattern(" c ")
                .pattern("s  ")
                .criterion(hasItem(Items.DIAMOND), conditionsFromItem(Items.DIAMOND))
                .offerTo(exporter);

        offerNetheriteUpgradeRecipe(exporter, NaturaAgerItems.DIAMOND_SCYTHE, RecipeCategory.COMBAT, NaturaAgerItems.NETHERITE_SCYTHE);
    }
}
