package com.strawberry.saintsdragons.platform;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

import java.util.function.Supplier;

/**
 * Abstraction over registry operations that differ per platform.
 */
public interface HolderRegistryHelper {

    <T> RegistryWrapper<T> create(
            ResourceKey<? extends Registry<T>> registryKey,
            Supplier<Registry<T>> backingRegistry,
            String modId
    );


    interface RegistryWrapper<T> {

        <I extends T> Holder<I> register(
                String name,
                Supplier<I> supplier
        );

        void register();
    }
}
