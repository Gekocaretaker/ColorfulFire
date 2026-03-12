package com.gekocaretaker.colorful_fire;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static final TagKey<Block> REDSTONE_FIRE_BASE_BLOCKS = of("redstone_fire_base_blocks");
    public static final TagKey<Block> SUN_FIRE_BASE_BLOCKS = of("sun_fire_base_blocks");
    public static final TagKey<Block> INDIGO_FIRE_BASE_BLOCKS = of("indigo_fire_base_blocks");
    public static final TagKey<Block> ENDER_FIRE_BASE_BLOCKS = of("ender_fire_base_blocks");
    public static final TagKey<Block> WHIMSY_FIRE_BASE_BLOCKS = of("whimsy_fire_base_blocks");
    public static final TagKey<Block> LIGHT_FIRE_BASE_BLOCKS = of("light_fire_base_blocks");
    public static final TagKey<Block> NIGHT_FIRE_BASE_BLOCKS = of("night_fire_base_blocks");

    public static void init() {}

    public static TagKey<Block> of(String path) {
        return TagKey.create(Registries.BLOCK, ColorfulFire.of(path));
    }
}
