package net.us.naturaager.item.seed_satchel;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.us.naturaager.NaturaAger;

import java.util.ArrayList;
import java.util.List;

public class SeedSatchelItem extends Item {
    public static final TagKey<Item> ITEMS = TagKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(NaturaAger.MOD_ID, "seed_satchel")
    );
    public SeedSatchelItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack other, Slot slot, ClickAction action, Player player, SlotAccess access) {
        if(!other.is(ITEMS) || SeedSatchelItem.deserialize(stack).size() >= 9){
            return super.overrideOtherStackedOnMe(stack, other, slot, action, player, access);
        }
        CompoundTag tag = null;
        if(stack.get(DataComponents.CUSTOM_DATA)!=null){
            tag = stack.get(DataComponents.CUSTOM_DATA).copyTag();
        }

        if(tag==null){
            tag = new CompoundTag();
        }
        int num = other.getCount();
        if(tag.contains(BuiltInRegistries.ITEM.getKey(other.getItem()).getNamespace()+":"+BuiltInRegistries.ITEM.getKey(other.getItem()).getPath())){
            num+=tag.getInt(BuiltInRegistries.ITEM.getKey(other.getItem()).getNamespace()+":"+BuiltInRegistries.ITEM.getKey(other.getItem()).getPath());
        }
        tag.putInt(BuiltInRegistries.ITEM.getKey(other.getItem()).getNamespace()+":"+BuiltInRegistries.ITEM.getKey(other.getItem()).getPath(), num);

        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        other.shrink(other.getCount());
        return true;
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player) {
        if(action.equals(ClickAction.PRIMARY)){
            return super.overrideStackedOnOther(stack, slot, action, player);
        }
        CompoundTag tag = null;
        if(stack.get(DataComponents.CUSTOM_DATA)!=null){
            tag = stack.get(DataComponents.CUSTOM_DATA).copyTag();
        }
        if(tag==null){
            return super.overrideStackedOnOther(stack, slot, action, player);
        }
        for (String s : tag.getAllKeys()){
            ItemStack is = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.bySeparator(s, ':')));
            is.setCount(tag.getInt(s));
            player.getInventory().add(is);
        }
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(new CompoundTag()));
        return super.overrideStackedOnOther(stack, slot, action, player);
    }
    public static List<ItemStack> deserialize(ItemStack stack){
        List<ItemStack> items = new ArrayList<>();
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = null;
        if(data!=null){
            tag = data.copyTag();
        }
        if(tag==null)tag = new CompoundTag();

        //if it works it works
        for(String s :  tag.getAllKeys()){
            Item i = BuiltInRegistries.ITEM.get(ResourceLocation.bySeparator(s, ':'));
            if(tag.getInt(s) > 64){
                for(int in = 0; in < tag.getInt(s) / 64; in++){
                    ItemStack is = new ItemStack(i);
                    is.setCount(64);
                    items.add(is);
                }
                float n = ((float)tag.getInt(s) / 64);
                if((int)(64*(n-(tag.getInt(s) / 64)))>0){
                    ItemStack is = new ItemStack(i);
                    is.setCount((int)(64*(n-(tag.getInt(s) / 64))));
                    items.add(is);
                }
            }else{
                ItemStack is = new ItemStack(i);
                is.setCount(tag.getInt(s));
                items.add(is);
            }
        }
        return items;
    }
}
