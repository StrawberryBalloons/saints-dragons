package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.common.block.RaevyxEggBlockEntity;
import com.strawberry.saintsdragons.common.block.IgnivorusEggBlockEntity;
import com.strawberry.saintsdragons.common.block.CindervaneEggBlockEntity;
import com.strawberry.saintsdragons.common.block.VarasuchusEggBlockEntity;
import com.strawberry.saintsdragons.common.block.StegonautEggBlockEntity;
import com.strawberry.saintsdragons.common.block.VolitansEggBlockEntity;
import com.strawberry.saintsdragons.common.block.AtroxiiaEggBlockEntity;
import com.strawberry.saintsdragons.common.block.DraconianNucleusBlockEntity;
//import com.strawberry.saintsdragons.common.block.DraconicCrucibleBlockEntity;
import com.strawberry.saintsdragons.platform.RegistryHelper;
import com.strawberry.saintsdragons.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

public final class ModBlockEntities {


    public static final Supplier<BlockEntityType<RaevyxEggBlockEntity>> RAEVYX_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("raevyx_egg", () -> BlockEntityType.Builder.of(
                    RaevyxEggBlockEntity::new,
                    ModBlocks.RAEVYX_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<IgnivorusEggBlockEntity>> IGNIVORUS_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("ignivorus_egg", () -> BlockEntityType.Builder.of(
                    IgnivorusEggBlockEntity::new,
                    ModBlocks.IGNIVORUS_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<CindervaneEggBlockEntity>> CINDERVANE_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("cindervane_egg", () -> BlockEntityType.Builder.of(
                    CindervaneEggBlockEntity::new,
                    ModBlocks.CINDERVANE_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<VarasuchusEggBlockEntity>> VARASUCHUS_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("varasuchus_egg", () -> BlockEntityType.Builder.of(
                    VarasuchusEggBlockEntity::new,
                    ModBlocks.VARASUCHUS_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<StegonautEggBlockEntity>> STEGONAUT_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("stegonaut_egg", () -> BlockEntityType.Builder.of(
                    StegonautEggBlockEntity::new,
                    ModBlocks.STEGONAUT_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<VolitansEggBlockEntity>> VOLITANS_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("volitans_egg", () -> BlockEntityType.Builder.of(
                    VolitansEggBlockEntity::new,
                    ModBlocks.VOLITANS_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<AtroxiiaEggBlockEntity>> ATROXIIA_EGG =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("atroxiia_egg", () -> BlockEntityType.Builder.of(
                    AtroxiiaEggBlockEntity::new,
                    ModBlocks.ATROXIIA_EGG.get()
            ).build(null));

    public static final Supplier<BlockEntityType<DraconianNucleusBlockEntity>> DRACONIAN_NUCLEUS =
            SaintsDragonsCommon.BLOCK_ENTITIES.register("draconian_nucleus", () -> BlockEntityType.Builder.of(
                    DraconianNucleusBlockEntity::new,
                    ModBlocks.DRACONIAN_NUCLEUS.get()
            ).build(null));

//    public static final Supplier<BlockEntityType<DraconicCrucibleBlockEntity>> DRACONIC_CRUCIBLE =
//            SaintsDragonsCommon.BLOCK_ENTITIES.register("draconic_crucible", () -> BlockEntityType.Builder.of(
//                    DraconicCrucibleBlockEntity::new,
//                    ModBlocks.DRACONIC_CRUCIBLE.get()
//            ).build(null));

    public static void register() {
//        SaintsDragonsCommon.BLOCK_ENTITIES.register();
    }
}
