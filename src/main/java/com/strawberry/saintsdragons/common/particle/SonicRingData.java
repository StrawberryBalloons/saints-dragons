package com.strawberry.saintsdragons.common.particle;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.strawberry.saintsdragons.common.registry.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;

public record SonicRingData(float yaw, float pitch, float scale, int duration) implements ParticleOptions {
    public static final StreamCodec<RegistryFriendlyByteBuf, SonicRingData> STREAM_CODEC =
            StreamCodec.of(
                    (buf, data) -> {
                        buf.writeFloat(data.yaw());
                        buf.writeFloat(data.pitch());
                        buf.writeFloat(data.scale());
                        buf.writeInt(data.duration());
                    },
                    buf -> new SonicRingData(
                            buf.readFloat(),
                            buf.readFloat(),
                            buf.readFloat(),
                            buf.readInt()
                    )
            );
    public static MapCodec<SonicRingData> CODEC(ParticleType<SonicRingData> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.FLOAT.fieldOf("yaw")
                        .forGetter(SonicRingData::yaw),

                Codec.FLOAT.fieldOf("pitch")
                        .forGetter(SonicRingData::pitch),

                Codec.FLOAT.fieldOf("scale")
                        .forGetter(SonicRingData::scale),

                Codec.INT.fieldOf("duration")
                        .forGetter(SonicRingData::duration)

        ).apply(instance, SonicRingData::new));
    }

    @Override
    public @NotNull ParticleType<SonicRingData> getType() {
        return ModParticles.RAEVYX_SONIC_RING.get();
    }
}