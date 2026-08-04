package com.anaphan.enhancedelytras.datagen;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModEquipmentAssets;
import net.minecraft.client.data.models.EquipmentAssetProvider;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.function.BiConsumer;

public class EnhancedElytrasEquipmentAssetProvider extends EquipmentAssetProvider {
    public EnhancedElytrasEquipmentAssetProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BiConsumer<ResourceKey<EquipmentAsset>, EquipmentClientInfo> output) {
        output.accept(
                ModEquipmentAssets.WEIGHTED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("weighted_elytra")))
                        .build()
        );


        output.accept(
                ModEquipmentAssets.WOODEN_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("wooden_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.STONE_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("stone_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.COPPER_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("copper_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.IRON_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("iron_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.GOLD_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("gold_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.DIAMOND_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("diamond_bladed_elytra")))
                        .build()
        );

        output.accept(
                ModEquipmentAssets.NETHERITE_BLADED_ELYTRA_ASSET,
                EquipmentClientInfo.builder()
                        .addLayers(EquipmentClientInfo.LayerType.WINGS, new EquipmentClientInfo.Layer(Constants.id("netherite_bladed_elytra")))
                        .build()
        );
    }
}
