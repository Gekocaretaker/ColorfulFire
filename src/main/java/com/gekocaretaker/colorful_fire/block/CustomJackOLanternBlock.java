package com.gekocaretaker.colorful_fire.block;

import it.crystalnest.prometheus.api.FireManager;
import it.crystalnest.prometheus.api.type.FireTyped;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarvedPumpkinBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class CustomJackOLanternBlock extends CarvedPumpkinBlock implements FireTyped {
    private final Identifier fireType;

    public CustomJackOLanternBlock(Identifier fireType, Properties properties) {
        this(fireType, true, properties);
    }

    public CustomJackOLanternBlock(Identifier fireType, boolean addDefaultProperties, Properties properties) {
        super(addDefaultProperties ? addDefaultProperties(properties) : properties.lightLevel(FireManager.lightLevel(fireType)));
        this.fireType = fireType;
    }

    private static Properties addDefaultProperties(Properties properties) {
        return properties.mapColor(MapColor.COLOR_ORANGE).strength(1.0F).sound(SoundType.WOOD).isValidSpawn(Blocks::always).pushReaction(PushReaction.DESTROY);
    }

    @Override
    public Identifier getFireType() {
        return this.fireType;
    }
}
