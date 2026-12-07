/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.init;

import io.github.pouffy.agrestic.Agrestic;
import io.github.pouffy.agrestic.client.ui.AdvancedCondenserMenu;
import io.github.pouffy.agrestic.client.ui.BrewingBarrelMenu;
import io.github.pouffy.agrestic.client.ui.CondenserMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class AgresticMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, Agrestic.MODID);

    public static final Supplier<MenuType<BrewingBarrelMenu>> BREWING_BARREL = MENU_TYPES
            .register("brewing_barrel", () -> IMenuTypeExtension.create(BrewingBarrelMenu::new));

    public static final Supplier<MenuType<CondenserMenu>> BASIC_CONDENSER = MENU_TYPES
            .register("basic_condenser", () -> IMenuTypeExtension.create(CondenserMenu::new));

    public static final Supplier<MenuType<AdvancedCondenserMenu>> ADVANCED_CONDENSER = MENU_TYPES
            .register("advanced_condenser", () -> IMenuTypeExtension.create(AdvancedCondenserMenu::new));

    public static void init(IEventBus modEventBus) {
        MENU_TYPES.register(modEventBus);
    }
}
