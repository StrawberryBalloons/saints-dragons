package com.strawberry.saintsdragons.common.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public final class ConfiguredItemAttributes {

    private ConfiguredItemAttributes() {
    }

    public static ItemAttributeModifiers weapon(
            EquipmentSlot slot,
            double attackDamage,
            double attackSpeed
    ) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();

        if (slot == EquipmentSlot.MAINHAND) {
            builder.add(
                    Attributes.ATTACK_DAMAGE,
                    new AttributeModifier(
                            ResourceLocation.fromNamespaceAndPath(
                                    "saintsdragons",
                                    "attack_damage"
                            ),
                            attackDamage - 1.0D,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );

            builder.add(
                    Attributes.ATTACK_SPEED,
                    new AttributeModifier(
                            ResourceLocation.fromNamespaceAndPath(
                                    "saintsdragons",
                                    "attack_speed"
                            ),
                            attackSpeed - 4.0D,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    EquipmentSlotGroup.MAINHAND
            );
        }

        return builder.build();
    }

    public static ItemAttributeModifiers armor(
            EquipmentSlot slot,
            double armor,
            double toughness,
            double knockbackResistance
    ) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();

        EquipmentSlotGroup group = EquipmentSlotGroup.bySlot(slot);

        ResourceLocation id = ResourceLocation.withDefaultNamespace(
                "armor." + slot.getName()
        );

        builder.add(
                Attributes.ARMOR,
                new AttributeModifier(
                        id,
                        armor,
                        AttributeModifier.Operation.ADD_VALUE
                ),
                group
        );

        builder.add(
                Attributes.ARMOR_TOUGHNESS,
                new AttributeModifier(
                        id,
                        toughness,
                        AttributeModifier.Operation.ADD_VALUE
                ),
                group
        );

        if (knockbackResistance != 0.0D) {
            builder.add(
                    Attributes.KNOCKBACK_RESISTANCE,
                    new AttributeModifier(
                            id,
                            knockbackResistance,
                            AttributeModifier.Operation.ADD_VALUE
                    ),
                    group
            );
        }

        return builder.build();
    }
}