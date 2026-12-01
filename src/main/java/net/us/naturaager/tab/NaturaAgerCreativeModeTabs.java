package net.us.naturaager.tab;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.us.naturaager.NaturaAger;

import java.util.function.Supplier;

public class NaturaAgerCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NaturaAger.MOD_ID);

    public static Supplier<CreativeModeTab> TAB = TABS.register("tab",
            ()-> CreativeModeTab.builder()
                    .title(Component.literal("Natura Ager"))
                    .icon(()-> new ItemStack(Items.DIAMOND_SWORD))
                    .displayItems((itemDisplayParameters, output) -> {})
                    .build());
}
