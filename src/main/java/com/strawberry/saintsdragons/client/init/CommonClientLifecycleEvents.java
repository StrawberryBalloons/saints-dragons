package com.strawberry.saintsdragons.client.init;

import com.strawberry.saintsdragons.client.camera.ClientCameraImpulse;
import com.strawberry.saintsdragons.client.camera.BloodTempestKatanaVisuals;
import com.strawberry.saintsdragons.client.camera.DragonRideCameraTuning;
import com.strawberry.saintsdragons.client.camera.DragonlordFlightVisuals;
import com.strawberry.saintsdragons.client.camera.DragonlordFlightBoostController;
import com.strawberry.saintsdragons.client.input.DragonlordDoubleJumpInput;
import com.strawberry.saintsdragons.client.renderer.vfx.BloodTempestAfterimageTrail;
import com.strawberry.saintsdragons.client.renderer.vfx.BloodTempestSonicRingTrail;
import com.strawberry.saintsdragons.client.sound.DragonDiveSoundController;
import com.strawberry.saintsdragons.client.sound.DraconicCrucibleSmeltingSoundController;
import com.strawberry.saintsdragons.client.sound.SwarmBattleMusicController;
import com.strawberry.saintsdragons.client.sound.ignivorus.IgnivorusFireBreathSoundController;
import com.strawberry.saintsdragons.client.sound.raevyx.RaevyxDiveSoundController;
import com.strawberry.saintsdragons.client.sound.raevyx.RaevyxLightningBeamSoundController;
import com.strawberry.saintsdragons.client.sound.volitans.VolitansBreathSoundController;
import com.strawberry.saintsdragons.client.sound.volitans.VolitansBurrowSoundController;
import com.strawberry.saintsdragons.client.ui.SwarmWaveBarOverlay;
import com.strawberry.saintsdragons.client.ui.dialogue.IvyDialogueResumeQueue;
import com.strawberry.saintsdragons.sound.client.DragonSoundRuntime;
import net.minecraft.client.Minecraft;

public final class CommonClientLifecycleEvents {
    private CommonClientLifecycleEvents() {
    }

    public static void bootstrap() {
        DragonRideCameraTuning.bootstrap();
    }

    public static void onEndClientTick(Minecraft minecraft) {
        DragonSoundRuntime.tick(minecraft);
        SwarmBattleMusicController.tick(minecraft);
        SwarmWaveBarOverlay.tick();
        DragonDiveSoundController.tick(minecraft);
        DraconicCrucibleSmeltingSoundController.tick(minecraft);
        RaevyxDiveSoundController.tick(minecraft);
        RaevyxLightningBeamSoundController.tick(minecraft);
        IgnivorusFireBreathSoundController.tick(minecraft);
        VolitansBreathSoundController.tick(minecraft);
        VolitansBurrowSoundController.tick(minecraft);
        IvyDialogueResumeQueue.tick(minecraft);
        DragonlordDoubleJumpInput.clientTick(minecraft);
        BloodTempestAfterimageTrail.tick(minecraft);
        BloodTempestSonicRingTrail.tick(minecraft);
        BloodTempestKatanaVisuals.tick(minecraft);
        DragonlordFlightBoostController.tick(minecraft);
        DragonlordFlightVisuals.tick(minecraft);
        ClientCameraImpulse.tick(minecraft);
    }
}
