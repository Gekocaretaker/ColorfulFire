package com.gekocaretaker.colorful_fire.client;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.resources.Identifier;

public class ColorfulFireClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerFire(ColorfulFire.REDSTONE_FIRE);
        registerFire(ColorfulFire.SUN_FIRE);
        registerFire(ColorfulFire.INDIGO_FIRE);
        registerFire(ColorfulFire.ENDER_FIRE);
        registerFire(ColorfulFire.WHIMSY_FIRE);
        registerFire(ColorfulFire.LIGHT_FIRE);
        registerFire(ColorfulFire.NIGHT_FIRE);
    }

    public static void registerFire(Identifier fire) {
        ParticleFactoryRegistry.getInstance().register(
                FireManager.getComponent(fire, Fire.Component.FLAME_PARTICLE).getType(),
                FlameParticle.Provider::new);
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT,
                FireManager.getComponent(fire, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(fire, Fire.Component.LANTERN_BLOCK),
                FireManager.getComponent(fire, Fire.Component.SOURCE_BLOCK));
    }
}
