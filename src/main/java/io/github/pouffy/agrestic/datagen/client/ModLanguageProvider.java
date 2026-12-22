/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.client;

import com.mojang.datafixers.util.Pair;
import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.common.item.BoozeBottleItem;
import io.github.pouffy.agrestic.core.TextUtils;
import io.github.pouffy.agrestic.init.*;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import slimeknights.mantle.registration.object.FluidObject;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static io.github.pouffy.agrestic.init.AgresticItems.*;

public class ModLanguageProvider extends LanguageProvider {
    private final ModSoundsProvider soundsProvider;

    public ModLanguageProvider(PackOutput output, ModSoundsProvider soundsProvider) {
        super(output, Agrestic.MODID, "en_us");
        this.soundsProvider = soundsProvider;
    }

    protected void extraTranslations() {
        add("itemGroup.agrestic.agriculture", "Agrestic Agriculture");
        add("itemGroup.agrestic.decoration", "Agrestic Decorations");
        add("itemGroup.agrestic.alchemy", "Agrestic Alchemy");

        add("agrestic.elixir.prefix", "Elixir of ");
        add("agrestic.elixir.separator", ", ");

        AgresticEffects.EFFECTS.getEntries().forEach((effect) -> this.add(effect.get().getDescriptionId(), transform(effect.getId())));

        add("emi.category.agrestic.tub_crushing", "Tub Crushing");
        add("emi.category.agrestic.basin_evaporating", "Basin Evaporating");
        add("emi.category.agrestic.brewing", "Booze Brewing");
        add("emi.category.agrestic.alchemy", "Alchemy");
        add("emi.category.agrestic.advanced_alchemy", "Advanced Alchemy");
        add("recipe.agrestic.chance", "Chance: %s");
        add("recipe.agrestic.time", "Time: %s");
        add("recipe.agrestic.brewing.optional", "Starter culture fluid is optional");
        add("recipe.agrestic.brewing.quality_change", "Quality can change between %s & %s with starter culture");
        add("block.agrestic.tank.drained", "Drained %s mb %s");
        add("block.agrestic.tank.filled", "Filled %s mb %s");

        add("container.agrestic.brewing_barrel", "Brewing Barrel");
        add("container.agrestic.basic_condenser", "Basic Condenser");
        add("container.agrestic.advanced_condenser", "Advanced Condenser");

        add("gui.agrestic.fluid.bucket", "%s buckets");
        add("gui.agrestic.fluid.bottle", "%s bottles");
        add("gui.agrestic.fluid.drop", "%s drops");

        add("gui.agrestic.tank.capacity", "Capacity:");
        add("gui.agrestic.tank.available", "Free:");

        add("ui.agrestic.tooltip.fluid", "%s %smb / %smb");
        add("ui.agrestic.tooltip.item", "%s x%s");
        add("ui.agrestic.tooltip.olive_oiled", "Olive Oiled");
        add("ui.agrestic.tooltip.vanta_oiled", "Vanta Oiled:");
        add("ui.agrestic.tooltip.vanta_oiled.use", "1 use");
        add("ui.agrestic.tooltip.vanta_oiled.uses", "%s uses");
        add("ui.agrestic.missing_retorts", "Missing Retorts");

        add("death.attack.bad_ambrosia", "%1$s tasted tainted divinity");

        AgresticFluids.REGISTERED_FLUIDS.forEach(this::fluid);

        config("title", "Agrestic");
        config("general", "General");
        config("general.button", "General");
        config("general.tooltip", "General settings");
        config("recipes", "Recipes");
        config("recipes.button", "Recipes");
        config("recipes.tooltip", "Recipe settings");
        config("debug", "Debug");
        config("debug.button", "Debug");
        config("debug.tooltip", "Debug settings");
        config("blocks", "Blocks");
        config("blocks.button", "Blocks");
        config("blocks.tooltip", "Block settings");

        config("section.agrestic.client.toml", "Agrestic Client Configuration");
        config("foodEffectTooltips", "Food Effect Tooltips");
        config("foodEffectTooltips.tooltip", "whether to show tooltips for food effects on Agrestic foods");
        config("loginMessage", "Login Message");
        config("loginMessage.tooltip", "whether to show the login message. This will not disable the theft message");
        config("displayContainedFluids", "Display Contained Fluids");
        config("displayContainedFluids.tooltip", "whether to show the contained fluids within item fluid handlers in advanced tooltips");

        config("disableRetortOutline", "Disable Retort Outline");
        config("disableRetortOutline.tooltip", "whether to disable the in-world hints for condenser retort placement");

        config("section.agrestic.server.toml", "Agrestic Server Configuration");
        config("minQualityChange", "Minimum Change To Brew Quality");
        config("minQualityChange.tooltip", "the minimum amount of increase that booze culture will provide to the new brew, in percent");
        config("maxQualityChange", "Maximum Change To Brew Quality");
        config("maxQualityChange.tooltip", "the maximum amount of increase that booze culture will provide to the new brew, in percent");

        config("section.agrestic.common.toml", "Agrestic Common Configuration");
        config("honeyRegeneration", "Honey Regeneration");
        config("honeyRegeneration.tooltip", "whether drinking Honey will grant Regeneration");
        config("potionImprovements", "Potion Improvements");
        config("potionImprovements.tooltip", "enables some potion related tweaks");

        config("rotten_flesh_tallow_cooking", "Rotten Flesh Cooking");
        config("rotten_flesh_tallow_cooking.tooltip", "enables cooking Tallow from Rotten Flesh");
        config("olive_oiling", "Olive Oiling");
        config("olive_oiling.tooltip", "enables oiling compatible foods to increase stats");
        config("vanta_oiling", "Vanta Oiling");
        config("vanta_oiling.tooltip", "enables oiling compatible weapons to imbue potions");

        add("config.jade.plugin_agrestic.evaporating_basin", "Evaporating Basin");
        add("config.jade.plugin_agrestic.brewing_barrel", "Brewing Barrel");

        add("agrestic.recipe_disabled.config", "Recipe Disabled by Config");

        quality("highest.0", "Heavenly");
        quality("highest.1", "Exceptional");
        quality("highest.2", "Improbably Delicious");
        quality("highest.3", "Divine");
        quality("highest.4", "Ambrosial");
        quality("highest.5", "Tantalizing");
        quality("highest.6", "Sensual");
        quality("highest.7", "God-Tier");

        quality("high.0", "Tasty");
        quality("high.1", "Quite Good");
        quality("high.2", "Enjoyable");
        quality("high.3", "Agreeable");
        quality("high.4", "Splendid");
        quality("high.5", "Delightful");
        quality("high.6", "Delectable");
        quality("high.7", "Yummy");

        quality("highish.0", "Acceptable");
        quality("highish.1", "Fair");
        quality("highish.2", "Drinkable");
        quality("highish.3", "Moderate");
        quality("highish.4", "Inoffensive");
        quality("highish.5", "Tolerable");
        quality("highish.6", "Palatable");
        quality("highish.7", "Passable");

        quality("lowish.0", "Dubious");
        quality("lowish.1", "Bad");
        quality("lowish.2", "Not Quite Drinkable");
        quality("lowish.3", "Questionable");
        quality("lowish.4", "Unpleasant");
        quality("lowish.5", "Dodgy");
        quality("lowish.6", "Disagreeable");
        quality("lowish.7", "Suspicious");

        quality("low.0", "Disgusting");
        quality("low.1", "Really Quite Bad");
        quality("low.2", "Repugnant");
        quality("low.3", "Nauseating");
        quality("low.4", "Sickening");
        quality("low.5", "Foul");
        quality("low.6", "Repellent");
        quality("low.7", "Gross");

        quality("lowest.0", "Atrocious");
        quality("lowest.1", "Offensively Bad");
        quality("lowest.2", "Undrinkable");
        quality("lowest.3", "Vile");
        quality("lowest.4", "Revolting");
        quality("lowest.5", "Noxious");
        quality("lowest.6", "Rancid");
        quality("lowest.7", "Wants You Gone");
    }

