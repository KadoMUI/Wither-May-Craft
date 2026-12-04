/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  org.slf4j.Logger
 *  yesman.epicfight.api.animation.Joint
 *  yesman.epicfight.api.animation.property.AnimationEvent$AnimationEventConsumer
 *  yesman.epicfight.api.animation.property.AnimationEvent$Side
 *  yesman.epicfight.api.animation.property.AnimationEvent$TimeStampedEvent
 *  yesman.epicfight.api.animation.property.AnimationProperty$ActionAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackPhaseProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$PlaybackTimeModifier
 *  yesman.epicfight.api.animation.property.AnimationProperty$StaticAnimationProperty
 *  yesman.epicfight.api.animation.types.AttackAnimation$Phase
 *  yesman.epicfight.api.animation.types.BasicAttackAnimation
 *  yesman.epicfight.api.animation.types.DashAttackAnimation
 *  yesman.epicfight.api.animation.types.MovementAnimation
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.client.animation.property.TrailInfo
 *  yesman.epicfight.api.collider.Collider
 *  yesman.epicfight.api.forgeevent.AnimationRegistryEvent
 *  yesman.epicfight.api.model.Armature
 *  yesman.epicfight.api.utils.TimePairList
 *  yesman.epicfight.api.utils.math.ValueModifier
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.gameasset.Animations$ReusableSources
 *  yesman.epicfight.gameasset.Armatures
 *  yesman.epicfight.model.armature.HumanoidArmature
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.damagesource.StunType
 */
package com.dfdyz.epicacg.registry;

import com.dfdyz.epicacg.client.camera.CameraAnimation;
import com.dfdyz.epicacg.efmextra.anims.BasicAttackAnimationEx;
import com.dfdyz.epicacg.efmextra.anims.DeferredDamageAttackAnimation;
import com.dfdyz.epicacg.efmextra.anims.FallAtkFinalAnim;
import com.dfdyz.epicacg.efmextra.anims.FallAtkLoopAnim;
import com.dfdyz.epicacg.efmextra.anims.FallAtkStartAnim;
import com.dfdyz.epicacg.efmextra.anims.ScanAttackAnimation;
import com.dfdyz.epicacg.efmextra.anims.YoimiyaSAAnimation;
import com.dfdyz.epicacg.efmextra.anims.property.MyProperties;
import com.dfdyz.epicacg.efmextra.skills.GenShinInternal.skillevents.YoimiyaSkillFunction;
import com.dfdyz.epicacg.efmextra.skills.SAO.skillevents.DMC_V_JC_Client;
import com.dfdyz.epicacg.efmextra.skills.SAO.skillevents.DMC_V_JC_Server;
import com.dfdyz.epicacg.efmextra.skills.SAO.skillevents.SAOSkillAnimUtils;
import com.dfdyz.epicacg.efmextra.weapon.WeaponCollider;
import com.dfdyz.epicacg.event.CameraEvents;
import com.dfdyz.epicacg.registry.Particles;
import com.dfdyz.epicacg.registry.Sounds;
import com.dfdyz.epicacg.utils.MoveCoordFuncUtils;
import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.awt.Color;
import java.util.List;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.slf4j.Logger;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.BasicAttackAnimation;
import yesman.epicfight.api.animation.types.DashAttackAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.client.animation.property.TrailInfo;
import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.forgeevent.AnimationRegistryEvent;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.damagesource.StunType;

