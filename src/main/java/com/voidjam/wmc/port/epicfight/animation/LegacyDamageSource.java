package com.voidjam.wmc.port.epicfight.animation;

import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;
import yesman.epicfight.world.damagesource.StunType;

/** Preserves old resolved-impact assignment while forwarding current damage metadata. */
public final class LegacyDamageSource extends EpicFightDamageSource {
    private final EpicFightDamageSource delegate;
    private Float resolvedImpact;

    public LegacyDamageSource(EpicFightDamageSource delegate) {
        super(delegate);
        this.delegate = delegate;
    }

    public float getImpact() { return calculateImpact(); }
    public LegacyDamageSource setImpact(float impact) { this.resolvedImpact = impact; return this; }

    @Override public float calculateImpact() {
        return resolvedImpact == null ? delegate.calculateImpact() : resolvedImpact;
    }
    @Override public EpicFightDamageSource attachImpactModifier(ValueModifier modifier) {
        if (resolvedImpact == null) delegate.attachImpactModifier(modifier);
        else resolvedImpact = ValueModifier.calculator().attach(modifier).getResult(resolvedImpact);
        return this;
    }
    @Override public EpicFightDamageSource attachDamageModifier(ValueModifier modifier) { delegate.attachDamageModifier(modifier); return this; }
    @Override public EpicFightDamageSource attachArmorNegationModifier(ValueModifier modifier) { delegate.attachArmorNegationModifier(modifier); return this; }
    @Override public EpicFightDamageSource addExtraDamage(ExtraDamageInstance damage) { delegate.addExtraDamage(damage); return this; }
    @Override public EpicFightDamageSource setUsedItem(ItemStack item) { delegate.setUsedItem(item); return this; }
    @Override public ItemStack getUsedItem() { return delegate.getUsedItem(); }
    @Override public EpicFightDamageSource setStunType(StunType type) { delegate.setStunType(type); return this; }
    @Override public StunType getStunType() { return delegate.getStunType(); }
    @Override public EpicFightDamageSource setBaseArmorNegation(float value) { delegate.setBaseArmorNegation(value); return this; }
    @Override public float getBaseArmorNegation() { return delegate.getBaseArmorNegation(); }
    @Override public EpicFightDamageSource setBaseImpact(float value) { delegate.setBaseImpact(value); return this; }
    @Override public float getBaseImpact() { return delegate.getBaseImpact(); }
    @Override public EpicFightDamageSource setInitialPosition(Vec3 position) { delegate.setInitialPosition(position); return this; }
    @Override public Vec3 getInitialPosition() { return delegate.getInitialPosition(); }
    @Override public EpicFightDamageSource setBasicAttack(boolean basic) { delegate.setBasicAttack(basic); return this; }
    @Override public boolean isBasicAttack() { return delegate.isBasicAttack(); }
    @Override public EpicFightDamageSource setAnimation(AnimationAccessor<? extends StaticAnimation> animation) { delegate.setAnimation(animation); return this; }
    @Override public AnimationAccessor<? extends StaticAnimation> getAnimation() { return delegate.getAnimation(); }
    @Override public float calculateDamageAgainst(Entity owner, LivingEntity target, float damage) { return delegate.calculateDamageAgainst(owner, target, damage); }
    @Override public float calculateArmorNegation() { return delegate.calculateArmorNegation(); }
    @Override public boolean is(TagKey<DamageType> type) { return delegate.is(type); }
    @Override public EpicFightDamageSource addRuntimeTag(TagKey<DamageType> type) { delegate.addRuntimeTag(type); return this; }
    @Override public EpicFightDamageSource setExecute() { delegate.setExecute(); return this; }
}
