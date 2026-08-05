package com.strawberry.saintsdragons.common.particle.raevyx;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.strawberry.saintsdragons.common.registry.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;

public record RaevyxLightningStormData(float size, boolean nightGold) implements ParticleOptions {

    public RaevyxLightningStormData(float size) {
        this(size, false);
    }
    public static final StreamCodec<RegistryFriendlyByteBuf, RaevyxLightningStormData> STREAM_CODEC =
            StreamCodec.of(
                    (buf, data) -> buf.writeFloat(data.size()),
                    buf -> new RaevyxLightningStormData(buf.readFloat())
            );
    public static MapCodec<RaevyxLightningStormData> CODEC(ParticleType<RaevyxLightningStormData> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                com.mojang.serialization.Codec.FLOAT.fieldOf("size")
                        .forGetter(RaevyxLightningStormData::size)
        ).apply(instance, size -> new RaevyxLightningStormData(
                size,
                isNightGoldType(type)
        )));
    }

    private static boolean isNightGoldType(ParticleType<RaevyxLightningStormData> type) {
        return type == ModParticles.LIGHTNING_STORM_NIGHT_GOLD.get();
    }

    @Override
    public @NotNull ParticleType<RaevyxLightningStormData> getType() {
        return nightGold
                ? ModParticles.LIGHTNING_STORM_NIGHT_GOLD.get()
                : ModParticles.LIGHTNING_STORM.get();
    }
}