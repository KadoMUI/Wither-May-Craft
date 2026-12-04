/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.damagesource.IndirectEntityDamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.phys.Vec3
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.gameasset.Animations
 *  yesman.epicfight.world.damagesource.DamageSourceElements
 *  yesman.epicfight.world.damagesource.StunType
 */
package yesman.epicfight.world.damagesource;

import net.minecraft.world.damagesource.IndirectEntityDamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.damagesource.DamageSourceElements;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;

public class IndirectEpicFightDamageSource
extends IndirectEntityDamageSource
implements EpicFightDamageSource {
    private DamageSourceElements damageSourceElements = new DamageSourceElements();
    private Vec3 projectileInitialPosition;

    public IndirectEpicFightDamageSource(String damageTypeIn, Entity owner, Entity projectile, StunType stunType) {
        super(damageTypeIn, projectile, owner);
        this.damageSourceElements.stunType = stunType;
    }

    @Override
    public EpicFightDamageSource setInitialPosition(Vec3 initialPosition) {
        this.projectileInitialPosition = initialPosition;
        return this;
    }

    public Vec3 m_7270_() {
        return this.projectileInitialPosition != null ? this.projectileInitialPosition : super.m_7270_();
    }

    @Override
    public Vec3 getInitialPosition() {
        return this.projectileInitialPosition;
    }

    @Override
    public boolean isBasicAttack() {
        return false;
    }

    @Override
    public StaticAnimation getAnimation() {
        return Animations.DUMMY_ANIMATION;
    }

    @Override
    public DamageSourceElements getDamageSourceElements() {
        return this.damageSourceElements;
    }
}
