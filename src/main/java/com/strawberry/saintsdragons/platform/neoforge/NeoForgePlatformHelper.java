package com.strawberry.saintsdragons.platform.neoforge;

import com.strawberry.saintsdragons.platform.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import java.nio.file.Path;
import java.util.function.Supplier;

public class NeoForgePlatformHelper implements PlatformHelper {

    @Override
    public RegistryHelper getRegistryHelper() {
        return new NeoForgeRegistryHelper();
    }

    @Override
    public HolderRegistryHelper getHolderRegistryHelper() {
        return null;
    }

    @Override
    public NetworkHelper getNetworkHelper() {
        return new NeoForgeNetworkHelper();
    }

    @Override
    public ConfigHelper getConfigHelper() {
        return null;
    }

    @Override
    public void runOnClient(Runnable runnable) {

    }

    @Override
    public <T> T callOnClient(Supplier<T> supplier) {
        return null;
    }

//    @Override
//    public HolderRegistryHelper getHolderRegistryHelper() {
//        return new NeoForgeHolderRegistryHelper();
//    }
//
//    @Override
//    public NetworkHelper getNetworkHelper() {
//        return new NeoForgeNetworkHelper();
//    }
//
//    @Override
//    public ConfigHelper getConfigHelper() {
//        return new NeoForgeConfigHelper();
//    }

//    @Override
//    public void runOnClient(Runnable runnable) {
//        net.neoforged.fml.DistExecutor.unsafeRunWhenOn(
//                net.neoforged.api.distmarker.Dist.CLIENT,
//                () -> runnable
//        );
//    }
//
//    @Override
//    public <T> T callOnClient(Supplier<T> supplier) {
//        return net.neoforged.fml.DistExecutor.unsafeCallWhenOn(
//                net.neoforged.api.distmarker.Dist.CLIENT,
//                () -> supplier
//        );
//    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !net.neoforged.fml.loading.FMLLoader.isProduction();
    }

    @Override
    public String getPlatformId() {
        return "neoforge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isGenericDiveLoopEnabled() {
        return false;
    }

    @Override
    public float getSwarmBattleMusicVolume() {
        return 1.0F;
    }

    @Override
    public Item createSpawnEgg(
            Supplier<? extends EntityType<? extends Mob>> entityType,
            int primaryColor,
            int secondaryColor,
            Item.Properties properties
    ) {
        return new DeferredSpawnEggItem(
                entityType,
                primaryColor,
                secondaryColor,
                properties
        );
    }

    @Override
    public Item createDraconianSwarmSpawnEgg(
            Supplier<? extends EntityType<? extends Mob>> displayEntityType,
            int primaryColor,
            int secondaryColor,
            Item.Properties properties
    ) {
        return createSpawnEgg(
                displayEntityType,
                primaryColor,
                secondaryColor,
                properties
        );
    }

    @Override
    public Item createDragonheartSword(
            Tier tier,
            int attackDamageModifier,
            float attackSpeedModifier,
            double entityReach,
            float criticalDamageBonus,
            Item.Properties properties
    ) {
        // your NeoForge sword implementation
        return new Item(properties);
    }

    @Override
    public Item createMobBucket(
            Supplier<? extends EntityType<? extends Mob>> entityType,
            Fluid fluid,
            SoundEvent emptySound,
            Item.Properties properties
    ) {
        return new Item(properties);
    }

    @Override
    public SimpleParticleType createSimpleParticle(boolean overrideLimiter) {
        return new SimpleParticleType(overrideLimiter);
    }

    @Override
    public Path getConfigDirectory() {
        return FMLPaths.CONFIGDIR.get();
    }
}