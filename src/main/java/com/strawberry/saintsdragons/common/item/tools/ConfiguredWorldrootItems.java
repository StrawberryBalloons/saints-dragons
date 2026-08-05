package com.strawberry.saintsdragons.common.item.tools;

import com.google.common.collect.Multimap;
import com.strawberry.saintsdragons.common.config.ToolsArmorConfig;
import com.strawberry.saintsdragons.common.item.ConfiguredItemAttributes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;

public final class ConfiguredWorldrootItems {
    public static final class Sword extends SwordItem {
        public Sword(Item.Properties properties) {
            super(WorldrootTier.INSTANCE, properties);
        }

    }

    public static final class Pickaxe extends PickaxeItem {
        public Pickaxe(Item.Properties properties) {
            super(WorldrootTier.INSTANCE, properties);
        }

    }

    public static final class Axe extends AxeItem {
        public Axe(Item.Properties properties) {
            super(WorldrootTier.INSTANCE, properties);
        }

    }

    public static final class Shovel extends ShovelItem {
        public Shovel(Item.Properties properties) {
            super(WorldrootTier.INSTANCE, properties);
        }

    }

    public static final class Hoe extends HoeItem {
        public Hoe(Item.Properties properties) {
            super(WorldrootTier.INSTANCE, properties);
        }

    }

    private ConfiguredWorldrootItems() {
    }
}
