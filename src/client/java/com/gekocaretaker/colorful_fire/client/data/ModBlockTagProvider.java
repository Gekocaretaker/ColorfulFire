package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.ModTags;
import com.gekocaretaker.colorful_fire.block.ModBlocks;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        valueLookupBuilder(ModTags.REDSTONE_FIRE_BASE_BLOCKS)
                .add(Blocks.REDSTONE_BLOCK);
        valueLookupBuilder(ModTags.SUN_FIRE_BASE_BLOCKS)
                .add(Blocks.YELLOW_TERRACOTTA);
        valueLookupBuilder(ModTags.INDIGO_FIRE_BASE_BLOCKS)
                .add(Blocks.LAPIS_BLOCK);
        valueLookupBuilder(ModTags.ENDER_FIRE_BASE_BLOCKS)
                .add(Blocks.END_STONE);
        valueLookupBuilder(ModTags.WHIMSY_FIRE_BASE_BLOCKS)
                .add(Blocks.AMETHYST_BLOCK, Blocks.BUDDING_AMETHYST);
        valueLookupBuilder(ModTags.LIGHT_FIRE_BASE_BLOCKS)
                .add(Blocks.QUARTZ_BLOCK);
        valueLookupBuilder(ModTags.NIGHT_FIRE_BASE_BLOCKS)
                .add(Blocks.BLACKSTONE);

        valueLookupBuilder(ConventionalBlockTags.JACK_O_LANTERNS_PUMPKINS).add(ModBlocks.REDSTONE_JACK_O_LANTERN,
                ModBlocks.SUN_JACK_O_LANTERN, ModBlocks.INDIGO_JACK_O_LANTERN, ModBlocks.ENDER_JACK_O_LANTERN,
                ModBlocks.WHIMSY_JACK_O_LANTERN, ModBlocks.LIGHT_JACK_O_LANTERN, ModBlocks.NIGHT_JACK_O_LANTERN);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                        ModBlocks.REDSTONE_JACK_O_LANTERN, ModBlocks.SUN_JACK_O_LANTERN, ModBlocks.INDIGO_JACK_O_LANTERN,
                        ModBlocks.ENDER_JACK_O_LANTERN, ModBlocks.WHIMSY_JACK_O_LANTERN, ModBlocks.LIGHT_JACK_O_LANTERN,
                        ModBlocks.NIGHT_JACK_O_LANTERN);
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.LANTERN_BLOCK),
                        FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.LANTERN_BLOCK));
    }
}
