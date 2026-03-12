package com.gekocaretaker.colorful_fire.block;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.BiFunction;

public class ModBlocks {
    public static final Block REDSTONE_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.REDSTONE_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block SUN_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.SUN_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block INDIGO_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.INDIGO_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block ENDER_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.ENDER_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block WHIMSY_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.WHIMSY_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block LIGHT_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.LIGHT_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());
    public static final Block NIGHT_JACK_O_LANTERN = registerJackOLantern(ColorfulFire.NIGHT_FIRE, CustomJackOLanternBlock::new, BlockBehaviour.Properties.of());

    public static void init() {}

    private static Block registerJackOLantern(Identifier fireType, BiFunction<Identifier, BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, fireType.withSuffix("_jack_o_lantern"));
        Block block = factory.apply(fireType, properties.setId(key));
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }
}
