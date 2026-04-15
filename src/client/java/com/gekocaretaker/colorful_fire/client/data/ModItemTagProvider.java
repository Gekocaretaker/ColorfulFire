package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.item.ModItems;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        valueLookupBuilder(ItemTags.LANTERNS)
                .add(
                        FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.LANTERN_ITEM),
                        FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.LANTERN_ITEM)
                );

        valueLookupBuilder(ConventionalItemTags.JACK_O_LANTERNS_PUMPKINS).add(ModItems.REDSTONE_JACK_O_LANTERN,
                ModItems.SUN_JACK_O_LANTERN, ModItems.INDIGO_JACK_O_LANTERN, ModItems.ENDER_JACK_O_LANTERN,
                ModItems.WHIMSY_JACK_O_LANTERN, ModItems.LIGHT_JACK_O_LANTERN, ModItems.NIGHT_JACK_O_LANTERN);
    }
}
