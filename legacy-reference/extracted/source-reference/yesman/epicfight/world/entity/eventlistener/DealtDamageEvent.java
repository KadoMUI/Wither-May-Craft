/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.entity.eventlistener.PlayerEvent
 */
package yesman.epicfight.world.entity.eventlistener;

import net.minecraft.world.entity.LivingEntity;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;

public class DealtDamageEvent
extends PlayerEvent<ServerPlayerPatch> {
    private float attackDamage;
    private LivingEntity target;
    private EpicFightDamageSource damageSource;

    public DealtDamageEvent(ServerPlayerPatch playerpatch, LivingEntity target, EpicFightDamageSource source, float damage) {
        super((PlayerPatch)playerpatch, false);
        this.target = target;
        this.damageSource = source;
        this.attackDamage = damage;
    }

    public LivingEntity getTarget() {
        return this.target;
    }

    public EpicFightDamageSource getDamageSource() {
        return this.damageSource;
    }

    public void setAttackDamage(float damage) {
        this.attackDamage = damage;
    }

    public float getAttackDamage() {
        return this.attackDamage;
    }
}
