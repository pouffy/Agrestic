/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.datagen.server.recipe;

import io.github.pouffy.agrestic.compat.nomansland.NoMansLandIntegration;
import io.github.pouffy.agrestic.compat.CompatManager;
import io.github.pouffy.agrestic.datagen.server.FluidTransferProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class AgresticRecipeCollector {
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;
    @SuppressWarnings("FieldCanBeLocal")
    private final ExistingFileHelper existingFileHelper;
    private final DataGenerator generator;
    private final PackOutput packOutput;

    public AgresticRecipeCollector(CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper, DataGenerator generator, PackOutput packOutput) {
        this.lookupProvider = lookupProvider;
        this.existingFileHelper = existingFileHelper;
        this.generator = generator;
        this.packOutput = packOutput;
    }

    public void add(boolean server) {
        generator.addProvider(server, new AgresticCrushingProvider(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticEvaporatingProvider(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticBrewingProvider(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticCondensingProvider(packOutput, lookupProvider));
        generator.addProvider(server, new FluidTransferProvider(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticEvaporationBoosters(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticCraftingProvider(packOutput, lookupProvider));
        generator.addProvider(server, new AgresticFurnaceProvider(packOutput, lookupProvider));
        if (CompatManager.NOMANSLAND.isLoaded()) {
            generator.addProvider(server, new NoMansLandIntegration.FluidTransfer(packOutput, lookupProvider));
            generator.addProvider(server, new NoMansLandIntegration.Condensing(packOutput, lookupProvider));
        }
    }
}
