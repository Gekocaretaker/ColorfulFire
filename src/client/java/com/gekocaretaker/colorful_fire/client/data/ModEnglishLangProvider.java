package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.block.ModBlocks;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    public ModEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        fire(translationBuilder, ColorfulFire.REDSTONE_FIRE, "Redstone", false);
        fire(translationBuilder, ColorfulFire.SUN_FIRE, "Sun", true);
        fire(translationBuilder, ColorfulFire.INDIGO_FIRE, "Indigo", true);
        fire(translationBuilder, ColorfulFire.ENDER_FIRE, "Ender", true);
        fire(translationBuilder, ColorfulFire.WHIMSY_FIRE, "Whimsy", true);
        fire(translationBuilder, ColorfulFire.LIGHT_FIRE, "Light", true);
        fire(translationBuilder, ColorfulFire.NIGHT_FIRE, "Night", true);

        translationBuilder.add("datapack.colorful_fire.enchantments", "Colorful Fire Enchantments");
        translationBuilder.add("datapack.colorful_fire.enchantments.desc", "Adds Fire Aspect and Flame for all the Colorful Fires!");

        translationBuilder.add(ModBlocks.REDSTONE_JACK_O_LANTERN, "Redstone Jack o'Lantern");
        translationBuilder.add(ModBlocks.SUN_JACK_O_LANTERN, "Sun Jack o'Lantern");
        translationBuilder.add(ModBlocks.INDIGO_JACK_O_LANTERN, "Indigo Jack o'Lantern");
        translationBuilder.add(ModBlocks.ENDER_JACK_O_LANTERN, "Ender Jack o'Lantern");
        translationBuilder.add(ModBlocks.WHIMSY_JACK_O_LANTERN, "Whimsy Jack o'Lantern");
        translationBuilder.add(ModBlocks.LIGHT_JACK_O_LANTERN, "Light Jack o'Lantern");
        translationBuilder.add(ModBlocks.NIGHT_JACK_O_LANTERN, "Night Jack o'Lantern");
    }

    public void fire(TranslationBuilder translationBuilder, Identifier fireType, String name, boolean makeTorch) {
        translationBuilder.add(FireManager.getComponent(fireType, Fire.Component.CAMPFIRE_BLOCK), name + " Campfire");
        translationBuilder.add(FireManager.getComponent(fireType, Fire.Component.SOURCE_BLOCK), name + " Fire");
        translationBuilder.add(FireManager.getComponent(fireType, Fire.Component.LANTERN_BLOCK), name + " Lantern");
        if (makeTorch) translationBuilder.add(FireManager.getComponent(fireType, Fire.Component.TORCH_BLOCK), name + " Torch");
        translationBuilder.add(FireManager.getComponent(fireType, Fire.Component.FIRE_CHARGE_ITEM), name + " Fire Charge");

        translationBuilder.add(fireType.withSuffix("_fire_aspect").toLanguageKey("enchantment"), name + " Fire Aspect");
        translationBuilder.add(fireType.withSuffix("_fire_aspect").toLanguageKey("enchantment", "desc"),
                "Causes additional " + name.toLowerCase() + " fire damage when used to attack a mob.");
        translationBuilder.add(fireType.withSuffix("_flame").toLanguageKey("enchantment"), name + " Flame");
        translationBuilder.add(fireType.withSuffix("_flame").toLanguageKey("enchantment", "desc"),
                "Arrows fired from the bow will deal additional " + name.toLowerCase() + " fire damage.");
    }
}
