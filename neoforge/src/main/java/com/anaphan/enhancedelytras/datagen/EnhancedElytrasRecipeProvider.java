package com.anaphan.enhancedelytras.datagen;

import com.anaphan.enhancedelytras.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class EnhancedElytrasRecipeProvider extends RecipeProvider {
    public EnhancedElytrasRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        enhancedElytraCrafting(Items.HEAVY_CORE, ModItems.WEIGHTED_ELYTRA.get(), "has_heavy_core");

        enhancedElytraCrafting(ItemTags.WOODEN_TOOL_MATERIALS, ModItems.WOODEN_BLADED_ELYTRA.get(), "has_wood");
        enhancedElytraCrafting(ItemTags.STONE_TOOL_MATERIALS, ModItems.STONE_BLADED_ELYTRA.get(), "has_stone");
        enhancedElytraCrafting(ItemTags.COPPER_TOOL_MATERIALS, ModItems.COPPER_BLADED_ELYTRA.get(), "has_copper");
        enhancedElytraCrafting(ItemTags.IRON_TOOL_MATERIALS, ModItems.IRON_BLADED_ELYTRA.get(), "has_iron");
        enhancedElytraCrafting(ItemTags.GOLD_TOOL_MATERIALS, ModItems.GOLD_BLADED_ELYTRA.get(), "has_gold");
        enhancedElytraCrafting(ItemTags.DIAMOND_TOOL_MATERIALS, ModItems.DIAMOND_BLADED_ELYTRA.get(), "has_diamond");

        netheriteSmithing(ModItems.DIAMOND_BLADED_ELYTRA.get(), RecipeCategory.COMBAT, ModItems.NETHERITE_BLADED_ELYTRA.get());
    }

    protected void enhancedElytraCrafting(TagKey<Item> ingredient, Item result, String name) {
        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, result)
                .pattern("XEX")
                .define('X', ingredient)
                .define('E', Items.ELYTRA)
                .unlockedBy(name, has(ingredient))
                .save(output);
    }

    protected void enhancedElytraCrafting(Item ingredient, Item result, String name) {
        ShapedRecipeBuilder.shaped(items, RecipeCategory.COMBAT, result)
                .pattern("XEX")
                .define('X', ingredient)
                .define('E', Items.ELYTRA)
                .unlockedBy(name, has(ingredient))
                .save(output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
            super(output, lookupProvider);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
            return new EnhancedElytrasRecipeProvider(provider, output);
        }

        @Override
        public String getName() {
            return "Enhanced Elytras Recipes";
        }
    }
}
