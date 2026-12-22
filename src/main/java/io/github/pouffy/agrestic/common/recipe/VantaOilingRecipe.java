package io.github.pouffy.agrestic.common.recipe;

import io.github.pouffy.agrestic.core.item.VantaOiled;
import io.github.pouffy.agrestic.init.AgresticDataComponents;
import io.github.pouffy.agrestic.init.AgresticItems;
import io.github.pouffy.agrestic.init.AgresticRecipeTypes;
import io.github.pouffy.agrestic.init.AgresticTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.Tags;

import java.util.List;
import java.util.Optional;

public class VantaOilingRecipe extends CustomRecipe {
    public VantaOilingRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput craftingInput, Level level) {
        if (level.isClientSide())
            return false;

        ItemStack weapon = ItemStack.EMPTY;
        ItemStack oil = ItemStack.EMPTY;
        Holder<MobEffect> effect = null;
        MobEffectInstance weaponEffect = null;

        for (int i = 0; i < craftingInput.size(); i++) {
            ItemStack tempStack = craftingInput.getItem(i);
            if (tempStack.isEmpty())
                continue;

            if (tempStack.is(AgresticItems.VANTA_OIL_BOTTLE) && oil.isEmpty()) {
                oil = tempStack;
                continue;
            }

            MobEffectInstance tempEffect = findEffects(tempStack);
            if (tempEffect != null) {
                if (effect != null) {
                    if (effect.equals(tempEffect.getEffect())) return false;
                } else {
                    effect = tempEffect.getEffect();
                    if (weaponEffect != null) {
                        if (!weaponEffect.getEffect().equals(effect)) return false;
                    }
                }
                continue;
            }

            if (isOilable(tempStack)) {
                if (!weapon.isEmpty()) return false;
                weapon = tempStack;
                weaponEffect = getOilEffect(weapon);
                if ((weaponEffect != null) && (effect != null)) {
                    if (!weaponEffect.getEffect().equals(effect)) return false;
                }
                continue;
            }
            return false;
        }
        return (!weapon.isEmpty() && !oil.isEmpty() && (effect != null));
    }

    private MobEffectInstance findEffects(ItemStack stack) {
        PotionContents potionContents = stack.get(DataComponents.POTION_CONTENTS);
        if (potionContents == null) {
            return null;
        }
        if (stack.is(Tags.Items.POTION_BOTTLE)) {
            if (!potionContents.customEffects().isEmpty()) {
                if (potionContents.customEffects().size() == 1) {
                    return potionContents.customEffects().getFirst();
                }
                return null;
            }
            Optional<Holder<Potion>> potionEntry = potionContents.potion();
            if (potionEntry.isPresent()) {
                Potion potion = potionEntry.get().value();
                List<MobEffectInstance> effects = potion.getEffects();
                if (effects.size() == 1) {
                    return effects.getFirst();
                }
            }
        }
        return null;
    }

    public static boolean isOilable(ItemStack stack) {
        return stack.is(AgresticTags.VANTA_OILING_WHITELIST);
    }

    private MobEffectInstance getOilEffect(ItemStack stack) {
        if (stack.has(AgresticDataComponents.VANTA_OILED)) {
            return stack.get(AgresticDataComponents.VANTA_OILED).effect().orElse(null);
        }
        return null;
    }

    @Override
    public ItemStack assemble(CraftingInput craftingInput, HolderLookup.Provider provider) {
        ItemStack weapon = ItemStack.EMPTY;
        ItemStack oil = ItemStack.EMPTY;
        Holder<MobEffect> effect = null;
        int amplifier = 0;
        int duration = 0;
        MobEffectInstance weaponEffect = null;

        for (int i = 0; i < craftingInput.size(); i++) {
            ItemStack tempStack = craftingInput.getItem(i);
            if (tempStack.isEmpty()) continue;

            if (tempStack.is(AgresticItems.VANTA_OIL_BOTTLE) && oil.isEmpty()) {
                oil = tempStack;
                continue;
            }
            MobEffectInstance tempEffect = findEffects(tempStack);
            if (tempEffect != null) {
                if (effect != null) {
                    if ((tempEffect.getAmplifier() >= 0) && (tempEffect.getAmplifier() < amplifier)) {
                        amplifier = tempEffect.getAmplifier();
                    }
                    duration += tempEffect.getEffect().value().isInstantenous() ? 1 : Math.max(tempEffect.getDuration(), 1);
                    if (!effect.equals(tempEffect.getEffect())) return ItemStack.EMPTY;
                } else {
                    effect = tempEffect.getEffect();
                    amplifier = tempEffect.getAmplifier();
                    duration = effect.value().isInstantenous() ? 1 : Math.max(tempEffect.getDuration(), 1);
                    if (weaponEffect != null) {
                        if (!weaponEffect.getEffect().equals(effect)) {
                            return ItemStack.EMPTY;
                        }
                    }
                }
                continue;
            }

            if (isOilable(tempStack)) {
                if (!weapon.isEmpty()) return ItemStack.EMPTY;
                weapon = tempStack;
                weaponEffect = getOilEffect(weapon);
                if ((weaponEffect != null) && (effect != null)) {
                    if (!weaponEffect.getEffect().equals(effect)) {
                        return ItemStack.EMPTY;
                    }
                }
                continue;
            }
            return ItemStack.EMPTY;
        }

        if (weapon.isEmpty() || oil.isEmpty() || (effect == null)) return ItemStack.EMPTY;

        if (weaponEffect != null) {
            duration += Math.max(weaponEffect.getDuration(), 0);
            if ((weaponEffect.getAmplifier() >= 0) && (weaponEffect.getAmplifier() < amplifier)) {
                amplifier = weaponEffect.getAmplifier();
            }
        }

        ItemStack result = weapon.copy();
        result.setCount(1);
        result.set(AgresticDataComponents.VANTA_OILED, new VantaOiled(Optional.of(new MobEffectInstance(effect, duration, amplifier))));
        return result;
    }

    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remainder = NonNullList.withSize(input.size(), ItemStack.EMPTY);

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.is(AgresticTags.VANTA_OILING_WHITELIST)) continue;
            if (stack.is(AgresticItems.VANTA_OIL_BOTTLE)) {
                remainder.set(i, new ItemStack(Items.GLASS_BOTTLE));
                break;
            }
            if (stack.is(Tags.Items.POTION_BOTTLE)) {
                remainder.set(i, stack.getCraftingRemainingItem());
                break;
            }
        }
        return remainder;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 3;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AgresticRecipeTypes.Serializers.VANTA_OILING.get();
    }
}
