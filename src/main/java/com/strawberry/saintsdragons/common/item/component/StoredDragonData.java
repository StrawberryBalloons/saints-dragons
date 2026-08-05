package com.strawberry.saintsdragons.common.item.component;

import com.mojang.serialization.Codec;
import net.minecraft.nbt.CompoundTag;

public record StoredDragonData(CompoundTag data) {

    public static final Codec<StoredDragonData> CODEC =
            CompoundTag.CODEC.xmap(
                    StoredDragonData::new,
                    StoredDragonData::data
            );
}