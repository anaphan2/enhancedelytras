package com.anaphan.enhancedelytras.mixin;

import com.anaphan.enhancedelytras.Constants;
import com.anaphan.enhancedelytras.registry.ModItems;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {

    @Inject(method = "doPostAttackEffectsWithItemSource", at = @At("HEAD"), cancellable = true)
    private static void enhancedelytras$disableWindBurst(
            ServerLevel serverLevel,
            Entity victim,
            DamageSource damageSource,
            ItemStack source,
            CallbackInfo ci
    ) {
        Entity attacker = damageSource.getEntity();

        if (attacker instanceof Player) {

            if (source.is(ModItems.WEIGHTED_ELYTRA.get())) {
                ci.cancel(); // disables post-attack enchant effects
            }
        }
    }
}