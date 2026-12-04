/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundGameEventPacket
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.AbstractArrow
 *  net.minecraft.world.entity.projectile.Arrow
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.Vec3
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.EntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 */
package com.dfdyz.epicacg.world.entity.projectile;

import com.dfdyz.epicacg.registry.Entities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.EntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

public class GenShinArrow
extends Arrow {
    private float dmg = 1.0f;

    public GenShinArrow(Level level) {
        super((EntityType)Entities.GENSHIN_ARROW.get(), level);
    }

    public GenShinArrow(Level level, Entity owner) {
        super((EntityType)Entities.GENSHIN_ARROW.get(), level);
        this.m_5602_(owner);
    }

    public GenShinArrow(Level level, double x, double y, double z) {
        super(level, x, y, z);
    }

    public GenShinArrow(EntityType<GenShinArrow> type, Level level) {
        super((EntityType)Entities.GENSHIN_ARROW.get(), level);
    }

    public void setDmg(float dmg) {
        this.dmg = dmg;
    }

    protected void m_5790_(EntityHitResult entityHitResult) {
        Entity entity1;
        Entity entity = entityHitResult.m_82443_();
        float f = (float)this.m_20184_().m_82553_();
        int i = Mth.m_14165_((double)Mth.m_14008_((double)((double)f * this.m_36789_()), (double)0.0, (double)2.147483647E9));
        if (this.m_36792_()) {
            long j = this.f_19796_.nextInt(i / 2 + 2);
            i = (int)Math.min(j + (long)i, Integer.MAX_VALUE);
        }
        DamageSource damagesource = (entity1 = this.m_37282_()) == null ? DamageSource.m_19346_((AbstractArrow)this, (Entity)this) : DamageSource.m_19346_((AbstractArrow)this, (Entity)entity1);
        boolean flag = entity.m_6095_() == EntityType.f_20566_;
        int k = entity.m_20094_();
        if (this.m_6060_() && !flag) {
            entity.m_20254_(5);
        }
        entity.f_19802_ = 0;
        if (entity.m_6469_(damagesource, this.dmg)) {
            entity.m_20331_(false);
            if (flag) {
                return;
            }
            if (entity instanceof LivingEntity) {
                ServerPlayerPatch playerPatch;
                SkillContainer skill;
                EntityPatch entityPatch;
                Vec3 vec3;
                LivingEntity livingentity = (LivingEntity)entity;
                if (!this.f_19853_.f_46443_ && this.m_36796_() <= 0) {
                    livingentity.m_21317_(livingentity.m_21234_() + 1);
                }
                if (this.m_150123_() > 0 && (vec3 = this.m_20184_().m_82542_(1.0, 0.0, 1.0).m_82541_().m_82490_((double)this.m_150123_() * 0.6)).m_82556_() > 0.0) {
                    livingentity.m_5997_(vec3.f_82479_, 0.1, vec3.f_82481_);
                }
                if (entity1 == null) {
                    return;
                }
                if (!this.f_19853_.f_46443_ && entity1 instanceof LivingEntity) {
                    EnchantmentHelper.m_44823_((LivingEntity)livingentity, (Entity)entity1);
                    EnchantmentHelper.m_44896_((LivingEntity)((LivingEntity)entity1), (Entity)livingentity);
                }
                this.m_7761_(livingentity);
                if (entity1 != null && livingentity != entity1 && livingentity instanceof Player && entity1 instanceof ServerPlayer && !this.m_20067_()) {
                    ((ServerPlayer)entity1).f_8906_.m_141995_((Packet)new ClientboundGameEventPacket(ClientboundGameEventPacket.f_132159_, 0.0f));
                }
                if ((entityPatch = (EntityPatch)entity1.getCapability(EpicFightCapabilities.CAPABILITY_ENTITY).orElse(null)) instanceof ServerPlayerPatch && (skill = (playerPatch = (ServerPlayerPatch)entityPatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE)) != null) {
                    skill.getSkill().setConsumptionSynchronize(playerPatch, skill.getResource() + 3.0f);
                }
            }
        }
        this.m_5496_(SoundEvents.f_11685_, 1.0f, 1.2f / (this.f_19796_.nextFloat() * 0.2f + 0.9f));
        this.m_146870_();
    }

    public void m_7380_(CompoundTag compoundTag) {
        super.m_7380_(compoundTag);
        compoundTag.m_128350_("Dmg", this.dmg);
    }

    public void m_7378_(CompoundTag compoundTag) {
        super.m_7378_(compoundTag);
        this.dmg = compoundTag.m_128457_("Dmg");
    }
}