public class MyAnimations {
    public static StaticAnimation DMC5_V_JC;
    public static StaticAnimation GS_Yoimiya_Auto1;
    public static StaticAnimation GS_Yoimiya_Auto2;
    public static StaticAnimation GS_Yoimiya_Auto3;
    public static StaticAnimation GS_Yoimiya_Auto4;
    public static StaticAnimation GS_Yoimiya_Auto5;
    public static StaticAnimation GS_Yoimiya_SA;
    public static StaticAnimation GS_Yoimiya_FallAtk_Start;
    public static StaticAnimation GS_Yoimiya_FallAtk_Last;
    public static StaticAnimation GS_Yoimiya_FallAtk_Loop;
    public static StaticAnimation SAO_SCYTHE_IDLE;
    public static StaticAnimation SAO_SCYTHE_RUN;
    public static StaticAnimation SAO_SCYTHE_WALK;
    public static StaticAnimation BATTLE_SCYTHE_AUTO1;
    public static StaticAnimation BATTLE_SCYTHE_AUTO2;
    public static StaticAnimation BATTLE_SCYTHE_AUTO3;
    public static StaticAnimation BATTLE_SCYTHE_AUTO4;
    public static StaticAnimation BATTLE_SCYTHE_AUTO5;
    public static StaticAnimation BATTLE_SCYTHE_DASH;
    public static StaticAnimation BATTLE_SCYTHE_SA1;
    public static StaticAnimation SAO_DUAL_SWORD_HOLD;
    public static StaticAnimation SAO_DUAL_SWORD_NORMAL;
    public static StaticAnimation SAO_DUAL_SWORD_RUN;
    public static StaticAnimation SAO_DUAL_SWORD_WALK;
    public static StaticAnimation SAO_SINGLE_SWORD_GUARD;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO1;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO2;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO3;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO4;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO5;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO6;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO7;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO8;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO9;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO10;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO11;
    public static StaticAnimation SAO_DUAL_SWORD_AUTO12;
    public static StaticAnimation SAO_DUAL_SWORD_DASH;
    public static StaticAnimation SAO_DUAL_SWORD_SA1;
    public static StaticAnimation SAO_RAPIER_IDLE;
    public static StaticAnimation SAO_RAPIER_WALK;
    public static StaticAnimation SAO_RAPIER_RUN;
    public static StaticAnimation SAO_RAPIER_AUTO1;
    public static StaticAnimation SAO_RAPIER_AUTO2;
    public static StaticAnimation SAO_RAPIER_AUTO3;
    public static StaticAnimation SAO_RAPIER_AUTO4;
    public static StaticAnimation SAO_RAPIER_AUTO5;
    public static StaticAnimation SAO_RAPIER_AIR;
    public static StaticAnimation SAO_RAPIER_SPECIAL_DASH;
    public static StaticAnimation SAO_RAPIER_DASH;
    public static StaticAnimation SAO_RAPIER_SA2;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_AUTO1;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_AUTO2;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_AUTO3;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_AUTO4;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_AUTO5;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_DASH;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_IDLE;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_RUN;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_WALK;
    public static StaticAnimation SAO_LONGSWORD_VARIANT_JUMP;
    public static CameraAnimation YOIMIYA_SA;
    public static CameraAnimation SAO_RAPIER_SA2_CAM;
    public static CameraAnimation SAO_RAPIER_SA2_CAM2;
    public static CameraAnimation DMC_V_PREV;

    public static void registerAnimations(AnimationRegistryEvent event) {
        Logger LOGGER = LogUtils.getLogger();
        LOGGER.info("EpicACG AnimLoadingEvent");
        event.getRegistryMap().put("epicacg", MyAnimations::register);
    }

