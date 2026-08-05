package com.strawberry.saintsdragons.client.model.mossback;

import com.strawberry.saintsdragons.common.SaintsDragonsCommon;
import com.strawberry.saintsdragons.server.entity.dragons.Mossback;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class MossbackModel extends DefaultedEntityGeoModel<Mossback> {
    public MossbackModel() {
        super(SaintsDragonsCommon.rl("mossback"));
    }
}
