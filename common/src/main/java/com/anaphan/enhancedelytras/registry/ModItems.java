package com.anaphan.enhancedelytras.registry;

import com.anaphan.enhancedelytras.item.BladedElytraItem;
import com.anaphan.enhancedelytras.item.WeightedElytraItem;
import com.anaphan.enhancedelytras.platform.util.RegistryHandle;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

import static com.anaphan.enhancedelytras.platform.Services.REGISTRY;

public final class ModItems {
    private ModItems() {}

    public static final RegistryHandle<Item> WEIGHTED_ELYTRA =
            REGISTRY.registerItem("weighted_elytra", WeightedElytraItem::new);

    public static final RegistryHandle<Item> WOODEN_BLADED_ELYTRA =
            REGISTRY.registerItem("wooden_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.WOODEN_TOOL_MATERIALS, 59, 0.7f, ModEquipmentAssets.WOODEN_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> STONE_BLADED_ELYTRA =
            REGISTRY.registerItem("stone_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.STONE_TOOL_MATERIALS, 132, 0.82f, ModEquipmentAssets.STONE_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> COPPER_BLADED_ELYTRA =
            REGISTRY.registerItem("copper_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.REPAIRS_COPPER_ARMOR, 132, 0.82f, ModEquipmentAssets.COPPER_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> IRON_BLADED_ELYTRA =
            REGISTRY.registerItem("iron_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.REPAIRS_IRON_ARMOR, 132, 0.95f, ModEquipmentAssets.IRON_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> GOLD_BLADED_ELYTRA =
            REGISTRY.registerItem("gold_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.REPAIRS_GOLD_ARMOR, 132, 0.7f, ModEquipmentAssets.GOLD_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> DIAMOND_BLADED_ELYTRA =
            REGISTRY.registerItem("diamond_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.REPAIRS_DIAMOND_ARMOR, 132, 1.075f, ModEquipmentAssets.DIAMOND_BLADED_ELYTRA_ASSET));

    public static final RegistryHandle<Item> NETHERITE_BLADED_ELYTRA =
            REGISTRY.registerItem("netherite_bladed_elytra", properties -> new BladedElytraItem(properties, ItemTags.REPAIRS_NETHERITE_ARMOR, 132, 1.2f, ModEquipmentAssets.NETHERITE_BLADED_ELYTRA_ASSET));


    public static void init() {}
}