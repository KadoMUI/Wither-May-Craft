/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.math.Vector3d
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 */
package com.dfdyz.epicacg.utils;

import com.mojang.math.Vector3d;
import java.util.Random;
import java.util.function.BiFunction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;

public class MyHitParticleType {
    public static final BiFunction<Entity, Entity, Vector3d> Atker2Tar = (target, attacker) -> {
        double z;
        double y;
        EntityDimensions size = target.m_6972_(target.m_20089_());
        Random random = new Random();
        double x = target.m_20185_() - attacker.m_20165_(0.5);
        double l = Math.pow(x * x + (y = target.m_20186_() + (double)size.f_20377_ * 0.5 - attacker.m_20227_(0.5)) * y + (z = target.m_20189_() - attacker.m_20246_(0.5)) * z, 0.5);
        if (l > 0.0) {
            x /= l / 5.0;
            y /= l / 5.0;
            z /= l / 5.0;
        }
        if ((l = Math.pow((x += random.nextDouble()) * x + (y += random.nextDouble()) * y + (z += random.nextDouble()) * z, 0.5)) > 0.0) {
            x /= l / 5.0;
            y /= l / 5.0;
            z /= l / 5.0;
        }
        return new Vector3d(x, y, z);
    };
}

