package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModAttributes {

    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(Registries.ATTRIBUTE, SaintsDragonsCommon.MOD_ID);


    public static final DeferredHolder<Attribute, Attribute> DOUBLE_JUMP =
            ATTRIBUTES.register("double_jump",
                    () -> new RangedAttribute(
                            "attribute.name.saintsdragons.double_jump",
                            0.0D,
                            0.0D,
                            1.0D
                    ).setSyncable(true));


    public static final DeferredHolder<Attribute, Attribute> FIRE_RESISTANCE =
            ATTRIBUTES.register("fire_resistance",
                    () -> new RangedAttribute(
                            "attribute.name.saintsdragons.fire_resistance",
                            0.0D,
                            0.0D,
                            100.0D
                    ).setSyncable(true));


    public static final DeferredHolder<Attribute, Attribute> BLAST_RESISTANCE =
            ATTRIBUTES.register("blast_resistance",
                    () -> new RangedAttribute(
                            "attribute.name.saintsdragons.blast_resistance",
                            0.0D,
                            0.0D,
                            100.0D
                    ).setSyncable(true));


    private ModAttributes() {
    }


    public static void register(IEventBus modBus) {
        ATTRIBUTES.register(modBus);
    }
}