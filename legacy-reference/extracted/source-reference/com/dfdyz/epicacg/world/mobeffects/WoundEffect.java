/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectCategory
 *  net.minecraft.world.entity.LivingEntity
 */
package com.dfdyz.epicacg.world.mobeffects;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class WoundEffect
extends MobEffect {
    public WoundEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    public boolean m_6584_(int duration, int lv) {
        return duration <= 1;
    }

    public void m_6742_(LivingEntity owner, int lv) {
        float dmg = Math.max(owner.m_21233_() * 0.05f, (float)lv / 10.0f);
        System.out.println(owner.m_21233_() * 0.05f + ", " + (float)lv / 10.0f);
        owner.m_6469_(DamageSource.f_19318_, dmg += 0.4f * (owner.m_21233_() - owner.m_21223_()));
    }
}

