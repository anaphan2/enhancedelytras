package com.anaphan.enhancedelytras.item;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModEquipmentAssets;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.ExplodeEffect;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;


public class WeightedElytraItem extends ElytraItem {

    private static ExplodeEffect WIND_BURST_EFFECT;

    public WeightedElytraItem(Properties properties) {
        super(
                properties
                        .durability(500)
                        .repairable(Items.HEAVY_CORE)
                        .component(
                                DataComponents.EQUIPPABLE,
                                Equippable.builder(EquipmentSlot.CHEST)
                                        .setEquipSound(SoundEvents.ARMOR_EQUIP_ELYTRA)
                                        .setAsset(ModEquipmentAssets.WEIGHTED_ELYTRA_ASSET)
                                        .build()
                        )
        );
    }

    @Override
    public void inventoryTick(
            ItemStack itemStack,
            ServerLevel level,
            Entity owner,
            @Nullable EquipmentSlot slot
    ) {
        if (!(owner instanceof Player player) || slot != EquipmentSlot.CHEST || !player.isFallFlying() || player.fallDistance < 1.5F) {
            return;
        }

        level.getEntitiesOfClass(
                LivingEntity.class,
                player
                        .getBoundingBox()
                        .expandTowards(player.getDeltaMovement()),
                e -> e != player
        ).stream().findFirst().ifPresent(target -> smash(itemStack, level, player, target));
    }

    private void smash(ItemStack stack, ServerLevel level, Player player, LivingEntity target) {
        DamageSource source = player.damageSources().mace(player);
        float damage = getAttackDamageBonus(
                stack,
                target,
                0,
                source
        );

        float armor = target.getArmorValue();
        float toughness = (float)target.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
        float toughnessFactor = 2.0F + toughness / 4.0F;
        float realArmor = Mth.clamp(armor - damage / toughnessFactor, armor * 0.2F, 20.0F);
        float armorFraction = realArmor / 25.0F;

        armorFraction = EnchantmentHelper.modifyArmorEffectiveness(
                level,
                stack,
                target,
                source,
                armorFraction
        );
        Constants.LOG.debug("armorFraction = {}", armorFraction);

        float finalDamage = damage * (1.0F - Mth.clamp(armorFraction, 0.0F, 1.0F));
        target.hurt(source, finalDamage);

        boolean canISmash = canSmashAttack(player);
        _hurtEnemy(stack, target, player);
        _postHurtEnemy(stack, target, player);


        int windBurst = EnchantmentHelper.getItemEnchantmentLevel(
                level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.WIND_BURST),
                stack
        );

        WIND_BURST_EFFECT = new ExplodeEffect(
                false,
                Optional.empty(),
                Optional.of(
                        LevelBasedValue.lookup(
                                List.of(1.2F, 1.75F, 2.2F),
                                LevelBasedValue.perLevel(1.5F, 0.35F)
                        )
                ),
                BuiltInRegistries.BLOCK
                        .get(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS)
                        .map(Function.identity()),
                Vec3.ZERO,
                LevelBasedValue.constant(3.5F),
                false,
                Level.ExplosionInteraction.TRIGGER,
                ParticleTypes.GUST_EMITTER_SMALL,
                ParticleTypes.GUST_EMITTER_LARGE,
                WeightedList.of(),
                SoundEvents.WIND_CHARGE_BURST
        );


