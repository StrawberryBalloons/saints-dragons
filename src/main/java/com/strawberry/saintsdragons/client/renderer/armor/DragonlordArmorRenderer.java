package com.strawberry.saintsdragons.client.renderer.armor;

import com.strawberry.saintsdragons.client.model.armor.DragonlordArmorModel;
import com.strawberry.saintsdragons.common.item.DragonlordArmorItem;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class DragonlordArmorRenderer extends GeoArmorRenderer<DragonlordArmorItem> {
    public DragonlordArmorRenderer() {
        super(new DragonlordArmorModel());
    }

    @Override
    public @Nullable GeoBone getHeadBone(GeoModel<DragonlordArmorItem> model) {
        return getGeoModel().getBone("armorHead").orElse(null);
    }
}
