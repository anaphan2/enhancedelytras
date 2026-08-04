package com.anaphan.enhancedelytras.registry;

import com.anaphan.enhancedelytras.Constants;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class ModEquipmentAssets {
    private ModEquipmentAssets() {}

    public static final ResourceKey<EquipmentAsset> WEIGHTED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("weighted_elytra"));

    public static final ResourceKey<EquipmentAsset> WOODEN_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("wooden_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> STONE_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("stone_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> COPPER_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("copper_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> IRON_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("iron_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> GOLD_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("gold_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> DIAMOND_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("diamond_bladed_elytra"));
    public static final ResourceKey<EquipmentAsset> NETHERITE_BLADED_ELYTRA_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Constants.id("netherite_bladed_elytra"));

}
