/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.event;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.AgresticConfig;
import io.github.pouffy.agrestic.common.recipe.VantaOilingRecipe;
import io.github.pouffy.agrestic.core.item.VantaOiled;
import io.github.pouffy.agrestic.init.AgresticAttachmentTypes;
import io.github.pouffy.agrestic.init.AgresticDataComponents;
import io.github.pouffy.agrestic.init.AgresticEffects;
import io.github.pouffy.agrestic.network.LoginMessagePayload;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderArmEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import vectorwing.farmersdelight.common.utility.RecipeUtils;

import java.util.Optional;

@EventBusSubscriber(modid = Agrestic.MODID)
public class PlayerEvents {

    @SubscribeEvent
    public static void finishUsingItem(final LivingEntityUseItemEvent.Finish event) {
        LivingEntity entity = event.getEntity();
        RandomSource random = entity.getRandom();
        if (event.getItem().is(Items.HONEY_BOTTLE) && AgresticConfig.COMMON.honeyRegeneration.getAsBoolean()) {
            entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 75, 0, false, false, true));
        }
        MobEffectInstance tipsyEffect = entity.getEffect(AgresticEffects.TIPSY);
        if (tipsyEffect != null && !entity.level().isClientSide) {
            ItemStack stack = event.getItem();
            if (stack.has(DataComponents.POTION_CONTENTS) && stack.get(DataComponents.POTION_CONTENTS).potion().orElse(null) == Potions.WATER) {
                int duration = tipsyEffect.getDuration();
                int amplifier = tipsyEffect.getAmplifier();
                if (random.nextFloat() < 0.1F) {
                    amplifier--;
                } else {
                    duration -= (random.nextInt(800) + 200);
                }
                entity.removeEffect(AgresticEffects.TIPSY);
                if (amplifier >= 0 && duration > 0) {
                    entity.addEffect(new MobEffectInstance(AgresticEffects.TIPSY, duration, amplifier, tipsyEffect.isAmbient(), tipsyEffect.isVisible()));
                }
            }
        }
    }

    @SubscribeEvent
    public static void attack(final LivingDamageEvent.Post event) {
        Entity source = event.getSource().getEntity();
        LivingEntity target = event.getEntity();
        if (!event.getSource().isDirect()) return;
        if (!(source instanceof LivingEntity living)) {
            return;
        }
        if (living.level().isClientSide()) {
            return;
        }
        ItemStack weapon = event.getSource().getWeaponItem();

        if (weapon != null && weapon.has(AgresticDataComponents.VANTA_OILED)) {
            VantaOiled vantaOiled = weapon.get(AgresticDataComponents.VANTA_OILED);
            if (vantaOiled.effect().isPresent()) {
                MobEffectInstance vantaEffect = vantaOiled.effect().get();
                if (target.isInvulnerableTo(event.getSource())) {
                    return;
                }

                int totalDuration = vantaEffect.getDuration();
                int amplifier = vantaEffect.getAmplifier();
                Holder<MobEffect> effect = vantaEffect.getEffect();

                if (totalDuration < 1 || amplifier < 0) {
                    weapon.remove(AgresticDataComponents.VANTA_OILED);
                    return;
                }

                boolean isInstant = effect.value().isInstantenous();
                int hitDuration = isInstant ? 1 : VantaOiled.getNextHitDuration(totalDuration);
                int effectDuration = hitDuration;

                MobEffectInstance activeEffect = target.getEffect(effect);

                if (activeEffect != null) {
                    int activeDur = activeEffect.getDuration();

                    if (activeDur <= 0) {
                        target.removeEffectNoUpdate(effect);
                    } else if (activeEffect.getAmplifier() == amplifier) {
                        effectDuration += activeDur;
                    } else if (activeEffect.getAmplifier() > amplifier) {
                        effectDuration = 0;
                    }
                }

                if (effectDuration > 0) {
                    if (isInstant) {
                        effect.value().applyInstantenousEffect(null, source, target, amplifier, 1.0);
                    } else {
                        target.addEffect(new MobEffectInstance(
                                effect,
                                effectDuration,
                                amplifier,
                                vantaEffect.isAmbient(),
                                vantaEffect.isVisible(),
                                vantaEffect.showIcon()
                        ), source);
                    }
                }

                int newDuration = totalDuration - hitDuration;

                MobEffectInstance newVantaEffect = null;
                if (newDuration > 0) {
                    newVantaEffect = new MobEffectInstance(
                            effect,
                            newDuration,
                            amplifier,
                            vantaEffect.isAmbient(),
                            vantaEffect.isVisible(),
                            vantaEffect.showIcon());
                }

                if (weapon.getCount() > 1) {
                    ItemStack remainingStack = weapon.split(weapon.getCount() - 1);
                    if (newVantaEffect == null) {
                        weapon.remove(AgresticDataComponents.VANTA_OILED);
                    } else {
                        weapon.set(AgresticDataComponents.VANTA_OILED, new VantaOiled(Optional.of(newVantaEffect)));
                    }
                    if (living instanceof Player player) {
                        if (!player.getInventory().add(remainingStack)) {
                            player.drop(remainingStack, false);
                        }
                    }
                } else {
                    if (newVantaEffect == null) {
                        weapon.remove(AgresticDataComponents.VANTA_OILED);
                    } else {
                        weapon.set(AgresticDataComponents.VANTA_OILED, new VantaOiled(Optional.of(newVantaEffect)));
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }
        PacketDistributor.sendToPlayer(player, new LoginMessagePayload());
    }

    @SubscribeEvent
    public static void onPlayerTrack(PlayerEvent.StartTracking event) {
        if (event.getTarget().hasData(AgresticAttachmentTypes.IRON_SKIN)) {
            event.getTarget().syncData(AgresticAttachmentTypes.IRON_SKIN);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity().hasData(AgresticAttachmentTypes.IRON_SKIN)) {
            event.getEntity().syncData(AgresticAttachmentTypes.IRON_SKIN);
        }
    }
}
