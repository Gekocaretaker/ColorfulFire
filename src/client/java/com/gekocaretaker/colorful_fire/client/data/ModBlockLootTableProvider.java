package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.block.ModBlocks;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootTableProvider {
    public ModBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropOther(FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.TORCH_ITEM));
        dropOther(FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.TORCH_ITEM));
        dropOther(FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.TORCH_ITEM));
        dropOther(FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.TORCH_ITEM));
        dropOther(FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.TORCH_ITEM));
        dropOther(FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.TORCH_BLOCK),
                FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.TORCH_ITEM));

        add(FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.SUN_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.INDIGO_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.ENDER_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.WHIMSY_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.LIGHT_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);
        add(FireManager.getComponent(ColorfulFire.NIGHT_FIRE, Fire.Component.LANTERN_BLOCK), this::createSingleItemTable);

        addCampfire(ColorfulFire.REDSTONE_FIRE, Items.REDSTONE_BLOCK);
        addCampfire(ColorfulFire.SUN_FIRE, Items.YELLOW_TERRACOTTA);
        addCampfire(ColorfulFire.INDIGO_FIRE, Items.LAPIS_BLOCK);
        addCampfire(ColorfulFire.ENDER_FIRE, Items.END_STONE);
        addCampfire(ColorfulFire.WHIMSY_FIRE, Items.AMETHYST_BLOCK);
        addCampfire(ColorfulFire.LIGHT_FIRE, Items.QUARTZ_BLOCK);
        addCampfire(ColorfulFire.NIGHT_FIRE, Items.BLACKSTONE);

        dropSelf(ModBlocks.REDSTONE_JACK_O_LANTERN);
        dropSelf(ModBlocks.SUN_JACK_O_LANTERN);
        dropSelf(ModBlocks.INDIGO_JACK_O_LANTERN);
        dropSelf(ModBlocks.ENDER_JACK_O_LANTERN);
        dropSelf(ModBlocks.WHIMSY_JACK_O_LANTERN);
        dropSelf(ModBlocks.LIGHT_JACK_O_LANTERN);
        dropSelf(ModBlocks.NIGHT_JACK_O_LANTERN);
    }

    public void addCampfire(Identifier fireType, Item drop) {
        add(FireManager.getComponent(fireType, Fire.Component.CAMPFIRE_BLOCK), block -> {
            return this.createSilkTouchDispatchTable(block, this.applyExplosionCondition(
                    block, LootItem.lootTableItem(drop).apply(
                            SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))
                    )
            ));
        });
    }
}
