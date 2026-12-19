/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class AgresticPotions {
    public static final DeferredRegister<Potion> POTIONS = DeferredRegister.create(Registries.POTION, Agrestic.MODID);
    private static final List<PotionBag> POTION_BAGS = new ArrayList<>();

    public static final PotionBag DECAY = register("decay", MobEffects.WITHER, 900);
    public static final PotionBag HASTE = register("haste", MobEffects.DIG_SPEED, 3600, 9600);
    public static final PotionBag VIGOR = register("vigor", MobEffects.HEALTH_BOOST, 3600, 9600);
    public static final PotionBag IRONSKIN = register("ironskin", AgresticEffects.IRONSKIN, 3600, 9600);
    public static final PotionBag BLAZING_TRAIL = register("blazing_trail", AgresticEffects.BLAZING_TRAIL, 3600, 9600);

    public static final DeferredHolder<Potion, Potion> SHORT_REGENERATION = register("short_regeneration", () -> new Potion("regeneration", new MobEffectInstance(MobEffects.REGENERATION, 450)));
    public static final DeferredHolder<Potion, Potion> SHORT_DARKVISION = register("short_night_vision", () -> new Potion("night_vision", new MobEffectInstance(MobEffects.NIGHT_VISION, 1800)));
    public static final DeferredHolder<Potion, Potion> SHORT_SWIFTNESS = register("short_swiftness", () -> new Potion("swiftness", new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800)));
    public static final DeferredHolder<Potion, Potion> SHORT_INFLAMMABILITY = register("short_fire_resistance", () -> new Potion("fire_resistance", new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1800)));
    public static final DeferredHolder<Potion, Potion> SHORT_STRENGTH = register("short_strength", () -> new Potion("strength", new MobEffectInstance(MobEffects.DAMAGE_BOOST, 1800)));
    public static final DeferredHolder<Potion, Potion> SHORT_SLOW_FALLING = register("short_slow_falling", () -> new Potion("slow_falling", new MobEffectInstance(MobEffects.SLOW_FALLING, 1800)));

    private static <P extends Potion> DeferredHolder<Potion, P> register(String name, Supplier<P> supplier) {
        return POTIONS.register(name, supplier);
    }

    private static PotionBag register(String name, Holder<MobEffect> effect, int baseDuration, int longDuration) {
        PotionBag potionBag = new PotionBag(name, effect, baseDuration, longDuration);
        POTION_BAGS.add(potionBag);
        return potionBag;
    }

    private static PotionBag register(String name, Holder<MobEffect> effect, int baseDuration) {
        PotionBag potionBag = new PotionBag(name, effect, baseDuration);
        POTION_BAGS.add(potionBag);
        return potionBag;
    }

    public static void init(IEventBus modEventBus) {
        POTIONS.register(modEventBus);
    }

    public static List<PotionBag> getPotionBags() {
        return List.copyOf(POTION_BAGS);
    }

    public static class PotionBag {
        private final Holder<Potion> REGULAR;
        private final Holder<Potion> LONG;
        private final Holder<Potion> STRONG;
        private final Holder<Potion> SHORT;
        public final String name;

        public PotionBag(String name, Holder<MobEffect> effect, int baseDuration, int longDuration) {
            this.name = name;
            REGULAR = register(name, () -> new Potion(name, new MobEffectInstance(effect, baseDuration)));
            LONG = register("long_" + name, () -> new Potion(name, new MobEffectInstance(effect, longDuration)));
            STRONG = register("strong_" + name, () -> new Potion(name, new MobEffectInstance(effect, baseDuration / 2, 1)));
            SHORT = register("short_" + name, () -> new Potion(name, new MobEffectInstance(effect, baseDuration / 2)));
        }

        public PotionBag(String name, Holder<MobEffect> effect, int baseDuration) {
            this(name, effect, baseDuration, baseDuration * 2);
        }

        public Holder<Potion> get() {
            return REGULAR;
        }

        public Holder<Potion> getLong() {
            return LONG;
        }

        public Holder<Potion> getStrong() {
            return STRONG;
        }

        public Holder<Potion> getShort() {
            return SHORT;
        }
    }
}
