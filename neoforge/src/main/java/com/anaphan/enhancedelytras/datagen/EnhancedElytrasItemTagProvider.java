package com.anaphan.enhancedelytras.datagen;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public class EnhancedElytrasItemTagProvider extends ItemTagsProvider {
    public EnhancedElytrasItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.MACE_ENCHANTABLE)
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.WEIGHTED_ELYTRA.get()).orElse(null));
        tag(ItemTags.MELEE_WEAPON_ENCHANTABLE)
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.WOODEN_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.STONE_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.COPPER_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.IRON_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.GOLD_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.DIAMOND_BLADED_ELYTRA.get()).orElse(null))
                .add(BuiltInRegistries.ITEM.getResourceKey(ModItems.NETHERITE_BLADED_ELYTRA.get()).orElse(null));
    }
}
