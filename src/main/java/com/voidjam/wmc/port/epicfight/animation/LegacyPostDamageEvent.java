package com.voidjam.wmc.port.epicfight.animation;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.LogicalSide;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.entity.eventlistener.AbstractPlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener.EventType;

/** Old post-hit callback, emitted after attack() returns, as in EF 18.5.26. */
public final class LegacyPostDamageEvent extends AbstractPlayerEvent<ServerPlayerPatch> {
    public static final EventType<LegacyPostDamageEvent> TYPE = new EventType<>(LogicalSide.SERVER);
    private final LivingEntity target;
    private final EpicFightDamageSource damageSource;
    private float attackDamage;

    public LegacyPostDamageEvent(ServerPlayerPatch patch, LivingEntity target, EpicFightDamageSource source, float damage) {
        super(patch, false);
        this.target = target;
        this.damageSource = source;
        this.attackDamage = damage;
    }

    public LivingEntity getTarget() { return target; }
    public EpicFightDamageSource getDamageSource() { return damageSource; }
    public float getAttackDamage() { return attackDamage; }
    public void setAttackDamage(float damage) { attackDamage = damage; }
}
