package com.strawberry.saintsdragons.client.model.otheranimals;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.entity.otheranimals.Moop;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class MoopModel extends DefaultedEntityGeoModel<Moop> {
    public MoopModel() {
        super(SaintsDragonsCommon.rl("moop"));
    }
}
