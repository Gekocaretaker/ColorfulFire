package com.gekocaretaker.colorful_fire;

import com.gekocaretaker.colorful_fire.block.ModBlocks;
import com.gekocaretaker.colorful_fire.item.ModItems;
import it.crystalnest.cobweb.api.pack.fixed.StaticDataPack;
import it.crystalnest.prometheus.api.FireManager;
import it.crystalnest.prometheus.api.FireRegistrar;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.Pack;

public class ColorfulFire implements ModInitializer {
    public static final String MOD_ID = "colorful_fire";
    public static final Identifier REDSTONE_FIRE = of("redstone"); // #971607
    // Orange: Fire
    public static final Identifier SUN_FIRE = of("sun"); // #968b0b
    // Green: Copper Fire
    // Blue: Soul Fire
    public static final Identifier INDIGO_FIRE = of("indigo"); // #745acd
    public static final Identifier ENDER_FIRE = of("ender"); // #ce23ce
    public static final Identifier WHIMSY_FIRE = of("whimsy"); // #ff8da1
    public static final Identifier LIGHT_FIRE = of("light"); // #b2d3d3
    public static final Identifier NIGHT_FIRE = of("night"); // #2b2134

    @Override
    public void onInitialize() {
        ModTags.init();
        registerFires(REDSTONE_FIRE, 7, 1.5F, false);
        registerFires(SUN_FIRE, 14, 1.5F, true);
        registerFires(INDIGO_FIRE, 8, 1.5F, true);
        registerFires(ENDER_FIRE, 3, 2F, true);
        registerFires(WHIMSY_FIRE, 15, 0.5F, true);
        registerFires(LIGHT_FIRE, 15, 2.0F, true);
        registerFires(NIGHT_FIRE, 2, 2.0F, true);
        ModBlocks.init();
        ModItems.init();
        ModItemGroup.init();
    }

    public static void registerFires(Identifier fireType, int light, float damage, boolean makeTorch) {
        FireManager.registerFire(
                FireManager.fireBuilder(fireType)
                        .setDefaultComponents()
                        .setLight(light)
                        .setDamage(damage)
                        .build()
        );
        FireRegistrar.registerFireSource(fireType);
        FireRegistrar.registerFireCharge(fireType);
        FireRegistrar.registerCampfire(fireType);
        FireRegistrar.registerCampfireItem(fireType);
        FireRegistrar.registerLantern(fireType);
        FireRegistrar.registerLanternItem(fireType);
        if (makeTorch) {
            FireRegistrar.registerTorch(fireType);
            FireRegistrar.registerTorchItem(fireType);
        }
        FireRegistrar.registerParticle(fireType);

        new StaticDataPack(of("enchantments"), Pack.Position.TOP).register();
    }

    public static Identifier of(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