    public static void register() {
        HumanoidArmature biped = Armatures.BIPED;
        GS_Yoimiya_Auto1 = new ScanAttackAnimation(0.1f, 0.0f, 0.62f, 0.8333f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_auto1", (Armature)biped).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)0.585f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(2.75f));
        GS_Yoimiya_Auto2 = new ScanAttackAnimation(0.1f, 0.0f, 0.7f, 0.98f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_auto2", (Armature)biped).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.6f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolR), (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        GS_Yoimiya_Auto3 = new ScanAttackAnimation(0.1f, 0.0f, 0.88f, 1.03f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_auto3", (Armature)biped).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(2.95f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.84f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        GS_Yoimiya_Auto4 = new ScanAttackAnimation(0.05f, 0.0f, 2.12f, 2.733f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_auto4", (Armature)biped).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)1.2083f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)1.7916f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolR), (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)2.0416f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(3.1f));
        GS_Yoimiya_Auto5 = new ScanAttackAnimation(0.02f, 0.0f, 0.2f, 1.51f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_auto5", (Armature)biped).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(3.1f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.7083f, (ep, anim, objs) -> YoimiyaSkillFunction.BowShoot(ep, biped.toolL), (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        GS_Yoimiya_SA = new YoimiyaSAAnimation(0.02f, 0.5f, 4.56f, InteractionHand.MAIN_HAND, WeaponCollider.GenShin_Bow_scan, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_sa", (Armature)biped).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(0.0f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(2.4f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> CameraEvents.SetAnim(YOIMIYA_SA, (LivingEntity)ep.getOriginal(), true), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> YoimiyaSkillFunction.YoimiyaSAFirework(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)2.375f, (ep, anim, objs) -> YoimiyaSkillFunction.YoimiyaSA(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> {
            if (ep instanceof PlayerPatch) {
                ep.setMaxStunShield(114514.0f);
                ep.setStunShield(ep.getMaxStunShield());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)4.0f, (ep, anim, objs) -> {
            if (ep instanceof PlayerPatch) {
                ep.setMaxStunShield(0.0f);
                ep.setStunShield(ep.getMaxStunShield());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        GS_Yoimiya_FallAtk_Last = new FallAtkFinalAnim(0.05f, 0.5f, 0.8f, 2.1f, WeaponCollider.GenShin_Bow_FallAttack, biped.rootJoint, "biped/gs_yoimiya/gs_yoimiya_fall_atk_last", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)Sounds.GENSHIN_BOW_FALLATK).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)Sounds.GENSHIN_BOW_FALLATK).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)114514.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(7.0f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.45f, (ep, anim, objs) -> YoimiyaSkillFunction.SendParticle(((LivingEntity)ep.getOriginal()).m_183503_(), (ParticleOptions)Particles.GENSHIN_BOW_LANDING.get(), ((LivingEntity)ep.getOriginal()).m_20182_()), (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        GS_Yoimiya_FallAtk_Loop = new FallAtkLoopAnim(0.1f, "biped/gs_yoimiya/gs_yoimiya_fall_atk_loop", (Armature)biped, GS_Yoimiya_FallAtk_Last);
        GS_Yoimiya_FallAtk_Start = new FallAtkStartAnim(0.1f, "biped/gs_yoimiya/gs_yoimiya_fall_atk_start", (Armature)biped, GS_Yoimiya_FallAtk_Loop).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, MyAnimations.MSpeed(3.6f));
        SAO_SCYTHE_IDLE = new StaticAnimation(true, "biped/battle_scythe/living/battle_scythe_idle", (Armature)biped);
        SAO_SCYTHE_RUN = new MovementAnimation(true, "biped/battle_scythe/living/battle_scythe_run", (Armature)biped);
        SAO_SCYTHE_WALK = new MovementAnimation(true, "biped/battle_scythe/living/battle_scythe_walk", (Armature)biped);
        SAO_SINGLE_SWORD_GUARD = new StaticAnimation(0.25f, true, "biped/skill/sao_single_sword_guard", (Armature)biped);
        BATTLE_SCYTHE_AUTO1 = new BasicAttackAnimation(0.08f, 0.2f, 0.4f, 0.5f, null, biped.toolR, "biped/battle_scythe/battle_scythe_auto1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_AUTO2 = new BasicAttackAnimation(0.08f, 0.2f, 0.3f, 0.4f, null, biped.toolR, "biped/battle_scythe/battle_scythe_auto2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_AUTO3 = new BasicAttackAnimation(0.04f, 0.3f, 0.4f, 0.55f, null, biped.toolR, "biped/battle_scythe/battle_scythe_auto3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_AUTO4 = new BasicAttackAnimationEx(0.06f, "biped/battle_scythe/battle_scythe_auto4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.15f, 0.2f, 0.2f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.2f, 0.3f, 0.35f, 0.4f, 0.4f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.4f, 0.5f, 0.55f, 0.6f, 0.6f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.6f, 0.9f, 1.0f, 1.1f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_AUTO5 = new BasicAttackAnimation(0.06f, 0.25f, 0.4f, 0.8f, null, biped.toolR, "biped/battle_scythe/battle_scythe_auto5", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_DASH = new BasicAttackAnimationEx(0.1f, "biped/battle_scythe/battle_scythe_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.15f, 0.2f, 0.2f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.2f, 0.3f, 0.35f, 0.4f, 0.4f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.4f, 0.5f, 0.6f, 0.85f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        BATTLE_SCYTHE_SA1 = new BasicAttackAnimationEx(0.05f, "biped/battle_scythe/battle_scythe_sa1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1833f, 0.2666f, 0.35f, 0.355f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.355f, 0.4333f, 0.4833f, 0.5416f, 0.5416f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.5416f, 0.58f, 0.6667f, 0.6667f, 0.6667f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.6667f, 0.7666f, 0.8833f, 0.8833f, 0.8833f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(0.8833f, 0.8833f, 1.05f, 1.05f, 1.05f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(1.05f, 1.05f, 1.15f, 1.6f, 1.6f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT), new AttackAnimation.Phase(1.6f, 1.65f, 1.7666f, 1.9666f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.NEUTRALIZE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.BLACK_KNIGHT).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.0f)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.7f})).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (Object)MoveCoordFuncUtils.TraceLockedTargetEx(3.0f)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(0.7f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4833f, (entitypatch, anim, objs) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)Particles.ENTITY_AFTER_IMG_EX.get(), Double.longBitsToDouble(entity.m_142049_()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getNamespaceId()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getId()), 0.5, Double.longBitsToDouble(new Color(84, 16, 167, 50).getRGB()), Double.longBitsToDouble(35L));
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6666f, (entitypatch, anim, objs) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)Particles.ENTITY_AFTER_IMG_EX.get(), Double.longBitsToDouble(entity.m_142049_()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getNamespaceId()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getId()), (double)0.67f, Double.longBitsToDouble(new Color(84, 16, 167, 50).getRGB()), Double.longBitsToDouble(30L));
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.4666f, (entitypatch, anim, objs) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)Particles.ENTITY_AFTER_IMG_EX.get(), Double.longBitsToDouble(entity.m_142049_()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getNamespaceId()), Double.longBitsToDouble(BATTLE_SCYTHE_SA1.getId()), (double)1.4666f, Double.longBitsToDouble(new Color(84, 16, 167, 50).getRGB()), Double.longBitsToDouble(20L));
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SAO_DUAL_SWORD_HOLD = new StaticAnimation(true, "biped/living/sao_dual_sword_hold", (Armature)biped);
        SAO_DUAL_SWORD_NORMAL = new StaticAnimation(true, "biped/living/sao_dual_sword_hold_normal", (Armature)biped);
        SAO_DUAL_SWORD_RUN = new MovementAnimation(true, "biped/living/sao_dual_sword_hold_run", (Armature)biped);
        SAO_DUAL_SWORD_WALK = new MovementAnimation(true, "biped/living/sao_dual_sword_walk", (Armature)biped);
        SAO_DUAL_SWORD_AUTO1 = new BasicAttackAnimation(0.05f, 0.1f, 0.2f, 0.3f, null, biped.toolR, "biped/sao_dual_sword/sao_dual_sword_auto1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO2 = new BasicAttackAnimation(0.05f, 0.01f, 0.2f, 0.3f, InteractionHand.OFF_HAND, null, biped.toolL, "biped/sao_dual_sword/sao_dual_sword_auto2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO3 = new BasicAttackAnimation(0.05f, 0.01f, 0.2f, 0.3f, InteractionHand.OFF_HAND, null, biped.toolL, "biped/sao_dual_sword/sao_dual_sword_auto3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO4 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto4", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.05f, 0.15f, 0.15f, 0.15f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT), new AttackAnimation.Phase(0.15f, 0.15f, 0.3f, 0.4f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolL, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO5 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto5", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.15f, 0.2f, 0.2f, 0.2f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT), new AttackAnimation.Phase(0.2f, 0.2f, 0.25f, 0.3f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolL, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO6 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto6", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.1f, 0.1f, 0.2f, 0.2f, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, MyAnimations.BothHand()).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO7 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto7", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.01f, 0.01f, 0.1f, 0.2f, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, MyAnimations.BothHand()).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.31f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.15f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO8 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto8", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.05f, 0.05f, 0.1f, 0.15f, 0.15f, false, InteractionHand.MAIN_HAND, MyAnimations.BothHand()).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.85f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT), new AttackAnimation.Phase(0.15f, 0.15f, 0.15f, 0.2f, 0.2f, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, MyAnimations.BothHand()).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.85f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.9f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO9 = new BasicAttackAnimation(0.05f, "biped/sao_dual_sword/sao_dual_sword_auto9", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.01f, 0.01f, 0.1f, 0.2f, Float.MAX_VALUE, false, InteractionHand.MAIN_HAND, MyAnimations.BothHand()).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.05f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO10 = new BasicAttackAnimation(0.05f, 0.01f, 0.2f, 0.2f, null, biped.toolR, "biped/sao_dual_sword/sao_dual_sword_auto10", (Armature)biped).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.45f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.05f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO11 = new BasicAttackAnimation(0.05f, 0.01f, 0.1f, 0.3f, null, biped.toolR, "biped/sao_dual_sword/sao_dual_sword_auto11", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.08f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_AUTO12 = new BasicAttackAnimation(0.05f, 0.01f, 0.1f, 0.6f, null, biped.toolR, "biped/sao_dual_sword/sao_dual_sword_auto12", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.1f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.SHORT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f));
        SAO_DUAL_SWORD_DASH = new BasicAttackAnimationEx(0.02f, "biped/sao_dual_sword/sao_dual_sword_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.07f, 0.6f, 0.7f, 0.7f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN), new AttackAnimation.Phase(0.7f, 0.75f, 0.9f, 0.9f, 0.9f, InteractionHand.OFF_HAND, biped.toolL, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN), new AttackAnimation.Phase(0.82f, 0.84f, 1.02f, 1.1666f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.6f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(2.1f));
        SAO_DUAL_SWORD_SA1 = new BasicAttackAnimationEx(0.1f, "biped/sao_dual_sword/sao_dual_sword_sa1", (Armature)biped, new AttackAnimation.Phase(0.0f, 1.3f, 1.4f, 1.4f, 1.4f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN), new AttackAnimation.Phase(1.4f, 1.4f, 1.5f, 1.733f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.rootJoint, WeaponCollider.GenShin_Bow_FallAttack).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, Float.valueOf(0.0f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (Object)MoveCoordFuncUtils.TraceLockedTargetEx(7.0f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, anim, objs) -> SAOSkillAnimUtils.playSound(entitypatch.getOriginal(), Sounds.DualSword_SA1_1), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.15f, (entitypatch, anim, objs) -> SAOSkillAnimUtils.playSound(entitypatch.getOriginal(), Sounds.DualSword_SA1_2), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.5f, (AnimationEvent.AnimationEventConsumer)Animations.ReusableSources.FRACTURE_GROUND_SIMPLE, (AnimationEvent.Side)AnimationEvent.Side.CLIENT).params(new Object[]{new Vec3f(0.0f, -1.0f, 0.0f), Armatures.BIPED.rootJoint, 5.0, Float.valueOf(0.7f)}), AnimationEvent.TimeStampedEvent.create((float)1.4f, (entitypatch, anim, objs) -> SAOSkillAnimUtils.DualSwordSA.LandingStrike(entitypatch.getOriginal()), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SAO_RAPIER_IDLE = new StaticAnimation(true, "biped/sao_rapier/living/sao_rapier_idle", (Armature)biped);
        SAO_RAPIER_WALK = new MovementAnimation(true, "biped/sao_rapier/living/sao_rapier_walk", (Armature)biped);
        SAO_RAPIER_RUN = new MovementAnimation(true, "biped/sao_rapier/living/sao_rapier_run", (Armature)biped);
        SAO_RAPIER_AUTO1 = new BasicAttackAnimation(0.05f, 0.1f, 0.2f, 0.3f, null, biped.toolR, "biped/sao_rapier/sao_rapier_auto1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        SAO_RAPIER_AUTO2 = new BasicAttackAnimation(0.05f, 0.1f, 0.2f, 0.3f, null, biped.toolR, "biped/sao_rapier/sao_rapier_auto2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        SAO_RAPIER_AUTO3 = new BasicAttackAnimation(0.02f, 0.1f, 0.2f, 0.4f, null, biped.toolR, "biped/sao_rapier/sao_rapier_auto3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        SAO_RAPIER_AUTO4 = new BasicAttackAnimation(0.05f, "biped/sao_rapier/sao_rapier_auto4", (Armature)biped, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.1f, 0.15f, 0.2f, 0.2f, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT), new AttackAnimation.Phase(0.2f, 0.25f, 0.35f, 0.5f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, biped.toolR, null).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT)}).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        SAO_RAPIER_AUTO5 = new BasicAttackAnimation(0.02f, 0.2f, 0.3f, 0.65f, null, biped.toolR, "biped/sao_rapier/sao_rapier_auto5", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f));
        SAO_RAPIER_DASH = new DashAttackAnimation(0.02f, 0.1833f, 0.1833f, 0.3666f, 0.38f, WeaponCollider.SAO_RAPIER_DASH_SHORT, biped.rootJoint, "biped/sao_rapier/sao_rapier_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.adder((float)14.7f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (Object)ValueModifier.adder((float)30.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null);
        SAO_RAPIER_AIR = new BasicAttackAnimation(0.12f, 0.133f, 0.05f, 0.2f, 0.3f, WeaponCollider.SAO_RAPIER_DASH_SHORT, biped.rootJoint, "biped/sao_rapier/sao_rapier_air", (Armature)biped).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (Object)ValueModifier.adder((float)30.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.2f}));
        SAO_RAPIER_SPECIAL_DASH = new BasicAttackAnimation(0.1f, 0.3f, 0.05f, 4.8333f, 5.0f, WeaponCollider.SAO_RAPIER_DASH, biped.rootJoint, "biped/sao_rapier/sao_rapier_dash_long", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.adder((float)14.7f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.adder((float)114514.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.21f)).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (Object)ValueModifier.adder((float)30.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, Particles.SPARKS_SPLASH_HIT).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 4.8333f})).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> {
            if (ep instanceof PlayerPatch) {
                ep.setMaxStunShield(114514.0f);
                ep.setStunShield(ep.getMaxStunShield());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)3.5f, (ep, anim, objs) -> {
            if (ep instanceof PlayerPatch) {
                ep.setMaxStunShield(0.0f);
                ep.setStunShield(ep.getMaxStunShield());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        SAO_RAPIER_SA2 = new DeferredDamageAttackAnimation(0.01f, 0.3f, 0.72f, 1.48f, InteractionHand.MAIN_HAND, WeaponCollider.SAO_RAPIER_SCAN, biped.rootJoint, "biped/sao_rapier/sao_rapier_sa2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.5f})).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> SAOSkillAnimUtils.RapierSA.prev(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.65f, (ep, anim, objs) -> SAOSkillAnimUtils.RapierSA.HandleAtk1(ep), (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)1.15f, (ep, anim, objs) -> SAOSkillAnimUtils.RapierSA.post(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.35f, (ep, anim, objs) -> SAOSkillAnimUtils.RapierSA.HandleAtk2(ep), (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(1.2f));
        DMC5_V_JC = new DeferredDamageAttackAnimation(0.02f, 0.334f, 0.43f, 4.48f, InteractionHand.MAIN_HAND, WeaponCollider.DMC_JC, biped.rootJoint, "biped/dmc5_v_jc", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(MyProperties.MOVE_ROOT_PHASE, (Object)new MyProperties.SpecialPhase(0.0f, 5.35f)).addProperty(MyProperties.INVISIBLE_PHASE, (Object)new MyProperties.SpecialPhase(0.85f, 2.8f)).addProperty(AnimationProperty.StaticAnimationProperty.TIME_STAMPED_EVENTS, (Object)new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> DMC_V_JC_Server.prev(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.4f, (ep, anim, objs) -> DMC_V_JC_Server.HandleAtk1(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.85f, (ep, anim, objs) -> DMC_V_JC_Server.post1(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.0f, (ep, anim, objs) -> DMC_V_JC_Server.post2(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.3f, (ep, anim, objs) -> DMC_V_JC_Server.post3(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)3.733f, (ep, anim, objs) -> DMC_V_JC_Server.postAttack(ep), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.0f, (ep, anim, objs) -> DMC_V_JC_Client.prev(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (ep, anim, objs) -> DMC_V_JC_Client.HandleAtk1(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.85f, (ep, anim, objs) -> DMC_V_JC_Client.post1(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.0f, (ep, anim, objs) -> DMC_V_JC_Client.post2(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.3f, (ep, anim, objs) -> DMC_V_JC_Client.post3(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)3.733f, (ep, anim, objs) -> DMC_V_JC_Client.postAttack(ep), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)}).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (Object)MyAnimations.MSpeed(1.0f));
    }

    public static AnimationProperty.PlaybackTimeModifier MSpeed(float t) {
        return (a, b, c, d) -> t;
    }

    public static List<TrailInfo> newTFL(TrailInfo ... tfs) {
        return Lists.newArrayList((Object[])tfs);
    }

    public static TrailInfo newTF(float start, float end, int lifetime, Joint joint, InteractionHand hand) {
        JsonObject je = new JsonObject();
        je.addProperty("joint", joint.getName());
        je.addProperty("start_time", (Number)Float.valueOf(start));
        je.addProperty("end_time", (Number)Float.valueOf(end));
        je.addProperty("item_skin_hand", hand.toString());
        je.addProperty("lifetime", (Number)lifetime);
        return TrailInfo.deserialize((JsonElement)je);
    }

    public static List<Pair<Joint, Collider>> BothHand() {
        return List.of(Pair.of((Object)Armatures.BIPED.toolR, null), Pair.of((Object)Armatures.BIPED.toolL, null));
    }

    public static void LoadCamAnims() {
        YOIMIYA_SA = CameraAnimation.load(new ResourceLocation("epicacg", "camera_animation/yoimiya.json"));
        SAO_RAPIER_SA2_CAM = CameraAnimation.load(new ResourceLocation("epicacg", "camera_animation/sao_rapier_sa2.json"));
        SAO_RAPIER_SA2_CAM2 = CameraAnimation.load(new ResourceLocation("epicacg", "camera_animation/sao_rapier_sa2_post.json"));
        DMC_V_PREV = CameraAnimation.load(new ResourceLocation("epicacg", "camera_animation/dmc_v_prev.json"));
    }
}

