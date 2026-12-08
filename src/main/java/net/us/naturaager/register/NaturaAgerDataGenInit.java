package net.us.naturaager.register;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.us.naturaager.datagen.NaturaAgerBlockTagProvider;
import net.us.naturaager.datagen.NaturaAgerModelProvider;
import net.us.naturaager.datagen.NaturaAgerRecipeProvider;

public class NaturaAgerDataGenInit implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(NaturaAgerBlockTagProvider::new);
        pack.addProvider(NaturaAgerModelProvider::new);
        pack.addProvider(NaturaAgerRecipeProvider::new);
    }
}
