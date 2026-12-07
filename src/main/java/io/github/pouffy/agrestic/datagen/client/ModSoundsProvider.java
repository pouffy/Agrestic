/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.client;

import com.mojang.datafixers.util.Pair;
import io.github.pouffy.agrestic.Agrestic;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Supplier;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    private final Set<Pair<Supplier<SoundEvent>, String>> subtitles;

    public ModSoundsProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Agrestic.MODID, helper);
        this.subtitles = new LinkedHashSet<>();
    }

    public Set<Pair<Supplier<SoundEvent>, String>> getSubtitles() {
        return this.subtitles;
    }

    @Override
    public void registerSounds() {

    }

    public void add(Supplier<SoundEvent> soundEvent, String subtitle, SoundDefinition definition) {
        this.add(soundEvent, definition.subtitle("%s.subtitle.%s".formatted(Agrestic.MODID, soundEvent.get().getLocation().getPath())));
        this.subtitles.add(Pair.of(soundEvent, subtitle));
    }

    public SoundDefinition.Sound simpleSound(String name) {
        return SoundDefinition.Sound.sound(this.located(name), SoundDefinition.SoundType.SOUND);
    }

    public ResourceLocation located(String path) {
        return path.contains(":") ? ResourceLocation.tryParse(path) : Agrestic.location(path);
    }
}