    protected void addTranslations() {
        for(Pair<Supplier<SoundEvent>, String> entry : this.soundsProvider.getSubtitles()) {
            ResourceLocation id = entry.getFirst().get().getLocation();
            super.add("%s.subtitle.%s".formatted(id.getNamespace(), id.getPath()), entry.getSecond());
        }

        for(DeferredHolder<Item, ? extends Item> registry : AgresticItems.getItems()) {
            if (!(registry.get() instanceof BlockItem)) {
                boolean overridden = false;

                for(Map.Entry<Predicate<Holder<Item>>, Function<Holder<Item>, String>> entry : this.itemOverrides().entrySet()) {
                    if (entry.getKey().test(registry)) {
                        this.addItem(registry, entry.getValue().apply(registry));
                        overridden = true;
                        break;
                    }
                }

                if (!overridden) {
                    this.item(registry);
                }
            }
        }

        for(DeferredHolder<Block, ? extends Block> registry : AgresticBlocks.getBlocks()) {
            boolean overridden = false;

            for(Map.Entry<Predicate<Holder<Block>>, Function<Holder<Block>, String>> entry : this.blockOverrides().entrySet()) {
                if (entry.getKey().test(registry)) {
                    this.addBlock(registry, entry.getValue().apply(registry));
                    overridden = true;
                    break;
                }
            }

            if (!overridden) {
                this.block(registry);
            }
        }

        AgresticPotions.getPotionBags().forEach(this::potions);
        potions("regeneration", "regeneration");
        potions("night_vision", "darkvision");
        potions("swiftness", "swiftness");
        potions("fire_resistance", "inflammability");
        potions("strength", "strength");
        potions("slow_falling", "slow_falling");
        potions("healing", "health");
        potions("empty", "unknown");

        this.extraTranslations();
    }

