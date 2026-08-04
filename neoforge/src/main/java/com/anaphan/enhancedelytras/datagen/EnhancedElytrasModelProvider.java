package com.anaphan.enhancedelytras.datagen;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;

public class EnhancedElytrasModelProvider extends ModelProvider {
    public EnhancedElytrasModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateElytra(ModItems.WEIGHTED_ELYTRA.get());

        itemModels.generateElytra(ModItems.WOODEN_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.STONE_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.COPPER_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.IRON_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.GOLD_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.DIAMOND_BLADED_ELYTRA.get());
        itemModels.generateElytra(ModItems.NETHERITE_BLADED_ELYTRA.get());
    }
}
