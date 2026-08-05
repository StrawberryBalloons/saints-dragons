package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.item.component.BinderData;
import com.strawberry.saintsdragons.common.item.component.StoredDragonData;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class DataComponentRegistry {

    public static final DeferredRegister<DataComponentType<?>> COMPONENTS =
            DeferredRegister.create(
                    BuiltInRegistries.DATA_COMPONENT_TYPE,
                    "saintsdragons"
            );


    public static final DeferredHolder<DataComponentType<?>, DataComponentType<BinderData>> BINDER_DATA =
            COMPONENTS.register(
                    "binder_data",
                    () -> DataComponentType.<BinderData>builder()
                            .persistent(BinderData.CODEC)
                            .build()
            );


    public static final DeferredHolder<DataComponentType<?>, DataComponentType<StoredDragonData>> STORED_DRAGON_DATA =
            COMPONENTS.register(
                    "stored_dragon_data",
                    () -> DataComponentType.<StoredDragonData>builder()
                            .persistent(StoredDragonData.CODEC)
                            .build()
            );
}