    @SuppressWarnings("deprecation")
    public Map<Predicate<Holder<Item>>, Function<Holder<Item>, String>> itemOverrides() {
        HashMap<Predicate<Holder<Item>>, Function<Holder<Item>, String>> map = new HashMap<>();
        map.put((i) -> i.is(OLIVE_CHEST_BOAT), (i) -> "Olive Boat with Chest");
        map.put((i) -> i.is(IRONWOOD_CHEST_BOAT), (i) -> "Ironwood Boat with Chest");
        map.put((i) -> i.value() instanceof BoozeBottleItem, (i) -> "Bottle of %s".formatted(transform(i.getKey().location().getPath().replace("_bottle", ""))));
        map.put((i) -> i.is(APPLE_JUICE_BOTTLE), (i) -> "Bottle of Apple Juice");
        map.put((i) -> i.is(GOLDEN_APPLE_JUICE_BOTTLE), (i) -> "Bottle of Golden Apple Juice");
        map.put((i) -> i.is(GRAPE_JUICE_BOTTLE), (i) -> "Bottle of Grape Juice");
        map.put((i) -> i.is(SWEET_BERRY_JUICE_BOTTLE), (i) -> "Bottle of Sweet Berry Juice");
        map.put((i) -> i.is(IRONBERRY_JUICE_BOTTLE), (i) -> "Bottle of Ironberry Juice");
        map.put((i) -> i.is(ALE_WORT_BOTTLE), (i) -> "Bottle of Ale Wort");
        map.put((i) -> i.is(OLIVE_OIL_BOTTLE), (i) -> "Bottle of Olive Oil");
        map.put((i) -> i.is(VANTA_OIL_BOTTLE), (i) -> "Bottle of Vanta Oil");
        return map;
    }

    public Map<Predicate<Holder<Block>>, Function<Holder<Block>, String>> blockOverrides() {
        return Map.of();
    }

    public void tab(Holder<CreativeModeTab> tabHolder) {
        this.add(tabHolder, "itemGroup");
    }

    public void block(Holder<Block> blockHolder) {
        this.add(blockHolder, "block");
    }

    public void item(Holder<Item> itemHolder) {
        this.add(itemHolder, "item");
    }

    public void fluid(Holder<FluidType> fluidHolder) {
        this.add(fluidHolder, "fluid_type");
    }

    public void enchantment(Holder<Enchantment> holder) {
        this.add(holder, "enchantment");
    }

    public void mobEffect(Holder<MobEffect> mobEffectHolder) {
        this.add(mobEffectHolder, "effect");
    }

    public void entity(Holder<EntityType<?>> holder) {
        this.add(holder, "entity");
    }

    public void config(String key, String value) {
        add("agrestic.configuration." + key, value);
    }

    public void quality(String key, String value) {
        add("ui.agrestic.tooltip.quality." + key, value);
    }

    public void potions(AgresticPotions.PotionBag potionBag) {
        add("item.agrestic.elixir.effect." + potionBag.name, transform(potionBag.name));
        add("item.agrestic.elixir.effect.long_" + potionBag.name, "Lasting " + transform(potionBag.name));
        add("item.agrestic.elixir.effect.strong_" + potionBag.name, "Greater " + transform(potionBag.name));
        add("item.agrestic.elixir.effect.short_" + potionBag.name, "Limited " + transform(potionBag.name));
        add("item.minecraft.potion.effect." + potionBag.name, "Potion of " + transform(potionBag.name));
    }

    public void potions(String potionId, String elixirName) {
        add("item.agrestic.elixir.effect." + potionId, transform(elixirName));
        add("item.agrestic.elixir.effect.long_" + potionId, "Lasting " + transform(elixirName));
        add("item.agrestic.elixir.effect.strong_" + potionId, "Greater " + transform(elixirName));
        add("item.agrestic.elixir.effect.short_" + potionId, "Limited " + transform(elixirName));
    }

    public void fluid(FluidObject<?> fluid) {
        add("fluid_type.agrestic.%s".formatted(NeoForgeRegistries.FLUID_TYPES.getKey(fluid.getType()).getPath()), transform(NeoForgeRegistries.FLUID_TYPES.getKey(fluid.getType())));
        if (fluid.getBucket() != null) {
            add("item.agrestic.%s_bucket".formatted(NeoForgeRegistries.FLUID_TYPES.getKey(fluid.getType()).getPath()), "Bucket of %s".formatted(transform(NeoForgeRegistries.FLUID_TYPES.getKey(fluid.getType()))));
        }
    }

    public void add(Holder<?> holder, String type) {
        ResourceKey<?> resourceKey = holder.unwrapKey().orElseThrow(() -> new NoSuchElementException("No respective key. Check log"));
        ResourceLocation path = resourceKey.location();
        super.add(path.toLanguageKey(type), this.transform(path));
    }

    public String transform(ResourceLocation id) {
        return this.transform(id.getPath());
    }

    public String transform(String path) {
        return TextUtils.transform(path);
    }
}
