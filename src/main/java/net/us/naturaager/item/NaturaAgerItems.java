package net.us.naturaager.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.us.naturaager.NaturaAger;
import net.us.naturaager.item.seed_satchel.SeedSatchelItem;

public class NaturaAgerItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NaturaAger.MOD_ID);
    public static final DeferredItem<SeedSatchelItem> SEED_SATCHEL_ITEM = ITEMS.registerItem("seed_satchel", SeedSatchelItem::new);
    public static final DeferredItem<Item> FABRIC = ITEMS.register("fabric", ()-> new Item(new Item.Properties()));
}
