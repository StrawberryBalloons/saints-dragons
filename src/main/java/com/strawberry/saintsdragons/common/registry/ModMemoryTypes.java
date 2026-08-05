package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.ai.dragonbrain.DragonMovementIntent;
import com.strawberry.saintsdragons.server.ai.dragonbrain.perception.DragonAwarenessMemory;
import com.strawberry.saintsdragons.server.ai.dragonbrain.perception.DragonSensoryObservation;
import com.strawberry.saintsdragons.server.ai.dragonbrain.tactical.DragonTacticalCommitment;
import com.strawberry.saintsdragons.server.entity.base.DragonLocomotionMode;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Optional;

public final class ModMemoryTypes {

    public static final DeferredRegister<MemoryModuleType<?>> REGISTER =
            DeferredRegister.create(
                    net.minecraft.core.registries.Registries.MEMORY_MODULE_TYPE,
                    SaintsDragonsCommon.MOD_ID
            );

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> TARGET_AIRBORNE =
            register("target_airborne");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> IS_AERIAL =
            register("is_aerial");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> IS_GROUNDED =
            register("is_grounded");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonLocomotionMode>> LOCOMOTION_MODE =
            register("locomotion_mode");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> IS_RIDDEN =
            register("is_ridden");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> IN_WATER =
            register("in_water");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> IN_LAVA =
            register("in_lava");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonMovementIntent>> MOVEMENT_INTENT =
            register("movement_intent");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Entity>> INTERCEPT_PROJECTILE =
            register("intercept_projectile");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> GROUND_ROUTE_ABANDONED =
            register("ground_route_abandoned");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Vec3>> TACTICAL_LANDING_POSITION =
            register("tactical_landing_position");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<GlobalPos>> ROOST_SLEEP_POSITION =
            REGISTER.register(
                    "roost_sleep_position",
                    () -> new MemoryModuleType<>(Optional.of(GlobalPos.CODEC))
            );

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> TARGET_VISIBLE =
            register("target_visible");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonSensoryObservation>> LAST_SEEN_TARGET =
            register("last_seen_target");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonSensoryObservation>> HEARD_STIMULUS =
            register("heard_stimulus");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonSensoryObservation>> HEARD_TARGET =
            register("heard_target");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonAwarenessMemory>> AWARENESS =
            register("awareness");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<LivingEntity>> WAKE_TARGET =
            register("wake_target");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Float>> SLEEP_PRESSURE =
            register("sleep_pressure");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> SLEEP_INTENT =
            register("sleep_intent");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<LivingEntity>> RESCUE_TARGET =
            register("rescue_target");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonTacticalCommitment>> TACTICAL_COMMITMENT =
            register("tactical_commitment");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonSensoryObservation>> INVESTIGATION_TARGET =
            register("investigation_target");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<DragonSensoryObservation>> SCENT_CANDIDATE =
            register("scent_candidate");

    public static final DeferredHolder<MemoryModuleType<?>, MemoryModuleType<Boolean>> SCENT_COOLDOWN =
            register("scent_cooldown");


    private ModMemoryTypes() {
    }


    private static <T> DeferredHolder<MemoryModuleType<?>, MemoryModuleType<T>> register(String name) {
        return REGISTER.register(
                name,
                () -> new MemoryModuleType<>(Optional.empty())
        );
    }


    public static void register(IEventBus modBus) {
        REGISTER.register(modBus);
    }
}