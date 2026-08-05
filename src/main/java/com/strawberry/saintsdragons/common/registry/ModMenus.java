package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.menu.IvyInventoryMenu;
import com.strawberry.saintsdragons.server.menu.DragonInventoryMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModMenus {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, SaintsDragonsCommon.MOD_ID);


    public static final DeferredHolder<MenuType<?>, MenuType<DragonInventoryMenu>> DRAGON_INVENTORY =
            MENUS.register("dragon_inventory",
                    () -> new MenuType<>(DragonInventoryMenu::new, FeatureFlags.DEFAULT_FLAGS));


    public static final DeferredHolder<MenuType<?>, MenuType<IvyInventoryMenu>> IVY_INVENTORY =
            MENUS.register("ivy_inventory",
                    () -> new MenuType<>(IvyInventoryMenu::new, FeatureFlags.DEFAULT_FLAGS));


//    public static final DeferredHolder<MenuType<?>, MenuType<DraconicCrucibleMenu>> DRACONIC_CRUCIBLE =
//            MENUS.register("draconic_crucible",
//                    () -> new MenuType<>(DraconicCrucibleMenu::new, FeatureFlags.DEFAULT_FLAGS));


    private ModMenus() {
    }


    public static void register(IEventBus modBus) {
        MENUS.register(modBus);
    }
}