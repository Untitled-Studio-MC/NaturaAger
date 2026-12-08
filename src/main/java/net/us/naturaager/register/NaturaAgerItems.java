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

    public static final Item STONE_SCYTHE = register(
            new ScytheItem(ToolMaterials.STONE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.STONE, 3, 2))
                    .maxCount(1),
                    139,
                    1, 1), "stone_scythe"
    );
    public static final Item COPPER_SCYTHE = register(
            new ScytheItem(ToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.IRON, 3.5f, 2))
                    .maxCount(1),
                    200,
                    1, 1), "copper_scythe"
    );
    public static final Item IRON_SCYTHE = register(
            new ScytheItem(ToolMaterials.IRON, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.IRON, 4, 2))
                    .maxCount(1),
                    256,
                    2, 2), "iron_scythe"
    );
    public static final Item GOLD_SCYTHE = register(
            new ScytheItem(ToolMaterials.GOLD, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.GOLD, 2, 2))
                    .maxCount(1),
                    40,
                    2, 2), "gold_scythe"
    );
    public static final Item DIAMOND_SCYTHE = register(
            new ScytheItem(ToolMaterials.DIAMOND, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.DIAMOND,5, 2))
                    .maxCount(1),
                    1572,
                    3, 3), "diamond_scythe"
    );
    public static final Item NETHERITE_SCYTHE = register(
            new ScytheItem(ToolMaterials.NETHERITE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ToolMaterials.NETHERITE, 6, 2))
                    .maxCount(1),
                    2045,
                    3, 3), "netherite_scythe"
    );



    public static Item register(Item item, String id) {
        Identifier itemID = Identifier.of(MOD_ID, id);

        return Registry.register(Registries.ITEM, itemID, item);
    }

    public static final RegistryKey<ItemGroup> NATURAAGER_ITEM_GROUP_KEY = RegistryKey.of(
            Registries.ITEM_GROUP.getKey(), Identifier.of(MOD_ID, "naturaager_item_group"));
    public static final ItemGroup NATURAAGER_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(Items.WHEAT_SEEDS))
            .displayName(Text.translatable("itemGroup.naturaager"))
            .build();


    public static void initialize() {
        Registry.register(Registries.ITEM_GROUP, NATURAAGER_ITEM_GROUP_KEY, NATURAAGER_ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(NATURAAGER_ITEM_GROUP_KEY).register(itemGroup -> {
            itemGroup.add(STONE_SCYTHE);
            itemGroup.add(IRON_SCYTHE);
            itemGroup.add(GOLD_SCYTHE);
            itemGroup.add(DIAMOND_SCYTHE);
            itemGroup.add(NETHERITE_SCYTHE);
        });
    }
}
