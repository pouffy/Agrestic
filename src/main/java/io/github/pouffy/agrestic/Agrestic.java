/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.pouffydev.krystal_core.foundation.registry.RegistryHelper;
import io.github.pouffy.agrestic.common.VersionHandler;
import io.github.pouffy.agrestic.common.data.EvaporationBoosterManager;
import io.github.pouffy.agrestic.compat.appleskin.AppleskinIntegration;
import io.github.pouffy.agrestic.core.CompatManager;
import io.github.pouffy.agrestic.core.data.RegistryAccessJsonReloadListener;
import io.github.pouffy.agrestic.init.*;
import net.minecraft.Util;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Contract;
import slimeknights.mantle.fluid.MantleFluids;

import java.util.UUID;

import static io.github.pouffy.agrestic.common.VersionHandler.isOfficialBuild;

@Mod(Agrestic.MODID)
public class Agrestic {
    public static final UUID KRYSTAL_UUID = UUID.fromString("37b8527a-8e9b-4b23-9d3b-6196c9d70551");
    public static Agrestic INSTANCE;
    public static final String MODID = "agrestic";
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting()
            .disableHtmlEscaping()
            .create();

    public static final boolean isDevelopmentEnvironment = !FMLEnvironment.production;

    public static final Logger LOGGER = LogManager.getLogger();

    private final IEventBus modEventBus;
    //TODO: Migrate registry stuff to Agrestic or just use Mantle and find a better way to automate loot/lang
    private final RegistryHelper registryHelper;

    public Agrestic(IEventBus modEventBus, ModContainer modContainer) {
        //TODO: Drop Krystal Core dependency and just rely on Mantle
        MantleFluids.registerHoney(modEventBus);
        EvaporationBoosterManager.INSTANCE.init();
        this.modEventBus = modEventBus;
        INSTANCE = this;
        this.registryHelper = new RegistryHelper(MODID, modEventBus);
        AgresticFluids.init(modEventBus);
        AgresticCreativeTab.staticInit();
        AgresticBlocks.staticInit(modEventBus);
        AgresticItems.staticInit(modEventBus);
        AgresticBlockEntities.staticInit();
        AgresticEntities.staticInit();
        AgresticRecipeTypes.staticInit();
        AgresticIngredientTypes.staticInit();
        AgresticDataComponents.staticInit();
        AgresticEffects.staticInit();
        AgresticAttachmentTypes.staticInit();
        AgresticMenuTypes.staticInit();

        NeoForge.EVENT_BUS.addListener(TagsUpdatedEvent.class, (event) -> afterDataReloadOrDataSync(event.getRegistryAccess()));
        modEventBus.addListener(AgresticBlockEntities::addBlockEntities);
        modEventBus.addListener(this::loadComplete);
        modContainer.registerConfig(ModConfig.Type.SERVER, AgresticConfig.serverSpec);
        modContainer.registerConfig(ModConfig.Type.CLIENT, AgresticConfig.clientSpec);
        modContainer.registerConfig(ModConfig.Type.COMMON, AgresticConfig.commonSpec);

        registerIntegration();
    }

    private static void afterDataReloadOrDataSync(RegistryAccess registryAccess) {
        RegistryAccessJsonReloadListener.runReloads(registryAccess);
    }

    private void loadComplete(FMLLoadCompleteEvent event) {
        if (!isOfficialBuild() && !isDevelopmentEnvironment) {
            LOGGER.warn("Unofficial early-access build of Agrestic detected!");
            LOGGER.warn("You are using an unofficial early-access build ({}) outside of a dev environment.", VersionHandler.getCurrentVersion());
            LOGGER.warn("I will not stop you from using this build, but please consider obtaining builds legitimately through Ko-fi (https://ko-fi.com/pouffy)");
        }
    }

    private void registerIntegration() {
        if (CompatManager.APPLESKIN.isLoaded()) {
            NeoForge.EVENT_BUS.register(AppleskinIntegration.class);
        }
    }

    public static IEventBus getEventBus() {
        return INSTANCE.modEventBus;
    }

    public static RegistryHelper getRegistryHelper() {
        return INSTANCE.registryHelper;
    }

    @Contract("_ -> new")
    public static ResourceLocation location(String path) {
        if (path.contains(":")) {
            return ResourceLocation.tryParse(path);
        }
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public static String makeDescriptionId(String base, String name) {
        return Util.makeDescriptionId(base, location(name));
    }

    public static Component makeTranslation(String base, String name) {
        return Component.translatable(makeDescriptionId(base, name));
    }
}
