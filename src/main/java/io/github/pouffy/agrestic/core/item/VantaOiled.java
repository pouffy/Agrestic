package io.github.pouffy.agrestic.core.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import vectorwing.farmersdelight.common.utility.RecipeUtils;

import java.util.Optional;
import java.util.function.Consumer;

public record VantaOiled(Optional<MobEffectInstance> effect) implements TooltipProvider {
    public static final int EFFECT_DURATION = 15 * 20;
    public static final int EFFECT_MAX_DURATION = EFFECT_DURATION + (5 * 20);

    public static final Codec<VantaOiled> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MobEffectInstance.CODEC.optionalFieldOf("effect").forGetter(VantaOiled::effect)
    ).apply(instance, VantaOiled::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, VantaOiled> STREAM_CODEC = StreamCodec.composite(
            MobEffectInstance.STREAM_CODEC.apply(ByteBufCodecs::optional), VantaOiled::effect,
            VantaOiled::new
    );

    public static int getRemainingUses(MobEffectInstance effect) {
        if (effect == null) return 0;

        int duration = effect.getDuration();
        if (duration <= 0) return 0;

        if (effect.getEffect().value().isInstantenous())
            return duration;

        int hits = duration / EFFECT_DURATION;
        int remainderDuration = duration % EFFECT_DURATION;

        if ((remainderDuration > (EFFECT_MAX_DURATION - EFFECT_DURATION)) || (hits == 0))
            hits++;

        return hits;
    }

    public static int getNextHitDuration(int totalDuration) {
        return (totalDuration > EFFECT_MAX_DURATION) ? EFFECT_DURATION : totalDuration;
    }

    @Override
    public void addToTooltip(Item.TooltipContext tooltipContext, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(Component.translatable("ui.agrestic.tooltip.vanta_oiled").withStyle(Style.EMPTY.withColor(0xff333333)));
        if (effect.isPresent()) {
            MutableComponent effectName = Component.translatable(effect.get().getDescriptionId());

            if (effect.get().getAmplifier() > 0) {
                effectName = Component.translatable("potion.withAmplifier", effectName, Component.translatable("potion.potency." + effect.get().getAmplifier()));
            }
            if (!effect.get().getEffect().value().isInstantenous()) {
                int duration = getNextHitDuration(effect.get().getDuration());
                effectName = Component.translatable("potion.withDuration", effectName,
                        MobEffectUtil.formatDuration(new MobEffectInstance(effect.get().getEffect(), duration, effect.get().getAmplifier()), 1.0F, tooltipContext.tickRate()));
            }

            effectName.withStyle(effect.get().getEffect().value().getCategory().getTooltipFormatting());
            consumer.accept(effectName);

            int uses = getRemainingUses(effect.get());
            Component usesText = Component.translatable((uses == 1) ? "ui.agrestic.tooltip.vanta_oiled.use" : "ui.agrestic.tooltip.vanta_oiled.uses", uses).withStyle(ChatFormatting.GRAY);
            consumer.accept(usesText);
        } else {

        }
    }
}
