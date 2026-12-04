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
 *  net.minecraft.world.entity.decoration.ArmorStand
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
 *  yesman.epicfight.api.utils.math.MathUtils
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.HurtableEntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.damagesource.IndirectEpicFightDamageSource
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
import net.minecraft.world.entity.decoration.ArmorStand;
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
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.HurtableEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.IndirectEpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.entity.eventlistener.DealtDamageEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class AntitheusDarkness
extends AbstractHurtingProjectile {
    public AntitheusDarkness(EntityType<? extends AntitheusDarkness> p_37598_, Level p_37599_) {
        super(p_37598_, p_37599_);
    }

    public AntitheusDarkness(Level p_37609_, LivingEntity p_37610_, double p_37611_, double p_37612_, double p_37613_) {
        super((EntityType)WOMEntities.ANTITHEUS_DARKNESS.get(), p_37610_, p_37611_, p_37612_, p_37613_, p_37609_);
    }

    public boolean m_6060_() {
        return false;
    }

    public void m_8119_() {
        Entity entity = this.m_37282_();
        if (this.f_19853_.f_46443_ || (entity == null || !entity.m_146910_()) && this.f_19853_.m_46805_(this.m_142538_())) {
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
            int numberOf = 5;
            float partialScale = 1.0f / (float)(numberOf - 1);
            float interpolation = 0.0f;
            for (int i = 0; i < numberOf; ++i) {
                float x = (float)this.f_19790_;
                float y = (float)this.f_19791_;
                float z = (float)this.f_19792_;
                MathUtils.lerpBetween((float)x, (float)((float)d0), (float)interpolation);
                MathUtils.lerpBetween((float)y, (float)((float)d1), (float)interpolation);
                MathUtils.lerpBetween((float)z, (float)((float)d2), (float)interpolation);
                this.f_19853_.m_7106_(this.m_5967_(), d0 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), d1 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), d2 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), (double)((new Random().nextFloat() - 0.5f) * 0.17f), (double)((new Random().nextFloat() - 0.5f) * 0.17f - 0.05f), (double)((new Random().nextFloat() - 0.5f) * 0.17f));
                this.f_19853_.m_7106_(this.m_5967_(), d0, d1, d2, 0.0, (double)-0.05f, 0.0);
                interpolation += partialScale;
            }
            d0 = this.m_20185_() + vec3.f_82479_;
            d1 = this.m_20186_() + vec3.f_82480_;
            d2 = this.m_20189_() + vec3.f_82481_;
            this.m_6034_(d0, d1, d2);
            if (this.f_19797_ > 60 || this.m_146899_()) {
                this.m_146870_();
            }
        } else {
            this.m_146870_();
        }
    }

    protected float m_6884_() {
        return 0.98f;
    }

    protected void m_5790_(EntityHitResult p_37626_) {
        super.m_5790_(p_37626_);
        if (!this.f_19853_.f_46443_) {
            Entity entity = p_37626_.m_82443_();
            Entity entity1 = this.m_37282_();
            if (entity1 instanceof LivingEntity) {
                LivingEntity livingentity = (LivingEntity)entity1;
                IndirectEpicFightDamageSource damage = (IndirectEpicFightDamageSource)new IndirectEpicFightDamageSource("demon_fee", entity1, (Entity)this, StunType.LONG).setImpact(2.0f);
                int prevInvulTime = entity.f_19802_;
                entity.f_19802_ = 0;
                float entity1damage = 4.0f;
                float enchantmentDamage = 0.0f;
                if (entity instanceof LivingEntity) {
                    ((ServerLevel)this.f_19853_).m_6263_(null, livingentity.m_20185_(), livingentity.m_20186_(), livingentity.m_20189_(), SoundEvents.f_12554_, this.m_5720_(), 0.4f, 2.0f);
                    enchantmentDamage = EnchantmentHelper.m_44833_((ItemStack)livingentity.m_21120_(InteractionHand.MAIN_HAND), (MobType)((LivingEntity)entity).m_6336_());
                    entity1damage += enchantmentDamage;
                }
                boolean flag = entity.m_6469_((DamageSource)damage, entity1damage * (float)(1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)livingentity) / 3));
                HurtableEntityPatch hitHurtableEntityPatch = (HurtableEntityPatch)EpicFightCapabilities.getEntityPatch((Entity)entity, HurtableEntityPatch.class);
                if (hitHurtableEntityPatch != null) {
                    hitHurtableEntityPatch.knockBackEntity(livingentity.m_20318_(1.0f), 0.5f);
                }
                if (enchantmentDamage != 0.0f) {
                    ((ServerLevel)this.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123808_, this.m_20185_(), this.m_20186_(), this.m_20189_(), 20, 0.0, 0.0, 0.0, 0.5);
                }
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
                if (entity instanceof LivingEntity && !((LivingEntity)entity).m_21224_() && !(entity instanceof ArmorStand)) {
                    livingentity.m_21335_(entity);
                    livingentity.m_20049_("antitheus_pull:" + entity.m_142049_());
                }
            } else {
                boolean bl = entity.m_6469_(DamageSource.f_19319_, 4.0f);
            }
        }
    }

    protected ParticleOptions m_5967_() {
        return ParticleTypes.f_123755_;
    }

    protected void m_6532_(HitResult hitResult) {
        super.m_6532_(hitResult);
        if (!this.f_19853_.f_46443_) {
            ((ServerLevel)this.f_19853_).m_8767_((ParticleOptions)((SimpleParticleType)WOMParticles.ANTITHEUS_PUNCH.get()), this.m_20185_(), this.m_20186_(), this.m_20189_(), 1, 0.0, 0.0, 0.0, 0.0);
            ((ServerLevel)this.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123755_, this.m_20185_(), this.m_20186_(), this.m_20189_(), 20, 0.0, 0.0, 0.0, (double)0.1f);
            ((ServerLevel)this.f_19853_).m_6263_(null, this.m_20185_(), this.m_20186_(), this.m_20189_(), SoundEvents.f_12555_, this.m_5720_(), 0.8f, 1.0f);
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

