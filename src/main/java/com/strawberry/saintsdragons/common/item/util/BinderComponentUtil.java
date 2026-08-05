package com.strawberry.saintsdragons.common.item.util;

import com.strawberry.saintsdragons.common.item.AbstractDragonBinderItem;
import com.strawberry.saintsdragons.common.item.component.BinderData;
import com.strawberry.saintsdragons.common.registry.DataComponentRegistry;
import com.strawberry.saintsdragons.server.data.DragonCodexSavedData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public final class BinderComponentUtil {

    private BinderComponentUtil() {
    }


    public static BinderData getBinderData(ItemStack stack) {
        if (!isBinderStack(stack)) {
            return null;
        }

        return stack.get(DataComponentRegistry.BINDER_DATA.get());
    }


    public static UUID getBoundDragonUuid(ItemStack stack) {
        BinderData data = getBinderData(stack);

        if (data == null || !data.isBound()) {
            return null;
        }

        return data.boundDragonUuid();
    }


    public static String getBoundDragonName(ItemStack stack) {
        BinderData data = getBinderData(stack);

        if (data == null || !data.isBound()) {
            return null;
        }

        return data.boundDragonName();
    }


    public static boolean isBound(ItemStack stack) {
        BinderData data = getBinderData(stack);
        return data != null && data.isBound();
    }


    public static boolean isBinderStack(ItemStack stack) {
        return stack != null
                && !stack.isEmpty()
                && stack.getItem() instanceof AbstractDragonBinderItem<?>;
    }


    public static boolean containsDragonUuid(ItemStack stack, UUID dragonId) {
        if (dragonId == null) {
            return false;
        }

        return dragonId.equals(getBoundDragonUuid(stack));
    }


    public static UUID getBoundOwnerUuid(ItemStack stack) {
        BinderData data = getBinderData(stack);

        if (data == null || !data.isBound()) {
            return null;
        }

        return data.boundOwnerUuid();
    }


    public static boolean playerHasBoundDragon(ServerPlayer player, UUID dragonId) {
        if (player == null || dragonId == null) {
            return false;
        }


        for (ItemStack stack : player.getInventory().items) {
            if (containsDragonUuid(stack, dragonId)) {
                return true;
            }
        }

        for (ItemStack stack : player.getInventory().offhand) {
            if (containsDragonUuid(stack, dragonId)) {
                return true;
            }
        }

        for (ItemStack stack : player.getInventory().armor) {
            if (containsDragonUuid(stack, dragonId)) {
                return true;
            }
        }


        var enderChest = player.getEnderChestInventory();

        for (int i = 0; i < enderChest.getContainerSize(); i++) {
            if (containsDragonUuid(enderChest.getItem(i), dragonId)) {
                return true;
            }
        }

        return false;
    }


    public static void handleDestroyedBoundBinder(ItemEntity itemEntity) {

        if (itemEntity == null || itemEntity.level().isClientSide()) {
            return;
        }

        if (!(itemEntity.level() instanceof ServerLevel serverLevel)) {
            return;
        }


        ItemStack stack = itemEntity.getItem();

        if (!isBound(stack)) {
            return;
        }


        UUID dragonId = getBoundDragonUuid(stack);

        if (dragonId == null) {
            return;
        }


        UUID ownerId = getBoundOwnerUuid(stack);

        if (ownerId == null) {
            return;
        }


        DragonCodexSavedData.get(serverLevel)
                .removeDragon(ownerId, dragonId);
    }


    public static boolean isDragonBoundInLoadedWorld(ServerLevel originLevel, UUID dragonId) {

        if (originLevel == null
                || originLevel.getServer() == null
                || dragonId == null) {
            return false;
        }


        for (ServerPlayer player :
                originLevel.getServer().getPlayerList().getPlayers()) {

            if (playerHasBoundDragon(player, dragonId)) {
                return true;
            }
        }


        for (ServerLevel level :
                originLevel.getServer().getAllLevels()) {

            for (var entity : level.getAllEntities()) {

                if (entity instanceof ItemEntity itemEntity
                        && containsDragonUuid(itemEntity.getItem(), dragonId)) {

                    return true;
                }
            }
        }


        return false;
    }
}