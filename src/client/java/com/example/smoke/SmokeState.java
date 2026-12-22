package com.example.smoke;

import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;

public class SmokeState {
    public static int puffTicks = 0;
    public static int totalPuffs = 0;

    public static void startPuff() {
        puffTicks = 40;
        totalPuffs++;
    }

    public static void tick(Minecraft client) {
        if (puffTicks <= 0 || client.level == null) return;
        puffTicks--;
        if (puffTicks % 4 != 0) return;

        // дым виден только на твоём клиенте
        Vec3 look = client.player.getLookAngle();
        Vec3 mouth = client.player.getEyePosition().add(look.scale(0.6));
        client.level.addParticle(ParticleTypes.SMOKE,
                mouth.x, mouth.y - 0.2, mouth.z,
                look.x * 0.03, 0.02, look.z * 0.03);
    }
}
