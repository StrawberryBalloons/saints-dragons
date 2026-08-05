package com.strawberry.saintsdragons.common.registry;

import com.mojang.serialization.MapCodec;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.common.particle.SonicRingData;
import com.strawberry.saintsdragons.common.particle.raevyx.RaevyxLightningChainData;
import com.strawberry.saintsdragons.common.particle.raevyx.RaevyxLightningStormData;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModParticles {

    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, SaintsDragonsCommon.MOD_ID);


    public static final Supplier<ParticleType<RaevyxLightningStormData>> LIGHTNING_STORM =
            PARTICLES.register("lightning_storm",
                    () -> new ParticleType<>(false) {

                        @Override
                        public MapCodec<RaevyxLightningStormData> codec() {
                            return RaevyxLightningStormData.CODEC(
                                    (ParticleType<RaevyxLightningStormData>) this
                            );
                        }

                        @Override
                        public StreamCodec<? super RegistryFriendlyByteBuf, RaevyxLightningStormData> streamCodec() {
                            return RaevyxLightningStormData.STREAM_CODEC;
                        }
                    });


    public static final Supplier<ParticleType<RaevyxLightningStormData>> LIGHTNING_STORM_NIGHT_GOLD =
            PARTICLES.register("lightning_storm_night_gold",
                    () -> new ParticleType<>(false) {

                        @Override
                        public MapCodec<RaevyxLightningStormData> codec() {
                            return RaevyxLightningStormData.CODEC(
                                    (ParticleType<RaevyxLightningStormData>) this
                            );
                        }

                        @Override
                        public StreamCodec<? super RegistryFriendlyByteBuf, RaevyxLightningStormData> streamCodec() {
                            return RaevyxLightningStormData.STREAM_CODEC;
                        }
                    });


    public static final Supplier<ParticleType<RaevyxLightningChainData>> LIGHTNING_CHAIN =
            PARTICLES.register("lightning_chain",
                    () -> new ParticleType<>(false) {

                        @Override
                        public MapCodec<RaevyxLightningChainData> codec() {
                            return RaevyxLightningChainData.CODEC(
                                    (ParticleType<RaevyxLightningChainData>) this
                            );
                        }

                        @Override
                        public StreamCodec<? super RegistryFriendlyByteBuf, RaevyxLightningChainData> streamCodec() {
                            return RaevyxLightningChainData.STREAM_CODEC;
                        }
                    });


    public static final Supplier<ParticleType<SonicRingData>> RAEVYX_SONIC_RING =
            PARTICLES.register("raevyx_sonic_ring",
                    () -> new ParticleType<>(false) {

                        @Override
                        public MapCodec<SonicRingData> codec() {
                            return SonicRingData.CODEC(
                                    (ParticleType<SonicRingData>) this
                            );
                        }

                        @Override
                        public StreamCodec<? super RegistryFriendlyByteBuf, SonicRingData> streamCodec() {
                            return SonicRingData.STREAM_CODEC;
                        }
                    });


    public static final Supplier<SimpleParticleType> FIRE_BREATH_FLAME =
            PARTICLES.register("fire_breath_flame",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> FIRE_BREATH_SMOKE =
            PARTICLES.register("fire_breath_smoke",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> DRAGON_DUST =
            PARTICLES.register("dragon_dust",
                    () -> new SimpleParticleType(true));


    public static final Supplier<SimpleParticleType> MOSSBACK_POISON_FUME =
            PARTICLES.register("mossback_poison_fume",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> DRACONIAN_NUCLEUS_PARTICLE =
            PARTICLES.register("draconian_nucleus_particle",
                    () -> new SimpleParticleType(true));


    public static final Supplier<SimpleParticleType> ATROXIIA_SNOW =
            PARTICLES.register("atroxiia_snow",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> ATROXIIA_SNOW_SHARD =
            PARTICLES.register("atroxiia_snow_shard",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> ATROXIIA_SNOW_SPARK =
            PARTICLES.register("atroxiia_snow_spark",
                    () -> new SimpleParticleType(false));


    public static final Supplier<SimpleParticleType> ATROXIIA_SNOW_DUST =
            PARTICLES.register("atroxiia_snow_dust",
                    () -> new SimpleParticleType(false));


    private ModParticles() {
    }


    public static void register(net.neoforged.bus.api.IEventBus modBus) {
        PARTICLES.register(modBus);
    }
}