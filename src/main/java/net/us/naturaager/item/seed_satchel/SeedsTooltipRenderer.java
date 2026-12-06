package net.us.naturaager.item.seed_satchel;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

import java.util.List;

//TODO: make it changable, idk, make upgrades and whatever
public class SeedsTooltipRenderer implements ClientTooltipComponent {

    private static final int COLUMNS = 4;
    private static final int SLOT_SIZE = 22;

    private final List<ItemStack> items;

    public SeedsTooltipRenderer(SeedsTooltipComponent tooltip) {
        this.items = tooltip.items();
    }

    @Override
    public int getWidth(Font font) {
        return Math.min(items.size(), COLUMNS) * SLOT_SIZE;
    }

    @Override
    public int getHeight() {
        return ((items.size() + COLUMNS - 1) / COLUMNS) * SLOT_SIZE;
    }

    @Override
    public void renderImage(
            Font font, int pX, int pY, GuiGraphics guiGraphics
    ) {
        for (int i = 0; i < items.size(); i++) {
            guiGraphics.renderItem(items.get(i), pX + (i % COLUMNS) * SLOT_SIZE, pY + (i / COLUMNS) * SLOT_SIZE);
            guiGraphics.renderItemDecorations(
                    font,
                    items.get(i),
                    pX + (i % COLUMNS) * SLOT_SIZE,
                    pY + (i / COLUMNS) * SLOT_SIZE
            );
        }
    }
    public record SeedsTooltipComponent(List<ItemStack> items) implements TooltipComponent {
    }
}
