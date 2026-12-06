package net.us.naturaager;

import com.mojang.datafixers.util.Either;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.us.naturaager.block.NaturaAgerBlocks;
import net.us.naturaager.item.NaturaAgerItems;
import net.us.naturaager.item.seed_satchel.SeedsTooltipRenderer.SeedsTooltipComponent;
import net.us.naturaager.item.seed_satchel.SeedsTooltipRenderer;
import net.us.naturaager.tab.NaturaAgerCreativeModeTabs;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

import java.util.ArrayList;
import java.util.List;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NaturaAger.MOD_ID)
public class NaturaAger {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "naturaager";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public NaturaAger(IEventBus modEventBus, ModContainer modContainer) {
        NaturaAgerItems.ITEMS.register(modEventBus);
        NaturaAgerBlocks.BLOCKS.register(modEventBus);
        NaturaAgerCreativeModeTabs.TABS.register(modEventBus);
        modEventBus.register(EventHandler.class);
        NeoForge.EVENT_BUS.addListener(NaturaAger::onGatherTooltip);
    }
    public static void onGatherTooltip(
            RenderTooltipEvent.GatherComponents event
    ) {
        if(event.getItemStack().is(NaturaAgerItems.SEED_SATCHEL_ITEM)){
            List<ItemStack> items = new ArrayList<>();
            CustomData data = event.getItemStack().get(DataComponents.CUSTOM_DATA);
            CompoundTag tag = null;
            if(data!=null){
                tag = data.copyTag();
            }
            if(tag==null)tag = new CompoundTag();

            for(String s :  tag.getAllKeys()){
                Item i = BuiltInRegistries.ITEM.get(ResourceLocation.bySeparator(s, ':'));
                ItemStack is = new ItemStack(i);
                is.setCount(tag.getInt(s));
                items.add(is);
            }

            event.getTooltipElements().add(Either.right(new SeedsTooltipComponent(items)));
        }
    }
    public class EventHandler {
        @SubscribeEvent
        public static void registerTooltip(
                RegisterClientTooltipComponentFactoriesEvent event
        ) {
            event.register(SeedsTooltipComponent.class, SeedsTooltipRenderer::new);
        }
    }
}
