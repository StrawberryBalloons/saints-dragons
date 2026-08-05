package com.strawberry.saintsdragons.common.registry;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.common.item.DragonlordArmorItem;
import com.strawberry.saintsdragons.common.item.BloodTempestArmorItem;
import com.strawberry.saintsdragons.common.item.DraconianArmorItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class ModArmors {
    private ModArmors() {}

    public static final DeferredHolder<Item, Item> DRACONIAN_HELMET =
            SaintsDragonsCommon.ITEMS.register("draconian_helmet",
                    () -> new DraconianArmorItem(
                            ModArmorMaterials.DRACONIAN_FLESH,
                            ArmorItem.Type.HELMET,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item> DRACONIAN_CHESTPLATE =
            SaintsDragonsCommon.ITEMS.register("draconian_chestplate",
                    () -> new DraconianArmorItem(
                            ModArmorMaterials.DRACONIAN_FLESH,
                            ArmorItem.Type.CHESTPLATE,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item> DRACONIAN_LEGGINGS =
            SaintsDragonsCommon.ITEMS.register("draconian_leggings",
                    () -> new DraconianArmorItem(
                            ModArmorMaterials.DRACONIAN_FLESH,
                            ArmorItem.Type.LEGGINGS,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item> DRACONIAN_BOOTS =
            SaintsDragonsCommon.ITEMS.register("draconian_boots",
                    () -> new DraconianArmorItem(
                            ModArmorMaterials.DRACONIAN_FLESH,
                            ArmorItem.Type.BOOTS,
                            new Item.Properties()
                    ));

    public static final DeferredHolder<Item, Item> BLOOD_TEMPEST_HELMET =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_helmet",
                    () -> new BloodTempestArmorItem(
                            ModArmorMaterials.DRAGONHEART_CHUNK,
                            ArmorItem.Type.HELMET,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> BLOOD_TEMPEST_CHESTPLATE =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_chestplate",
                    () -> new BloodTempestArmorItem(
                            ModArmorMaterials.DRAGONHEART_CHUNK,
                            ArmorItem.Type.CHESTPLATE,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> BLOOD_TEMPEST_LEGGINGS =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_leggings",
                    () -> new BloodTempestArmorItem(
                            ModArmorMaterials.DRAGONHEART_CHUNK,
                            ArmorItem.Type.LEGGINGS,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> BLOOD_TEMPEST_BOOTS =
            SaintsDragonsCommon.ITEMS.register("blood_tempest_boots",
                    () -> new BloodTempestArmorItem(
                            ModArmorMaterials.DRAGONHEART_CHUNK,
                            ArmorItem.Type.BOOTS,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> DRAGONLORD_HELMET =
            SaintsDragonsCommon.ITEMS.register("dragonlord_helmet",
                    () -> new DragonlordArmorItem(
                            ModArmorMaterials.DRAGONHEART_ALLOY,
                            ArmorItem.Type.HELMET,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> DRAGONLORD_CHESTPLATE =
            SaintsDragonsCommon.ITEMS.register("dragonlord_chestplate",
                    () -> new DragonlordArmorItem(
                            ModArmorMaterials.DRAGONHEART_ALLOY,
                            ArmorItem.Type.CHESTPLATE,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> DRAGONLORD_LEGGINGS =
            SaintsDragonsCommon.ITEMS.register("dragonlord_leggings",
                    () -> new DragonlordArmorItem(
                            ModArmorMaterials.DRAGONHEART_ALLOY,
                            ArmorItem.Type.LEGGINGS,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static final DeferredHolder<Item, Item> DRAGONLORD_BOOTS =
            SaintsDragonsCommon.ITEMS.register("dragonlord_boots",
                    () -> new DragonlordArmorItem(
                            ModArmorMaterials.DRAGONHEART_ALLOY,
                            ArmorItem.Type.BOOTS,
                            new Item.Properties().rarity(Rarity.EPIC)
                    ));

    public static void init() {}
}