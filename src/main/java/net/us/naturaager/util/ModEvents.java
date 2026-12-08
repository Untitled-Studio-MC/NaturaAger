package net.us.naturaager.util;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.item.ItemStack;
import net.us.naturaager.items.ScytheItem;

public class ModEvents {

    public static void initialize() {
        scytheBreak();
    }

    public static void scytheBreak() {
        PlayerBlockBreakEvents.AFTER.register(((world, player, pos, state, blockEntity) -> {
            ItemStack itemStack = player.getMainHandStack();

            if (itemStack.getItem() instanceof ScytheItem scytheItem) {
                scytheItem.breakCropsNearby(world, pos, player, itemStack);
            }
        }));
    }
}
