package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.block.ModBlocks;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Blocks;

import static net.minecraft.client.data.models.BlockModelGenerators.*;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.LANTERN_BLOCK));
        blockModelGenerators.createLantern(FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.LANTERN_BLOCK));

        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.WALL_TORCH_BLOCK));
        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.WALL_TORCH_BLOCK));
        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.WALL_TORCH_BLOCK));
        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.WALL_TORCH_BLOCK));
        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.WALL_TORCH_BLOCK));
        blockModelGenerators.createNormalTorch(
                FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.WALL_TORCH_BLOCK));

        blockModelGenerators.createCampfires(FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.CAMPFIRE_BLOCK),
                FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.CAMPFIRE_BLOCK));

        createFire(blockModelGenerators, ColorfulFire.REDSTONE_FIRE);
        createFire(blockModelGenerators, ColorfulFire.SUN_FIRE);
        createFire(blockModelGenerators, ColorfulFire.INDIGO_FIRE);
        createFire(blockModelGenerators, ColorfulFire.ENDER_FIRE);
        createFire(blockModelGenerators, ColorfulFire.WHIMSY_FIRE);
        createFire(blockModelGenerators, ColorfulFire.LIGHT_FIRE);
        createFire(blockModelGenerators, ColorfulFire.NIGHT_FIRE);

        TextureMapping pumpkinTextureMapping = TextureMapping.column(Blocks.PUMPKIN);
        blockModelGenerators.createPumpkinVariant(ModBlocks.REDSTONE_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.SUN_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.INDIGO_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.ENDER_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.WHIMSY_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.LIGHT_JACK_O_LANTERN, pumpkinTextureMapping);
        blockModelGenerators.createPumpkinVariant(ModBlocks.NIGHT_JACK_O_LANTERN, pumpkinTextureMapping);
    }

    private void createFire(BlockModelGenerators blockModelGenerators, Identifier fireType) {
        MultiVariant multiVariant = blockModelGenerators.createFloorFireModels(FireManager.getComponent(fireType, Fire.Component.SOURCE_BLOCK));
        MultiVariant multiVariant1 = blockModelGenerators.createSideFireModels(FireManager.getComponent(fireType, Fire.Component.SOURCE_BLOCK));
        blockModelGenerators.blockStateOutput.accept(MultiPartGenerator.multiPart(FireManager.getComponent(fireType, Fire.Component.SOURCE_BLOCK)).with(multiVariant).with(multiVariant1).with(multiVariant1.with(Y_ROT_90)).with(multiVariant1.with(Y_ROT_180)).with(multiVariant1.with(Y_ROT_270)));
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.SUN_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.ENDER_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(FireManager.getRequiredComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.FIRE_CHARGE_ITEM), ModelTemplates.FLAT_ITEM);
    }
}