        if (windBurst > 0) {
            Vec3 pos = player.position();
            //Vec3 pos = target.position();

            EnchantedItemInUse item = new EnchantedItemInUse(stack, EquipmentSlot.CHEST, player);

            WIND_BURST_EFFECT.apply(
                    level,
                    windBurst,
                    item,
                    player,
                    pos
            );
        }
    }

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (itemStack.getEnchantments().entrySet().contains(Enchantments.WIND_BURST)) {
            super.hurtEnemy(new ItemStack(itemStack.getItem()), mob, attacker);
        } else {
            super.hurtEnemy(itemStack, mob, attacker);
        }
    }

    public void _hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (canSmashAttack(attacker)) {
            ServerLevel level = (ServerLevel)attacker.level();
            attacker.setDeltaMovement(attacker.getDeltaMovement().with(Direction.Axis.Y, (double)0.01F));
            attacker.setIgnoreFallDamageFromCurrentImpulse(true, this.calculateImpactPosition(attacker));
            if (attacker instanceof ServerPlayer) {
                ServerPlayer player = (ServerPlayer)attacker;
                player.connection.send(new ClientboundSetEntityMotionPacket(player));
            }

            if (mob.onGround()) {
                if (attacker instanceof ServerPlayer) {
                    ServerPlayer player = (ServerPlayer)attacker;
                    player.setSpawnExtraParticlesOnFall(true);
                }

                SoundEvent sound = attacker.fallDistance > (double)5.0F ? SoundEvents.MACE_SMASH_GROUND_HEAVY : SoundEvents.MACE_SMASH_GROUND;
                level.playSound((Entity)null, attacker.getX(), attacker.getY(), attacker.getZ(), sound, attacker.getSoundSource(), 1.0F, 1.0F);
            } else {
                level.playSound((Entity)null, attacker.getX(), attacker.getY(), attacker.getZ(), SoundEvents.MACE_SMASH_AIR, attacker.getSoundSource(), 1.0F, 1.0F);
            }

            knockback(level, attacker, mob);
        }

    }

    private Vec3 calculateImpactPosition(LivingEntity attacker) {
        return attacker.isIgnoringFallDamageFromCurrentImpulse() && attacker.currentImpulseImpactPos.y <= attacker.position().y ? attacker.currentImpulseImpactPos : attacker.position();
    }

    public void _postHurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (canSmashAttack(attacker)) {
            attacker.resetFallDistance();
        }

    }

    public float getAttackDamageBonus(
            ItemStack elytraStack,
            Entity victim,
            float ignoredDamage,
            DamageSource damageSource
    ) {
        Entity var5 = damageSource.getDirectEntity();
        if (var5 instanceof LivingEntity attacker) {
            if (!canSmashAttack(attacker)) {
                return 0.0F;
            } else {
                double fallHeightThreshold1 = (double)3.0F;
                double fallHeightThreshold2 = (double)8.0F;
                double fallDistance = attacker.fallDistance;
                double damage;
                if (fallDistance <= (double)3.0F) {
                    damage = (double)4.0F * fallDistance;
                } else if (fallDistance <= (double)8.0F) {
                    damage = (double)12.0F + (double)2.0F * (fallDistance - (double)3.0F);
                } else {
                    damage = (double)22.0F + fallDistance - (double)8.0F;
                }

                Level var14 = attacker.level();
                float var10000;
                if (var14 instanceof ServerLevel) {
                    ServerLevel level = (ServerLevel)var14;
                    var10000 = (float)(damage + (double) EnchantmentHelper.modifyFallBasedDamage(
                            level,
                            elytraStack,
                            victim,
                            damageSource,
                            0.0F
                    ) * fallDistance);
                } else {
                    var10000 = (float)damage;
                }

                return var10000;
            }
        } else {
            return 0.0F;
        }
    }

    private static void knockback(Level level, Entity attacker, Entity entity) {
        level.levelEvent(2013, entity.getOnPos(), 750);
        level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate((double)3.5F), knockbackPredicate(attacker, entity)).forEach((nearby) -> {
            Vec3 direction = nearby.position().subtract(entity.position());
            double knockbackPower = getKnockbackPower(attacker, nearby, direction);
            Vec3 knockbackVector = direction.normalize().scale(knockbackPower);
            if (knockbackPower > (double)0.0F) {
                nearby.push(knockbackVector.x, (double)0.7F, knockbackVector.z);
                if (nearby instanceof ServerPlayer) {
                    ServerPlayer otherPlayer = (ServerPlayer)nearby;
                    otherPlayer.connection.send(new ClientboundSetEntityMotionPacket(otherPlayer));
                }
            }

        });
    }

    private static Predicate<LivingEntity> knockbackPredicate(Entity attacker, Entity entity) {
        return (nearby) -> {
            boolean notSpectator;
            boolean notPlayer;
            boolean notAlliedToPlayer;
            boolean var10000;
            label87: {
                notSpectator = !nearby.isSpectator();
                notPlayer = nearby != attacker && nearby != entity;
                notAlliedToPlayer = !attacker.isAlliedTo(nearby);
                if (nearby instanceof TamableAnimal animal) {
                    if (entity instanceof LivingEntity livingAttacker) {
                        if (animal.isTame() && animal.isOwnedBy(livingAttacker)) {
                            var10000 = true;
                            break label87;
                        }
                    }
                }

                var10000 = false;
            }

            boolean notTamedByPlayer;
            label79: {
                notTamedByPlayer = !var10000;
                if (nearby instanceof ArmorStand armorStand) {
                    if (armorStand.isMarker()) {
                        var10000 = true;
                        break label79;
                    }
                }

                var10000 = false;
            }

            boolean notArmorStand;
            boolean withinRange;
            label73: {
                notArmorStand = !var10000;
                withinRange = entity.distanceToSqr(nearby) <= Math.pow((double)3.5F, (double)2.0F);
                if (nearby instanceof Player player) {
                    if (player.isCreative() && player.getAbilities().flying) {
                        var10000 = true;
                        break label73;
                    }
                }

                var10000 = false;
            }

            boolean notFlyingInCreative = !var10000;
            return notSpectator && notPlayer && notAlliedToPlayer && notTamedByPlayer && notArmorStand && withinRange && notFlyingInCreative;
        };
    }

    private static double getKnockbackPower(Entity attacker, LivingEntity nearby, Vec3 direction) {
        return ((double)3.5F - direction.length()) * (double)0.7F * (double)(attacker.fallDistance > (double)5.0F ? 2 : 1) * ((double)1.0F - nearby.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
    }

    public static boolean canSmashAttack(LivingEntity attacker) {
        return attacker.fallDistance > (double)1.5F && attacker.isFallFlying();
    }

    public @Nullable DamageSource _getItemDamageSource(LivingEntity attacker) {
        return canSmashAttack(attacker) ? attacker.damageSources().mace(attacker) : super.getItemDamageSource(attacker);
    }

}