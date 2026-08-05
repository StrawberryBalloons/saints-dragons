package com.strawberry.saintsdragons.common.item.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;

import java.util.UUID;

public record BinderData(
        UUID boundDragonUuid,
        String boundDragonName,
        UUID boundOwnerUuid,
        String boundOwnerName,
        String customName,
        boolean isBound
) {
    public static final Codec<BinderData> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    UUIDUtil.CODEC.fieldOf("BoundDragon").forGetter(BinderData::boundDragonUuid),
                    Codec.STRING.optionalFieldOf("BoundDragonName", "").forGetter(BinderData::boundDragonName),
                    UUIDUtil.CODEC.fieldOf("BoundOwner").forGetter(BinderData::boundOwnerUuid),
                    Codec.STRING.optionalFieldOf("BoundOwnerName", "").forGetter(BinderData::boundOwnerName),
                    Codec.STRING.optionalFieldOf("CustomName", "").forGetter(BinderData::customName),
                    Codec.BOOL.optionalFieldOf("IsBound", false).forGetter(BinderData::isBound)
            ).apply(instance, BinderData::new)
    );
}