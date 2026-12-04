/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectCategory
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.phys.Vec3
 */
package com.dfdyz.epicacg.world.mobeffects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class NoGravity
extends MobEffect {
    public NoGravity(MobEffectCategory mobEffectCategory, int col) {
        super(mobEffectCategory, col);
    }

    public boolean m_6584_(int duration, int lv) {
        return true;
    }

    public void m_6742_(LivingEntity owner, int lv) {
        if (!owner.m_20068_()) {
            Vec3 v = owner.m_20184_();
            owner.m_20334_(v.f_82479_, v.f_82480_ + 0.08, v.f_82481_);
        }
    }
}

