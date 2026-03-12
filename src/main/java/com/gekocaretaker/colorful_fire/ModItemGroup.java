package com.gekocaretaker.colorful_fire;

import com.gekocaretaker.colorful_fire.block.ModBlocks;
import com.gekocaretaker.colorful_fire.item.ModItems;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public class ModItemGroup {
    public static void init() {
        List<Identifier> fires = new ArrayList<>(){{
            add(ColorfulFire.REDSTONE_FIRE);
            add(ColorfulFire.SUN_FIRE);
            add(ColorfulFire.INDIGO_FIRE);
            add(ColorfulFire.ENDER_FIRE);
            add(ColorfulFire.WHIMSY_FIRE);
            add(ColorfulFire.LIGHT_FIRE);
            add(ColorfulFire.NIGHT_FIRE);
        }};

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(i -> {
            fires.remove(ColorfulFire.REDSTONE_FIRE);
            i.addAfter(Items.COPPER_TORCH, addItem(fires, Fire.Component.TORCH_ITEM));
            fires.add(0, ColorfulFire.REDSTONE_FIRE);
            i.addAfter(Items.COPPER_LANTERN.waxedOxidized(), addItem(fires, Fire.Component.LANTERN_ITEM));
            i.addAfter(Items.SOUL_CAMPFIRE, addItem(fires, Fire.Component.CAMPFIRE_ITEM));
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(i -> {
            i.addAfter(Items.FIRE_CHARGE, addItem(fires, Fire.Component.FIRE_CHARGE_ITEM));
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(i -> {
            i.addAfter(Items.FIRE_CHARGE,addItem(fires, Fire.Component.FIRE_CHARGE_ITEM));
        });
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(i -> {
            i.addAfter(Items.JACK_O_LANTERN, ModItems.REDSTONE_JACK_O_LANTERN,
                    ModItems.SUN_JACK_O_LANTERN, ModItems.INDIGO_JACK_O_LANTERN, ModItems.ENDER_JACK_O_LANTERN,
                    ModItems.WHIMSY_JACK_O_LANTERN, ModItems.LIGHT_JACK_O_LANTERN, ModItems.NIGHT_JACK_O_LANTERN);
        });
    }

    public static List<ItemStack> addItem(List<Identifier> fires, Fire.Component<Item, ?> fireItem) {
        List<ItemStack> ret = new ArrayList<>();
        fires.forEach(identifier -> ret.add(new ItemStack(FireManager.getRequiredComponent(identifier, fireItem))));
        return ret;
    }
}
