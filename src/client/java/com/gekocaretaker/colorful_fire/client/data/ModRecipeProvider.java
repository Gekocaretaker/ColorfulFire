package com.gekocaretaker.colorful_fire.client.data;

import com.gekocaretaker.colorful_fire.ColorfulFire;
import com.gekocaretaker.colorful_fire.item.ModItems;
import it.crystalnest.prometheus.api.Fire;
import it.crystalnest.prometheus.api.FireManager;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.MISC, FireManager.getComponent(ColorfulFire.REDSTONE_FIRE, Fire.Component.LANTERN_ITEM))
                        .pattern("XXX")
                        .pattern("X#X")
                        .pattern("XXX")
                        .define('#', Items.REDSTONE_TORCH)
                        .define('X', ConventionalItemTags.IRON_NUGGETS)
                        .unlockedBy(getHasName(Items.REDSTONE_TORCH), has(Items.REDSTONE_TORCH))
                        .save(output);
                lantern(ColorfulFire.SUN_FIRE);
                lantern(ColorfulFire.INDIGO_FIRE);
                lantern(ColorfulFire.ENDER_FIRE);
                lantern(ColorfulFire.WHIMSY_FIRE);
                lantern(ColorfulFire.LIGHT_FIRE);
                lantern(ColorfulFire.NIGHT_FIRE);

                campfire(ColorfulFire.REDSTONE_FIRE, Items.REDSTONE);
                campfire(ColorfulFire.SUN_FIRE, Items.YELLOW_TERRACOTTA);
                campfire(ColorfulFire.INDIGO_FIRE, Items.LAPIS_LAZULI);
                campfire(ColorfulFire.ENDER_FIRE, Items.END_STONE);
                campfire(ColorfulFire.WHIMSY_FIRE, Items.AMETHYST_SHARD);
                campfire(ColorfulFire.LIGHT_FIRE, Items.QUARTZ);
                campfire(ColorfulFire.NIGHT_FIRE, Items.BLACKSTONE);

                torch(ColorfulFire.SUN_FIRE, Items.YELLOW_TERRACOTTA);
                torch(ColorfulFire.INDIGO_FIRE, Items.LAPIS_LAZULI);
                torch(ColorfulFire.ENDER_FIRE, Items.END_STONE);
                torch(ColorfulFire.WHIMSY_FIRE, Items.AMETHYST_SHARD);
                torch(ColorfulFire.LIGHT_FIRE, Items.QUARTZ);
                torch(ColorfulFire.NIGHT_FIRE, Items.BLACKSTONE);

                fireCharge(ColorfulFire.REDSTONE_FIRE, Items.REDSTONE);
                fireCharge(ColorfulFire.SUN_FIRE, Items.YELLOW_TERRACOTTA);
                fireCharge(ColorfulFire.INDIGO_FIRE, Items.LAPIS_LAZULI);
                fireCharge(ColorfulFire.ENDER_FIRE, Items.END_STONE);
                fireCharge(ColorfulFire.WHIMSY_FIRE, Items.AMETHYST_SHARD);
                fireCharge(ColorfulFire.LIGHT_FIRE, Items.QUARTZ);
                fireCharge(ColorfulFire.NIGHT_FIRE, Items.BLACKSTONE);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.REDSTONE_JACK_O_LANTERN)
                        .pattern("A")
                        .pattern("B")
                        .define('A', Items.CARVED_PUMPKIN)
                        .define('B', Items.REDSTONE_TORCH)
                        .unlockedBy(getHasName(Items.CARVED_PUMPKIN), has(Items.CARVED_PUMPKIN))
                        .save(output);
                jackOLantern(ModItems.SUN_JACK_O_LANTERN, ColorfulFire.SUN_FIRE);
                jackOLantern(ModItems.INDIGO_JACK_O_LANTERN, ColorfulFire.INDIGO_FIRE);
                jackOLantern(ModItems.ENDER_JACK_O_LANTERN, ColorfulFire.ENDER_FIRE);
                jackOLantern(ModItems.WHIMSY_JACK_O_LANTERN, ColorfulFire.WHIMSY_FIRE);
                jackOLantern(ModItems.LIGHT_JACK_O_LANTERN, ColorfulFire.LIGHT_FIRE);
                jackOLantern(ModItems.NIGHT_JACK_O_LANTERN, ColorfulFire.NIGHT_FIRE);
            }

            public void campfire(Identifier fireType, Item baseItem) {
                shaped(RecipeCategory.MISC, FireManager.getComponent(fireType, Fire.Component.CAMPFIRE_ITEM))
                        .pattern(" S ")
                        .pattern("S#S")
                        .pattern("LLL")
                        .define('L', ItemTags.LOGS)
                        .define('#', baseItem)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .save(output);
            }

            public void lantern(Identifier fireType) {
                shaped(RecipeCategory.MISC, FireManager.getComponent(fireType, Fire.Component.LANTERN_ITEM))
                        .pattern("XXX")
                        .pattern("X#X")
                        .pattern("XXX")
                        .define('#', FireManager.getComponent(fireType, Fire.Component.TORCH_ITEM))
                        .define('X', ConventionalItemTags.IRON_NUGGETS)
                        .unlockedBy(getHasName(FireManager.getComponent(fireType, Fire.Component.TORCH_ITEM)), has(FireManager.getComponent(fireType, Fire.Component.TORCH_ITEM)))
                        .save(output);
            }

            public void torch(Identifier fireType, Item baseItem) {
                shaped(RecipeCategory.MISC, FireManager.getComponent(fireType, Fire.Component.TORCH_ITEM), 4)
                        .pattern("X")
                        .pattern("#")
                        .pattern("S")
                        .define('#', Items.STICK)
                        .define('S', baseItem)
                        .define('X', Ingredient.of(Items.COAL, Items.CHARCOAL))
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .save(output);
            }

            public void fireCharge(Identifier fireType, Item baseItem) {
                shapeless(RecipeCategory.MISC, FireManager.getComponent(fireType, Fire.Component.FIRE_CHARGE_ITEM))
                        .requires(Items.GUNPOWDER)
                        .requires(baseItem)
                        .requires(Ingredient.of(Items.COAL, Items.CHARCOAL))
                        .unlockedBy(getHasName(baseItem), has(baseItem))
                        .save(output);
            }

            public void jackOLantern(Item result, Identifier fireType) {
                shaped(RecipeCategory.BUILDING_BLOCKS, result)
                        .pattern("A")
                        .pattern("B")
                        .define('A', Items.CARVED_PUMPKIN)
                        .define('B', FireManager.getComponent(fireType, Fire.Component.TORCH_ITEM))
                        .unlockedBy(getHasName(Items.CARVED_PUMPKIN), has(Items.CARVED_PUMPKIN))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "ColorfulFireRecipeProvider";
    }
}
