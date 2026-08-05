package com.strawberry.saintsdragons.client.renderer.layer.cindervane;

import com.strawberry.saintsdragons.client.renderer.layer.NightEmissiveLayer;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.entity.dragons.cindervane.Cindervane;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoRenderer;

public class CindervaneNightEmissiveLayer extends NightEmissiveLayer<Cindervane> {
    private static final ResourceLocation EMISSIVE_TEXTURE =
            SaintsDragonsCommon.rl("textures/entity/cindervane/cindervane_emissive.png");

    public CindervaneNightEmissiveLayer(GeoRenderer<Cindervane> renderer) {
        super(renderer);
    }

    @Override
    protected ResourceLocation getEmissiveTexture(Cindervane animatable) {
        return EMISSIVE_TEXTURE;
    }
}
