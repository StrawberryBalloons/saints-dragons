package com.strawberry.saintsdragons.platform.neoforge;

import com.strawberry.saintsdragons.platform.RegistryHelper;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class NeoForgeRegistryHelper implements RegistryHelper {

    @Override
    public <T> RegistryHelper.RegistryWrapper<T> create(
            ResourceKey<? extends Registry<T>> registryKey,
            Supplier<Registry<T>> backingRegistry,
            String modId
    ) {
        return new NeoForgeRegistryWrapper<>(
                DeferredRegister.create(registryKey, modId)
        );
    }


    private static class NeoForgeRegistryWrapper<T> implements RegistryWrapper<T> {

        private final DeferredRegister<T> register;

        private NeoForgeRegistryWrapper(DeferredRegister<T> register) {
            this.register = register;
        }

        @Override
        public <I extends T> Supplier<I> register(
                String name,
                Supplier<I> supplier
        ) {
            return register.register(name, supplier);
        }

        @Override
        public void register() {
            register.register(
                    NeoForge.EVENT_BUS
            );
        }
    }
}