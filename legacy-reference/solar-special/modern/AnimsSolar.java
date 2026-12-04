/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.BushBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  org.joml.Math
 *  reascer.wom.animation.WomAnimationProperty
 *  reascer.wom.animation.attacks.BasicMultipleAttackAnimation
 *  reascer.wom.animation.attacks.UltimateAttackAnimation
 *  reascer.wom.gameasset.ReuseableEvents
 *  reascer.wom.gameasset.WOMSounds
 *  reascer.wom.gameasset.colliders.WOMWeaponColliders
 *  reascer.wom.particle.WOMParticles
 *  reascer.wom.skill.WOMSkillDataKeys
 *  reascer.wom.world.damagesources.WOMDamageType
 *  yesman.epicfight.api.animation.AnimationManager$AnimationAccessor
 *  yesman.epicfight.api.animation.AnimationManager$AnimationBuilder
 *  yesman.epicfight.api.animation.Joint
 *  yesman.epicfight.api.animation.property.AnimationEvent
 *  yesman.epicfight.api.animation.property.AnimationEvent$Event
 *  yesman.epicfight.api.animation.property.AnimationEvent$InPeriodEvent
 *  yesman.epicfight.api.animation.property.AnimationEvent$InTimeEvent
 *  yesman.epicfight.api.animation.property.AnimationEvent$Side
 *  yesman.epicfight.api.animation.property.AnimationProperty$ActionAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackPhaseProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$StaticAnimationProperty
 *  yesman.epicfight.api.animation.types.AttackAnimation$Phase
 *  yesman.epicfight.api.animation.types.EntityState
 *  yesman.epicfight.api.animation.types.GuardAnimation
 *  yesman.epicfight.api.animation.types.MovementAnimation
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.asset.AssetAccessor
 *  yesman.epicfight.api.utils.AttackResult$ResultType
 *  yesman.epicfight.api.utils.LevelUtil
 *  yesman.epicfight.api.utils.TimePairList
 *  yesman.epicfight.api.utils.math.MathUtils
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.ValueModifier
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.gameasset.Armatures
 *  yesman.epicfight.gameasset.Armatures$ArmatureAccessor
 *  yesman.epicfight.gameasset.EpicFightSounds
 *  yesman.epicfight.model.armature.HumanoidArmature
 *  yesman.epicfight.skill.SkillDataKey
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.damagesource.EpicFightDamageTypeTags
 *  yesman.epicfight.world.damagesource.StunType
 */
package reascer.wom.gameasset.animations.weapons;

import java.util.Random;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.common.Mod;
import reascer.wom.animation.WomAnimationProperty;
import reascer.wom.animation.attacks.BasicMultipleAttackAnimation;
import reascer.wom.animation.attacks.UltimateAttackAnimation;
import reascer.wom.gameasset.ReuseableEvents;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.gameasset.WOMSounds;
import reascer.wom.gameasset.colliders.WOMWeaponColliders;
import reascer.wom.particle.WOMParticles;
import reascer.wom.skill.WOMSkillDataKeys;
import reascer.wom.world.damagesources.WOMDamageType;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.animation.types.GuardAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.LevelUtil;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.skill.SkillDataKey;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;

@Mod.EventBusSubscriber(modid="wom", bus=Mod.EventBusSubscriber.Bus.MOD)
public class AnimsSolar {
    public static AnimationManager.AnimationAccessor<StaticAnimation> SOLAR_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> SOLAR_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> SOLAR_RUN;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_4;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_1_POLVORA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_2_POLVORA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_3_POLVORA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_AUTO_4_POLVORA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_QUEMADURA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_HORNO;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SOLAR_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SOLAR_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SOLAR_GUARD_PARRY;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SOLAR_BUSTER_WINDUP;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_BUSTER_RELEASE;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_GUARD_COUNTER;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_BRASERO;
    public static AnimationManager.AnimationAccessor<UltimateAttackAnimation> SOLAR_BRASERO_OBSCURIDAD;
    public static AnimationManager.AnimationAccessor<UltimateAttackAnimation> SOLAR_BRASERO_CREMATORIO;
    public static AnimationManager.AnimationAccessor<UltimateAttackAnimation> SOLAR_BRASERO_INFIERNO;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SOLAR_OBSCURIDAD_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> SOLAR_OBSCURIDAD_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> SOLAR_OBSCURIDAD_RUN;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_IMPACTO;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_DINAMITA;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_AUTO_1;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_AUTO_2;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_AUTO_3;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_AUTO_3_A;
    public static AnimationManager.AnimationAccessor<BasicMultipleAttackAnimation> SOLAR_OBSCURIDAD_AUTO_4;

