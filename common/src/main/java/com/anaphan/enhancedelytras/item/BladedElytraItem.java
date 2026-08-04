package com.anaphan.enhancedelytras.item;

import com.anaphan.enhancedelytras.registry.ModEquipmentAssets;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public class BladedElytraItem extends ElytraItem {

    private final float multiplier;

    public BladedElytraItem(Properties properties, Item repairs, int durability, float multiplier, ResourceKey<EquipmentAsset> asset) {
        super(
                properties
                        .repairable(repairs)
                        .durability(durability)
                        .component(
                                DataComponents.EQUIPPABLE,
                                Equippable.builder(EquipmentSlot.CHEST)
                                        .setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA)
                                        .setAsset(asset)
                                        .build()
                        )
        );
        this.multiplier = multiplier;
    }

    public BladedElytraItem(Properties properties, TagKey<Item> repairs, int durability, float multiplier, ResourceKey<EquipmentAsset> asset) {
        super(
                properties
                        .repairable(repairs)
                        .durability(durability)
                        .component(
                                DataComponents.EQUIPPABLE,
                                Equippable.builder(EquipmentSlot.CHEST)
                                        .setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA)
                                        .setAsset(asset)
                                        .build()
                        )
        );
        this.multiplier = multiplier;
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (!(owner instanceof Player player) || slot != EquipmentSlot.CHEST || !player.isFallFlying()) {
            return;
        }

        level.getEntitiesOfClass(
                LivingEntity.class,
                player
                        .getBoundingBox()
                        .expandTowards(player.getDeltaMovement()),
                e -> e != player
        ).forEach(target -> charge(itemStack, level, player, target));
    }

    private void charge(ItemStack itemStack, ServerLevel level, Player player, LivingEntity target) {
        Vector3f relative = getRelativeVelocity(player, target);

        float speed = relative.length() * 20;

        float damage = multiplier * speed;

        DamageSource source = player.damageSources().generic();

        damage = EnchantmentHelper.modifyDamage(level, itemStack, target, source, damage);

        target.hurt(source, damage);
    }

    public static Vector3f getRelativeVelocity(Player player, LivingEntity target) {

        Vec3 playerVel = player.getDeltaMovement();
        Vec3 targetVel = target.getDeltaMovement();

        return targetVel.subtract(playerVel).toVector3f();
    }
}
