package com.strawberry.saintsdragons.client.renderer.otheranimals;

import com.strawberry.saintsdragons.client.model.otheranimals.MoopModel;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.entity.otheranimals.Moop;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class MoopRenderer extends GeoEntityRenderer<Moop> {
    public MoopRenderer(EntityRendererProvider.Context context) {
        super(context, new MoopModel());
        this.shadowRadius = 0.25F;
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(@NotNull Moop entity) {
        return SaintsDragonsCommon.rl("textures/entity/moop.png");
    }
}
