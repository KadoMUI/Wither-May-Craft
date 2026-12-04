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

public class StopEffect
extends MobEffect {
    public StopEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public boolean m_6584_(int duration, int lv) {
        return true;
    }

    public void m_6742_(LivingEntity owner, int lv) {
        owner.m_20256_(Vec3.f_82478_);
        owner.m_6034_(owner.f_19790_, owner.f_19791_, owner.f_19792_);
        owner.m_7910_(0.0f);
    }
}

