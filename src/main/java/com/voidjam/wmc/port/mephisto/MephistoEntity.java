package com.voidjam.wmc.port.mephisto;

import com.voidjam.wmc.port.FirearmHits;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public final class MephistoEntity extends Monster {
    private static final int HOVER=0, DIVE=1, FALL=2, STUNNED=3;
    private static final EntityDataAccessor<Integer> MODE=SynchedEntityData.defineId(MephistoEntity.class,EntityDataSerializers.INT);
    private static final int STUN_TICKS=80;
    private int modeTicks;
    private float gunDamage;

    public MephistoEntity(EntityType<? extends MephistoEntity> type,Level level) {
        super(type,level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder attributes() {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,60)
            .add(Attributes.ATTACK_DAMAGE,6).add(Attributes.MOVEMENT_SPEED,.25)
            .add(Attributes.FOLLOW_RANGE,48);
    }

    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MODE,HOVER);
    }

    @Override protected void registerGoals() {
        targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,true));
    }

    public boolean cloaked() { return mode()==HOVER || mode()==DIVE; }
    public boolean diving() { return mode()==DIVE; }
    private int mode() { return entityData.get(MODE); }

    private void changeMode(int mode) {
        entityData.set(MODE,mode);
        modeTicks=0;
        setNoGravity(mode==HOVER || mode==DIVE);
        setDeltaMovement(Vec3.ZERO);
        hurtMarked=true;
    }

    @Override public boolean causeFallDamage(float distance,float multiplier,DamageSource source) { return false; }

    @Override public boolean hurt(DamageSource source,float amount) {
        if (level().isClientSide) return super.hurt(source,amount);
        boolean gun=FirearmHits.isFirearmHit(source);
        boolean melee=source.is(DamageTypes.PLAYER_ATTACK) || source.is(DamageTypes.MOB_ATTACK)
            || source.is(DamageTypes.MOB_ATTACK_NO_AGGRO)
            || (source instanceof EpicFightDamageSource && source.getDirectEntity() instanceof LivingEntity);
        if (cloaked() && !gun && melee) return false;
        float previous=getHealth();
        boolean accepted=super.hurt(source,amount);
        if (accepted && isAlive() && cloaked() && gun) {
            gunDamage+=Math.max(0,previous-getHealth());
            if (gunDamage>=10) {
                gunDamage=0;
                changeMode(FALL);
                if (level() instanceof ServerLevel server)
                    server.sendParticles(ParticleTypes.LARGE_SMOKE,getX(),getY()+1,getZ(),30,.5,.8,.5,.07);
            }
        }
        return accepted;
    }

    @Override public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive()) return;
        ++modeTicks;
        LivingEntity target=getTarget();
        getNavigation().stop();
        if (mode()==FALL) {
            if (onGround() || isInWater() || modeTicks>=100) changeMode(STUNNED);
            return;
        }
        if (mode()==STUNNED) {
            setDeltaMovement(0,getDeltaMovement().y,0);
            if (modeTicks>=STUN_TICKS) changeMode(HOVER);
            return;
        }
        setNoGravity(true);
        if (target!=null && target.isAlive()) {
            Vec3 toward=target.position().subtract(position());
            float yaw=(float)Math.toDegrees(Math.atan2(-toward.x,toward.z));
            setYRot(yaw);
            setYHeadRot(yaw);
            setYBodyRot(yaw);
            if (mode()==DIVE) {
                if (getBoundingBox().inflate(.35).intersects(target.getBoundingBox()) && hasLineOfSight(target)) {
                    doHurtTarget(target);
                    changeMode(HOVER);
                } else if (modeTicks>=40) {
                    changeMode(HOVER);
                } else {
                    steer(target.position().add(0,.35,0),.85);
                }
                return;
            }
            Vec3 horizontal=position().subtract(target.position()).multiply(1,0,1).normalize();
            if (horizontal.lengthSqr()<1e-6) horizontal=new Vec3(1,0,0);
            Vec3 hoverColumn=target.position().add(horizontal.scale(3));
            Vec3 destination=hoverDestination(hoverColumn);
            steer(destination,.36);
            if (Math.abs(getY()-destination.y)>=1.2 || !hasLineOfSight(target)) modeTicks=0;
            else if (modeTicks>=40) changeMode(DIVE);
        } else {
            if (mode()==DIVE) changeMode(HOVER);
            modeTicks=0;
            steer(hoverDestination(position()),.30);
        }
    }

    private Vec3 hoverDestination(Vec3 column) {
        Vec3 start=column.add(0,.1,0);
        var floor=level().clip(new ClipContext(start,start.add(0,-32,0),
            ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,this));
        if (floor.getType()!=HitResult.Type.BLOCK) return column;
        double ground=floor.getLocation().y;
        Vec3 aboveFloor=new Vec3(column.x,ground+.05,column.z);
        var ceiling=level().clip(new ClipContext(aboveFloor,aboveFloor.add(0,6+getBbHeight(),0),
            ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,this));
        double height=ceiling.getType()==HitResult.Type.BLOCK
            ? Math.max(ground,Math.min(ground+6,ceiling.getLocation().y-getBbHeight()-.1)) : ground+6;
        return new Vec3(column.x,height,column.z);
    }

    private void steer(Vec3 destination,double speed) {
        Vec3 difference=destination.subtract(position());
        setDeltaMovement(difference.normalize().scale(Math.min(speed,difference.length()*.18)));
        hurtMarked=true;
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("MephistoMode",mode());
        tag.putInt("ModeTicks",modeTicks);
        tag.putFloat("GunDamage",gunDamage);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        changeMode(Math.max(HOVER,Math.min(STUNNED,tag.getInt("MephistoMode"))));
        modeTicks=Math.max(0,tag.getInt("ModeTicks"));
        gunDamage=Math.max(0,Math.min(9.999F,tag.getFloat("GunDamage")));
    }
}
