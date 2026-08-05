package com.strawberry.saintsdragons.client.renderer.layer.atroxiia;

import com.strawberry.saintsdragons.client.renderer.layer.NightEmissiveLayer;
import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.entity.dragons.atroxiia.Atroxiia;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.renderer.GeoRenderer;

public class AtroxiiaNightEmissiveLayer extends NightEmissiveLayer<Atroxiia> {
    private static final ResourceLocation EMISSIVE_TEXTURE =
            SaintsDragonsCommon.rl("textures/entity/atroxiia/atroxiia_emissive.png");

    public AtroxiiaNightEmissiveLayer(GeoRenderer<Atroxiia> renderer) {
        super(renderer);
    }

    @Override
    protected ResourceLocation getEmissiveTexture(Atroxiia animatable) {
        return EMISSIVE_TEXTURE;
    }
}
