package com.gekocaretaker.colorful_fire.item;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.BiFunction;

public class ModItems {
    public static final Item REDSTONE_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.REDSTONE_FIRE, BlockItem::new, ModBlocks.REDSTONE_JACK_O_LANTERN, new Item.Properties());
    public static final Item SUN_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.SUN_FIRE, BlockItem::new, ModBlocks.SUN_JACK_O_LANTERN, new Item.Properties());
    public static final Item INDIGO_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.INDIGO_FIRE, BlockItem::new, ModBlocks.INDIGO_JACK_O_LANTERN, new Item.Properties());
    public static final Item ENDER_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.ENDER_FIRE, BlockItem::new, ModBlocks.ENDER_JACK_O_LANTERN, new Item.Properties());
    public static final Item WHIMSY_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.WHIMSY_FIRE, BlockItem::new, ModBlocks.WHIMSY_JACK_O_LANTERN, new Item.Properties());
    public static final Item LIGHT_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.LIGHT_FIRE, BlockItem::new, ModBlocks.LIGHT_JACK_O_LANTERN, new Item.Properties());
    public static final Item NIGHT_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.NIGHT_FIRE, BlockItem::new, ModBlocks.NIGHT_JACK_O_LANTERN, new Item.Properties());

    public static void init() {}

    private static Item registerJackOLantern(Identifier fireType, BiFunction<Block, Item.Properties, Item> factory, Block block, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, fireType.withSuffix("_jack_o_lantern"));
        Item item = factory.apply(block, properties.setId(key).useBlockDescriptionPrefix());
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }
}
