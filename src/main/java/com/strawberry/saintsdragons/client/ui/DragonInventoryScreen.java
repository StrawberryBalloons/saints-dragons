package com.strawberry.saintsdragons.client.ui;

import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.menu.DragonInventoryMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class DragonInventoryScreen extends AbstractContainerScreen<DragonInventoryMenu> {
    private static final int TEXTURE_WIDTH = 256;
    private static final int TEXTURE_HEIGHT = 256;
    private static final int CHEST_SLOTS_U = 0;
    private static final int CHEST_SLOTS_V = 166;
    private static final int CHEST_SLOT_U = 0;
    private static final int CHEST_SLOT_V = 220;
    private static final int SADDLE_SLOT_U = 18;
    private static final int SADDLE_SLOT_V = 220;
    private static final int PREVIEW_FRAME_X = 26;
    private static final int PREVIEW_FRAME_Y = 18;
    private static final int PREVIEW_FRAME_SIZE = 52;
    private static final int PREVIEW_OFFSET_X = 51;
    private static final int PREVIEW_OFFSET_Y = 60;
    private static final int PREVIEW_SCALE = 10;
    private static final int PREVIEW_MOUSE_Y_OFFSET = 24;

    private static final ResourceLocation TEXTURE =
            SaintsDragonsCommon.rl("textures/gui/dragon_inventory_gui.png");
    @Nullable
    private final LivingEntity dragon;

    public DragonInventoryScreen(DragonInventoryMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.inventoryLabelX = 8;
        this.inventoryLabelY = 72;
        Entity vehicle = inventory.player.getVehicle();
        this.dragon = vehicle instanceof LivingEntity living ? living : null;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        int x = this.leftPos;
        int y = this.topPos;
        guiGraphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight, TEXTURE_WIDTH, TEXTURE_HEIGHT);

        guiGraphics.blit(TEXTURE, x + 7, y + 17, SADDLE_SLOT_U, SADDLE_SLOT_V, 18, 18, TEXTURE_WIDTH, TEXTURE_HEIGHT);
        guiGraphics.blit(TEXTURE, x + 7, y + 39, CHEST_SLOT_U, CHEST_SLOT_V, 18, 18, TEXTURE_WIDTH, TEXTURE_HEIGHT);
        if (this.menu.hasChestInstalled()) {
            guiGraphics.blit(TEXTURE, x + 79, y + 17, CHEST_SLOTS_U, CHEST_SLOTS_V,
                    this.menu.getChestColumns() * 18, 54, TEXTURE_WIDTH, TEXTURE_HEIGHT);
        }

        if (this.dragon != null) {
            int renderX = x + PREVIEW_OFFSET_X;
            int renderY = y + PREVIEW_OFFSET_Y;
            guiGraphics.enableScissor(
                    x + PREVIEW_FRAME_X,
                    y + PREVIEW_FRAME_Y,
                    x + PREVIEW_FRAME_X + PREVIEW_FRAME_SIZE,
                    y + PREVIEW_FRAME_Y + PREVIEW_FRAME_SIZE
            );
            renderEntityInInventoryFollowsMouse(
                    guiGraphics,
                    renderX,
                    renderY,
                    PREVIEW_SCALE,
                    (float) renderX - mouseX,
                    (float) (renderY - PREVIEW_MOUSE_Y_OFFSET) - mouseY,
                    this.dragon
            );
            guiGraphics.disableScissor();
        }
    }
    private static void renderEntityInInventoryFollowsMouse(
            GuiGraphics guiGraphics,
            int x,
            int y,
            int scale,
            float mouseX,
            float mouseY,
            LivingEntity entity
    ) {
        float yaw = (float) Math.atan(mouseX / 40.0F);
        float pitch = (float) Math.atan(mouseY / 40.0F);

        PoseStack poseStack = guiGraphics.pose();

        poseStack.pushPose();

        poseStack.translate(x, y, 50.0F);

        poseStack.scale(scale, scale, -scale);

        Quaternionf rotation = new Quaternionf()
                .rotateZ((float) Math.PI);

        Quaternionf cameraRotation = new Quaternionf()
                .rotateX(pitch * 20.0F * ((float) Math.PI / 180F));

        rotation.mul(cameraRotation);

        float oldBodyRot = entity.yBodyRot;
        float oldYRot = entity.getYRot();
        float oldXRot = entity.getXRot();
        float oldHeadRotO = entity.yHeadRotO;
        float oldHeadRot = entity.yHeadRot;

        entity.yBodyRot = 180.0F + yaw * 20.0F;
        entity.setYRot(180.0F + yaw * 40.0F);
        entity.setXRot(-pitch * 20.0F);
        entity.yHeadRot = entity.getYRot();
        entity.yHeadRotO = entity.getYRot();

        Vector3f translate = new Vector3f(
                0.0F,
                entity.getBbHeight() / 2.0F,
                0.0F
        );

        poseStack.translate(
                translate.x(),
                translate.y(),
                translate.z()
        );

        poseStack.mulPose(rotation);

        Lighting.setupForEntityInInventory();

        EntityRenderDispatcher dispatcher =
                Minecraft.getInstance().getEntityRenderDispatcher();

        dispatcher.setRenderShadow(false);

        RenderSystem.runAsFancy(() ->
                dispatcher.render(
                        entity,
                        0,
                        0,
                        0,
                        0,
                        1,
                        poseStack,
                        guiGraphics.bufferSource(),
                        15728880
                )
        );

        guiGraphics.flush();

        dispatcher.setRenderShadow(true);

        entity.yBodyRot = oldBodyRot;
        entity.setYRot(oldYRot);
        entity.setXRot(oldXRot);
        entity.yHeadRotO = oldHeadRotO;
        entity.yHeadRot = oldHeadRot;

        Lighting.setupFor3DItems();

        poseStack.popPose();
    }
    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
