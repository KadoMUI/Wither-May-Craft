package com.voidjam.wmc.port.epicfight.projectile;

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
import com.voidjam.wmc.port.epicfight.LegacyParticles;
import com.voidjam.wmc.port.epicfight.LegacyEntities;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import com.voidjam.wmc.port.epicfight.animation.LegacyPostDamageEvent;

import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;


import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class LegacyEnderBullet
extends AbstractHurtingProjectile {
    public static final ResourceKey<DamageType> DAMAGE_TYPE = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("wmc", "legacy_ender_bullet"));

    public LegacyEnderBullet(EntityType<? extends LegacyEnderBullet> p_37598_, Level p_37599_) {
        super(p_37598_, p_37599_);
    }

    public LegacyEnderBullet(Level p_37609_, LivingEntity p_37610_, double p_37611_, double p_37612_, double p_37613_) {
        super((EntityType)LegacyEntities.LEGACY_ENDERBLAST.get(), p_37610_, p_37611_, p_37612_, p_37613_, p_37609_);
    }

    public boolean isOnFire() {
        return false;
    }

    public void tick() {
        Entity entity = this.getOwner();
        if (this.level().isClientSide || entity == null || !entity.isRemoved()) {
            HitResult hitresult;
            if (this.shouldBurn()) {
                this.setSecondsOnFire(1);
            }
            if ((hitresult = ProjectileUtil.getHitResultOnMoveVector(this, x$0 -> this.canHitEntity((Entity)x$0))).getType() != HitResult.Type.MISS && !ForgeEventFactory.onProjectileImpact((Projectile)this, (HitResult)hitresult)) {
                this.onHit(hitresult);
            }
            this.checkInsideBlocks();
            Vec3 vec3 = this.getDeltaMovement();
            double d0 = this.getX() + vec3.x;
            double d1 = this.getY() + vec3.y;
            double d2 = this.getZ() + vec3.z;
            ProjectileUtil.rotateTowardsMovement((Entity)this, (float)1.0f);
            float f = this.getInertia();
            if (this.isInWater()) {
                for (int i = 0; i < 4; ++i) {
                    this.level().addParticle((ParticleOptions)ParticleTypes.BUBBLE, d0 - vec3.x * 0.25, d1 - vec3.y * 0.25, d2 - vec3.z * 0.25, vec3.x, vec3.y, vec3.z);
                }
                f = 0.8f;
            }
            this.setDeltaMovement(vec3.add(this.xPower, this.yPower, this.zPower).scale((double)f));
            this.level().addParticle(this.getTrailParticle(), d0 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), d1 + (double)((new Random().nextFloat() - 0.5f) * 0.17f), d2 + (double)((new Random().nextFloat() - 0.5f) * 0.1f), 0.0, 0.0, 0.0);
            this.setPos(d0, d1, d2);
            if (Math.abs(this.getDeltaMovement().x) + Math.abs(this.getDeltaMovement().y) + Math.abs(this.getDeltaMovement().z) > 100.0 || Math.abs(this.getDeltaMovement().x) + Math.abs(this.getDeltaMovement().y) + Math.abs(this.getDeltaMovement().z) < 1.0) {
                this.discard();
            }
        } else {
            this.discard();
        }
    }

    protected float getInertia() {
        return 1.5f;
    }

    protected void onHitEntity(EntityHitResult p_37626_) {
        super.onHitEntity(p_37626_);
        if (!this.level().isClientSide) {
            Entity entity = p_37626_.getEntity();
            Entity entity1 = this.getOwner();
            if (entity1 instanceof LivingEntity) {
                LivingEntity livingentity = (LivingEntity)entity1;
                EpicFightDamageSource damage = new EpicFightDamageSource(level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DAMAGE_TYPE), this, entity1, null).setStunType(StunType.SHORT);
                damage.addRuntimeTag(EpicFightDamageTypeTags.WEAPON_INNATE);
                int prevInvulTime = entity.invulnerableTime;
                entity.invulnerableTime = 0;
                float entity1damage = 7.0f;
                float enchantmentDamage = 0.0f;
                if (entity instanceof LivingEntity) {
                    enchantmentDamage = EnchantmentHelper.getDamageBonus((ItemStack)livingentity.getItemInHand(InteractionHand.MAIN_HAND), (MobType)((LivingEntity)entity).getMobType());
                    entity1damage += enchantmentDamage;
                }
                boolean flag = entity.hurt((DamageSource)damage, entity1damage * (float)(1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)livingentity) / 4));
                if (enchantmentDamage != 0.0f) {
                    ((ServerLevel)this.level()).sendParticles((ParticleOptions)ParticleTypes.ENCHANTED_HIT, p_37626_.getLocation().x, p_37626_.getLocation().y, p_37626_.getLocation().z, 20, 0.0, 0.0, 0.0, 0.5);
                }
                ((ServerLevel)this.level()).playSound(null, entity1.getX(), entity1.getY(), entity1.getZ(), SoundEvents.FIREWORK_ROCKET_BLAST, this.getSoundSource(), 0.7f, 0.5f);
                entity.invulnerableTime = prevInvulTime;
                if (flag && entity1 instanceof Player) {
                    ServerPlayerPatch PlayerPatch2 = (ServerPlayerPatch)EpicFightCapabilities.getEntityPatch((Entity)entity1, ServerPlayerPatch.class);
                    if (entity instanceof LivingEntity) {
                        PlayerPatch2.getEventListener().triggerEvents(LegacyPostDamageEvent.TYPE, new LegacyPostDamageEvent(PlayerPatch2, (LivingEntity)entity, (EpicFightDamageSource)damage, entity1damage * (float)(1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)livingentity) / 4)));
                    }
                    if (entity.isAlive()) {
                        this.doEnchantDamageEffects(livingentity, entity);
                    }
                }
            } else {
                boolean bl = entity.hurt(damageSources().magic(), 6.0f);
            }
        }
    }

    protected ParticleOptions getTrailParticle() {
        return ParticleTypes.DRAGON_BREATH;
    }

    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide) {
            ((ServerLevel)this.level()).sendParticles((ParticleOptions)((SimpleParticleType)LegacyParticles.ENDERBLASTER_BULLET.get()), this.getX(), this.getY(), this.getZ(), 1, 0.0, 0.0, 0.0, 0.0);
            ((ServerLevel)this.level()).playSound(null, hitResult.getLocation().x, this.getY(), hitResult.getLocation().z, SoundEvents.FIREWORK_ROCKET_BLAST, this.getSoundSource(), 0.8f, 0.5f);
            this.discard();
        }
    }

    @Override
    public net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> getAddEntityPacket() {
        return net.minecraftforge.network.NetworkHooks.getEntitySpawningPacket(this);
    }

    public boolean isPickable() {
        return false;
    }

    public boolean hurt(DamageSource p_37616_, float p_37617_) {
        return false;
    }

    protected boolean shouldBurn() {
        return false;
    }
}

