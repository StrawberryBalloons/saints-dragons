package com.strawberry.saintsdragons.common.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public final class ModArmorMaterials {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, "saintsdragons");


    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DRACONIAN_FLESH =
            ARMOR_MATERIALS.register("draconian_flesh", () ->
                    new ArmorMaterial(
                            defenseMap(
                                    1, // boots
                                    4, // chestplate
                                    3, // leggings
                                    1  // helmet
                            ),
                            18,
                            SoundEvents.ARMOR_EQUIP_LEATHER,
                            () -> Ingredient.of(ModItems.DRACONIAN_FLESH.get()),
                            List.of(
                                    new ArmorMaterial.Layer(
                                            ResourceLocation.fromNamespaceAndPath(
                                                    "saintsdragons",
                                                    "draconian_armor"
                                            )
                                    )
                            ),
                            0.0F,
                            0.0F
                    )
            );


    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DRAGONHEART_CHUNK =
            ARMOR_MATERIALS.register("dragonheart_chunk", () ->
                    new ArmorMaterial(
                            defenseMap(
                                    4,
                                    9,
                                    7,
                                    4
                            ),
                            18,
                            SoundEvents.ARMOR_EQUIP_NETHERITE,
                            () -> Ingredient.of(ModItems.DRAGONHEART_CHUNK.get()),
                            List.of(
                                    new ArmorMaterial.Layer(
                                            ResourceLocation.fromNamespaceAndPath(
                                                    "saintsdragons",
                                                    "dragonheart_chunk"
                                            )
                                    )
                            ),
                            4.0F,
                            0.15F
                    )
            );


    public static final DeferredHolder<ArmorMaterial, ArmorMaterial> DRAGONHEART_ALLOY =
            ARMOR_MATERIALS.register("dragonheart_alloy", () ->
                    new ArmorMaterial(
                            defenseMap(
                                    5,
                                    10,
                                    8,
                                    5
                            ),
                            20,
                            SoundEvents.ARMOR_EQUIP_NETHERITE,
                            () -> Ingredient.of(ModItems.DRAGONHEART_ALLOY.get()),
                            List.of(
                                    new ArmorMaterial.Layer(
                                            ResourceLocation.fromNamespaceAndPath(
                                                    "saintsdragons",
                                                    "dragonheart_alloy"
                                            )
                                    )
                            ),
                            5.0F,
                            0.0F
                    )
            );


    private static Map<ArmorItem.Type, Integer> defenseMap(
            int boots,
            int chestplate,
            int leggings,
            int helmet
    ) {
        EnumMap<ArmorItem.Type, Integer> map =
                new EnumMap<>(ArmorItem.Type.class);

        map.put(ArmorItem.Type.BOOTS, boots);
        map.put(ArmorItem.Type.CHESTPLATE, chestplate);
        map.put(ArmorItem.Type.LEGGINGS, leggings);
        map.put(ArmorItem.Type.HELMET, helmet);

        return map;
    }


    private ModArmorMaterials() {
    }
}