package com.strawberry.saintsdragons.client.renderer.armor;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class DragonlordArmorRenderProvider {
    private static DragonlordArmorRenderer renderer;

    private DragonlordArmorRenderProvider() {
    }

    public static Object getHumanoidArmorModel(Object entity, Object stack, Object slot, Object original) {
        DragonlordArmorRenderer armorRenderer = renderer();

        Minecraft mc = Minecraft.getInstance();
        MultiBufferSource bufferSource = mc.renderBuffers().bufferSource();

        armorRenderer.prepForRender(
                (LivingEntity) entity,
                (ItemStack) stack,
                (EquipmentSlot) slot,
                (HumanoidModel<?>) original,
                bufferSource,
                mc.getTimer().getGameTimeDeltaPartialTick(true),
                0,
                0,
                0,
                0
        );

        return armorRenderer;
    }

    private static DragonlordArmorRenderer renderer() {
        if (renderer == null) {
            renderer = new DragonlordArmorRenderer();
        }

        return renderer;
    }
}