package com.voidjam.wmc.port.demon;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class LesserDemonEntity extends Monster {
    public enum Move {
        IDLE(0,0), SLASH_LEFT(23,12), SLASH_RIGHT(23,12),
        OVERHEAD(30,18), STYGIAN_SLASH(23,12), STYGIAN_SLAM(29,17),
        BLOCK(22,0), POUNCE(30,0);
        public final int duration,contact;
        Move(int duration,int contact){this.duration=duration;this.contact=contact;}
    }
    private static final EntityDataAccessor<Integer> MOVE=SynchedEntityData.defineId(LesserDemonEntity.class,EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> START=SynchedEntityData.defineId(LesserDemonEntity.class,EntityDataSerializers.INT);
    private int circleTicks, cooldown;
    private boolean contacted;
    private LivingEntity attackTarget;
    private int orbitDirection=1;

    public LesserDemonEntity(EntityType<? extends LesserDemonEntity> type,net.minecraft.world.level.Level level) { super(type,level); }

    public static AttributeSupplier.Builder attributes(int hp,int damage,double speed) {
        return attributes(hp,damage,speed,32);
    }
    public static AttributeSupplier.Builder attributes(int hp,int damage,double speed,double followRange) {
        return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH,hp)
            .add(Attributes.ATTACK_DAMAGE,damage).add(Attributes.MOVEMENT_SPEED,speed)
            .add(Attributes.FOLLOW_RANGE,followRange);
    }
    @Override protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(MOVE,0);
        entityData.define(START,0);
    }
    @Override protected void registerGoals() {
        goalSelector.addGoal(0,new FloatGoal(this));
        if (hellCaina()) {
            targetSelector.addGoal(1,new HurtByTargetGoal(this));
            targetSelector.addGoal(2,new NearestAttackableTargetGoal<>(this,Villager.class,10,false,false,null));
            targetSelector.addGoal(3,new NearestAttackableTargetGoal<>(this,Player.class,true));
        } else targetSelector.addGoal(1,new NearestAttackableTargetGoal<>(this,Player.class,true));
    }
    public boolean hellCaina(){return getType()==DemonEntities.HELL_CAINA.get();}
    public boolean empusa(){return getType()==DemonEntities.EMPUSA.get();}
    public boolean stygian(){return getType()==DemonEntities.STYGIAN.get();}
    public Move move(){return Move.values()[entityData.get(MOVE)];}
    public int elapsed(){return Math.max(0,(int)(level().getGameTime()%Integer.MAX_VALUE)-entityData.get(START));}

    private void begin(Move move,LivingEntity target) {
        entityData.set(START,(int)(level().getGameTime()%Integer.MAX_VALUE));
        entityData.set(MOVE,move.ordinal());
        getNavigation().stop();
        attackTarget=target;
        contacted=false;
    }

    private void finish() {
        begin(Move.IDLE,null);
        cooldown=empusa()?25:12;
        circleTicks=0;
        if (random.nextBoolean()) orbitDirection=-orbitDirection;
    }
    private void face(LivingEntity target) {
        Vec3 d=target.position().subtract(position());
        float yaw=(float)Math.toDegrees(Math.atan2(-d.x,d.z));
        setYRot(yaw);setYBodyRot(yaw);setYHeadRot(yaw);
    }

    @Override public boolean hurt(DamageSource source,float amount) {
        if (!level().isClientSide && stygian() && move()==Move.BLOCK && elapsed()>=7
            && !source.is(DamageTypes.GENERIC_KILL) && source.getSourcePosition()!=null) {
            Vec3 toward=source.getSourcePosition().subtract(position()).multiply(1,0,1).normalize();
            if (getViewVector(1).multiply(1,0,1).normalize().dot(toward)>.25) amount*=.25F;
        }
        return super.hurt(source,amount);
    }

    @Override public void tick() {
        super.tick();
        if (level().isClientSide || !isAlive() || isNoAi()) return;
        if (cooldown>0)--cooldown;
        LivingEntity target=getTarget();
        Move active=move();
        if (active!=Move.IDLE) {
            tickAttack(active);
            return;
        }
        if (target==null || !target.isAlive()) {
            getNavigation().stop();circleTicks=0;return;
        }
        double distance=distanceTo(target);
        face(target);
        if (empusa()) {
            if (distance<=5 && cooldown==0 && onGround() && hasLineOfSight(target)) {
                begin(Move.POUNCE,target);
                return;
            }
            getNavigation().moveTo(target,1.15);
            return;
        }
        if (hellCaina() && target instanceof Villager) {
            // Deliberate walking approach; keep pursuing villagers instead of orbiting out of melee range.
            if (distance>3 || !hasLineOfSight(target)) getNavigation().moveTo(target,.65);
            else {
                getNavigation().stop();
                if (cooldown==0) begin(cainaAttack(),target);
            }
            return;
        }
        if (distance>4.5 || !hasLineOfSight(target)) {
            getNavigation().moveTo(target,1.1);circleTicks=0;return;
        }
        Vec3 radial=position().subtract(target.position()).multiply(1,0,1).normalize();
        if (radial.lengthSqr()<1e-6) radial=new Vec3(1,0,0);
        Vec3 tangent=new Vec3(-radial.z,0,radial.x).scale(orbitDirection);
        Vec3 destination=target.position().add(radial.scale(2.8)).add(tangent.scale(1.5));
        getNavigation().moveTo(destination.x,destination.y,destination.z,1);
        if (++circleTicks>=24 && cooldown==0 && distance<=3.8) {
            begin(stygian() ? switch(random.nextInt(3)) {
                case 0->Move.STYGIAN_SLASH;case 1->Move.STYGIAN_SLAM;default->Move.BLOCK;
            } : cainaAttack(),target);
        }
    }

    private Move cainaAttack() {
        return switch(random.nextInt(3)) {
            case 0->Move.SLASH_LEFT;case 1->Move.SLASH_RIGHT;default->Move.OVERHEAD;
        };
    }

    private void tickAttack(Move active) {
        int tick=elapsed();
        if (attackTarget==null || !attackTarget.isAlive() || tick>=active.duration) {
            finish();return;
        }
        getNavigation().stop();
        if (active==Move.POUNCE) {
            if (tick<6) setDeltaMovement(0,getDeltaMovement().y,0);
            if (tick==6) {
                face(attackTarget);
                Vec3 dir=attackTarget.position().subtract(position()).multiply(1,0,1).normalize();
                setDeltaMovement(dir.scale(.85).add(0,.5,0));
                hurtMarked=true;
            }
            if (tick>=6 && !contacted && getBoundingBox().inflate(.35).intersects(attackTarget.getBoundingBox())
                && hasLineOfSight(attackTarget)) {
                contacted=true;doHurtTarget(attackTarget);
            }
            if (tick>8 && onGround()) finish();
            return;
        }
        setDeltaMovement(0,getDeltaMovement().y,0);
        double reach=active==Move.OVERHEAD || active==Move.STYGIAN_SLAM ? 3.7 : 3.8;
        if (active==Move.BLOCK) {face(attackTarget);return;}
        if (tick<active.contact-3) face(attackTarget);
        if (!contacted && tick>=active.contact) {
            contacted=true;
            Vec3 direction=attackTarget.position().subtract(position()).multiply(1,0,1).normalize();
            if (distanceTo(attackTarget)<=reach && hasLineOfSight(attackTarget)
                && getViewVector(1).multiply(1,0,1).normalize().dot(direction)>.15) doHurtTarget(attackTarget);
        }
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        finish();
    }
}
