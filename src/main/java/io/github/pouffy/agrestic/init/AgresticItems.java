/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.entity.CustomBoat;
import io.github.pouffy.agrestic.common.item.*;
import io.github.pouffy.agrestic.core.booze.ExtraBoozeRunnables;
import io.github.pouffy.agrestic.core.item.AgresticBucketItem;
import io.github.pouffy.agrestic.core.item.AgresticFoodItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import slimeknights.mantle.registration.deferred.ItemDeferredRegister;

import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import static io.github.pouffy.agrestic.init.AgresticFoodValues.*;

public class AgresticItems {
    private static final ItemDeferredRegister ITEMS = new ItemDeferredRegister(Agrestic.MODID);

    // =================================================
    // ||                   OLIVE                     ||
    // =================================================
    public static final DeferredItem<SignItem> OLIVE_SIGN = register("olive_sign", () -> new SignItem(new Item.Properties().stacksTo(16), AgresticBlocks.OLIVE.sign().get(), AgresticBlocks.OLIVE.wallSign().get()));
    public static final DeferredItem<HangingSignItem> OLIVE_HANGING_SIGN = register("olive_hanging_sign", () -> new HangingSignItem(AgresticBlocks.OLIVE.hangingSign().get(), AgresticBlocks.OLIVE.hangingWallSign().get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<BoatItem> OLIVE_BOAT = register("olive_boat", (p) -> new AgresticBoatItem(false, CustomBoat.Type.OLIVE, p.stacksTo(1)));
    public static final DeferredItem<BoatItem> OLIVE_CHEST_BOAT = register("olive_chest_boat", (p) -> new AgresticBoatItem(true, CustomBoat.Type.OLIVE, p.stacksTo(1)));

    // =================================================
    // ||                  IRONWOOD                   ||
    // =================================================
    public static final DeferredItem<SignItem> IRONWOOD_SIGN = register("ironwood_sign", () -> new SignItem(new Item.Properties().stacksTo(16), AgresticBlocks.IRONWOOD.sign().get(), AgresticBlocks.IRONWOOD.wallSign().get()));
    public static final DeferredItem<HangingSignItem> IRONWOOD_HANGING_SIGN = register("ironwood_hanging_sign", () -> new HangingSignItem(AgresticBlocks.IRONWOOD.hangingSign().get(), AgresticBlocks.IRONWOOD.hangingWallSign().get(), new Item.Properties().stacksTo(16)));
    public static final DeferredItem<BoatItem> IRONWOOD_BOAT = register("ironwood_boat", (p) -> new AgresticBoatItem(false, CustomBoat.Type.IRONWOOD, p.stacksTo(1)));
    public static final DeferredItem<BoatItem> IRONWOOD_CHEST_BOAT = register("ironwood_chest_boat", (p) -> new AgresticBoatItem(true, CustomBoat.Type.IRONWOOD, p.stacksTo(1)));


    public static final DeferredItem<Item> IRON_DUST = register("iron_dust", Item::new);
    public static final DeferredItem<Item> TINY_IRON_DUST = register("tiny_iron_dust", Item::new);
    public static final DeferredItem<Item> GOLD_DUST = register("gold_dust", Item::new);
    public static final DeferredItem<Item> TINY_GOLD_DUST = register("tiny_gold_dust", Item::new);
    // =================================================
    // ||                   HERBS                     ||
    // =================================================
    public static final DeferredItem<HerbItem> CLOUDSBLUFF = register("cloudsbluff", (p) -> new HerbItem(AgresticBlocks.CLOUDSBLUFF.get(), p.food(AgresticFoodValues.CLOUDSBLUFF)));
    public static final DeferredItem<HerbItem> CORE_ROOT = register("core_root", (p) -> new HerbItem(AgresticBlocks.CORE_ROOT.get(), p.food(AgresticFoodValues.CORE_ROOT)));
    public static final DeferredItem<HerbItem> GINSENG = register("ginseng", (p) -> new HerbItem(AgresticBlocks.GINSENG.get(), p.food(AgresticFoodValues.GINSENG)));
    public static final DeferredItem<HerbItem> MARSH_MALLOW = register("marsh_mallow", (p) -> new HerbItem(AgresticBlocks.MARSH_MALLOW.get(), p.food(AgresticFoodValues.MARSH_MALLOW)));

    // =================================================
    // ||                AGRICULTURE                  ||
    // =================================================
    public static final DeferredItem<Item> TALLOW = register("tallow", Item::new);

    public static final DeferredItem<ItemNameBlockItem> CHILLI_PEPPER_SEEDS = register("chilli_pepper_seeds", (p) -> new ItemNameBlockItem(AgresticBlocks.CHILLI_PEPPERS.get(), p));

    public static final DeferredItem<AgresticFoodItem> GRAPES = register("grapes", (p) -> new AgresticFoodItem(p.food(AgresticFoodValues.GRAPES)));
    public static final DeferredItem<TomatoItem> TOMATO = register("tomato", (p) -> new TomatoItem(p.food(AgresticFoodValues.TOMATO)));
    public static final DeferredItem<AgresticFoodItem> IRONBERRIES = register("ironberries", (p) -> new AgresticFoodItem(p.food(AgresticFoodValues.IRONBERRIES)));
    public static final DeferredItem<AgresticFoodItem> OLIVES = register("olives", (p) -> new AgresticFoodItem(p.food(AgresticFoodValues.OLIVES)));
    public static final DeferredItem<ChilliItem> CHILLI_PEPPER = register("chilli_pepper", (p) -> new ChilliItem(p.food(AgresticFoodValues.CHILLI_PEPPER), false));
    public static final DeferredItem<ChilliItem> GHOST_PEPPER = register("ghost_pepper", (p) -> new ChilliItem(p.food(AgresticFoodValues.GHOST_PEPPER), true));

    // =================================================
    // ||                   BOTTLES                   ||
    // =================================================
    public static final DeferredItem<DrinkableItem> APPLE_JUICE_BOTTLE = registerBottle("apple_juice", (p) -> new DrinkableItem(p.food(AgresticFoodValues.APPLE_JUICE_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> GOLDEN_APPLE_JUICE_BOTTLE = registerBottle("golden_apple_juice", (p) -> new DrinkableItem(p.food(AgresticFoodValues.GOLDEN_APPLE_JUICE_BOTTLE).stacksTo(16).rarity(Rarity.RARE)));
    public static final DeferredItem<DrinkableItem> GRAPE_JUICE_BOTTLE = registerBottle("grape_juice", (p) -> new DrinkableItem(p.food(AgresticFoodValues.GRAPE_JUICE_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> SWEET_BERRY_JUICE_BOTTLE = registerBottle("sweet_berry_juice", (p) -> new DrinkableItem(p.food(AgresticFoodValues.SWEET_BERRY_JUICE_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> IRONBERRY_JUICE_BOTTLE = registerBottle("ironberry_juice", (p) -> new DrinkableItem(p.food(AgresticFoodValues.IRONBERRY_JUICE_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> ALE_WORT_BOTTLE = registerBottle("ale_wort", (p) -> new DrinkableItem(p.food(AgresticFoodValues.ALE_WORT_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> OLIVE_OIL_BOTTLE = registerBottle("olive_oil", (p) -> new DrinkableItem(p.food(AgresticFoodValues.OLIVE_OIL_BOTTLE).stacksTo(16)));
    public static final DeferredItem<DrinkableItem> VANTA_OIL_BOTTLE = registerBottle("vanta_oil", (p) -> new DrinkableItem(p.food(AgresticFoodValues.VANTA_OIL_BOTTLE).stacksTo(16)));

    // =================================================
    // ||                    BOOZE                    ||
    // =================================================
    public static final DeferredItem<BoozeBottleItem> ALE_BOTTLE = register("ale_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::ale).setInebriationChance(0.5f));
    public static final DeferredItem<BoozeBottleItem> CIDER_BOTTLE = register("cider_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::cider).setInebriationChance(0.5f));
    public static final DeferredItem<BoozeBottleItem> IRON_WINE_BOTTLE = register("iron_wine_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::ironWine).setInebriationChance(0.5f).withRunnable(ExtraBoozeRunnables::ironWine));
    public static final DeferredItem<BoozeBottleItem> MEAD_BOTTLE = register("mead_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::mead).setInebriationChance(0.5f));
    public static final DeferredItem<BoozeBottleItem> SWEET_BERRY_WINE_BOTTLE = register("sweet_berry_wine_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::sweetBerryWine).setInebriationChance(0.85f).withRunnable(ExtraBoozeRunnables::sweetBerryWine));
    public static final DeferredItem<BoozeBottleItem> WINE_BOTTLE = register("wine_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::wine).setInebriationChance(0.5f).withRunnable(ExtraBoozeRunnables::wine));
    public static final DeferredItem<BoozeBottleItem> AMBROSIA_BOTTLE = register("ambrosia_bottle", (p) -> new BoozeBottleItem(p.craftRemainder(Items.GLASS_BOTTLE).food(ALWAYS_EAT), AgresticFoodValues::ambrosia) {
        @Override
        public float getInebriationChance() {
            return 1.0F;
        }

        public Consumer<BoozeConsumptionContext> getRunnable() {
            return ExtraBoozeRunnables::ambrosia;
        }

        @Override
        public void inebriate(Level world, Player player, float quality) {
            int duration = (quality  >= 0.5f)
                    ? ((int) (12000 * (Math.max(1 - Math.abs(quality - 0.75F), 0.5F))))
                    : ((int) (12000 * (Math.max(1 - (quality * 0.5F), 0.5F))));
            MobEffectInstance tipsyEffect = player.getEffect(AgresticEffects.TIPSY);
            if (world.random.nextFloat() < getInebriationChance()) {
                if (tipsyEffect == null) {
                    int amp = (quality > 0.99F) ? 1 : 0;
                    player.addEffect(new MobEffectInstance(AgresticEffects.TIPSY, duration, amp, false, false));
                } else if (tipsyEffect.getAmplifier() < 3) {
                    int newAmp = Math.min(tipsyEffect.getAmplifier() + ((quality > 0.99F) ? 2 : 1), 3);
                    player.addEffect(new MobEffectInstance(AgresticEffects.TIPSY, Math.max(duration, tipsyEffect.getDuration()), newAmp, false, false));
                }
            }
        }
    });

    public static final DeferredItem<ElixirItem> ELIXIR = register("elixir", (p) -> new ElixirItem(p.stacksTo(16)));


    public static void init(IEventBus bus) {
        ITEMS.register(bus);
    }

    public static Collection<DeferredHolder<Item, ? extends Item>> getItems() {
        return ITEMS.getEntries();
    }

    public static <T extends Item> DeferredItem<T> registerWithoutTab(String name, Supplier<T> item) {
        return ITEMS.register(name, item);
    }

    public static <T extends Item> DeferredItem<T> register(String name, Function<Item.Properties, T> constructor) {
        return register(name, () -> constructor.apply(new Item.Properties()));
    }

    public static <T extends Item> DeferredItem<T> register(String name, Supplier<T> item) {
        return register(name, item);
    }

    public static <T extends Item> DeferredItem<T> registerBottle(String name, Function<Item.Properties, T> constructor) {
        return register(name + "_bottle", (p) -> constructor.apply(p.craftRemainder(Items.GLASS_BOTTLE)));
    }
    public static DeferredItem<BucketItem> registerBucket(String name, Supplier<? extends Fluid> fluid, Function<Item.Properties, Item.Properties> properties) {
        return register(name + "_bucket", (p) -> new AgresticBucketItem(fluid, properties.apply(p).craftRemainder(Items.BUCKET).stacksTo(1)));
    }
}
