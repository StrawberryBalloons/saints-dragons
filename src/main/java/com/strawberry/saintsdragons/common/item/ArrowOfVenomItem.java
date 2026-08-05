package com.strawberry.saintsdragons.common.item;

import com.strawberry.saintsdragons.server.entity.effect.volitans.ArrowOfVenomEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class ArrowOfVenomItem extends ArrowItem {
    public ArrowOfVenomItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, @Nullable ItemStack weapon) {
        return new ArrowOfVenomEntity(level, shooter);
    }
}