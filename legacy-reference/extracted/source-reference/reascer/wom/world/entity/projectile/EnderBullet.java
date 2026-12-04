/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MobType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.AbstractHurtingProjectile
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.ForgeEventFactory
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.damagesource.IndirectEpicFightDamageSource
 *  yesman.epicfight.world.damagesource.SourceTag
 *  yesman.epicfight.world.damagesource.SourceTags
 *  yesman.epicfight.world.damagesource.StunType
 *  yesman.epicfight.world.entity.eventlistener.DealtDamageEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 */
package reascer.wom.world.entity.projectile;

import java.util.Random;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import reascer.wom.particle.WOMParticles;
import reascer.wom.world.entity.projectile.WOMEntities;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.IndirectEpicFightDamageSource;
import yesman.epicfight.world.damagesource.SourceTag;
import yesman.epicfight.world.damagesource.SourceTags;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.entity.eventlistener.DealtDamageEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class EnderBullet
extends AbstractHurtingProjectile {
    public EnderBullet(EntityType<? extends EnderBullet> p_37598_, Level p_37599_) {
        super(p_37598_, p_37599_);
    }

    public EnderBullet(Level p_37609_, LivingEntity p_37610_, double p_37611_, double p_37612_, double p_37613_) {
        super((EntityType)WOMEntities.ENDERBLAST.get(), p_37610_, p_37611_, p_37612_, p_37613_, p_37609_);
    }

    public boolean m_6060_() {
        return false;
    }

    public void m_8119_() {
        Entity entity = this.m_37282_();
        if (this.f_19853_.f_46443_ || entity == null || !entity.m_146910_()) {
            HitResult hitresult;
            if (this.m_5931_()) {
                this.m_20254_(1);
            }
            if ((hitresult = ProjectileUtil.m_37294_((Entity)this, x$0 -> this.m_5603_((Entity)x$0))).m_6662_() != HitResult.Type.MISS && !ForgeEventFactory.onProjectileImpact((Projectile)this, (HitResult)hitresult)) {
                this.m_6532_(hitresult);
            }
            this.m_20101_();
            Vec3 vec3 = this.m_20184_();
            double d0 = this.m_20185_() + vec3.f_82479_;
            double d1 = this.m_20186_() + vec3.f_82480_;
            double d2 = this.m_20189_() + vec3.f_82481_;
            ProjectileUtil.m_37284_((Entity)this, (float)1.0f);
            float f = this.m_6884_();
            if (this.m_20069_()) {
                for (int i = 0; i < 4; ++i) {
                    this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123795_, d0 - vec3.f_82479_ * 0.25, d1 - vec3.f_82480_ * 0.25, d2 - vec3.f_82481_ * 0.25, vec3.f_82479_, vec3.f_82480_, vec3.f_82481_);
                }
                f = 0.8f;
            }
            this.m_20256_(vec3.m_82520_(this.f_36813_, this.f_36814_, this.f_36815_).m_82490_((double)f));
            this.f_19853_.m_7106_(this.m_5967_(), d0 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), d1 + (double)((new Random().nextFloat() - 0.5f) * 0.17f), d2 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), 0.0, 0.0, 0.0);
            this.m_6034_(d0, d1, d2);
            if (Math.abs(this.m_20184_().f_82479_) + Math.abs(this.m_20184_().f_82480_) + Math.abs(this.m_20184_().f_82481_) > 100.0 || Math.abs(this.m_20184_().f_82479_) + Math.abs(this.m_20184_().f_82480_) + Math.abs(this.m_20184_().f_82481_) < 1.0) {
                this.m_146870_();
            }
        } else {
            this.m_146870_();
        }
    }

    protected float m_6884_() {
        return 1.5f;
    }

    protected void m_5790_(EntityHitResult p_37626_) {
        super.m_5790_(p_37626_);
        if (!this.f_19853_.f_46443_) {
            Entity entity = p_37626_.m_82443_();
            Entity entity1 = this.m_37282_();
            if (entity1 instanceof LivingEntity) {
                LivingEntity livingentity = (LivingEntity)entity1;
                IndirectEpicFightDamageSource damage = new IndirectEpicFightDamageSource("ender_bullet", entity1, (Entity)this, StunType.SHORT);
                damage.addTag((SourceTag)SourceTags.WEAPON_INNATE);
                int prevInvulTime = entity.f_19802_;
                entity.f_19802_ = 0;
                float entity1damage = 7.0f;
                float enchantmentDamage = 0.0f;
                if (entity instanceof LivingEntity) {
                    enchantmentDamage = EnchantmentHelper.m_44833_((ItemStack)livingentity.m_21120_(InteractionHand.MAIN_HAND), (MobType)((LivingEntity)entity).m_6336_());
                    entity1damage += enchantmentDamage;
                }
                boolean flag = entity.m_6469_((DamageSource)damage, entity1damage * (float)(1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)livingentity) / 4));
                if (enchantmentDamage != 0.0f) {
                    ((ServerLevel)this.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123808_, p_37626_.m_82450_().f_82479_, p_37626_.m_82450_().f_82480_, p_37626_.m_82450_().f_82481_, 20, 0.0, 0.0, 0.0, 0.5);
                }
                ((ServerLevel)this.f_19853_).m_6263_(null, entity1.m_20185_(), entity1.m_20186_(), entity1.m_20189_(), SoundEvents.f_11928_, this.m_5720_(), 0.7f, 0.5f);
                entity.f_19802_ = prevInvulTime;
                if (flag && entity1 instanceof Player) {
                    ServerPlayerPatch PlayerPatch2 = (ServerPlayerPatch)EpicFightCapabilities.getEntityPatch((Entity)entity1, ServerPlayerPatch.class);
                    if (entity instanceof LivingEntity) {
                        PlayerPatch2.getEventListener().triggerEvents(PlayerEventListener.EventType.DEALT_DAMAGE_EVENT_POST, (PlayerEvent)new DealtDamageEvent(PlayerPatch2, (LivingEntity)entity, (EpicFightDamageSource)damage, entity1damage * (float)(1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)livingentity) / 4)));
                    }
                    if (entity.m_6084_()) {
                        this.m_19970_(livingentity, entity);
                    }
                }
            } else {
                boolean bl = entity.m_6469_(DamageSource.f_19319_, 6.0f);
            }
        }
    }

    protected ParticleOptions m_5967_() {
        return ParticleTypes.f_123799_;
    }

    protected void m_6532_(HitResult hitResult) {
        super.m_6532_(hitResult);
        if (!this.f_19853_.f_46443_) {
            ((ServerLevel)this.f_19853_).m_8767_((ParticleOptions)((SimpleParticleType)WOMParticles.ENDERBLASTER_BULLET.get()), this.m_20185_(), this.m_20186_(), this.m_20189_(), 1, 0.0, 0.0, 0.0, 0.0);
            ((ServerLevel)this.f_19853_).m_6263_(null, hitResult.m_82450_().f_82479_, this.m_20186_(), hitResult.m_82450_().f_82481_, SoundEvents.f_11928_, this.m_5720_(), 0.8f, 0.5f);
            this.m_146870_();
        }
    }

    public boolean m_6087_() {
        return false;
    }

    public boolean m_6469_(DamageSource p_37616_, float p_37617_) {
        return false;
    }

    protected boolean m_5931_() {
        return false;
    }
}

