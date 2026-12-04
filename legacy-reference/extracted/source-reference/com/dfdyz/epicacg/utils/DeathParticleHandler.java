/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.world.phys.Vec3
 */
package com.dfdyz.epicacg.utils;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.world.phys.Vec3;

public class DeathParticleHandler {
    public static DeathParticleConfig config = new DeathParticleConfig();
    public static final Map<Integer, ParticleTransformed> TransformPool = Maps.newHashMap();

    public static class DeathParticleConfig {
        public Map<String, ParticleTransform> custom = Maps.newHashMap();
        public float default_density = 5.0f;

        public void clear() {
            this.custom.clear();
        }
    }

    public static class ParticleTransform {
        public final Vec3 minV;
        public final Vec3 maxV;
        public final Vec3 offset;
        public final Vec3 rot;
        public final int type;
        public final float density;

        public ParticleTransform(Vec3 center, Vec3 minV, Vec3 maxV, Vec3 rotation, float density, int type) {
            this.minV = minV;
            this.maxV = maxV;
            this.offset = center;
            this.rot = rotation;
            this.type = type;
            this.density = density;
        }

        public ParticleTransform(int type) {
            this(Vec3.f_82478_, Vec3.f_82478_, Vec3.f_82478_, Vec3.f_82478_, 5.0f, type);
        }

        public ParticleTransform(float x, float y, float z, float mx, float my, float mz, float Mx, float My, float Mz, float rx, float ry, float rz, int type) {
            this(new Vec3((double)x, (double)y, (double)z), new Vec3((double)mx, (double)my, (double)mz), new Vec3((double)Mx, (double)My, (double)Mz), new Vec3((double)rx, (double)ry, (double)rz), 5.0f, type);
        }
    }

    public static class ParticleTransformed {
        public final Vec3 minV;
        public final Vec3 maxV;
        public final Vec3 rot;
        public final Vec3 offset;
        public final float density;
        private boolean handled = false;

        public ParticleTransformed(Vec3 offset, Vec3 minV, Vec3 maxV, Vec3 rotation, float density) {
            this.minV = minV;
            this.maxV = maxV;
            this.offset = offset;
            this.rot = rotation;
            this.density = density;
        }

        public ParticleTransformed(float x, float y, float z, float mx, float my, float mz, float Mx, float My, float Mz, float rx, float ry, float rz, float density) {
            this(new Vec3((double)x, (double)y, (double)z), new Vec3((double)mx, (double)my, (double)mz), new Vec3((double)Mx, (double)My, (double)Mz), new Vec3((double)rx, (double)ry, (double)rz), density);
        }

        public void setHandled() {
            this.handled = true;
        }

        public boolean isHandled() {
            return this.handled;
        }
    }
}

