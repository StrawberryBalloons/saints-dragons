package com.strawberry.saintsdragons.common.particle.raevyx;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.strawberry.saintsdragons.common.registry.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public record RaevyxLightningChainData(float size, Vec3 startPos, Vec3 endPos) implements ParticleOptions {
    public static final StreamCodec<RegistryFriendlyByteBuf, RaevyxLightningChainData> STREAM_CODEC =
            StreamCodec.of(
                    (buf, data) -> {
                        buf.writeFloat(data.size());
                        buf.writeDouble(data.startPos().x);
                        buf.writeDouble(data.startPos().y);
                        buf.writeDouble(data.startPos().z);
                        buf.writeDouble(data.endPos().x);
                        buf.writeDouble(data.endPos().y);
                        buf.writeDouble(data.endPos().z);
                    },
                    buf -> new RaevyxLightningChainData(
                            buf.readFloat(),
                            new Vec3(
                                    buf.readDouble(),
                                    buf.readDouble(),
                                    buf.readDouble()
                            ),
                            new Vec3(
                                    buf.readDouble(),
                                    buf.readDouble(),
                                    buf.readDouble()
                            )
                    )
            );
    public static MapCodec<RaevyxLightningChainData> CODEC(ParticleType<RaevyxLightningChainData> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.FLOAT.fieldOf("size")
                        .forGetter(RaevyxLightningChainData::size),

                Vec3.CODEC.fieldOf("startPos")
                        .forGetter(RaevyxLightningChainData::startPos),

                Vec3.CODEC.fieldOf("endPos")
                        .forGetter(RaevyxLightningChainData::endPos)

        ).apply(instance, RaevyxLightningChainData::new));
    }

    @Override
    public @NotNull ParticleType<RaevyxLightningChainData> getType() {
        return ModParticles.LIGHTNING_CHAIN.get();
    }
}