    public static void build(AnimationManager.AnimationBuilder builder) {
        Armatures.ArmatureAccessor biped = Armatures.BIPED;
        SOLAR_IDLE = builder.nextAccessor("biped/living/solar_idle", arg_0 -> AnimsSolar.lambda$build$0((AssetAccessor)biped, arg_0));
        SOLAR_WALK = builder.nextAccessor("biped/living/solar_walk", arg_0 -> AnimsSolar.lambda$build$1((AssetAccessor)biped, arg_0));
        SOLAR_RUN = builder.nextAccessor("biped/living/solar_run", arg_0 -> AnimsSolar.lambda$build$2((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_1 = builder.nextAccessor("biped/combat/solar_auto_1", arg_0 -> AnimsSolar.lambda$build$5((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_2 = builder.nextAccessor("biped/combat/solar_auto_2", arg_0 -> AnimsSolar.lambda$build$8((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_3 = builder.nextAccessor("biped/combat/solar_auto_3", arg_0 -> AnimsSolar.lambda$build$11((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_4 = builder.nextAccessor("biped/combat/solar_auto_4", arg_0 -> AnimsSolar.lambda$build$14((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_1_POLVORA = builder.nextAccessor("biped/skill/solar_auto_1_polvora", arg_0 -> AnimsSolar.lambda$build$15((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_2_POLVORA = builder.nextAccessor("biped/skill/solar_auto_2_polvora", arg_0 -> AnimsSolar.lambda$build$16((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_3_POLVORA = builder.nextAccessor("biped/skill/solar_auto_3_polvora", arg_0 -> AnimsSolar.lambda$build$17((AssetAccessor)biped, arg_0));
        SOLAR_AUTO_4_POLVORA = builder.nextAccessor("biped/skill/solar_auto_4_polvora", arg_0 -> AnimsSolar.lambda$build$18((AssetAccessor)biped, arg_0));
        SOLAR_QUEMADURA = builder.nextAccessor("biped/combat/solar_quemadura", arg_0 -> AnimsSolar.lambda$build$19((AssetAccessor)biped, arg_0));
        SOLAR_HORNO = builder.nextAccessor("biped/combat/solar_horno", arg_0 -> AnimsSolar.lambda$build$21((AssetAccessor)biped, arg_0));
        SOLAR_GUARD = builder.nextAccessor("biped/skill/solar_guard", arg_0 -> AnimsSolar.lambda$build$22((AssetAccessor)biped, arg_0));
        SOLAR_GUARD_HIT = builder.nextAccessor("biped/skill/solar_guard_hit", arg_0 -> AnimsSolar.lambda$build$23((AssetAccessor)biped, arg_0));
        SOLAR_GUARD_PARRY = builder.nextAccessor("biped/skill/solar_guard_parry", arg_0 -> AnimsSolar.lambda$build$24((AssetAccessor)biped, arg_0));
        SOLAR_BUSTER_WINDUP = builder.nextAccessor("biped/skill/solar_buster_windup", arg_0 -> AnimsSolar.lambda$build$26((AssetAccessor)biped, arg_0));
        SOLAR_BUSTER_RELEASE = builder.nextAccessor("biped/skill/solar_buster_release", arg_0 -> AnimsSolar.lambda$build$30((AssetAccessor)biped, arg_0));
        SOLAR_GUARD_COUNTER = builder.nextAccessor("biped/skill/solar_guard_counter", arg_0 -> AnimsSolar.lambda$build$31((AssetAccessor)biped, arg_0));
        SOLAR_BRASERO = builder.nextAccessor("biped/skill/solar_brasero", arg_0 -> AnimsSolar.lambda$build$35((AssetAccessor)biped, arg_0));
        SOLAR_BRASERO_OBSCURIDAD = builder.nextAccessor("biped/skill/solar_brasero_obscuridad", arg_0 -> AnimsSolar.lambda$build$38((AssetAccessor)biped, arg_0));
        SOLAR_BRASERO_CREMATORIO = builder.nextAccessor("biped/skill/solar_brasero_crematorio", arg_0 -> AnimsSolar.lambda$build$41((AssetAccessor)biped, arg_0));
        SOLAR_BRASERO_INFIERNO = builder.nextAccessor("biped/skill/solar_brasero_infierno", arg_0 -> AnimsSolar.lambda$build$44((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_IDLE = builder.nextAccessor("biped/living/solar_obscuridad_idle", arg_0 -> AnimsSolar.lambda$build$45((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_WALK = builder.nextAccessor("biped/living/solar_obscuridad_walk", arg_0 -> AnimsSolar.lambda$build$46((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_RUN = builder.nextAccessor("biped/living/solar_obscuridad_run", arg_0 -> AnimsSolar.lambda$build$47((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_IMPACTO = builder.nextAccessor("biped/combat/solar_obscuridad_impacto", arg_0 -> AnimsSolar.lambda$build$49((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_AUTO_1 = builder.nextAccessor("biped/combat/solar_obscuridad_auto_1", arg_0 -> AnimsSolar.lambda$build$50((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_AUTO_2 = builder.nextAccessor("biped/combat/solar_obscuridad_auto_2", arg_0 -> AnimsSolar.lambda$build$51((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_AUTO_3 = builder.nextAccessor("biped/combat/solar_obscuridad_auto_3", arg_0 -> AnimsSolar.lambda$build$53((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_AUTO_3_A = builder.nextAccessor("biped/combat/solar_obscuridad_auto_3_a", arg_0 -> AnimsSolar.lambda$build$55((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_AUTO_4 = builder.nextAccessor("biped/combat/solar_obscuridad_auto_4", arg_0 -> AnimsSolar.lambda$build$57((AssetAccessor)biped, arg_0));
        SOLAR_OBSCURIDAD_DINAMITA = builder.nextAccessor("biped/combat/solar_obscuridad_dinamita", arg_0 -> AnimsSolar.lambda$build$61((AssetAccessor)biped, arg_0));
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$61(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.1f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.7f, 0.8f, 0.85f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_OBSCURIDAD_DINAMITA)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.4f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 0.45f && elapsedTime < 0.65f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)dpy, (double)dpz));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)(dpy -= 1.0f), (double)dpz));
                }
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(0.5f, -0.2f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
                float distanceToGround = (float)org.joml.Math.max((double)(org.joml.Math.abs((double)(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy)) - 1.0), (double)0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.4f * speed;
        }).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.1f, (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11930_, SoundSource.PLAYERS, 1.2f, 0.7f + (new Random().nextFloat() - 0.5f) * 0.2f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.8f, 0.7f + (new Random().nextFloat() - 0.5f) * 0.2f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), (SoundEvent)WOMSounds.SOLAR_HIT.get(), SoundSource.PLAYERS, 0.3f, 1.0f + (new Random().nextFloat() - 0.5f) * 0.5f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolL);
            transformMatrix.translate(new Vec3f(0.8f, 0.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_19859_ - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.5;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * org.joml.Math.cos((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.cos((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.sin((double)phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_20884_), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)direction.x, (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)direction.y, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)direction.z, (double)(direction.x / 10.0f), (double)(direction.y / 10.0f), (double)(direction.z / 10.0f));
            }
            n = 40;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = org.joml.Math.acos((double)new Random().nextDouble());
                x = r * org.joml.Math.sin((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.sin((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.cos((double)phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * 0.1f, (float)y * 0.1f, (float)z * randomVelocity * 3.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_20884_), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.01f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.75f, (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.5f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11937_, SoundSource.PLAYERS, 0.5f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), ((HumanoidArmature)Armatures.BIPED.get()).rootJoint);
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_19859_ - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            int n = 40;
            double r = 0.3;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * org.joml.Math.cos((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.cos((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.sin((double)phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_19859_), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)90.0f), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 80;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = org.joml.Math.acos((double)new Random().nextDouble());
                x = r * org.joml.Math.sin((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.sin((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.cos((double)phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 3.5f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_19859_), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)90.0f), new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 70;
            r = 0.3;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = org.joml.Math.acos((double)(2.0 * new Random().nextDouble() - 1.0));
                x = r * org.joml.Math.sin((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.sin((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.cos((double)phi);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x), (double)((float)y), (double)((float)z));
                if (i % 2 != 0) continue;
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123756_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x), (double)((float)y), (double)((float)z));
            }
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).rootJoint).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(-1.0f, 0.0f, -1.0f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).m_9236_();
            Vec3 floorPos = ReuseableEvents.getfloor((LivingEntityPatch)entitypatch, (StaticAnimation)((StaticAnimation)self.get()), (Vec3f)new Vec3f(0.0f, 0.0f, 0.0f), (Joint)((HumanoidArmature)Armatures.BIPED.get()).rootJoint);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos(floorPos.f_82479_, floorPos.f_82480_, floorPos.f_82481_));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : (SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123810_, weaponEdge.f_82479_, (double)((int)weaponEdge.f_82480_), weaponEdge.f_82481_, 0.0, 0.0, 0.0);
            ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), weaponEdge.f_82479_, (double)((int)floorPos.f_82480_ + 1), weaponEdge.f_82481_, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)1.2f, (boolean)true, (boolean)true);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$57(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.15f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.35f, 0.5f, 0.54f, 0.54f, ((HumanoidArmature)biped.get()).toolR, WOMWeaponColliders.SOLAR_CHISPEAR), new AttackAnimation.Phase(0.54f, 0.55f, 0.65f, 0.85f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_OBSCURIDAD_GROUNDSLAM)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_HIT_VERTICAL).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get()), 1).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (elapsedTime >= 0.3f && elapsedTime < 0.4f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)dpy, (double)dpz));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)(dpy -= 1.0f), (double)dpz));
                }
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(0.0f, -0.75f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
                float distanceToGround = (float)org.joml.Math.max((double)(org.joml.Math.abs((double)(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy)) - 1.0), (double)0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f * speed;
        }).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.55f, (AnimationEvent.Event)ReuseableEvents.SOLAR_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$55(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.05f, 0.15f, 0.15f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_OBSCURIDAD_POLVORA)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.05f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty((AnimationProperty.StaticAnimationProperty)WomAnimationProperty.ANTI_STUN_MULTIPLYER, (Object)Float.valueOf(0.0f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.05f, (AnimationEvent.Event)ReuseableEvents.SOLAR_OBSCURIDAD_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.15f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1 && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get()) > 1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)8);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)8);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$53(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.2f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.15f, 0.25f, 0.25f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_OBSCURIDAD_POLVORA)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.1f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.15f, (AnimationEvent.Event)ReuseableEvents.SOLAR_OBSCURIDAD_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.25f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)8);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)10);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)10);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$51(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.15f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.25f, 0.4f, 0.4f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).toolR, WOMWeaponColliders.SOLAR_CHISPEAR)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f));
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$50(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.15f, 0.4f, 0.5f, 0.5f, null, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f));
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$49(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.5f, 0.5f, WOMWeaponColliders.SOLAR_POLVORA, ((HumanoidArmature)biped.get()).rootJoint, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.4f, (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11930_, SoundSource.PLAYERS, 1.5f, 0.5f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 1.0f, 0.5f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), (SoundEvent)WOMSounds.SOLAR_HIT.get(), SoundSource.PLAYERS, 0.5f, 1.0f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolL);
            transformMatrix.translate(new Vec3f(0.8f, 0.3f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_19859_ - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.5;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * org.joml.Math.cos((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.cos((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.sin((double)phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_20884_), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)direction.x, (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)direction.y, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)direction.z, (double)(direction.x / 10.0f), (double)(direction.y / 10.0f), (double)(direction.z / 10.0f));
            }
            n = 30;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = org.joml.Math.acos((double)new Random().nextDouble());
                x = r * org.joml.Math.sin((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.sin((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.cos((double)phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * 0.1f, (float)y * 0.1f, (float)z * randomVelocity * 3.0f + 0.1f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)((LivingEntity)entitypatch.getOriginal()).f_20884_), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, -0.1f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ MovementAnimation lambda$build$47(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new MovementAnimation(0.1f, true, accessor, biped);
    }

    private static /* synthetic */ MovementAnimation lambda$build$46(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new MovementAnimation(0.1f, true, accessor, biped);
    }

    private static /* synthetic */ StaticAnimation lambda$build$45(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new StaticAnimation(0.1f, true, accessor, biped);
    }

    private static /* synthetic */ UltimateAttackAnimation lambda$build$44(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (UltimateAttackAnimation)new UltimateAttackAnimation(0.15f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.7f, 0.75f, 0.79f, 0.79f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(0.79f, 0.8f, 0.85f, 0.89f, 0.89f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(0.89f, 0.9f, 0.95f, 0.99f, 0.99f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(0.99f, 1.0f, 1.05f, 1.09f, 1.09f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(1.09f, 1.1f, 1.15f, 1.19f, 1.19f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(1.19f, 1.2f, 1.25f, 1.29f, 1.29f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(1.29f, 1.3f, 1.35f, 1.39f, 1.75f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(1.39f, 1.4f, 1.45f, 1.49f, 1.49f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO), new AttackAnimation.Phase(1.49f, 1.5f, 1.55f, 1.55f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 3).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 4).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 4).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 5).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 5).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 5).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 5).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 6).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 6).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 6).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 6).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 6).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 6).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 6).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 6).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 7).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 7).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 7).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 7).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 7).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 7).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 7).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 7).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 8).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 8).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 8).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 8).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 8).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 8).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 8).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 8).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.65f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_INFERNIO.get(), (Object)1);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.65f, (entitypatch, self, params) -> {
            int n = 160;
            for (int i = 0; i < n; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)((new Random().nextFloat() - 0.5f) * 0.7f), ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)((new Random().nextFloat() - 0.5f) * 1.75f), ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)((new Random().nextFloat() - 0.5f) * 0.7f), 0.0, 0.1 + (double)(new Random().nextFloat() * 0.5f), 0.0);
            }
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(1.0f), ((HumanoidArmature)Armatures.BIPED.get()).rootJoint).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, 0.0f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).m_9236_();
            Vec3 floorPos = ReuseableEvents.getfloor((LivingEntityPatch)entitypatch, (StaticAnimation)((StaticAnimation)self.get()), (Vec3f)new Vec3f(0.0f, 0.0f, 0.0f), (Joint)((HumanoidArmature)Armatures.BIPED.get()).toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos(floorPos.f_82479_, floorPos.f_82480_, floorPos.f_82481_));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : (SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)true);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ UltimateAttackAnimation lambda$build$41(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (UltimateAttackAnimation)new UltimateAttackAnimation(0.15f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.3f, 0.55f, 0.6f, 0.6f, ((HumanoidArmature)biped.get()).toolR, WOMWeaponColliders.SOLAR_CHISPEAR), new AttackAnimation.Phase(0.6f, 1.05f, 1.1f, 1.15f, 1.15f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.15f, 1.2f, 1.25f, 1.3f, 1.3f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.3f, 1.35f, 1.4f, 1.45f, 1.45f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.45f, 1.5f, 1.55f, 1.6f, 1.6f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.6f, 1.65f, 1.7f, 1.75f, 1.75f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.75f, 1.8f, 1.85f, 1.9f, 1.9f, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO), new AttackAnimation.Phase(1.9f, 1.95f, 2.0f, 2.0f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_CREMATORIO)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 3).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 4).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 4).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 5).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 5).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 5).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 5).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 6).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 6).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 6).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 6).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 6).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 6).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 6).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 6).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 7).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.8f), 7).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 7).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 7).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE), 7).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT, 7).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 7).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12273_, 7).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)1.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_CREMATORIO.get(), (Object)true);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)2.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_CREMATORIO.get(), (Object)false);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.6f, (AnimationEvent.Event)ReuseableEvents.SOLAR_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ UltimateAttackAnimation lambda$build$38(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (UltimateAttackAnimation)new UltimateAttackAnimation(0.2f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.55f, 0.65f, 0.75f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)WOMSounds.SOLAR_HIT.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD.get(), (Object)true);
                }
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.STORED_HEAT_LEVEL.get(), (Object)Float.valueOf(0.0f));
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)0);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)0);
                }
                ((ServerPlayerPatch)entitypatch).modifyLivingMotionByCurrentItem(false);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_(null, entitypatch.getOriginal(), (SoundEvent)WOMSounds.SOLAR_HIT.get(), SoundSource.MASTER, 0.7f, 0.5f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.55f, (entitypatch, self, params) -> {
            OpenMatrix4f rotation;
            Vec3f direction;
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolR);
            transformMatrix.translate(new Vec3f(-0.2f, 0.0f, 0.4f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 70;
            double r = 0.1;
            for (int i2 = 0; i2 < n; ++i2) {
                double theta2 = Math.PI * 2 * new Random().nextDouble();
                double phi2 = org.joml.Math.acos((double)(2.0 * new Random().nextDouble() - 1.0));
                double x2 = r * org.joml.Math.sin((double)phi2) * org.joml.Math.cos((double)theta2);
                double y2 = r * org.joml.Math.sin((double)phi2) * org.joml.Math.sin((double)theta2);
                double z2 = r * org.joml.Math.cos((double)phi2);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)(new Random().nextFloat() * 2.9f), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x2), (double)((float)y2), (double)((float)z2));
                if (i2 % 2 != 0) continue;
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123756_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)(new Random().nextFloat() * 2.9f), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x2), (double)((float)y2), (double)((float)z2));
            }
            transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolR);
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, -0.3f));
            n = 80;
            r = 0.4;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * org.joml.Math.cos((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.cos((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.sin((double)phi);
                direction = new Vec3f((float)x, (float)y, (float)z);
                rotation = new OpenMatrix4f().rotate(org.joml.Math.toRadians((float)(-((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate(org.joml.Math.toRadians((float)110.0f), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * org.joml.Math.cos((double)phi) * org.joml.Math.cos((double)theta);
                y = r * org.joml.Math.cos((double)phi) * org.joml.Math.sin((double)theta);
                z = r * org.joml.Math.sin((double)phi);
                direction = new Vec3f((float)x, (float)y, (float)z);
                rotation = new OpenMatrix4f().rotate(org.joml.Math.toRadians((float)(-((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate(org.joml.Math.toRadians((float)70.0f), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123745_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$35(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.3f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.45f, 0.65f, 1.0f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_INFIERNO)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_OBSCURIDAD_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InPeriodEvent.create((float)0.0f, (float)Float.MAX_VALUE, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CHARGING.get(), (Object)false);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)}).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.45f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HEATING_SPEED.get(), (Object)-5);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)0);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)0);
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.STORED_HEAT_LEVEL.get(), (Object)Float.valueOf(0.0f));
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.PARTICLE.get(), (Object)true);
                    Boolean zero_sauce = ((Float)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HEAT_LEVEL.get())).floatValue() == 0.0f;
                    ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6269_(null, entitypatch.getOriginal(), zero_sauce != false ? SoundEvents.f_11937_ : (SoundEvent)WOMSounds.SOLAR_HIT.get(), SoundSource.MASTER, 0.7f, 0.7f);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.5f, (entitypatch, self, params) -> {
            if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getSkill() == WOMSkills.SOLAR_PASSIVE && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HEAT_LEVEL.get()) != null) {
                Boolean zero_sauce = ((Float)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HEAT_LEVEL.get())).floatValue() == 0.0f;
                OpenMatrix4f transformMatrix = entitypatch.getArmature().getBoundTransformFor(entitypatch.getAnimator().getPose(0.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolL);
                transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
                OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-org.joml.Math.toRadians((float)(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
                int n = zero_sauce != false ? 30 : 70;
                double r = 0.1;
                for (int i = 0; i < n; ++i) {
                    double theta = Math.PI * 2 * new Random().nextDouble();
                    double phi = org.joml.Math.acos((double)(2.0 * new Random().nextDouble() - 1.0));
                    double x = r * org.joml.Math.sin((double)phi) * org.joml.Math.cos((double)theta);
                    double y = r * org.joml.Math.sin((double)phi) * org.joml.Math.sin((double)theta);
                    double z = r * org.joml.Math.cos((double)phi);
                    ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)(zero_sauce != false ? ParticleTypes.f_123762_ : ParticleTypes.f_123745_), (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x), (double)((float)y), (double)((float)z));
                    if (i % 2 != 0) continue;
                    ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)(zero_sauce != false ? ParticleTypes.f_123755_ : ParticleTypes.f_123756_), (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x), (double)((float)y), (double)((float)z));
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$31(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.2f, 0.4f, 0.4f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).toolR, null)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)((SoundEvent)EpicFightSounds.WHOOSH_BIG.get())).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.8f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true);
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$30(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.45f, 1.0f, WOMWeaponColliders.SOLAR_CHISPEAR, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, null).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_BUSTER_SLASH).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.GUARD_PUNCTURE, WOMDamageType.BLACKOUT)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.8f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).newTimePair(0.0f, 0.45f).addState(EntityState.ATTACK_RESULT, damagesource -> {
            if (!(damagesource.m_7639_() == null || damagesource.m_276093_(DamageTypes.f_268515_) || damagesource.m_269533_(DamageTypeTags.f_268490_) || damagesource.m_269533_(DamageTypeTags.f_268738_) || damagesource.m_269533_(EpicFightDamageTypeTags.BYPASS_DODGE))) {
                return AttackResult.ResultType.MISSED;
            }
            return AttackResult.ResultType.SUCCESS;
        }).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.25f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_6263_(null, ((LivingEntity)entitypatch.getOriginal()).m_20185_(), ((LivingEntity)entitypatch.getOriginal()).m_20186_(), ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (SoundEvent)EpicFightSounds.WHOOSH_SHARP.get(), SoundSource.MASTER, 0.5f, 0.55f - (new Random().nextFloat() - 0.5f) * 0.05f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.3f, (entitypatch, self, params) -> {
            OpenMatrix4f transformMatrix = new OpenMatrix4f(OpenMatrix4f.createTranslation((float)MathUtils.lerpBetween((float)((float)((LivingEntity)entitypatch.getOriginal()).m_20185_()), (float)((float)(((LivingEntity)entitypatch.getOriginal()).m_20185_() + ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82479_)), (float)0.0f), (float)MathUtils.lerpBetween((float)((float)((LivingEntity)entitypatch.getOriginal()).m_20186_()), (float)((float)(((LivingEntity)entitypatch.getOriginal()).m_20186_() + ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82480_)), (float)0.0f), (float)MathUtils.lerpBetween((float)((float)((LivingEntity)entitypatch.getOriginal()).m_20189_()), (float)((float)(((LivingEntity)entitypatch.getOriginal()).m_20189_() + ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82481_)), (float)0.0f)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(0.0f))));
            transformMatrix.translate(3.0f, 0.0f, -2.0f);
            int n = 50;
            for (int i = 0; i < n; ++i) {
                OpenMatrix4f transformMatrix2 = new OpenMatrix4f(OpenMatrix4f.createTranslation((float)0.0f, (float)0.0f, (float)0.0f).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(0.0f))));
                transformMatrix2.rotateDeg(160.0f, Vec3f.Z_AXIS);
                transformMatrix2.translate(new Random().nextFloat(0.01f, 1.5f), 0.0f, 0.0f);
                ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_7106_((ParticleOptions)ParticleTypes.f_123744_, (double)(transformMatrix.toTranslationVector().x + transformMatrix2.toTranslationVector().x * 4.0f + new Random().nextFloat(-1.0f, 1.0f)), (double)(transformMatrix.toTranslationVector().y + transformMatrix2.toTranslationVector().y * 4.0f + new Random().nextFloat(-1.0f, 1.0f)), (double)(transformMatrix.toTranslationVector().z + transformMatrix2.toTranslationVector().z * 4.0f + new Random().nextFloat(-1.0f, 1.0f)), (double)(transformMatrix2.toTranslationVector().x / 6.0f), (double)(transformMatrix2.toTranslationVector().y / 6.0f), (double)(transformMatrix2.toTranslationVector().z / 6.0f));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ StaticAnimation lambda$build$26(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new StaticAnimation(0.1f, false, accessor, biped).newConditionalTimePair(entitypatch -> ((PlayerPatch)entitypatch).isHoldingAny() ? 0 : 1, 0.0f, Float.MAX_VALUE).addConditionalState(0, EntityState.UPDATE_LIVING_MOTION, (Object)false).addConditionalState(1, EntityState.UPDATE_LIVING_MOTION, (Object)true).newTimePair(0.0f, Float.MAX_VALUE).addStateRemoveOld(EntityState.CAN_SWITCH_HAND_ITEM, (Object)false).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, (Object)true).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null);
    }

    private static /* synthetic */ GuardAnimation lambda$build$24(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new GuardAnimation(0.05f, 0.2f, accessor, biped);
    }

    private static /* synthetic */ GuardAnimation lambda$build$23(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new GuardAnimation(0.05f, 0.2f, accessor, biped);
    }

    private static /* synthetic */ StaticAnimation lambda$build$22(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new StaticAnimation(0.2f, true, accessor, biped);
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$21(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.35f, 0.4f, 0.8f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).rootJoint, WOMWeaponColliders.SOLAR_HORNO)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NEUTRALIZE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.15f})).newTimePair(0.0f, 0.9f).addStateRemoveOld(EntityState.INACTION, (Object)true).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (elapsedTime > 0.15f && elapsedTime < 0.25f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_() - 0.2f;
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).m_9236_().m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)dpy, (double)dpz));
                if ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_) && !((LivingEntity)entitypatch.getOriginal()).m_20096_()) {
                    Vec3 delta = ((LivingEntity)entitypatch.getOriginal()).m_20184_();
                    ((LivingEntity)entitypatch.getOriginal()).m_20334_(delta.f_82479_, (double)(-2.0f * ((elapsedTime - 0.15f) / 0.1f)), delta.f_82481_);
                    float playspeed = 1.0f - (elapsedTime - 0.15f) / 0.1f;
                    return playspeed;
                }
                entitypatch.getAnimator().getPlayerFor((AssetAccessor)self.getAccessor()).setElapsedTimeCurrent(0.25f);
            }
            return 1.0f * speed;
        }).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.35f, (AnimationEvent.Event)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$19(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, accessor, biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.15f, 0.4f, 0.45f, 0.45f, ((HumanoidArmature)biped.get()).toolR, null), new AttackAnimation.Phase(0.45f, 0.5f, 0.7f, 1.05f, Float.MAX_VALUE, ((HumanoidArmature)biped.get()).toolR, null)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get()), 1).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false);
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$18(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.5f, 0.75f, WOMWeaponColliders.SOLAR_CHISPEAR, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.35f, (AnimationEvent.Event)ReuseableEvents.SOLAR_CHISPEAR, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$17(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.15f, 0.25f, 0.35f, WOMWeaponColliders.SOLAR_POLVORA, ((HumanoidArmature)biped.get()).rootJoint, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty((AnimationProperty.StaticAnimationProperty)WomAnimationProperty.ANTI_STUN_MULTIPLYER, (Object)Float.valueOf(0.0f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.15f, (AnimationEvent.Event)ReuseableEvents.SOLAR_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$16(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.3f, 0.35f, 0.35f, WOMWeaponColliders.SOLAR_HORNO, ((HumanoidArmature)biped.get()).rootJoint, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.3f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.3f, (AnimationEvent.Event)ReuseableEvents.SOLAR_GROUNDSLAM_BIG, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$15(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.35f, 0.4f, 0.45f, WOMWeaponColliders.SOLAR_POLVORA, ((HumanoidArmature)biped.get()).rootJoint, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.9f)).addProperty((AnimationProperty.StaticAnimationProperty)WomAnimationProperty.ANTI_STUN_MULTIPLYER, (Object)Float.valueOf(0.0f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.4f, (AnimationEvent.Event)ReuseableEvents.SOLAR_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$14(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.15f, 0.25f, 0.4f, 0.5f, null, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.5f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)4);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.7f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$11(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.75f, 0.85f, null, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.3f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)3);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.95f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$8(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.05f, 0.65f, 0.8f, 1.0f, null, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, null).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.8f, (AnimationEvent.Event)ReuseableEvents.SOLAR_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create((float)0.8f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)2);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)1.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ BasicMultipleAttackAnimation lambda$build$5(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return (BasicMultipleAttackAnimation)new BasicMultipleAttackAnimation(0.25f, 0.2f, 0.5f, 0.5f, null, ((HumanoidArmature)biped.get()).toolR, accessor, biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)((SoundEvent)EpicFightSounds.BLADE_RUSH_FINISHER.get())).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty((AnimationProperty.StaticAnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO && (Integer)((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get()) != -1) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)1);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create((float)0.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ServerPlayerPatch spp = (ServerPlayerPatch)entitypatch;
                if (((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() == WOMSkills.SOLAR_ARCANO) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
    }

    private static /* synthetic */ MovementAnimation lambda$build$2(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new MovementAnimation(0.1f, true, accessor, biped);
    }

    private static /* synthetic */ MovementAnimation lambda$build$1(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new MovementAnimation(0.1f, true, accessor, biped);
    }

    private static /* synthetic */ StaticAnimation lambda$build$0(AssetAccessor biped, AnimationManager.AnimationAccessor accessor) {
        return new StaticAnimation(0.1f, true, accessor, biped);
    }
}
