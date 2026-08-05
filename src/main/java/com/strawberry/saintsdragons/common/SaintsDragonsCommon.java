package com.strawberry.saintsdragons.common;

import com.mojang.logging.LogUtils;
import com.strawberry.saintsdragons.common.config.SaintsDragonsConfig;
import com.strawberry.saintsdragons.common.config.ToolsArmorConfig;
import com.strawberry.saintsdragons.common.config.dragon.DragonAttributeConfigLoader;
import com.strawberry.saintsdragons.common.network.NetworkHandler;
import com.strawberry.saintsdragons.common.registry.*;
import com.strawberry.saintsdragons.server.entity.variant.SaintsDragonVariantRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

@Mod(SaintsDragonsCommon.MOD_ID)
public class SaintsDragonsCommon {
    public static final String MOD_ID = "saintsdragons";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MOD_ID);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);


    public SaintsDragonsCommon(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);


        ModEntities.register(modEventBus);
        ModMemoryTypes.register(modEventBus);
        ModSensorTypes.register(modEventBus);
        ModAttributes.register(modEventBus);
        ModMenus.register(modEventBus);
//        ModEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ModParticles.register(modEventBus);
        SaintsCreativeTab.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        init(modEventBus);
    }
    private void commonSetup(final FMLCommonSetupEvent event) {}
    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static synchronized void init(IEventBus modBus) {

//        SaintsDragonsConfig.bootstrap();
//        ToolsArmorConfig.bootstrap();
//        DragonAttributeConfigLoader.bootstrap();
            SaintsDragonVariantRegistry.bootstrap();
        ModAbilities.register();
            ModBlocks.register();
            ModBlockEntities.register();
            ModItems.register();
//        ModRecipes.register();
//        ModPotions.register();

        NetworkHandler.register();
    }
}
