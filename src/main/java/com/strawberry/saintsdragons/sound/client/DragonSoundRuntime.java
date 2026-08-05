package com.strawberry.saintsdragons.sound.client;

import com.strawberry.saintsdragons.client.sound.DragonMovingSoundController;
 import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import net.minecraft.client.Minecraft;

@OnlyIn(Dist.CLIENT)
public final class DragonSoundRuntime {
    private DragonSoundRuntime() {
    }

    public static void playMoving(int entityId, String soundId, float volume, float pitch, int durationTicks) {
        DragonMovingSoundController.play(entityId, soundId, volume, pitch, durationTicks);
    }

    public static void tick(Minecraft minecraft) {
        DragonMovingSoundController.tick(minecraft);
    }
}
