package net.us.naturaager.register;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.us.naturaager.items.ScytheItem;

import static net.us.naturaager.NaturaAger.MOD_ID;

public class NaturaAgerItems {

    public static final Item WOODEN_SCYTHE_ITEM = register(
            new ScytheItem(ToolMaterials.WOOD, new Item.Settings(), 1, 1), "wooden_scythe"
    );



    public static Item register(Item item, String id) {
        Identifier itemID = Identifier.of(MOD_ID, id);

        return Registry.register(Registries.ITEM, itemID, item);
    }

    public static final RegistryKey<ItemGroup> MAYHEM_ITEM_GROUP_KEY = RegistryKey.of(
            Registries.ITEM_GROUP.getKey(), Identifier.of(MOD_ID, "mayhem_item_group"));
    public static final ItemGroup MAYHEM_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(Items.WHEAT_SEEDS))
            .displayName(Text.translatable("itemGroup.naturaager"))
            .build();


    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, MAYHEM_ITEM_GROUP_KEY, MAYHEM_ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(MAYHEM_ITEM_GROUP_KEY).register(itemGroup -> {

        });
    }
}
