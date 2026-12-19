/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common.item;

import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticPotions;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.ApiStatus;

import java.util.*;

public class ElixirItem extends Item {
    public ElixirItem(Properties properties) {
        super(properties);
    }

    public static ItemStack withEffect(Holder<MobEffect> effect, int duration, int amplifier) {
        ItemStack stack = AgresticItems.ELIXIR.toStack();
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.of(Potions.WATER),
                Optional.empty(), List.of(new MobEffectInstance(effect, duration, amplifier))));
        return stack;
    }

    public static ItemStack withPotion(Holder<Potion> potion) {
        ItemStack stack = AgresticItems.ELIXIR.toStack();
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.of(potion), Optional.empty(), List.of()));
        return stack;
    }

    public ItemStack getDefaultInstance() {
        ItemStack itemstack = super.getDefaultInstance();
        itemstack.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.WATER));
        return itemstack;
    }

    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entityLiving) {
        Player player = entityLiving instanceof Player ? (Player)entityLiving : null;
        if (player instanceof ServerPlayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger((ServerPlayer)player, stack);
        }

        if (!level.isClientSide) {
            PotionContents potioncontents = stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
            potioncontents.forEachEffect((instance) -> {
                if (instance.getEffect().value().isInstantenous()) {
                    instance.getEffect().value().applyInstantenousEffect(player, player, entityLiving, instance.getAmplifier(), 1.0F);
                } else {
                    entityLiving.addEffect(instance);
                }

            });
        }

        if (player != null) {
            player.awardStat(Stats.ITEM_USED.get(this));
            stack.consume(1, player);
        }

        if (player == null || !player.hasInfiniteMaterials()) {
            if (stack.isEmpty()) {
                return new ItemStack(Items.GLASS_BOTTLE);
            }

            if (player != null) {
                player.getInventory().add(new ItemStack(Items.GLASS_BOTTLE));
            }
        }

        entityLiving.gameEvent(GameEvent.DRINK);
        return stack;
    }

    @Override
    public Component getName(ItemStack stack) {
        MutableComponent name = Component.translatable("agrestic.elixir.prefix");
        int i = 0;
        PotionContents potionContents = stack.get(DataComponents.POTION_CONTENTS);

        if (potionContents != null) {
            if (potionContents.potion().isPresent()) {
                if (potionContents.potion().get() != Potions.WATER) {
                    name.append(Component.translatable(getPotionKey(potionContents)));
                    if (!potionContents.customEffects().isEmpty())
                        name.append(Component.translatable("agrestic.elixir.separator"));
                }
            }
            for (MobEffectInstance effect : potionContents.customEffects()) {
                name.append(Component.translatable(effect.getDescriptionId()));
                if (i < potionContents.customEffects().size() - 1) {
                    name.append(Component.translatable("agrestic.elixir.separator"));
                }
                i++;
            }
        }
        return name;
    }

    @ApiStatus.Internal
    private String getPotionKey(PotionContents potionContents) {
        String potionKey = potionContents.potion().flatMap(Holder::unwrapKey).map((resourceKey) -> resourceKey.location().getPath()).orElse("empty");
        String defaultKey = "item.minecraft.potion.effect." + potionKey;
        String elixirKey = "item.agrestic.elixir.effect." + potionKey;
        if (Language.getInstance().has(elixirKey)) {
            return elixirKey;
        }
        return defaultKey;
    }

    public String getDescriptionId(ItemStack stack) {
        return Potion.getName(stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).potion(), this.getDescriptionId() + ".effect.");
    }

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        PotionContents potioncontents = stack.get(DataComponents.POTION_CONTENTS);
        if (potioncontents != null) {
            Objects.requireNonNull(tooltipComponents);
            potioncontents.addPotionTooltip(tooltipComponents::add, 1.0F, context.tickRate());
        }
    }

    //TODO: Dynamically build this list from recipes
    public static List<ItemStack> getElixirs() {
        List<ItemStack> elixirs = new ArrayList<>();
        elixirs.add(ElixirItem.withPotion(Potions.HEALING));
        elixirs.add(ElixirItem.withPotion(Potions.STRONG_HEALING));
        elixirs.add(ElixirItem.withPotion(Potions.REGENERATION));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_REGENERATION));
        elixirs.add(ElixirItem.withPotion(Potions.STRONG_REGENERATION));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_REGENERATION));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.DECAY.get()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.DECAY.getLong()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.DECAY.getStrong()));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.DECAY.getShort()));
        elixirs.add(ElixirItem.withPotion(Potions.NIGHT_VISION));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_NIGHT_VISION));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_DARKVISION));
        elixirs.add(ElixirItem.withPotion(Potions.SWIFTNESS));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_SWIFTNESS));
        elixirs.add(ElixirItem.withPotion(Potions.STRONG_SWIFTNESS));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_SWIFTNESS));
        elixirs.add(ElixirItem.withPotion(Potions.FIRE_RESISTANCE));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_FIRE_RESISTANCE));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_INFLAMMABILITY));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.VIGOR.get()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.VIGOR.getLong()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.VIGOR.getStrong()));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.VIGOR.getShort()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.HASTE.get()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.HASTE.getLong()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.HASTE.getStrong()));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.HASTE.getShort()));
        elixirs.add(ElixirItem.withPotion(Potions.STRENGTH));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_STRENGTH));
        elixirs.add(ElixirItem.withPotion(Potions.STRONG_STRENGTH));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_STRENGTH));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.IRONSKIN.get()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.IRONSKIN.getLong()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.IRONSKIN.getStrong()));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.IRONSKIN.getShort()));
        elixirs.add(ElixirItem.withPotion(Potions.SLOW_FALLING));
        elixirs.add(ElixirItem.withPotion(Potions.LONG_SLOW_FALLING));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.SHORT_SLOW_FALLING));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.BLAZING_TRAIL.get()));
        elixirs.add(ElixirItem.withPotion(AgresticPotions.BLAZING_TRAIL.getLong()));
        if (CompatManager.NOMANSLAND.isLoaded()) elixirs.add(ElixirItem.withPotion(AgresticPotions.BLAZING_TRAIL.getShort()));

        return elixirs;
    }
}
