package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.ai.dragonbrain.sensor.DragonMovementStateSensor;
import com.strawberry.saintsdragons.server.ai.dragonbrain.sensor.DragonScentSensor;
import com.strawberry.saintsdragons.server.ai.dragonbrain.sensor.DragonTargetSensor;
import com.strawberry.saintsdragons.server.entity.base.DragonEntity;
import com.strawberry.saintsdragons.server.entity.base.RideableDragonBase;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.sensing.SensorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModSensorTypes {

    public static final DeferredRegister<SensorType<?>> REGISTER =
            DeferredRegister.create(
                    Registries.SENSOR_TYPE,
                    SaintsDragonsCommon.MOD_ID
            );


    public static final DeferredHolder<SensorType<?>, SensorType<DragonTargetSensor<DragonEntity>>> DRAGON_TARGET =
            REGISTER.register(
                    "dragon_target",
                    () -> new SensorType<>(() -> new DragonTargetSensor<>(2, 2.0D))
            );


    public static final DeferredHolder<SensorType<?>, SensorType<DragonMovementStateSensor<RideableDragonBase>>> DRAGON_MOVEMENT_STATE =
            REGISTER.register(
                    "dragon_movement_state",
                    () -> new SensorType<>(() -> new DragonMovementStateSensor<>(2))
            );


    public static final DeferredHolder<SensorType<?>, SensorType<DragonScentSensor<DragonEntity>>> DRAGON_SCENT =
            REGISTER.register(
                    "dragon_scent",
                    () -> new SensorType<>(() -> new DragonScentSensor<>(20))
            );


    private ModSensorTypes() {
    }


    public static void register(IEventBus modBus) {
        REGISTER.register(modBus);
    }
}