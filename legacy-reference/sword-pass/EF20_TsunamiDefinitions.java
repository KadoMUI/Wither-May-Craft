/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.ints.IntIntPair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Vec3i
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.damagesource.DamageTypes
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LightningBolt
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.boss.enderdragon.EnderDragon
 *  net.minecraft.world.entity.boss.wither.WitherBoss
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.DragonFireball
 *  net.minecraft.world.level.ClipContext
 *  net.minecraft.world.level.ClipContext$Block
 *  net.minecraft.world.level.ClipContext$Fluid
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.Level$ExplosionInteraction
 *  net.minecraft.world.level.LevelReader
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.levelgen.Heightmap$Types
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult$Type
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.ForgeConfig
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 */
package yesman.epicfight.gameasset;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.DragonFireball;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeConfig;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import yesman.epicfight.api.animation.AnimationClip;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.AnimationVariables;
import yesman.epicfight.api.animation.Animator;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.SynchedAnimationVariableKeys;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationParameters;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.property.MoveCoordFunctions;
import yesman.epicfight.api.animation.types.ActionAnimation;
import yesman.epicfight.api.animation.types.AimAnimation;
import yesman.epicfight.api.animation.types.AirSlashAnimation;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.BasicAttackAnimation;
import yesman.epicfight.api.animation.types.DashAttackAnimation;
import yesman.epicfight.api.animation.types.DirectStaticAnimation;
import yesman.epicfight.api.animation.types.DodgeAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.animation.types.GuardAnimation;
import yesman.epicfight.api.animation.types.HitAnimation;
import yesman.epicfight.api.animation.types.InvincibleAnimation;
import yesman.epicfight.api.animation.types.KnockdownAnimation;
import yesman.epicfight.api.animation.types.LongHitAnimation;
import yesman.epicfight.api.animation.types.MirrorAnimation;
import yesman.epicfight.api.animation.types.MountAttackAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.animation.types.OffAnimation;
import yesman.epicfight.api.animation.types.RangedAttackAnimation;
import yesman.epicfight.api.animation.types.ReboundAnimation;
import yesman.epicfight.api.animation.types.SelectiveAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.animation.types.grappling.GrapplingAttackAnimation;
import yesman.epicfight.api.animation.types.grappling.GrapplingTryAnimation;
import yesman.epicfight.api.animation.types.procedural.EnderDragonActionAnimation;
import yesman.epicfight.api.animation.types.procedural.EnderDragonAttackAnimation;
import yesman.epicfight.api.animation.types.procedural.EnderDragonDeathAnimation;
import yesman.epicfight.api.animation.types.procedural.EnderDragonDynamicActionAnimation;
import yesman.epicfight.api.animation.types.procedural.EnderDragonWalkAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.collider.OBBCollider;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.physics.ik.InverseKinematicsSimulator;
import yesman.epicfight.api.utils.HitEntityList;
import yesman.epicfight.api.utils.LevelUtil;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.QuaternionUtils;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.ColliderPreset;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.main.EpicFightMod;
import yesman.epicfight.model.armature.DragonArmature;
import yesman.epicfight.model.armature.EndermanArmature;
import yesman.epicfight.model.armature.HoglinArmature;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.model.armature.IronGolemArmature;
import yesman.epicfight.model.armature.RavagerArmature;
import yesman.epicfight.model.armature.SpiderArmature;
import yesman.epicfight.model.armature.VexArmature;
import yesman.epicfight.model.armature.WitherArmature;
import yesman.epicfight.model.armature.types.ToolHolderArmature;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.identity.MeteorSlamSkill;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.boss.WitherPatch;
import yesman.epicfight.world.capabilities.entitypatch.boss.enderdragon.DragonGroundBattlePhase;
import yesman.epicfight.world.capabilities.entitypatch.boss.enderdragon.DragonLandingPhase;
import yesman.epicfight.world.capabilities.entitypatch.boss.enderdragon.EnderDragonPatch;
import yesman.epicfight.world.capabilities.entitypatch.boss.enderdragon.PatchedPhases;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.EpicFightDamageSources;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;

@Mod.EventBusSubscriber(modid="epicfight", bus=Mod.EventBusSubscriber.Bus.MOD)
public class Animations {
    public static DirectStaticAnimation EMPTY_ANIMATION = new DirectStaticAnimation(){
        public static final ResourceLocation EMPTY_ANIMATION_REGISTRY_NAME = ResourceLocation.fromNamespaceAndPath((String)"epicfight", (String)"empty");

        @Override
        public void loadAnimation() {
        }

        @Override
        public AnimationClip getAnimationClip() {
            return AnimationClip.EMPTY_CLIP;
        }

        @Override
        public ResourceLocation registryName() {
            return EMPTY_ANIMATION_REGISTRY_NAME;
        }
    };
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_SNEAK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_SWIM;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_FLOAT;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_KNEEL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_FALL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_FLYING;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_CREATIVE_IDLE;
    public static AnimationManager.AnimationAccessor<SelectiveAnimation> BIPED_CREATIVE_FLYING;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_MOUNT;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_SIT;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_JUMP;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BIPED_DEATH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_DIG_MAINHAND;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_DIG_OFFHAND;
    public static AnimationManager.AnimationAccessor<SelectiveAnimation> BIPED_DIG;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_SPEAR;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_GREATSWORD;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_UCHIGATANA_SHEATHING;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_UCHIGATANA;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_TACHI;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_LONGSWORD;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_LIECHTENAUER;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_SPEAR;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_DUAL_WEAPON;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_CROSSBOW;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_TWOHAND;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_OFFHAND;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_MAINHAND;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_TWOHAND_MOVE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_OFFHAND_MOVE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_HOLD_MAP_MAINHAND_MOVE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_GREATSWORD;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_SPEAR;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_UCHIGATANA_SHEATHING;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_UCHIGATANA;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_TWOHAND;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_LONGSWORD;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_WALK_LIECHTENAUER;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_GREATSWORD;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_UCHIGATANA;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_UCHIGATANA_SHEATHING;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_DUAL;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_RUN_LONGSWORD;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_UCHIGATANA_SCRAP;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_LIECHTENAUER_READY;
    public static AnimationManager.AnimationAccessor<MirrorAnimation> BIPED_HIT_SHIELD;
    public static AnimationManager.AnimationAccessor<MovementAnimation> BIPED_CLIMBING;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_SLEEPING;
    public static AnimationManager.AnimationAccessor<AimAnimation> BIPED_BOW_AIM;
    public static AnimationManager.AnimationAccessor<ReboundAnimation> BIPED_BOW_SHOT;
    public static AnimationManager.AnimationAccessor<MirrorAnimation> BIPED_DRINK;
    public static AnimationManager.AnimationAccessor<MirrorAnimation> BIPED_EAT;
    public static AnimationManager.AnimationAccessor<MirrorAnimation> BIPED_SPYGLASS_USE;
    public static AnimationManager.AnimationAccessor<AimAnimation> BIPED_CROSSBOW_AIM;
    public static AnimationManager.AnimationAccessor<ReboundAnimation> BIPED_CROSSBOW_SHOT;
    public static AnimationManager.AnimationAccessor<StaticAnimation> BIPED_CROSSBOW_RELOAD;
    public static AnimationManager.AnimationAccessor<AimAnimation> BIPED_JAVELIN_AIM;
    public static AnimationManager.AnimationAccessor<ReboundAnimation> BIPED_JAVELIN_THROW;
    public static AnimationManager.AnimationAccessor<HitAnimation> BIPED_HIT_SHORT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BIPED_HIT_LONG;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BIPED_HIT_ON_MOUNT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BIPED_LANDING;
    public static AnimationManager.AnimationAccessor<KnockdownAnimation> BIPED_KNOCKDOWN;
    public static AnimationManager.AnimationAccessor<MirrorAnimation> BIPED_BLOCK;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_ROLL_FORWARD;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_ROLL_BACKWARD;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_STEP_FORWARD;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_STEP_BACKWARD;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_STEP_LEFT;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_STEP_RIGHT;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_KNOCKDOWN_WAKEUP_LEFT;
    public static AnimationManager.AnimationAccessor<DodgeAnimation> BIPED_KNOCKDOWN_WAKEUP_RIGHT;
    public static AnimationManager.AnimationAccessor<ActionAnimation> BIPED_DEMOLITION_LEAP_CHARGING;
    public static AnimationManager.AnimationAccessor<ActionAnimation> BIPED_DEMOLITION_LEAP;
    public static AnimationManager.AnimationAccessor<ActionAnimation> BIPED_PHANTOM_ASCENT_FORWARD;
    public static AnimationManager.AnimationAccessor<ActionAnimation> BIPED_PHANTOM_ASCENT_BACKWARD;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_ONEHAND1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_ONEHAND2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_GREATSWORD;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_TACHI;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SPEAR_ONEHAND;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SPEAR_TWOHAND1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SPEAR_TWOHAND2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SPEAR_TWOHAND3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SWORD_DUAL1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SWORD_DUAL2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_SWORD_DUAL3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_LONGSWORD1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_LONGSWORD2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_UCHIGATANA1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_UCHIGATANA2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_UCHIGATANA3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_DAGGER_ONEHAND1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_DAGGER_ONEHAND2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_DAGGER_ONEHAND3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_DAGGER_TWOHAND1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BIPED_MOB_DAGGER_TWOHAND2;
    public static AnimationManager.AnimationAccessor<RangedAttackAnimation> BIPED_MOB_THROW;
    public static AnimationManager.AnimationAccessor<StaticAnimation> CREEPER_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> CREEPER_WALK;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> CREEPER_HIT_LONG;
    public static AnimationManager.AnimationAccessor<HitAnimation> CREEPER_HIT_SHORT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> CREEPER_DEATH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> DRAGON_IDLE;
    public static AnimationManager.AnimationAccessor<EnderDragonWalkAnimation> DRAGON_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> DRAGON_FLY;
    public static AnimationManager.AnimationAccessor<EnderDragonDeathAnimation> DRAGON_DEATH;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_GROUND_TO_FLY;
    public static AnimationManager.AnimationAccessor<EnderDragonDynamicActionAnimation> DRAGON_FLY_TO_GROUND;
    public static AnimationManager.AnimationAccessor<EnderDragonAttackAnimation> DRAGON_ATTACK1;
    public static AnimationManager.AnimationAccessor<EnderDragonAttackAnimation> DRAGON_ATTACK2;
    public static AnimationManager.AnimationAccessor<EnderDragonAttackAnimation> DRAGON_ATTACK3;
    public static AnimationManager.AnimationAccessor<EnderDragonAttackAnimation> DRAGON_ATTACK4;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_ATTACK4_RECOVERY;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_FIREBALL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> DRAGON_AIRSTRIKE;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_BACKJUMP_PREPARE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> DRAGON_BACKJUMP_MOVE;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_BACKJUMP_RECOVERY;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_CRYSTAL_LINK;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<EnderDragonActionAnimation> DRAGON_NEUTRALIZED_RECOVERY;
    public static AnimationManager.AnimationAccessor<StaticAnimation> ENDERMAN_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> ENDERMAN_WALK;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> ENDERMAN_DEATH;
    public static AnimationManager.AnimationAccessor<HitAnimation> ENDERMAN_HIT_SHORT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> ENDERMAN_HIT_LONG;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> ENDERMAN_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<InvincibleAnimation> ENDERMAN_CONVERT_RAGE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> ENDERMAN_RAGE_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> ENDERMAN_RAGE_WALK;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_GRASP;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_TP_KICK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_TP_KICK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_KNEE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_KICK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_KICK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ENDERMAN_KICK_COMBO;
    public static AnimationManager.AnimationAccessor<ActionAnimation> ENDERMAN_TP_EMERGENCE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SPIDER_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> SPIDER_CRAWL;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> SPIDER_DEATH;
    public static AnimationManager.AnimationAccessor<HitAnimation> SPIDER_HIT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> SPIDER_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<AttackAnimation> SPIDER_ATTACK;
    public static AnimationManager.AnimationAccessor<AttackAnimation> SPIDER_JUMP_ATTACK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GOLEM_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> GOLEM_WALK;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> GOLEM_DEATH;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GOLEM_ATTACK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GOLEM_ATTACK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GOLEM_ATTACK3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GOLEM_ATTACK4;
    public static AnimationManager.AnimationAccessor<StaticAnimation> HOGLIN_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> HOGLIN_WALK;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> HOGLIN_DEATH;
    public static AnimationManager.AnimationAccessor<AttackAnimation> HOGLIN_ATTACK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> ILLAGER_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> ILLAGER_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> VINDICATOR_IDLE_AGGRESSIVE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> VINDICATOR_CHASE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> VINDICATOR_SWING_AXE1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> VINDICATOR_SWING_AXE2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> VINDICATOR_SWING_AXE3;
    public static AnimationManager.AnimationAccessor<StaticAnimation> EVOKER_CAST_SPELL;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> PIGLIN_WALK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_ZOMBIFIED_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> PIGLIN_ZOMBIFIED_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> PIGLIN_ZOMBIFIED_CHASE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_CELEBRATE1;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_CELEBRATE2;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_CELEBRATE3;
    public static AnimationManager.AnimationAccessor<StaticAnimation> PIGLIN_ADMIRE;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> PIGLIN_DEATH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> RAVAGER_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> RAVAGER_WALK;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> RAVAGER_DEATH;
    public static AnimationManager.AnimationAccessor<ActionAnimation> RAVAGER_STUN;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RAVAGER_ATTACK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RAVAGER_ATTACK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RAVAGER_ATTACK3;
    public static AnimationManager.AnimationAccessor<StaticAnimation> VEX_IDLE;
    public static AnimationManager.AnimationAccessor<StaticAnimation> VEX_FLIPPING;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> VEX_DEATH;
    public static AnimationManager.AnimationAccessor<HitAnimation> VEX_HIT;
    public static AnimationManager.AnimationAccessor<AttackAnimation> VEX_CHARGE;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> VEX_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<StaticAnimation> WITCH_DRINKING;
    public static AnimationManager.AnimationAccessor<StaticAnimation> WITHER_SKELETON_IDLE;
    public static AnimationManager.AnimationAccessor<InvincibleAnimation> WITHER_SKELETON_SPECIAL_SPAWN;
    public static AnimationManager.AnimationAccessor<MovementAnimation> WITHER_SKELETON_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> WITHER_SKELETON_CHASE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_SKELETON_ATTACK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_SKELETON_ATTACK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_SKELETON_ATTACK3;
    public static AnimationManager.AnimationAccessor<StaticAnimation> WITHER_IDLE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_CHARGE;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> WITHER_DEATH;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> WITHER_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<InvincibleAnimation> WITHER_SPELL_ARMOR;
    public static AnimationManager.AnimationAccessor<ActionAnimation> WITHER_BLOCKED;
    public static AnimationManager.AnimationAccessor<InvincibleAnimation> WITHER_GHOST_STANDBY;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_SWIRL;
    public static AnimationManager.AnimationAccessor<ActionAnimation> WITHER_BEAM;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WITHER_BACKFLIP;
    public static AnimationManager.AnimationAccessor<StaticAnimation> ZOMBIE_IDLE;
    public static AnimationManager.AnimationAccessor<MovementAnimation> ZOMBIE_WALK;
    public static AnimationManager.AnimationAccessor<MovementAnimation> ZOMBIE_CHASE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ZOMBIE_ATTACK1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ZOMBIE_ATTACK2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> ZOMBIE_ATTACK3;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> AXE_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> AXE_AUTO2;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> AXE_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> AXE_AIRSLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> FIST_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> FIST_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> FIST_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> FIST_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> FIST_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SPEAR_ONEHAND_AUTO;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> SPEAR_ONEHAND_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SPEAR_TWOHAND_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SPEAR_TWOHAND_AUTO2;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> SPEAR_TWOHAND_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> SPEAR_DASH;
    public static AnimationManager.AnimationAccessor<MountAttackAnimation> SPEAR_MOUNT_ATTACK;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SPEAR_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SPEAR_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> SWORD_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> SWORD_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SWORD_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SWORD_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SWORD_GUARD_ACTIVE_HIT1;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SWORD_GUARD_ACTIVE_HIT2;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SWORD_GUARD_ACTIVE_HIT3;
    public static AnimationManager.AnimationAccessor<GuardAnimation> LONGSWORD_GUARD_ACTIVE_HIT1;
    public static AnimationManager.AnimationAccessor<GuardAnimation> LONGSWORD_GUARD_ACTIVE_HIT2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_DUAL_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_DUAL_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> SWORD_DUAL_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> SWORD_DUAL_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> SWORD_DUAL_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> SWORD_DUAL_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> SWORD_DUAL_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BIPED_COMMON_NEUTRALIZED;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> GREATSWORD_GUARD_BREAK;
    public static AnimationManager.AnimationAccessor<AttackAnimation> METEOR_SLAM;
    public static AnimationManager.AnimationAccessor<AttackAnimation> REVELATION_ONEHAND;
    public static AnimationManager.AnimationAccessor<AttackAnimation> REVELATION_TWOHAND;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> LONGSWORD_DASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_LIECHTENAUER_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_LIECHTENAUER_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> LONGSWORD_LIECHTENAUER_AUTO3;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> LONGSWORD_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> LONGSWORD_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> LONGSWORD_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TACHI_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TACHI_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TACHI_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> TACHI_DASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TOOL_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TOOL_AUTO2;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> TOOL_DASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> UCHIGATANA_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> UCHIGATANA_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> UCHIGATANA_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> UCHIGATANA_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> UCHIGATANA_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> UCHIGATANA_SHEATHING_AUTO;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> UCHIGATANA_SHEATHING_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> UCHIGATANA_SHEATH_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> UCHIGATANA_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> UCHIGATANA_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<MountAttackAnimation> SWORD_MOUNT_ATTACK;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> GREATSWORD_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> GREATSWORD_AUTO2;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> GREATSWORD_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> GREATSWORD_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<StaticAnimation> GREATSWORD_GUARD;
    public static AnimationManager.AnimationAccessor<GuardAnimation> GREATSWORD_GUARD_HIT;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_AUTO3;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> DAGGER_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> DAGGER_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_DUAL_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_DUAL_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_DUAL_AUTO3;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> DAGGER_DUAL_AUTO4;
    public static AnimationManager.AnimationAccessor<DashAttackAnimation> DAGGER_DUAL_DASH;
    public static AnimationManager.AnimationAccessor<AirSlashAnimation> DAGGER_DUAL_AIR_SLASH;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TRIDENT_AUTO1;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TRIDENT_AUTO2;
    public static AnimationManager.AnimationAccessor<BasicAttackAnimation> TRIDENT_AUTO3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> THE_GUILLOTINE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> SWEEPING_EDGE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> DANCING_EDGE;
    public static AnimationManager.AnimationAccessor<AttackAnimation> HEARTPIERCER;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GRASPING_SPIRAL_FIRST;
    public static AnimationManager.AnimationAccessor<AttackAnimation> GRASPING_SPIRAL_SECOND;
    public static AnimationManager.AnimationAccessor<StaticAnimation> STEEL_WHIRLWIND_CHARGING;
    public static AnimationManager.AnimationAccessor<AttackAnimation> STEEL_WHIRLWIND;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BATTOJUTSU;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BATTOJUTSU_DASH;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RUSHING_TEMPO1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RUSHING_TEMPO2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RUSHING_TEMPO3;
    public static AnimationManager.AnimationAccessor<AttackAnimation> RELENTLESS_COMBO;
    public static AnimationManager.AnimationAccessor<AttackAnimation> EVISCERATE_FIRST;
    public static AnimationManager.AnimationAccessor<AttackAnimation> EVISCERATE_SECOND;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BLADE_RUSH_COMBO1;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BLADE_RUSH_COMBO2;
    public static AnimationManager.AnimationAccessor<AttackAnimation> BLADE_RUSH_COMBO3;
    public static AnimationManager.AnimationAccessor<LongHitAnimation> BLADE_RUSH_HIT;
    public static AnimationManager.AnimationAccessor<GrapplingAttackAnimation> BLADE_RUSH_EXECUTE_BIPED;
    public static AnimationManager.AnimationAccessor<GrapplingTryAnimation> BLADE_RUSH_TRY;
    public static AnimationManager.AnimationAccessor<ActionAnimation> BLADE_RUSH_FAILED;
    public static AnimationManager.AnimationAccessor<AttackAnimation> WRATHFUL_LIGHTING;
    public static AnimationManager.AnimationAccessor<AttackAnimation> TSUNAMI;
    public static AnimationManager.AnimationAccessor<AttackAnimation> TSUNAMI_REINFORCED;
    public static AnimationManager.AnimationAccessor<ActionAnimation> EVERLASTING_ALLEGIANCE_CALL;
    public static AnimationManager.AnimationAccessor<ActionAnimation> EVERLASTING_ALLEGIANCE_CATCH;
    public static AnimationManager.AnimationAccessor<AttackAnimation> SHARP_STAB;
    public static AnimationManager.AnimationAccessor<OffAnimation> OFF_ANIMATION_HIGHEST;
    public static AnimationManager.AnimationAccessor<OffAnimation> OFF_ANIMATION_MIDDLE;
    public static AnimationManager.AnimationAccessor<OffAnimation> OFF_ANIMATION_LOWEST;

    @SubscribeEvent
    public static void registerAnimations(AnimationManager.AnimationRegistryEvent event) {
        event.newBuilder("epicfight", Animations::build);
    }

    public static void build(AnimationManager.AnimationBuilder builder) {
        BIPED_IDLE = builder.nextAccessor("biped/living/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK = builder.nextAccessor("biped/living/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_FLYING = builder.nextAccessor("biped/living/fly", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_CREATIVE_IDLE = builder.nextAccessor("biped/living/creative_idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_CREATIVE_FLYING = builder.nextAccessor("biped/living/creative_fly", accessor -> new SelectiveAnimation(entitypatch -> {
            Vec3 move;
            Vec3 view = ((LivingEntity)entitypatch.getOriginal()).getViewVector(1.0f);
            double dot = view.dot(move = ((LivingEntity)entitypatch.getOriginal()).getDeltaMovement());
            return dot < 0.0 ? 1 : 0;
        }, (AnimationManager.AnimationAccessor<? extends SelectiveAnimation>)accessor, (AssetAccessor)new DirectStaticAnimation(0.15f, true, EpicFightMod.identifier("biped/living/creative_fly_forward"), Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.FLYING_CORRECTION), (AssetAccessor)new DirectStaticAnimation(0.15f, true, EpicFightMod.identifier("biped/living/creative_fly_backward"), Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.FLYING_CORRECTION2)));
        BIPED_HOLD_CROSSBOW = builder.nextAccessor("biped/living/hold_crossbow", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_MAP_TWOHAND = builder.nextAccessor("biped/living/hold_map_twohand", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_HOLD_MAP_OFFHAND = builder.nextAccessor("biped/living/hold_map_offhand", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_HOLD_MAP_MAINHAND = builder.nextAccessor("biped/living/hold_map_mainhand", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_HOLD_MAP_TWOHAND_MOVE = builder.nextAccessor("biped/living/hold_map_twohand_move", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_HOLD_MAP_OFFHAND_MOVE = builder.nextAccessor("biped/living/hold_map_offhand_move", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_HOLD_MAP_MAINHAND_MOVE = builder.nextAccessor("biped/living/hold_map_mainhand_move", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.MAP_ARMS_CORRECTION));
        BIPED_RUN = builder.nextAccessor("biped/living/run", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_SNEAK = builder.nextAccessor("biped/living/sneak", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_SWIM = builder.nextAccessor("biped/living/swim", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_FLOAT = builder.nextAccessor("biped/living/float", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_KNEEL = builder.nextAccessor("biped/living/kneel", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_FALL = builder.nextAccessor("biped/living/fall", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_MOUNT = builder.nextAccessor("biped/living/mount", accessor -> ((StaticAnimation)((StaticAnimation)((StaticAnimation)new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)).addProperty(AnimationProperty.StaticAnimationProperty.ON_ITEM_CHANGE_EVENT, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK_WHEN_MOUNT_AND_ITEM_CHANGED, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK_WHEN_MOUNT, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.REVERT_TO_HANDS, AnimationEvent.Side.CLIENT)));
        BIPED_SIT = builder.nextAccessor("biped/living/sit", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true));
        BIPED_DIG = builder.nextAccessor("biped/living/dig", accessor -> new SelectiveAnimation(entitypatch -> ((LivingEntity)entitypatch.getOriginal()).swingingArm == InteractionHand.OFF_HAND ? 1 : 0, (AnimationManager.AnimationAccessor<? extends SelectiveAnimation>)accessor, new DirectStaticAnimation(0.1f, true, EpicFightMod.identifier("biped/living/dig_mainhand"), Armatures.BIPED), new DirectStaticAnimation(0.1f, true, EpicFightMod.identifier("biped/living/dig_offhand"), Armatures.BIPED)));
        BIPED_BOW_AIM = builder.nextAccessor("biped/combat/bow_aim", accessor -> new AimAnimation(true, (AnimationManager.AnimationAccessor<? extends AimAnimation>)accessor, "biped/combat/bow_aim_mid", "biped/combat/bow_aim_up", "biped/combat/bow_aim_down", "biped/combat/bow_aim_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_BOW_SHOT = builder.nextAccessor("biped/combat/bow_shot", accessor -> new ReboundAnimation(0.05f, false, (AnimationManager.AnimationAccessor<? extends ReboundAnimation>)accessor, "biped/combat/bow_shot_mid", "biped/combat/bow_shot_up", "biped/combat/bow_shot_down", "biped/combat/bow_shot_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_DRINK = builder.nextAccessor("biped/living/drink", accessor -> (MirrorAnimation)new MirrorAnimation(0.35f, true, (AnimationManager.AnimationAccessor<? extends MirrorAnimation>)accessor, "biped/living/drink_mainhand", "biped/living/drink_offhand", (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true));
        BIPED_EAT = builder.nextAccessor("biped/living/eat", accessor -> (MirrorAnimation)new MirrorAnimation(0.35f, true, (AnimationManager.AnimationAccessor<? extends MirrorAnimation>)accessor, "biped/living/eat_mainhand", "biped/living/eat_offhand", (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true));
        BIPED_SPYGLASS_USE = builder.nextAccessor("biped/living/spyglass", accessor -> (MirrorAnimation)((StaticAnimation)((StaticAnimation)new MirrorAnimation(0.15f, true, (AnimationManager.AnimationAccessor<? extends MirrorAnimation>)accessor, "biped/living/spyglass_mainhand", "biped/living/spyglass_offhand", (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (self.isLinkAnimation()) {
                return speed;
            }
            return 0.0f;
        })).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (self, pose, entitypatch, elapsedTime, partialTicks) -> {
            if (entitypatch.isFirstPerson()) {
                pose.disableAllJoints();
            } else if (!self.isLinkAnimation()) {
                Pose rawPose;
                LivingMotion livingMotion = entitypatch.getCurrentLivingMotion();
                if (livingMotion == LivingMotions.SWIM || livingMotion == LivingMotions.FLY || livingMotion == LivingMotions.CREATIVE_FLY) {
                    rawPose = self.getRawPose(3.3333f);
                } else {
                    float xRot = Mth.clamp((float)((((LivingEntity)entitypatch.getOriginal()).getXRot() + 90.0f) * 0.016666668f), (float)0.0f, (float)3.0f);
                    rawPose = self.getRawPose(xRot);
                    float f = 90.0f;
                    float ratio = (f - Math.abs(((LivingEntity)entitypatch.getOriginal()).getXRot())) / f;
                    float yawOffset = ((LivingEntity)entitypatch.getOriginal()).getVehicle() != null ? ((LivingEntity)entitypatch.getOriginal()).getYHeadRot() : ((LivingEntity)entitypatch.getOriginal()).yBodyRot;
                    rawPose.get("Chest").frontResult(JointTransform.rotation(QuaternionUtils.YP.rotationDegrees(Mth.wrapDegrees((float)(((LivingEntity)entitypatch.getOriginal()).getYHeadRot() - yawOffset)) * ratio)), OpenMatrix4f::mulAsOriginInverse);
                }
                pose.load(rawPose, Pose.LoadOperation.OVERWRITE);
            }
        })).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true));
        BIPED_CROSSBOW_AIM = builder.nextAccessor("biped/combat/crossbow_aim", accessor -> new AimAnimation(true, (AnimationManager.AnimationAccessor<? extends AimAnimation>)accessor, "biped/combat/crossbow_aim_mid", "biped/combat/crossbow_aim_up", "biped/combat/crossbow_aim_down", "biped/combat/crossbow_aim_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_CROSSBOW_SHOT = builder.nextAccessor("biped/combat/crossbow_shot", accessor -> new ReboundAnimation(false, (AnimationManager.AnimationAccessor<? extends ReboundAnimation>)accessor, "biped/combat/crossbow_shot_mid", "biped/combat/crossbow_shot_up", "biped/combat/crossbow_shot_down", "biped/combat/crossbow_shot_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_CROSSBOW_RELOAD = builder.nextAccessor("biped/combat/crossbow_reload", accessor -> new StaticAnimation(false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_JUMP = builder.nextAccessor("biped/living/jump", accessor -> new StaticAnimation(0.083f, false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_SPEAR = builder.nextAccessor("biped/living/run_spear", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_BLOCK = builder.nextAccessor("biped/living/shield", accessor -> new MirrorAnimation(0.25f, true, (AnimationManager.AnimationAccessor<? extends MirrorAnimation>)accessor, "biped/living/shield_mainhand", "biped/living/shield_offhand", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_GREATSWORD = builder.nextAccessor("biped/living/hold_greatsword", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_UCHIGATANA_SHEATHING = builder.nextAccessor("biped/living/hold_uchigatana_sheath", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_UCHIGATANA = builder.nextAccessor("biped/living/hold_uchigatana", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_TACHI = builder.nextAccessor("biped/living/hold_tachi", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_LONGSWORD = builder.nextAccessor("biped/living/hold_longsword", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_SPEAR = builder.nextAccessor("biped/living/hold_spear", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_DUAL_WEAPON = builder.nextAccessor("biped/living/hold_dual", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HOLD_LIECHTENAUER = builder.nextAccessor("biped/living/hold_liechtenauer", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_GREATSWORD = builder.nextAccessor("biped/living/walk_greatsword", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_SPEAR = builder.nextAccessor("biped/living/walk_spear", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_UCHIGATANA_SHEATHING = builder.nextAccessor("biped/living/walk_uchigatana_sheath", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_UCHIGATANA = builder.nextAccessor("biped/living/walk_uchigatana", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_TWOHAND = builder.nextAccessor("biped/living/walk_twohand", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_LONGSWORD = builder.nextAccessor("biped/living/walk_longsword", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_WALK_LIECHTENAUER = builder.nextAccessor("biped/living/walk_liechtenauer", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_GREATSWORD = builder.nextAccessor("biped/living/run_greatsword", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_UCHIGATANA = builder.nextAccessor("biped/living/run_uchigatana", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_UCHIGATANA_SHEATHING = builder.nextAccessor("biped/living/run_uchigatana_sheath", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_DUAL = builder.nextAccessor("biped/living/run_dual", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_RUN_LONGSWORD = builder.nextAccessor("biped/living/run_longsword", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_UCHIGATANA_SCRAP = builder.nextAccessor("biped/living/uchigatana_scrap", accessor -> new StaticAnimation(0.05f, false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.15f, ReusableSources.PLAY_SOUND, AnimationEvent.Side.CLIENT).params((SoundEvent)EpicFightSounds.SWORD_IN.get())}));
        BIPED_LIECHTENAUER_READY = builder.nextAccessor("biped/living/liechtenauer_ready", accessor -> new StaticAnimation(0.1f, false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HIT_SHIELD = builder.nextAccessor("biped/combat/hit_shield", accessor -> new MirrorAnimation(0.05f, false, (AnimationManager.AnimationAccessor<? extends MirrorAnimation>)accessor, "biped/combat/hit_shield_mainhand", "biped/combat/hit_shield_offhand", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_CLIMBING = builder.nextAccessor("biped/living/climb", accessor -> (MovementAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new MovementAnimation(0.16f, true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (self.isLinkAnimation()) {
                return 1.0f;
            }
            double y = ((LivingEntity)entitypatch.getOriginal()).getY() - entitypatch.getYOld();
            if (Math.abs(y) < 0.04) {
                return 0.0f;
            }
            return y < 0.0 ? -1.0f : 1.0f;
        })).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true)).addProperty(AnimationProperty.StaticAnimationProperty.ON_ITEM_CHANGE_EVENT, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK_WHEN_ITEM_CHANGED, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK, AnimationEvent.Side.CLIENT), AnimationEvent.SimpleEvent.create(ReusableSources.UPDATE_Y_TO_NEARBY_LADDER, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.UPDATE_Y_TO_NEARBY_LADDER, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.REVERT_TO_HANDS, AnimationEvent.Side.CLIENT))).newTimePair(0.0f, 10000.0f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false)).addStateRemoveOld(EntityState.TURNING_LOCKED, true)).addStateRemoveOld(EntityState.INACTION, true));
        BIPED_SLEEPING = builder.nextAccessor("biped/living/sleep", accessor -> new StaticAnimation(0.16f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_JAVELIN_AIM = builder.nextAccessor("biped/combat/javelin_aim", accessor -> (AimAnimation)new AimAnimation(false, (AnimationManager.AnimationAccessor<? extends AimAnimation>)accessor, "biped/combat/javelin_aim_mid", "biped/combat/javelin_aim_up", "biped/combat/javelin_aim_down", "biped/combat/javelin_aim_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (animation, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (animation.isLinkAnimation()) {
                return 1.0f;
            }
            if (((LivingEntity)entitypatch.getOriginal()).isUsingItem() && elapsedTime + 0.05f * speed > animation.getTotalTime()) {
                return 0.0f;
            }
            return 1.0f;
        }));
        BIPED_JAVELIN_THROW = builder.nextAccessor("biped/combat/javelin_throw", accessor -> new ReboundAnimation(0.08f, false, (AnimationManager.AnimationAccessor<? extends ReboundAnimation>)accessor, "biped/combat/javelin_throw_mid", "biped/combat/javelin_throw_up", "biped/combat/javelin_throw_down", "biped/combat/javelin_throw_lying", (AssetAccessor<? extends Armature>)Armatures.BIPED));
        OFF_ANIMATION_HIGHEST = builder.nextAccessor("common/off_highest", accessor -> new OffAnimation((AnimationManager.AnimationAccessor<? extends OffAnimation>)accessor));
        OFF_ANIMATION_MIDDLE = builder.nextAccessor("common/off_middle", accessor -> new OffAnimation((AnimationManager.AnimationAccessor<? extends OffAnimation>)accessor));
        OFF_ANIMATION_LOWEST = builder.nextAccessor("common/off_lowest", accessor -> new OffAnimation((AnimationManager.AnimationAccessor<? extends OffAnimation>)accessor));
        ZOMBIE_IDLE = builder.nextAccessor("zombie/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        ZOMBIE_WALK = builder.nextAccessor("zombie/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        ZOMBIE_CHASE = builder.nextAccessor("zombie/chase", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        CREEPER_IDLE = builder.nextAccessor("creeper/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.CREEPER));
        CREEPER_WALK = builder.nextAccessor("creeper/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.CREEPER));
        ENDERMAN_IDLE = builder.nextAccessor("enderman/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_WALK = builder.nextAccessor("enderman/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_RAGE_IDLE = builder.nextAccessor("enderman/rage_idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_RAGE_WALK = builder.nextAccessor("enderman/rage_walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        WITHER_SKELETON_WALK = builder.nextAccessor("wither_skeleton/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        WITHER_SKELETON_CHASE = builder.nextAccessor("wither_skeleton/chase", accessor -> new MovementAnimation(0.36f, true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        WITHER_SKELETON_IDLE = builder.nextAccessor("wither_skeleton/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        WITHER_SKELETON_SPECIAL_SPAWN = builder.nextAccessor("wither_skeleton/special_spawn", accessor -> new InvincibleAnimation(0.0f, (AnimationManager.AnimationAccessor<? extends InvincibleAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SPIDER_IDLE = builder.nextAccessor("spider/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        SPIDER_CRAWL = builder.nextAccessor("spider/crawl", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        GOLEM_IDLE = builder.nextAccessor("iron_golem/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM));
        GOLEM_WALK = builder.nextAccessor("iron_golem/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM));
        HOGLIN_IDLE = builder.nextAccessor("hoglin/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.HOGLIN));
        HOGLIN_WALK = builder.nextAccessor("hoglin/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.HOGLIN));
        ILLAGER_IDLE = builder.nextAccessor("illager/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        ILLAGER_WALK = builder.nextAccessor("illager/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        VINDICATOR_IDLE_AGGRESSIVE = builder.nextAccessor("illager/idle_aggressive", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        VINDICATOR_CHASE = builder.nextAccessor("illager/chase", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        EVOKER_CAST_SPELL = builder.nextAccessor("illager/spellcast", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        RAVAGER_IDLE = builder.nextAccessor("ravager/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        RAVAGER_WALK = builder.nextAccessor("ravager/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        VEX_IDLE = builder.nextAccessor("vex/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX));
        VEX_FLIPPING = builder.nextAccessor("vex/flip", accessor -> new StaticAnimation(0.05f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX));
        PIGLIN_IDLE = builder.nextAccessor("piglin/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_WALK = builder.nextAccessor("piglin/walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_ZOMBIFIED_IDLE = builder.nextAccessor("piglin/zombified_idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_ZOMBIFIED_WALK = builder.nextAccessor("piglin/zombified_walk", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_ZOMBIFIED_CHASE = builder.nextAccessor("piglin/zombified_chase", accessor -> new MovementAnimation(true, (AnimationManager.AnimationAccessor<? extends MovementAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_CELEBRATE1 = builder.nextAccessor("piglin/celebrate1", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_CELEBRATE2 = builder.nextAccessor("piglin/celebrate2", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_CELEBRATE3 = builder.nextAccessor("piglin/celebrate3", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        PIGLIN_ADMIRE = builder.nextAccessor("piglin/admire", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        WITHER_IDLE = builder.nextAccessor("wither/idle", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER));
        SPEAR_GUARD = builder.nextAccessor("biped/skill/guard_spear", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_GUARD = builder.nextAccessor("biped/skill/guard_sword", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_DUAL_GUARD = builder.nextAccessor("biped/skill/guard_dualsword", accessor -> new StaticAnimation(true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        GREATSWORD_GUARD = builder.nextAccessor("biped/skill/guard_greatsword", accessor -> new StaticAnimation(0.25f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        UCHIGATANA_GUARD = builder.nextAccessor("biped/skill/guard_uchigatana", accessor -> new StaticAnimation(0.25f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        LONGSWORD_GUARD = builder.nextAccessor("biped/skill/guard_longsword", accessor -> new StaticAnimation(0.25f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        STEEL_WHIRLWIND_CHARGING = builder.nextAccessor("biped/skill/steel_whirlwind_charging", accessor -> new StaticAnimation(0.15f, false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, ReusableSources.CHARGING));
        BIPED_ROLL_FORWARD = builder.nextAccessor("biped/skill/roll_forward", accessor -> (DodgeAnimation)new DodgeAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 0.8f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_SOUND, AnimationEvent.Side.CLIENT).params((SoundEvent)EpicFightSounds.ROLL.get())}));
        BIPED_ROLL_BACKWARD = builder.nextAccessor("biped/skill/roll_backward", accessor -> (DodgeAnimation)new DodgeAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 0.8f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_SOUND, AnimationEvent.Side.CLIENT).params((SoundEvent)EpicFightSounds.ROLL.get())}));
        BIPED_STEP_FORWARD = builder.nextAccessor("biped/skill/step_forward", accessor -> (DodgeAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DodgeAnimation(0.1f, 0.35f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 1.65f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addState(EntityState.LOCKON_ROTATE, true)).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false)).addEvents(AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_STEPPING_SOUND, AnimationEvent.Side.CLIENT)));
        BIPED_STEP_BACKWARD = builder.nextAccessor("biped/skill/step_backward", accessor -> (DodgeAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DodgeAnimation(0.1f, 0.35f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 1.65f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addState(EntityState.LOCKON_ROTATE, true)).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false)).addEvents(AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_STEPPING_SOUND, AnimationEvent.Side.CLIENT)));
        BIPED_STEP_LEFT = builder.nextAccessor("biped/skill/step_left", accessor -> (DodgeAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DodgeAnimation(0.1f, 0.35f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 1.65f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addState(EntityState.LOCKON_ROTATE, true)).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false)).addEvents(AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_STEPPING_SOUND, AnimationEvent.Side.CLIENT)));
        BIPED_STEP_RIGHT = builder.nextAccessor("biped/skill/step_right", accessor -> (DodgeAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DodgeAnimation(0.1f, 0.35f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.6f, 1.65f, (AssetAccessor<? extends Armature>)Armatures.BIPED).addState(EntityState.LOCKON_ROTATE, true)).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false)).addEvents(AnimationEvent.InTimeEvent.create(0.0f, ReusableSources.PLAY_STEPPING_SOUND, AnimationEvent.Side.CLIENT)));
        BIPED_KNOCKDOWN_WAKEUP_LEFT = builder.nextAccessor("biped/skill/knockdown_wakeup_left", accessor -> new DodgeAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.8f, 0.6f, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_KNOCKDOWN_WAKEUP_RIGHT = builder.nextAccessor("biped/skill/knockdown_wakeup_right", accessor -> new DodgeAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends DodgeAnimation>)accessor, 0.8f, 0.6f, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_DEMOLITION_LEAP_CHARGING = builder.nextAccessor("biped/skill/demolition_leap_charge", accessor -> (ActionAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new ActionAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CHARGING)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (self, pose, entitypatch, time, partialTicks) -> {
            if (!self.isStaticAnimation()) {
                return;
            }
            float xRot = Mth.clamp((float)((LivingEntity)entitypatch.getOriginal()).getXRot(), (float)-60.0f, (float)50.0f);
            JointTransform head = pose.orElseEmpty("Head");
            MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(xRot), head.rotation(), head.rotation());
        })).addProperty(AnimationProperty.StaticAnimationProperty.RESET_LIVING_MOTION, (LivingMotions)LivingMotions.IDLE)).newTimePair(0.0f, Float.MAX_VALUE)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, true)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, true));
        BIPED_DEMOLITION_LEAP = builder.nextAccessor("biped/skill/demolition_leap", accessor -> (ActionAnimation)((StaticAnimation)((StaticAnimation)new ActionAnimation(0.05f, 0.4f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.SYNC_CAMERA, true)).newTimePair(0.0f, 1.0f)).addStateRemoveOld(EntityState.UPDATE_LIVING_MOTION, false));
        BIPED_PHANTOM_ASCENT_FORWARD = builder.nextAccessor("biped/skill/phantom_ascent_forward", accessor -> (ActionAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new ActionAnimation(0.05f, 0.7f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addStateRemoveOld(EntityState.MOVEMENT_LOCKED, false)).newTimePair(0.0f, 0.5f)).addStateRemoveOld(EntityState.INACTION, true)).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            entitypatch.playSound((SoundEvent)EpicFightSounds.TUMBLE.get(), 0.0f, 0.0f);
            ((LivingEntity)entitypatch.getOriginal()).level().addAlwaysVisibleParticle((ParticleOptions)EpicFightParticles.AIR_BURST.get(), pos.x, pos.y + (double)((LivingEntity)entitypatch.getOriginal()).getBbHeight() * 0.5, pos.z, 0.0, -1.0, 2.0);
        }, AnimationEvent.Side.CLIENT)));
        BIPED_PHANTOM_ASCENT_BACKWARD = builder.nextAccessor("biped/skill/phantom_ascent_backward", accessor -> (ActionAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new ActionAnimation(0.05f, 0.7f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addStateRemoveOld(EntityState.MOVEMENT_LOCKED, false)).newTimePair(0.0f, 0.5f)).addStateRemoveOld(EntityState.INACTION, true)).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            entitypatch.playSound((SoundEvent)EpicFightSounds.TUMBLE.get(), 0.0f, 0.0f);
            ((LivingEntity)entitypatch.getOriginal()).level().addAlwaysVisibleParticle((ParticleOptions)EpicFightParticles.AIR_BURST.get(), pos.x, pos.y + (double)((LivingEntity)entitypatch.getOriginal()).getBbHeight() * 0.5, pos.z, 0.0, -1.0, 2.0);
        }, AnimationEvent.Side.CLIENT)));
        FIST_AUTO1 = builder.nextAccessor("biped/combat/fist_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.08f, 0.05f, 0.15f, 0.15f, InteractionHand.OFF_HAND, null, ((HumanoidArmature)Armatures.BIPED.get()).toolL, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(3.2f)));
        FIST_AUTO2 = builder.nextAccessor("biped/combat/fist_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.08f, 0.05f, 0.15f, 0.15f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(3.2f)));
        FIST_AUTO3 = builder.nextAccessor("biped/combat/fist_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.08f, 0.05f, 0.15f, 0.5f, InteractionHand.OFF_HAND, null, ((HumanoidArmature)Armatures.BIPED.get()).toolL, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(3.2f)));
        FIST_DASH = builder.nextAccessor("biped/combat/fist_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.06f, 0.05f, 0.15f, 0.3f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).shoulderR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE));
        SWORD_AUTO1 = builder.nextAccessor("biped/combat/sword_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.0f, 0.1f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)));
        SWORD_AUTO2 = builder.nextAccessor("biped/combat/sword_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.05f, 0.15f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)));
        SWORD_AUTO3 = builder.nextAccessor("biped/combat/sword_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.05f, 0.15f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)));
        SWORD_DASH = builder.nextAccessor("biped/combat/sword_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, 0.1f, 0.15f, 0.25f, 0.65f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)));
        GREATSWORD_AUTO1 = builder.nextAccessor("biped/combat/greatsword_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.25f, 0.15f, 0.25f, 0.65f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f))).newTimePair(0.0f, 0.5f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        GREATSWORD_AUTO2 = builder.nextAccessor("biped/combat/greatsword_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.5f, 0.65f, 1.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f))).newTimePair(0.0f, 0.5f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        GREATSWORD_DASH = builder.nextAccessor("biped/combat/greatsword_dash", accessor -> (DashAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DashAttackAnimation(0.2f, 0.2f, 0.35f, 0.6f, 1.2f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, false).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.FINISHER))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(1.0f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false)).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.4f, ReusableSources.FRACTURE_GROUND_SIMPLE, AnimationEvent.Side.CLIENT).params(new Vec3f(0.0f, -0.24f, -2.0f), ((HumanoidArmature)Armatures.BIPED.get()).toolR, 1.1, Float.valueOf(0.55f))}));
        SPEAR_ONEHAND_AUTO = builder.nextAccessor("biped/combat/spear_onehand_auto", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.35f, 0.45f, 0.75f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        SPEAR_TWOHAND_AUTO1 = builder.nextAccessor("biped/combat/spear_twohand_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.2f, 0.3f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f))).newTimePair(0.0f, 0.55f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        SPEAR_TWOHAND_AUTO2 = builder.nextAccessor("biped/combat/spear_twohand_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.2f, 0.3f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        SPEAR_DASH = builder.nextAccessor("biped/combat/spear_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, 0.25f, 0.3f, 0.4f, 0.8f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        TOOL_AUTO1 = builder.nextAccessor("biped/combat/tool_auto1", accessor -> (BasicAttackAnimation)new BasicAttackAnimation(0.13f, 0.05f, 0.15f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).setResourceLocation("epicfight", "biped/combat/sword_auto1"));
        TOOL_AUTO2 = builder.nextAccessor("biped/combat/sword_auto4", accessor -> new BasicAttackAnimation(0.13f, 0.05f, 0.15f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        TOOL_DASH = builder.nextAccessor("biped/combat/tool_dash", accessor -> (DashAttackAnimation)new DashAttackAnimation(0.16f, 0.08f, 0.15f, 0.25f, 0.58f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(1.0f)));
        AXE_DASH = builder.nextAccessor("biped/combat/axe_dash", accessor -> new DashAttackAnimation(0.25f, 0.08f, 0.4f, 0.46f, 0.9f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true));
        SWORD_DUAL_AUTO1 = builder.nextAccessor("biped/combat/sword_dual_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.08f, 0.1f, 0.2f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false));
        SWORD_DUAL_AUTO2 = builder.nextAccessor("biped/combat/sword_dual_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.1f, 0.2f, 0.3f, InteractionHand.OFF_HAND, null, ((HumanoidArmature)Armatures.BIPED.get()).toolL, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).newTimePair(0.0f, 0.2f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false));
        SWORD_DUAL_AUTO3 = builder.nextAccessor("biped/combat/sword_dual_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.25f, 0.25f, 0.35f, 0.6f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolR, null), AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolL, null))})).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f)));
        SWORD_DUAL_DASH = builder.nextAccessor("biped/combat/sword_dual_dash", accessor -> (DashAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DashAttackAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.05f, 0.05f, 0.3f, 0.75f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolR, null), AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolL, null))})).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.RAW_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null));
        UCHIGATANA_AUTO1 = builder.nextAccessor("biped/combat/uchigatana_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.15f, 0.25f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.0f)));
        UCHIGATANA_AUTO2 = builder.nextAccessor("biped/combat/uchigatana_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.2f, 0.3f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.0f)));
        UCHIGATANA_AUTO3 = builder.nextAccessor("biped/combat/uchigatana_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.15f, 0.25f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.0f)));
        UCHIGATANA_DASH = builder.nextAccessor("biped/combat/uchigatana_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, 0.05f, 0.05f, 0.15f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.0f)));
        UCHIGATANA_SHEATHING_AUTO = builder.nextAccessor("biped/combat/uchigatana_sheath_auto", accessor -> (BasicAttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new BasicAttackAnimation(0.05f, 0.0f, 0.1f, 0.65f, ColliderPreset.BATTOJUTSU, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(30.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.multiplier(2.0f))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.adder(3.0f))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_SHARP.get()));
        UCHIGATANA_SHEATHING_DASH = builder.nextAccessor("biped/combat/uchigatana_sheath_dash", accessor -> (DashAttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new DashAttackAnimation(0.05f, 0.05f, 0.2f, 0.35f, 0.65f, ColliderPreset.BATTOJUTSU_DASH, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(30.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.multiplier(2.0f))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.adder(3.0f))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_SHARP.get()));
        AXE_AUTO1 = builder.nextAccessor("biped/combat/axe_auto1", accessor -> new BasicAttackAnimation(0.15f, 0.05f, 0.15f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        AXE_AUTO2 = builder.nextAccessor("biped/combat/axe_auto2", accessor -> new BasicAttackAnimation(0.15f, 0.05f, 0.15f, 0.85f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        LONGSWORD_AUTO1 = builder.nextAccessor("biped/combat/longsword_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.25f, 0.35f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_AUTO2 = builder.nextAccessor("biped/combat/longsword_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.15f, 0.2f, 0.3f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_AUTO3 = builder.nextAccessor("biped/combat/longsword_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.2f, 0.3f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_DASH = builder.nextAccessor("biped/combat/longsword_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, 0.1f, 0.25f, 0.4f, 0.75f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_LIECHTENAUER_AUTO1 = builder.nextAccessor("biped/combat/longsword_liechtenauer_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.15f, 0.25f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_LIECHTENAUER_AUTO2 = builder.nextAccessor("biped/combat/longsword_liechtenauer_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.2f, 0.3f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        LONGSWORD_LIECHTENAUER_AUTO3 = builder.nextAccessor("biped/combat/longsword_liechtenauer_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.25f, 0.1f, 0.2f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        TACHI_AUTO1 = builder.nextAccessor("biped/combat/tachi_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)((StaticAnimation)new BasicAttackAnimation(0.1f, 0.35f, 0.4f, 0.55f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 3));
        TACHI_AUTO2 = builder.nextAccessor("biped/combat/tachi_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.15f, 0.2f, 0.3f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        TACHI_AUTO3 = builder.nextAccessor("biped/combat/tachi_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.15f, 0.2f, 0.3f, 0.85f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        TACHI_DASH = builder.nextAccessor("biped/combat/tachi_dash", accessor -> (DashAttackAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, 0.3f, 0.3f, 0.4f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f)));
        DAGGER_AUTO1 = builder.nextAccessor("biped/combat/dagger_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.05f, 0.15f, 0.25f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_AUTO2 = builder.nextAccessor("biped/combat/dagger_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.0f, 0.1f, 0.25f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_AUTO3 = builder.nextAccessor("biped/combat/dagger_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.2f, 0.25f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DASH = builder.nextAccessor("biped/combat/dagger_dash", accessor -> (DashAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new DashAttackAnimation(0.05f, 0.1f, 0.2f, 0.25f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, true)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f))).newTimePair(0.0f, 0.4f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false)).newConditionalTimePair(entitypatch -> entitypatch.isLastAttackSuccess() ? 1 : 0, 0.4f, 0.6f)).addConditionalState(0, EntityState.CAN_BASIC_ATTACK, false)).addConditionalState(1, EntityState.CAN_BASIC_ATTACK, true));
        DAGGER_DUAL_AUTO1 = builder.nextAccessor("biped/combat/dagger_dual_auto1", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.1f, 0.2f, 0.25f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DUAL_AUTO2 = builder.nextAccessor("biped/combat/dagger_dual_auto2", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.0f, 0.1f, 0.16f, InteractionHand.OFF_HAND, null, ((HumanoidArmature)Armatures.BIPED.get()).toolL, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DUAL_AUTO3 = builder.nextAccessor("biped/combat/dagger_dual_auto3", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.05f, 0.0f, 0.1f, 0.2f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DUAL_AUTO4 = builder.nextAccessor("biped/combat/dagger_dual_auto4", accessor -> (BasicAttackAnimation)((StaticAnimation)new BasicAttackAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.1f, 0.1f, 0.2f, 0.2f, 0.2f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).toolL, null), new AttackAnimation.Phase(0.2f, 0.2f, 0.3f, 0.6f, 0.6f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null)})).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DUAL_DASH = builder.nextAccessor("biped/combat/dagger_dual_dash", accessor -> (DashAttackAnimation)((StaticAnimation)((StaticAnimation)new DashAttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends DashAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase[]{new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.3f, 0.65f, Float.MAX_VALUE, InteractionHand.MAIN_HAND, AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolR, null), AttackAnimation.JointColliderPair.of(((HumanoidArmature)Armatures.BIPED.get()).toolL, null))})).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true));
        TRIDENT_AUTO1 = builder.nextAccessor("biped/combat/trident_auto1", accessor -> new BasicAttackAnimation(0.3f, 0.05f, 0.16f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        TRIDENT_AUTO2 = builder.nextAccessor("biped/combat/trident_auto2", accessor -> new BasicAttackAnimation(0.05f, 0.25f, 0.36f, 0.55f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        TRIDENT_AUTO3 = builder.nextAccessor("biped/combat/trident_auto3", accessor -> new BasicAttackAnimation(0.2f, 0.3f, 0.46f, 0.9f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends BasicAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_AIR_SLASH = builder.nextAccessor("biped/combat/sword_airslash", accessor -> new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_DUAL_AIR_SLASH = builder.nextAccessor("biped/combat/sword_dual_airslash", accessor -> new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.5f, ColliderPreset.DUAL_SWORD_AIR_SLASH, ((HumanoidArmature)Armatures.BIPED.get()).torso, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        UCHIGATANA_AIR_SLASH = builder.nextAccessor("biped/combat/uchigatana_airslash", accessor -> new AirSlashAnimation(0.1f, 0.05f, 0.16f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        UCHIGATANA_SHEATH_AIR_SLASH = builder.nextAccessor("biped/combat/uchigatana_sheath_airslash", accessor -> (AirSlashAnimation)((StaticAnimation)((AttackAnimation)((AttackAnimation)new AirSlashAnimation(0.1f, 0.1f, 0.16f, 0.3f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, ValueModifier.adder(30.0f))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.adder(2.0f))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)((SoundEvent)EpicFightSounds.WHOOSH_SHARP.get()))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(2.0f)));
        SPEAR_ONEHAND_AIR_SLASH = builder.nextAccessor("biped/combat/spear_onehand_airslash", accessor -> new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SPEAR_TWOHAND_AIR_SLASH = builder.nextAccessor("biped/combat/spear_twohand_airslash", accessor -> (AirSlashAnimation)new AirSlashAnimation(0.1f, 0.25f, 0.36f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.FINISHER)));
        LONGSWORD_AIR_SLASH = builder.nextAccessor("biped/combat/longsword_airslash", accessor -> new AirSlashAnimation(0.1f, 0.3f, 0.41f, 0.5f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        GREATSWORD_AIR_SLASH = builder.nextAccessor("biped/combat/greatsword_airslash", accessor -> (AirSlashAnimation)new AirSlashAnimation(0.1f, 0.5f, 0.55f, 0.71f, 0.75f, false, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.FINISHER)));
        FIST_AIR_SLASH = builder.nextAccessor("biped/combat/fist_airslash", accessor -> (AirSlashAnimation)((StaticAnimation)new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(4.0f)));
        DAGGER_AIR_SLASH = builder.nextAccessor("biped/combat/dagger_airslash", accessor -> (AirSlashAnimation)((StaticAnimation)new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f)));
        DAGGER_DUAL_AIR_SLASH = builder.nextAccessor("biped/combat/dagger_dual_airslash", accessor -> (AirSlashAnimation)((StaticAnimation)((StaticAnimation)new AirSlashAnimation(0.1f, 0.15f, 0.26f, 0.4f, ColliderPreset.DUAL_DAGGER_AIR_SLASH, ((HumanoidArmature)Armatures.BIPED.get()).torso, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.0f))).setResourceLocation("epicfight", "biped/combat/sword_dual_airslash"));
        AXE_AIRSLASH = builder.nextAccessor("biped/combat/axe_airslash", accessor -> new AirSlashAnimation(0.1f, 0.3f, 0.4f, 0.65f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AirSlashAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_MOUNT_ATTACK = builder.nextAccessor("biped/combat/sword_mount_attack", accessor -> new MountAttackAnimation(0.16f, 0.1f, 0.2f, 0.25f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends MountAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SPEAR_MOUNT_ATTACK = builder.nextAccessor("biped/combat/spear_mount_attack", accessor -> (MountAttackAnimation)((StaticAnimation)new MountAttackAnimation(0.16f, 0.38f, 0.38f, 0.45f, 0.8f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends MountAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_ONEHAND1 = builder.nextAccessor("biped/combat/mob_onehand1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.08f, 0.45f, 0.55f, 0.66f, 0.95f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_ONEHAND2 = builder.nextAccessor("biped/combat/mob_onehand2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.08f, 0.45f, 0.5f, 0.61f, 0.95f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_GREATSWORD = builder.nextAccessor("biped/combat/mob_greatsword1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.45f, 0.85f, 0.95f, 2.2f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_TACHI = builder.nextAccessor("biped/combat/mob_tachi_special", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.15f, 0.25f, 0.35f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SPEAR_ONEHAND = builder.nextAccessor("biped/combat/mob_spear_onehand", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.15f, 0.4f, 0.5f, 1.1f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SPEAR_TWOHAND1 = builder.nextAccessor("biped/combat/mob_spear_twohand1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.15f, 0.4f, 0.5f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SPEAR_TWOHAND2 = builder.nextAccessor("biped/combat/mob_spear_twohand2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.15f, 0.4f, 0.5f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SPEAR_TWOHAND3 = builder.nextAccessor("biped/combat/mob_spear_twohand3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.15f, 0.4f, 0.5f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SWORD_DUAL1 = builder.nextAccessor("biped/combat/mob_sword_dual1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.35f, 0.4f, 0.5f, 0.55f, 0.55f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).toolL, null), new AttackAnimation.Phase(0.55f, 0.55f, 0.65f, 0.75f, 1.15f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SWORD_DUAL2 = builder.nextAccessor("biped/combat/mob_sword_dual2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.3f, 0.3f, 0.45f, 0.55f, 0.55f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).toolL, null), new AttackAnimation.Phase(0.55f, 0.55f, 0.65f, 0.75f, 1.15f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_SWORD_DUAL3 = builder.nextAccessor("biped/combat/mob_sword_dual3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.25f, 0.85f, 0.95f, 1.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true));
        BIPED_MOB_LONGSWORD1 = builder.nextAccessor("biped/combat/mob_longsword1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.15f, 0.25f, 0.35f, 0.45f, 0.65f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(0.65f, 0.85f, 1.0f, 1.1f, 1.55f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_LONGSWORD2 = builder.nextAccessor("biped/combat/mob_longsword2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.25f, 0.3f, 0.45f, 0.55f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_UCHIGATANA1 = builder.nextAccessor("biped/combat/mob_uchigatana1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.05f, 0.3f, 0.2f, 0.3f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_UCHIGATANA2 = builder.nextAccessor("biped/combat/mob_uchigatana2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.01f, 0.01f, 0.1f, 0.55f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_UCHIGATANA3 = builder.nextAccessor("biped/combat/mob_uchigatana3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.01f, 0.1f, 0.2f, 0.7f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_DAGGER_ONEHAND1 = builder.nextAccessor("biped/combat/mob_dagger_onehand1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.05f, 0.15f, 0.25f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_DAGGER_ONEHAND2 = builder.nextAccessor("biped/combat/mob_dagger_onehand2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.05f, 0.01f, 0.1f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_DAGGER_ONEHAND3 = builder.nextAccessor("biped/combat/mob_dagger_onehand3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.3f, 0.5f, 0.6f, 0.9f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_DAGGER_TWOHAND1 = builder.nextAccessor("biped/combat/mob_dagger_twohand1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.0f, 0.05f, 0.15f, 0.3f, 0.3f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(0.3f, 0.3f, 0.3f, 0.4f, 0.5f, 0.5f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).toolL, null), new AttackAnimation.Phase(0.5f, 0.5f, 0.55f, 0.65f, 1.0f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_DAGGER_TWOHAND2 = builder.nextAccessor("biped/combat/mob_dagger_twohand2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.25f, 0.75f, 0.85f, 1.0f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        BIPED_MOB_THROW = builder.nextAccessor("biped/combat/mob_throw", accessor -> new RangedAttackAnimation(0.11f, 0.1f, 0.45f, 0.49f, 0.95f, null, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends RangedAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_GUARD_HIT = builder.nextAccessor("biped/skill/guard_sword_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_GUARD_ACTIVE_HIT1 = builder.nextAccessor("biped/skill/guard_sword_hit_active1", accessor -> new GuardAnimation(0.05f, 0.2f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_GUARD_ACTIVE_HIT2 = builder.nextAccessor("biped/skill/guard_sword_hit_active2", accessor -> new GuardAnimation(0.05f, 0.2f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_GUARD_ACTIVE_HIT3 = builder.nextAccessor("biped/skill/guard_sword_hit_active3", accessor -> new GuardAnimation(0.05f, 0.2f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        LONGSWORD_GUARD_ACTIVE_HIT1 = builder.nextAccessor("biped/skill/guard_longsword_hit_active1", accessor -> new GuardAnimation(0.05f, 0.2f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        LONGSWORD_GUARD_ACTIVE_HIT2 = builder.nextAccessor("biped/skill/guard_longsword_hit_active2", accessor -> new GuardAnimation(0.05f, 0.2f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWORD_DUAL_GUARD_HIT = builder.nextAccessor("biped/skill/guard_dualsword_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_COMMON_NEUTRALIZED = builder.nextAccessor("biped/skill/guard_break1", accessor -> new LongHitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        GREATSWORD_GUARD_BREAK = builder.nextAccessor("biped/skill/guard_break2", accessor -> new LongHitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        LONGSWORD_GUARD_HIT = builder.nextAccessor("biped/skill/guard_longsword_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SPEAR_GUARD_HIT = builder.nextAccessor("biped/skill/guard_spear_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        GREATSWORD_GUARD_HIT = builder.nextAccessor("biped/skill/guard_greatsword_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        UCHIGATANA_GUARD_HIT = builder.nextAccessor("biped/skill/guard_uchigatana_hit", accessor -> new GuardAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends GuardAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        METEOR_SLAM = builder.nextAccessor("biped/skill/greatsword_slam", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.05f, 0.0f, 0.2f, 0.3f, 1.0f, ColliderPreset.GREATSWORD, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).removeProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            if (self.isLinkAnimation()) {
                return;
            }
            HitResult hitResult = ((LivingEntity)entitypatch.getOriginal()).pick(50.0, 1.0f, false);
            Vec3 to = hitResult.getLocation();
            Vec3 from = ((LivingEntity)entitypatch.getOriginal()).position();
            Vec3 correction = to.subtract(from).normalize().scale(5.0);
            TransformSheet correctedCoord = self.getCoord().getCorrectedModelCoord(entitypatch, from, to.add(correction), 0, 2);
            transformSheet.readFrom(correctedCoord);
        })).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            PlayerPatch playerpatch;
            Optional<SkillContainer> skill;
            if (0.2f > elapsedTime && entitypatch instanceof PlayerPatch && (skill = (playerpatch = (PlayerPatch)entitypatch).getSkillContainerFor(EpicFightSkills.METEOR_STRIKE)).isPresent()) {
                return (float)Math.sqrt(7.0f / MeteorSlamSkill.getFallDistance(skill.get()));
            }
            return 1.0f;
        })).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> entitypatch.playSound((SoundEvent)EpicFightSounds.ENTITY_MOVE.get(), 1.0f, 0.0f, 0.0f), AnimationEvent.Side.CLIENT))).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.25f, ReusableSources.FRACTURE_METEOR_STRIKE, AnimationEvent.Side.SERVER).params(new Vec3f(0.0f, -0.2f, -1.8f), ((HumanoidArmature)Armatures.BIPED.get()).toolR, Float.valueOf(0.3f))}));
        REVELATION_ONEHAND = builder.nextAccessor("biped/skill/revelation_normal", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new AttackAnimation(0.05f, 0.0f, 0.05f, 0.1f, 0.35f, ColliderPreset.FIST, ((HumanoidArmature)Armatures.BIPED.get()).legR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.WHOOSH.get())).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (SoundEvent)((SoundEvent)EpicFightSounds.BLUNT_HIT.get()))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.COUNTER))).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (StunType)StunType.NEUTRALIZE)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.setter(1.0f))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (ValueModifier)ValueModifier.setter(0.5f))).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (ValueModifier)ValueModifier.setter(0.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.setter(2.0f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_TARGET_LOCATION_ROTATION)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE));
        REVELATION_TWOHAND = builder.nextAccessor("biped/skill/revelation_twohand", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new AttackAnimation(0.1f, 0.0f, 0.05f, 0.1f, 0.35f, ColliderPreset.FIST_FIXED, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.WHOOSH.get())).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.HIT_BLUNT)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (SoundEvent)((SoundEvent)EpicFightSounds.BLUNT_HIT.get()))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.COUNTER))).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (StunType)StunType.NEUTRALIZE)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.setter(1.0f))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (ValueModifier)ValueModifier.setter(0.5f))).addProperty(AnimationProperty.AttackPhaseProperty.ARMOR_NEGATION_MODIFIER, (ValueModifier)ValueModifier.setter(0.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.setter(2.0f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_TARGET_LOCATION_ROTATION)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE));
        BIPED_HIT_SHORT = builder.nextAccessor("biped/combat/hit_short", accessor -> new HitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends HitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HIT_LONG = builder.nextAccessor("biped/combat/hit_long", accessor -> new LongHitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_HIT_ON_MOUNT = builder.nextAccessor("biped/combat/hit_on_mount", accessor -> (LongHitAnimation)((StaticAnimation)((StaticAnimation)new LongHitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.ON_ITEM_CHANGE_EVENT, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK_WHEN_MOUNT_AND_ITEM_CHANGED, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.SET_TOOLS_BACK_WHEN_MOUNT, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.REVERT_TO_HANDS, AnimationEvent.Side.CLIENT)));
        BIPED_LANDING = builder.nextAccessor("biped/living/landing", accessor -> new LongHitAnimation(0.03f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_KNOCKDOWN = builder.nextAccessor("biped/combat/knockdown", accessor -> new KnockdownAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends KnockdownAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        BIPED_DEATH = builder.nextAccessor("biped/living/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        CREEPER_HIT_SHORT = builder.nextAccessor("creeper/hit_short", accessor -> new HitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends HitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.CREEPER));
        CREEPER_HIT_LONG = builder.nextAccessor("creeper/hit_long", accessor -> new LongHitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.CREEPER));
        CREEPER_DEATH = builder.nextAccessor("creeper/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.CREEPER));
        ENDERMAN_HIT_SHORT = builder.nextAccessor("enderman/hit_short", accessor -> new HitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends HitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_HIT_LONG = builder.nextAccessor("enderman/hit_long", accessor -> new LongHitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_NEUTRALIZED = builder.nextAccessor("enderman/neutralized", accessor -> new LongHitAnimation(0.18f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_CONVERT_RAGE = builder.nextAccessor("enderman/convert_rage", accessor -> new InvincibleAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends InvincibleAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_TP_KICK1 = builder.nextAccessor("enderman/tp_kick1", accessor -> new AttackAnimation(0.06f, 0.15f, 0.3f, 0.4f, 1.0f, ColliderPreset.ENDERMAN_LIMB, ((EndermanArmature)Armatures.ENDERMAN.get()).legR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_TP_KICK2 = builder.nextAccessor("enderman/tp_kick2", accessor -> new AttackAnimation(0.16f, 0.15f, 0.25f, 0.45f, 1.0f, ColliderPreset.ENDERMAN_LIMB, ((EndermanArmature)Armatures.ENDERMAN.get()).legR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_KICK1 = builder.nextAccessor("enderman/rush_kick", accessor -> new AttackAnimation(0.16f, 0.66f, 0.7f, 0.81f, 1.6f, ColliderPreset.ENDERMAN_LIMB, ((EndermanArmature)Armatures.ENDERMAN.get()).legL, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.setter(4.0f)));
        ENDERMAN_KICK2 = builder.nextAccessor("enderman/jump_kick", accessor -> new AttackAnimation(0.16f, 0.8f, 0.8f, 0.9f, 1.3f, ColliderPreset.ENDERMAN_LIMB, ((EndermanArmature)Armatures.ENDERMAN.get()).legR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_KNEE = builder.nextAccessor("enderman/knee", accessor -> new AttackAnimation(0.16f, 0.25f, 0.25f, 0.31f, 1.0f, ColliderPreset.FIST, ((EndermanArmature)Armatures.ENDERMAN.get()).legR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.LONG));
        ENDERMAN_KICK_COMBO = builder.nextAccessor("enderman/kick_twice", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN, new AttackAnimation.Phase(0.0f, 0.15f, 0.15f, 0.21f, 0.46f, 0.6f, ((EndermanArmature)Armatures.ENDERMAN.get()).legR, ColliderPreset.ENDERMAN_LIMB), new AttackAnimation.Phase(0.6f, 0.75f, 0.75f, 0.81f, 1.6f, Float.MAX_VALUE, ((EndermanArmature)Armatures.ENDERMAN.get()).legL, ColliderPreset.ENDERMAN_LIMB))).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true));
        ENDERMAN_GRASP = builder.nextAccessor("enderman/grasp", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.06f, 0.5f, 0.45f, 1.0f, 1.0f, ColliderPreset.ENDERMAN_LIMB, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        ENDERMAN_DEATH = builder.nextAccessor("enderman/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN));
        ENDERMAN_TP_EMERGENCE = builder.nextAccessor("enderman/teleport", accessor -> (ActionAnimation)new ActionAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.ENDERMAN).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true));
        DRAGON_IDLE = builder.nextAccessor("dragon/idle", accessor -> new StaticAnimation(0.6f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON));
        DRAGON_WALK = builder.nextAccessor("dragon/walk", accessor -> (EnderDragonWalkAnimation)new EnderDragonWalkAnimation(0.35f, (AnimationManager.AnimationAccessor<? extends EnderDragonWalkAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, IntIntPair.of((int)0, (int)3), 0.12f, 0, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, IntIntPair.of((int)2, (int)5), 0.12f, 2, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, IntIntPair.of((int)2, (int)5), 0.1344f, 4, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, IntIntPair.of((int)0, (int)3), 0.1344f, 2, new boolean[]{true, true, true}))));
        DRAGON_FLY = builder.nextAccessor("dragon/fly", accessor -> new StaticAnimation(0.35f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addEvents(AnimationEvent.InTimeEvent.create(0.4f, ReusableSources.WING_FLAP, AnimationEvent.Side.CLIENT)));
        DRAGON_DEATH = builder.nextAccessor("dragon/death", accessor -> new EnderDragonDeathAnimation(1.0f, (AnimationManager.AnimationAccessor<? extends EnderDragonDeathAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON));
        DRAGON_GROUND_TO_FLY = builder.nextAccessor("dragon/ground_to_fly", accessor -> (EnderDragonActionAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.25f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)3, (int)7), 0.12f, 0, new boolean[]{true, false, false, false}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)3, (int)7), 0.12f, 0, new boolean[]{true, false, false, false}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)4, (int)7), 0.1344f, 0, new boolean[]{true, false, false, false}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)4, (int)7), 0.1344f, 0, new boolean[]{true, false, false, false})))).addEvents(AnimationEvent.InTimeEvent.create(0.25f, ReusableSources.WING_FLAP, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(1.05f, ReusableSources.WING_FLAP, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(1.45f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch enderDragonPatch = (EnderDragonPatch)entitypatch;
                enderDragonPatch.setFlyingPhase();
            }
        }, AnimationEvent.Side.BOTH)));
        DRAGON_FLY_TO_GROUND = builder.nextAccessor("dragon/fly_to_ground", accessor -> (EnderDragonDynamicActionAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new EnderDragonDynamicActionAnimation(0.35f, (AnimationManager.AnimationAccessor<? extends EnderDragonDynamicActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_TIME, (TimePairList)TimePairList.create(0.0f, 1.35f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            if (!self.isLinkAnimation() && entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch dragonpatch = (EnderDragonPatch)entitypatch;
                TransformSheet transform = self.getCoord().copyAll();
                Vec3 dragonpos = ((EnderDragon)dragonpatch.getOriginal()).position();
                Vec3 targetpos = ((DragonLandingPhase)((EnderDragon)dragonpatch.getOriginal()).getPhaseManager().getPhase(PatchedPhases.LANDING)).getLandingPosition();
                float horizontalDistance = (float)dragonpos.subtract(0.0, dragonpos.y, 0.0).distanceTo(targetpos.subtract(0.0, targetpos.y, 0.0));
                float verticalDistance = (float)Math.abs(dragonpos.y - targetpos.y);
                JointTransform jt0 = transform.getKeyframes()[0].transform();
                JointTransform jt1 = transform.getKeyframes()[1].transform();
                JointTransform jt2 = transform.getKeyframes()[2].transform();
                OpenMatrix4f coordReverse = OpenMatrix4f.createRotatorDeg(90.0f, Vec3f.X_AXIS);
                Vec3f jointCoord = OpenMatrix4f.transform3v(coordReverse, new Vec3f(jt0.translation().x, verticalDistance, horizontalDistance), null);
                jt0.translation().set(jointCoord);
                jt1.translation().set(MathUtils.lerpVector(jt0.translation(), jt2.translation(), transform.getKeyframes()[1].time() / transform.getKeyframes()[2].time()));
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom(TransformSheet.EMPTY_SHEET);
            }
        })).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)4), 0.12f, 9, new boolean[]{false, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)4), 0.12f, 9, new boolean[]{false, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 7, new boolean[]{false, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 7, new boolean[]{false, false, false, true})))).addEvents(AnimationEvent.InTimeEvent.create(0.3f, ReusableSources.WING_FLAP, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(1.1f, (entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), 0.0f, 0.0f);
            LivingEntity original = (LivingEntity)entitypatch.getOriginal();
            BlockPos blockpos = original.level().getHeightmapPos(Heightmap.Types.WORLD_SURFACE, original.blockPosition());
            original.level().addParticle((ParticleOptions)EpicFightParticles.GROUND_SLAM.get(), (double)blockpos.getX(), (double)blockpos.getY(), (double)blockpos.getZ(), 3.0, 100.0, 1.0);
        }, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(1.1f, (entitypatch, animation, params) -> {
            LivingEntity original = (LivingEntity)entitypatch.getOriginal();
            EpicFightDamageSource extDamageSource = EpicFightDamageSources.mobAttack(original).setAnimation(DRAGON_FLY_TO_GROUND).setStunType(StunType.KNOCKDOWN);
            for (Entity entity : original.level().getEntities((Entity)original, original.getBoundingBox().deflate(3.0, 0.0, 3.0))) {
                entity.hurt((DamageSource)extDamageSource, 6.0f);
            }
        }, AnimationEvent.Side.SERVER)));
        DRAGON_ATTACK1 = builder.nextAccessor("dragon/attack1", accessor -> (EnderDragonAttackAnimation)((StaticAnimation)((StaticAnimation)new EnderDragonAttackAnimation(0.35f, 0.4f, 0.65f, 0.76f, 1.9f, ColliderPreset.DRAGON_LEG, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, (AnimationManager.AnimationAccessor<? extends EnderDragonAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN)).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)2, (int)4), 0.12f, 0, new boolean[]{true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)5), 0.12f, 0, new boolean[]{false, false, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, null, 0.1344f, 0, new boolean[0]), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)1, (int)4), 0.1344f, 0, new boolean[]{true, false, true})))).addEvents(AnimationEvent.InTimeEvent.create(0.65f, (entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), 0.0f, 0.0f);
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch dragonpatch = (EnderDragonPatch)entitypatch;
                dragonpatch.getIKSimulator().getRunningObject(((DragonArmature)Armatures.DRAGON.get()).legFrontR3).ifPresent(ikObject -> {
                    Vec3f tipPosition = ikObject.getDestination();
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.GROUND_SLAM.get(), (double)tipPosition.x, (double)tipPosition.y, (double)tipPosition.z, 0.5, 100.0, 0.5);
                });
            }
        }, AnimationEvent.Side.CLIENT)));
        DRAGON_ATTACK2 = builder.nextAccessor("dragon/attack2", accessor -> (EnderDragonAttackAnimation)((StaticAnimation)new EnderDragonAttackAnimation(0.35f, 0.25f, 0.45f, 0.66f, 0.75f, ColliderPreset.DRAGON_LEG, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, (AnimationManager.AnimationAccessor<? extends EnderDragonAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON)).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)1, (int)4), 0.12f, 0, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, null, 0.1344f, 0, new boolean[0]), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, null, 0.1344f, 0, new boolean[0]))));
        DRAGON_ATTACK3 = builder.nextAccessor("dragon/attack3", accessor -> (EnderDragonAttackAnimation)((StaticAnimation)new EnderDragonAttackAnimation(0.35f, 0.25f, 0.45f, 0.66f, 0.75f, ColliderPreset.DRAGON_LEG, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, (AnimationManager.AnimationAccessor<? extends EnderDragonAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON)).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)1, (int)4), 0.12f, 0, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, null, 0.1344f, 0, new boolean[0]), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, null, 0.1344f, 0, new boolean[0]))));
        DRAGON_ATTACK4 = builder.nextAccessor("dragon/attack4", accessor -> (EnderDragonAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new EnderDragonAttackAnimation(0.35f, 0.5f, 1.15f, 1.26f, 1.9f, ColliderPreset.DRAGON_BODY, ((DragonArmature)Armatures.DRAGON.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends EnderDragonAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)7), 0.12f, 0, new boolean[]{false, false, false, false, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)7), 0.12f, 0, new boolean[]{false, false, false, false, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)3, (int)8), 0.1344f, 0, new boolean[]{false, false, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)3, (int)8), 0.1344f, 0, new boolean[]{false, false, false, false, true})))).addEvents(AnimationEvent.InTimeEvent.create(1.2f, (entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), 0.0f, 0.0f);
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch dragonpatch = (EnderDragonPatch)entitypatch;
                dragonpatch.getIKSimulator().getRunningObject(((DragonArmature)Armatures.DRAGON.get()).legFrontR3).ifPresent(ikObject -> {
                    Vec3f tipPosition = ikObject.getDestination();
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.GROUND_SLAM.get(), (double)tipPosition.x, (double)tipPosition.y, (double)tipPosition.z, 3.0, 100.0, 1.0);
                });
            }
        }, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(1.85f, (entitypatch, animation, params) -> ((Animator)entitypatch.getAnimator()).reserveAnimation(DRAGON_ATTACK4_RECOVERY), AnimationEvent.Side.BOTH)));
        DRAGON_ATTACK4_RECOVERY = builder.nextAccessor("dragon/attack4_recovery", accessor -> (EnderDragonActionAnimation)new EnderDragonActionAnimation(0.35f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{true, false, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)3), 0.12f, 0, new boolean[]{true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)5), 0.1344f, 0, new boolean[]{true, true, false, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, false, false}))));
        DRAGON_FIREBALL = builder.nextAccessor("dragon/fireball", accessor -> (EnderDragonActionAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)5), 0.12f, 0, new boolean[]{true, true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)5), 0.12f, 0, new boolean[]{true, true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)5), 0.1344f, 0, new boolean[]{true, true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)5), 0.1344f, 0, new boolean[]{true, true, true, true, true})))).addEvents(AnimationEvent.InTimeEvent.create(0.65f, (entitypatch, animation, params) -> {
            LivingEntity original = (LivingEntity)entitypatch.getOriginal();
            LivingEntity target = entitypatch.getTarget();
            Vec3 pos = original.position();
            Vec3 toTarget = target.position().subtract(original.position()).normalize().scale((double)original.getBbWidth() * 0.5);
            double d6 = (float)(pos.x + toTarget.x);
            double d7 = (float)(pos.y + 2.0);
            double d8 = (float)(pos.z + toTarget.z);
            double d9 = target.getX() - d6;
            double d10 = target.getY(0.5) - d7;
            double d11 = target.getZ() - d8;
            if (!original.isSilent()) {
                original.level().levelEvent(null, 1017, original.blockPosition(), 0);
            }
            DragonFireball dragonfireball = new DragonFireball(original.level(), original, d9, d10, d11);
            dragonfireball.moveTo(d6, d7, d8, 0.0f, 0.0f);
            original.level().addFreshEntity((Entity)dragonfireball);
        }, AnimationEvent.Side.SERVER)));
        DRAGON_AIRSTRIKE = builder.nextAccessor("dragon/airstrike", accessor -> new StaticAnimation(0.35f, true, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addEvents(AnimationEvent.InTimeEvent.create(0.3f, ReusableSources.WING_FLAP, AnimationEvent.Side.CLIENT)));
        DRAGON_BACKJUMP_PREPARE = builder.nextAccessor("dragon/backjump_prepare", accessor -> (EnderDragonActionAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.35f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true})))).addEvents(AnimationEvent.InTimeEvent.create(0.3f, (entitypatch, animation, params) -> ((Animator)entitypatch.getAnimator()).reserveAnimation(DRAGON_BACKJUMP_MOVE), AnimationEvent.Side.BOTH)));
        DRAGON_BACKJUMP_MOVE = builder.nextAccessor("dragon/backjump_move", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.0f, 10.0f, 10.0f, 10.0f, 10.0f, ColliderPreset.FIST, ((DragonArmature)Armatures.DRAGON.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, MoveCoordFunctions.RAW_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addEvents(AnimationEvent.InTimeEvent.create(1.0f, (entitypatch, animation, params) -> ((Animator)entitypatch.getAnimator()).reserveAnimation(DRAGON_BACKJUMP_RECOVERY), AnimationEvent.Side.BOTH)));
        DRAGON_BACKJUMP_RECOVERY = builder.nextAccessor("dragon/backjump_recovery", accessor -> (EnderDragonActionAnimation)((StaticAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.0f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{false, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{false, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true})))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addEvents(AnimationEvent.InTimeEvent.create(0.15f, (entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.SLAM_HEAVY.get(), 0.0f, 0.0f);
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch dragonpatch = (EnderDragonPatch)entitypatch;
                dragonpatch.getIKSimulator().getRunningObject(((DragonArmature)Armatures.DRAGON.get()).legFrontR3).ifPresent(ikObject -> {
                    Vec3f tipPosition = ikObject.getDestination();
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.GROUND_SLAM.get(), (double)tipPosition.x, (double)tipPosition.y, (double)tipPosition.z, 3.0, 100.0, 1.0);
                });
            }
        }, AnimationEvent.Side.CLIENT)));
        DRAGON_CRYSTAL_LINK = builder.nextAccessor("dragon/crystal_link", accessor -> (EnderDragonActionAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.5f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)2), 0.12f, 0, new boolean[]{true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)2), 0.12f, 0, new boolean[]{true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)2), 0.1344f, 0, new boolean[]{true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)2), 0.1344f, 0, new boolean[]{true, true})))).addEvents(AnimationEvent.InTimeEvent.create(7.0f, (entitypatch, animation, params) -> {
            ((LivingEntity)entitypatch.getOriginal()).playSound(SoundEvents.ENDER_DRAGON_GROWL, 7.0f, 0.8f + ((LivingEntity)entitypatch.getOriginal()).getRandom().nextFloat() * 0.3f);
            ((LivingEntity)entitypatch.getOriginal()).setHealth(((LivingEntity)entitypatch.getOriginal()).getMaxHealth());
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch dragonpatch = (EnderDragonPatch)entitypatch;
                ((EnderDragon)dragonpatch.getOriginal()).getPhaseManager().setPhase(PatchedPhases.GROUND_BATTLE);
                dragonpatch.setStunShield(0.0f);
            }
        }, AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create(7.0f, (entitypatch, animation, params) -> {
            Object original = entitypatch.getOriginal();
            original.level().addParticle((ParticleOptions)EpicFightParticles.FORCE_FIELD_END.get(), original.getX(), original.getY() + 2.0, original.getZ(), 0.0, 0.0, 0.0);
        }, AnimationEvent.Side.CLIENT)));
        DRAGON_NEUTRALIZED = builder.nextAccessor("dragon/neutralized", accessor -> (EnderDragonActionAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)4), 0.12f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true})))).addEvents(AnimationEvent.InTimeEvent.create(3.95f, (entitypatch, animation, params) -> ((Animator)entitypatch.getAnimator()).playAnimation(DRAGON_NEUTRALIZED_RECOVERY, 0.0f), AnimationEvent.Side.BOTH)));
        DRAGON_NEUTRALIZED_RECOVERY = builder.nextAccessor("dragon/neutralized_recovery", accessor -> (EnderDragonActionAnimation)((StaticAnimation)new EnderDragonActionAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends EnderDragonActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.DRAGON).addProperty(AnimationProperty.StaticAnimationProperty.IK_DEFINITION, List.of(InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontL1, ((DragonArmature)Armatures.DRAGON.get()).legFrontL3, null, IntIntPair.of((int)0, (int)5), 0.12f, 0, new boolean[]{true, true, true, false, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legFrontR1, ((DragonArmature)Armatures.DRAGON.get()).legFrontR3, null, IntIntPair.of((int)0, (int)5), 0.12f, 0, new boolean[]{true, false, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackL1, ((DragonArmature)Armatures.DRAGON.get()).legBackL3, null, IntIntPair.of((int)0, (int)5), 0.1344f, 0, new boolean[]{true, true, true, true, true}), InverseKinematicsSimulator.InverseKinematicsDefinition.create(((DragonArmature)Armatures.DRAGON.get()).legBackR1, ((DragonArmature)Armatures.DRAGON.get()).legBackR3, null, IntIntPair.of((int)0, (int)4), 0.1344f, 0, new boolean[]{true, true, true, true})))).addEvents(AnimationEvent.InTimeEvent.create(1.6f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch enderdragonpatch = (EnderDragonPatch)entitypatch;
                ((DragonGroundBattlePhase)((EnderDragon)enderdragonpatch.getOriginal()).getPhaseManager().getPhase(PatchedPhases.GROUND_BATTLE)).fly();
            }
        }, AnimationEvent.Side.SERVER)));
        SPIDER_ATTACK = builder.nextAccessor("spider/attack", accessor -> new AttackAnimation(0.15f, 0.31f, 0.31f, 0.36f, 0.44f, ColliderPreset.SPIDER, ((SpiderArmature)Armatures.SPIDER.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        SPIDER_JUMP_ATTACK = builder.nextAccessor("spider/jump_attack", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.25f, 0.5f, 0.6f, 1.0f, ColliderPreset.SPIDER, ((SpiderArmature)Armatures.SPIDER.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true));
        SPIDER_HIT = builder.nextAccessor("spider/hit", accessor -> new HitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends HitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        SPIDER_NEUTRALIZED = builder.nextAccessor("spider/neutralized", accessor -> new LongHitAnimation(0.08f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        SPIDER_DEATH = builder.nextAccessor("spider/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.SPIDER));
        GOLEM_ATTACK1 = builder.nextAccessor("iron_golem/attack1", accessor -> new AttackAnimation(0.2f, 0.1f, 0.2f, 0.35f, 0.9f, ColliderPreset.HEAD, ((IronGolemArmature)Armatures.IRON_GOLEM.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.KNOCKDOWN));
        GOLEM_ATTACK2 = builder.nextAccessor("iron_golem/attack2", accessor -> new AttackAnimation(0.34f, 0.1f, 0.4f, 0.6f, 1.3f, ColliderPreset.GOLEM_SMASHDOWN, ((IronGolemArmature)Armatures.IRON_GOLEM.get()).LA4, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.FINISHER)));
        GOLEM_ATTACK3 = builder.nextAccessor("iron_golem/attack3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.16f, 0.4f, 0.4f, 0.5f, 0.9f, ColliderPreset.GOLEM_SWING_ARM, ((IronGolemArmature)Armatures.IRON_GOLEM.get()).RA4, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        GOLEM_ATTACK4 = builder.nextAccessor("iron_golem/attack4", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.16f, 0.4f, 0.4f, 0.5f, 0.9f, ColliderPreset.GOLEM_SWING_ARM, ((IronGolemArmature)Armatures.IRON_GOLEM.get()).LA4, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        GOLEM_DEATH = builder.nextAccessor("iron_golem/death", accessor -> new LongHitAnimation(0.11f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.IRON_GOLEM));
        VINDICATOR_SWING_AXE1 = builder.nextAccessor("illager/swing_axe1", accessor -> new AttackAnimation(0.2f, 0.2f, 0.3f, 0.4f, 0.9f, ColliderPreset.TOOLS, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        VINDICATOR_SWING_AXE2 = builder.nextAccessor("illager/swing_axe2", accessor -> new AttackAnimation(0.1f, 0.2f, 0.3f, 0.4f, 0.9f, ColliderPreset.TOOLS, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        VINDICATOR_SWING_AXE3 = builder.nextAccessor("illager/swing_axe3", accessor -> new AttackAnimation(0.1f, 0.15f, 0.45f, 0.55f, 1.05f, ColliderPreset.TOOLS, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        PIGLIN_DEATH = builder.nextAccessor("piglin/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.PIGLIN));
        HOGLIN_DEATH = builder.nextAccessor("hoglin/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.HOGLIN));
        HOGLIN_ATTACK = builder.nextAccessor("hoglin/attack", accessor -> new AttackAnimation(0.16f, 0.25f, 0.25f, 0.45f, 1.0f, ColliderPreset.GOLEM_SWING_ARM, ((HoglinArmature)Armatures.HOGLIN.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.HOGLIN));
        RAVAGER_DEATH = builder.nextAccessor("ravager/death", accessor -> new LongHitAnimation(0.11f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        RAVAGER_STUN = builder.nextAccessor("ravager/groggy", accessor -> (ActionAnimation)new ActionAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true));
        RAVAGER_ATTACK1 = builder.nextAccessor("ravager/attack1", accessor -> new AttackAnimation(0.16f, 0.2f, 0.4f, 0.5f, 0.55f, ColliderPreset.HEADBUTT_RAVAGER, ((RavagerArmature)Armatures.RAVAGER.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        RAVAGER_ATTACK2 = builder.nextAccessor("ravager/attack2", accessor -> new AttackAnimation(0.16f, 0.2f, 0.4f, 0.5f, 1.3f, ColliderPreset.HEADBUTT_RAVAGER, ((RavagerArmature)Armatures.RAVAGER.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        RAVAGER_ATTACK3 = builder.nextAccessor("ravager/attack3", accessor -> new AttackAnimation(0.16f, 0.0f, 1.1f, 1.16f, 1.6f, ColliderPreset.HEADBUTT_RAVAGER, ((RavagerArmature)Armatures.RAVAGER.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.RAVAGER));
        VEX_HIT = builder.nextAccessor("vex/hit", accessor -> new HitAnimation(0.048f, (AnimationManager.AnimationAccessor<? extends HitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX));
        VEX_DEATH = builder.nextAccessor("vex/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX));
        VEX_CHARGE = builder.nextAccessor("vex/charge", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.11f, 0.3f, 0.3f, 0.5f, 1.5f, ColliderPreset.VEX_CHARGE, ((VexArmature)Armatures.VEX.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_LOCATION_PROVIDER, LivingEntityPatch::getLastAttackPosition)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.VEX_TRACE)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_GET, (MoveCoordFunctions.MoveCoordGetter)MoveCoordFunctions.WORLD_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.REMOVE_DELTA_MOVEMENT, true)).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> entitypatch.setLastAttackPosition(), AnimationEvent.Side.SERVER))).newTimePair(0.0f, 1.5f)).addStateRemoveOld(EntityState.MOVEMENT_LOCKED, true)).addStateRemoveOld(EntityState.TURNING_LOCKED, true));
        VEX_NEUTRALIZED = builder.nextAccessor("vex/neutralized", accessor -> new LongHitAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.VEX));
        WITCH_DRINKING = builder.nextAccessor("witch/drink", accessor -> new StaticAnimation(0.16f, false, (AnimationManager.AnimationAccessor<? extends StaticAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.StaticAnimationProperty.FIXED_HEAD_ROTATION, true));
        WITHER_SKELETON_ATTACK1 = builder.nextAccessor("wither_skeleton/sword_attack1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.16f, 0.2f, 0.3f, 0.41f, 0.7f, ColliderPreset.SWORD, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        WITHER_SKELETON_ATTACK2 = builder.nextAccessor("wither_skeleton/sword_attack2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.16f, 0.25f, 0.25f, 0.36f, 0.7f, ColliderPreset.SWORD, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        WITHER_SKELETON_ATTACK3 = builder.nextAccessor("wither_skeleton/sword_attack3", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.16f, 0.25f, 0.25f, 0.36f, 0.7f, ColliderPreset.SWORD, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        WITHER_CHARGE = builder.nextAccessor("wither/rush", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new AttackAnimation(0.35f, 0.35f, 0.35f, 0.66f, 2.05f, ColliderPreset.WITHER_CHARGE, ((WitherArmature)Armatures.WITHER.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.BIG_ENTITY_MOVE.get())).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (SoundEvent)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get()))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_LOCATION_PROVIDER, LivingEntityPatch::getLastAttackPosition)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (StunType)StunType.KNOCKDOWN)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.adder(100.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.setter(15.0f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            Entity target = null;
            if (!self.isLinkAnimation() && entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                target = ((LivingEntity)entitypatch.getOriginal()).level().getEntity(((WitherBoss)witherpatch.getOriginal()).getAlternativeTarget(0));
                if (target != null) {
                    TransformSheet transform = self.getTransfroms().get("Root").copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 1;
                    int endFrame = 5;
                    Vec3f keyOrigin = keyframes[startFrame].transform().translation().multiply(1.0f, 1.0f, 0.0f);
                    Vec3f keyLast = keyframes[3].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).getEyePosition();
                    Vec3 targetpos = target.position();
                    float horizontalDistance = (float)targetpos.subtract(pos).length();
                    float verticalDistance = (float)(targetpos.y - pos.y);
                    Vec3f prevPosition = Vec3f.sub(keyLast, keyOrigin, null);
                    Vec3f newPosition = new Vec3f(keyLast.x, verticalDistance, -horizontalDistance);
                    float scale = Math.min(newPosition.length() / prevPosition.length(), 5.0f);
                    Quaternionf rotator = Vec3f.getRotatorBetween(newPosition, keyLast, null);
                    int i = startFrame;
                    while (true) {
                        if (i > endFrame) {
                            transformSheet.readFrom(transform);
                            return;
                        }
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                        OpenMatrix4f.transform3v(OpenMatrix4f.fromQuaternion(rotator), translation, translation);
                        ++i;
                    }
                }
            }
            transformSheet.readFrom(self.getTransfroms().get("Root").copyAll());
        })).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addEvents(AnimationEvent.InTimeEvent.create(0.4f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                witherpatch.startCharging();
            } else {
                entitypatch.setLastAttackPosition();
            }
        }, AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create(0.4f, (entitypatch, animation, params) -> {
            Object entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.WHITE_AFTERIMAGE.get(), entity.getX(), entity.getY(), entity.getZ(), Double.longBitsToDouble(entity.getId()), 0.0, 0.0);
        }, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            WitherPatch witherpatch;
            if (entitypatch instanceof WitherPatch && !((WitherBoss)(witherpatch = (WitherPatch)entitypatch).getOriginal()).isPowered()) {
                ((WitherPatch)entitypatch).setArmorActivated(true);
            }
        }, AnimationEvent.Side.CLIENT))).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            WitherPatch witherpatch;
            if (entitypatch instanceof WitherPatch && !((WitherBoss)(witherpatch = (WitherPatch)entitypatch).getOriginal()).isPowered()) {
                ((WitherPatch)entitypatch).setArmorActivated(false);
            }
        }, AnimationEvent.Side.CLIENT)));
        WITHER_DEATH = builder.nextAccessor("wither/death", accessor -> new LongHitAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER));
        WITHER_NEUTRALIZED = builder.nextAccessor("wither/neutralized", accessor -> (LongHitAnimation)((StaticAnimation)new LongHitAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            Object entity = entitypatch.getOriginal();
            entity.level().addParticle((ParticleOptions)EpicFightParticles.NEUTRALIZE.get(), entity.getX(), entity.getEyeY(), entity.getZ(), 3.0, Double.longBitsToDouble(15L), Double.NaN);
        }, AnimationEvent.Side.CLIENT)));
        WITHER_SPELL_ARMOR = builder.nextAccessor("wither/spell_wither_armor", accessor -> (InvincibleAnimation)((StaticAnimation)((StaticAnimation)new InvincibleAnimation(0.35f, (AnimationManager.AnimationAccessor<? extends InvincibleAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false)).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.WITHER_SPELL_ARMOR.get(), 5.0f, 0.0f, 0.0f);
            Object entity = entitypatch.getOriginal();
            entity.level().addParticle((ParticleOptions)EpicFightParticles.BOSS_CASTING.get(), entity.getX(), entity.getEyeY(), entity.getZ(), 5.0, Double.longBitsToDouble(20L), Double.longBitsToDouble(4L));
        }, AnimationEvent.Side.CLIENT))).addEvents(AnimationEvent.InTimeEvent.create(0.5f, (entitypatch, animation, params) -> ((WitherPatch)entitypatch).setArmorActivated(true), AnimationEvent.Side.SERVER)));
        WITHER_BLOCKED = builder.nextAccessor("wither/charging_blocked", accessor -> (ActionAnimation)((StaticAnimation)new ActionAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addEvents(AnimationProperty.StaticAnimationProperty.ON_BEGIN_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            WitherPatch witherpatch;
            if (entitypatch instanceof WitherPatch && !((WitherBoss)(witherpatch = (WitherPatch)entitypatch).getOriginal()).isPowered()) {
                ((WitherPatch)entitypatch).setArmorActivated(true);
            }
        }, AnimationEvent.Side.SERVER))).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            WitherPatch witherpatch;
            if (entitypatch instanceof WitherPatch && !((WitherBoss)(witherpatch = (WitherPatch)entitypatch).getOriginal()).isPowered()) {
                ((WitherPatch)entitypatch).setArmorActivated(false);
            }
        }, AnimationEvent.Side.SERVER)));
        WITHER_GHOST_STANDBY = builder.nextAccessor("wither/ghost_stand", accessor -> new InvincibleAnimation(0.16f, (AnimationManager.AnimationAccessor<? extends InvincibleAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER));
        WITHER_SWIRL = builder.nextAccessor("wither/swirl", accessor -> ((AttackAnimation)((AttackAnimation)new AttackAnimation(0.2f, 0.05f, 0.4f, 0.51f, 1.6f, ColliderPreset.WITHER_CHARGE, ((WitherArmature)Armatures.WITHER.get()).torso, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.WHOOSH_BIG.get())).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.setter(3.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.setter(6.0f)));
        WITHER_BEAM = builder.nextAccessor("wither/laser", accessor -> (ActionAnimation)((StaticAnimation)new ActionAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false)).addEvents(AnimationEvent.InTimeEvent.create(0.0f, (entitypatch, animation, params) -> {
            entitypatch.playSound((SoundEvent)EpicFightSounds.BUZZ.get(), 0.0f, 0.0f);
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                for (int i = 0; i < 3; ++i) {
                    Entity headTarget = witherpatch.getAlternativeTargetEntity(i);
                    if (headTarget == null) {
                        headTarget = witherpatch.getAlternativeTargetEntity(0);
                    }
                    if (headTarget == null) continue;
                    witherpatch.setLaserTarget(i, headTarget);
                }
            }
        }, AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create(0.7f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                for (int i = 0; i < 3; ++i) {
                    Entity headTarget = witherpatch.getLaserTargetEntity(i);
                    if (headTarget == null) continue;
                    Vec3 pos = headTarget.position().add(0.0, (double)headTarget.getBbHeight() * 0.5, 0.0);
                    witherpatch.setLaserTargetPosition(i, pos);
                    witherpatch.setLaserTarget(i, null);
                }
            }
        }, AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create(0.9f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                WitherBoss witherboss = (WitherBoss)witherpatch.getOriginal();
                witherboss.level().playLocalSound(witherboss.getX(), witherboss.getY(), witherboss.getZ(), (SoundEvent)EpicFightSounds.LASER_BLAST.get(), SoundSource.HOSTILE, 1.0f, 1.0f, false);
                for (int i = 0; i < 3; ++i) {
                    Vec3 laserDestination = witherpatch.getLaserTargetPosition(i);
                    Entity headTarget = witherpatch.getAlternativeTargetEntity(i);
                    if (headTarget == null) continue;
                    ((WitherBoss)witherpatch.getOriginal()).level().addAlwaysVisibleParticle((ParticleOptions)EpicFightParticles.LASER.get(), witherboss.getHeadX(i), witherboss.getHeadY(i), witherboss.getHeadZ(i), laserDestination.x, laserDestination.y, laserDestination.z);
                }
            }
        }, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.9f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                WitherBoss witherboss = (WitherBoss)witherpatch.getOriginal();
                ArrayList hurted = Lists.newArrayList();
                for (int i = 0; i < 3; ++i) {
                    Vec3 laserDestination = witherpatch.getLaserTargetPosition(i);
                    Entity headTarget = witherpatch.getAlternativeTargetEntity(i);
                    if (headTarget == null) continue;
                    double x = witherboss.getHeadX(i);
                    double y = witherboss.getHeadY(i);
                    double z = witherboss.getHeadZ(i);
                    Vec3 direction = laserDestination.subtract(x, y, z);
                    Vec3 start = new Vec3(x, y, z);
                    Vec3 destination = start.add(direction.normalize().scale(200.0));
                    BlockHitResult hitResult = witherboss.level().clip(new ClipContext(start, destination, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, null));
                    Vec3 hitLocation = hitResult.getLocation();
                    double xLength = hitLocation.x - x;
                    double yLength = hitLocation.y - y;
                    double zLength = hitLocation.z - z;
                    double horizontalDistance = Math.sqrt(xLength * xLength + zLength * zLength);
                    double length = Math.sqrt(xLength * xLength + yLength * yLength + zLength * zLength);
                    float yRot = (float)(-Math.atan2(zLength, xLength) * 57.29577951308232) - 90.0f;
                    float xRot = (float)(Math.atan2(yLength, horizontalDistance) * 57.29577951308232);
                    OBBCollider collider = new OBBCollider(0.25, 0.25, length * 0.5, 0.0, 0.0, length * 0.5);
                    collider.transform(OpenMatrix4f.createTranslation((float)(-x), (float)y, (float)(-z)).rotateDeg(yRot, Vec3f.Y_AXIS).rotateDeg(-xRot, Vec3f.X_AXIS));
                    List<Entity> hitEntities = collider.getCollideEntities((Entity)witherboss);
                    EpicFightDamageSource damagesource = EpicFightDamageSources.witherBeam((LivingEntity)witherboss).setAnimation(WITHER_BEAM);
                    hitEntities.forEach(entity -> {
                        if (!hurted.contains(entity)) {
                            hurted.add(entity);
                            entity.hurt((DamageSource)damagesource, 12.0f);
                        }
                    });
                    Level.ExplosionInteraction explosion$blockinteraction = ForgeEventFactory.getMobGriefingEvent((Level)witherboss.level(), (Entity)witherboss) ? Level.ExplosionInteraction.BLOCK : Level.ExplosionInteraction.NONE;
                    witherboss.level().explode((Entity)witherboss, hitLocation.x, hitLocation.y, hitLocation.z, 0.0f, false, explosion$blockinteraction);
                }
            }
        }, AnimationEvent.Side.SERVER), AnimationEvent.InTimeEvent.create(2.3f, (entitypatch, animation, params) -> {
            if (entitypatch instanceof WitherPatch) {
                WitherPatch witherpatch = (WitherPatch)entitypatch;
                for (int i = 0; i < 3; ++i) {
                    witherpatch.setLaserTargetPosition(i, new Vec3(Double.NaN, Double.NaN, Double.NaN));
                }
            }
        }, AnimationEvent.Side.SERVER)));
        WITHER_BACKFLIP = builder.nextAccessor("wither/backflip", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)((AttackAnimation)new AttackAnimation(0.2f, 0.3f, 0.5f, 0.66f, 2.1f, ColliderPreset.WITHER_CHARGE, ((WitherArmature)Armatures.WITHER.get()).torso, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.WITHER).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.BIG_ENTITY_MOVE.get())).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (SoundEvent)((SoundEvent)EpicFightSounds.BLUNT_HIT_HARD.get()))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (ValueModifier)ValueModifier.adder(100.0f))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (ValueModifier)ValueModifier.setter(10.0f))).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (StunType)StunType.KNOCKDOWN)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.RAW_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null));
        ZOMBIE_ATTACK1 = builder.nextAccessor("zombie/attack1", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.3f, 0.4f, 0.6f, 0.85f, ColliderPreset.FIST, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        ZOMBIE_ATTACK2 = builder.nextAccessor("zombie/attack2", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.3f, 0.4f, 0.6f, 0.85f, ColliderPreset.FIST, ((HumanoidArmature)Armatures.BIPED.get()).toolL, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        ZOMBIE_ATTACK3 = builder.nextAccessor("zombie/attack3", accessor -> new AttackAnimation(0.1f, 0.5f, 0.5f, 0.6f, 1.15f, ColliderPreset.HEAD, ((HumanoidArmature)Armatures.BIPED.get()).head, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
        SWEEPING_EDGE = builder.nextAccessor("biped/skill/sweeping_edge", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.0f, 0.15f, 0.3f, 0.8f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 1)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        DANCING_EDGE = builder.nextAccessor("biped/skill/dancing_edge", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.25f, 0.4f, 0.4f, 0.4f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(0.4f, 0.4f, 0.5f, 0.55f, 0.6f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).toolL, null), new AttackAnimation.Phase(0.6f, 0.6f, 0.7f, 1.15f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true));
        THE_GUILLOTINE = builder.nextAccessor("biped/skill/the_guillotine", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.2f, 0.7f, 0.75f, 1.1f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE));
        HEARTPIERCER = builder.nextAccessor("biped/skill/heartpiercer", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.11f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.3f, 0.36f, 0.5f, 0.5f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(0.5f, 0.5f, 0.56f, 0.75f, 0.75f, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(0.75f, 0.75f, 0.81f, 1.05f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        GRASPING_SPIRAL_FIRST = builder.nextAccessor("biped/skill/grasping_spire_first", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.25f, 0.3f, 0.4f, 0.8f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER)).setResourceLocation("epicfight", "biped/combat/spear_dash")).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create((entitypatch, animation, params) -> {
            List<LivingEntity> hitEnemies = entitypatch.getCurrentlyActuallyHitEntities();
            Vec3 vec = ((LivingEntity)entitypatch.getOriginal()).position().add(Vec3.directionFromRotation((Vec2)new Vec2(0.0f, ((LivingEntity)entitypatch.getOriginal()).getYRot())));
            Object patt149009$temp = animation.get();
            if (patt149009$temp instanceof AttackAnimation) {
                AttackAnimation attackAnimation = (AttackAnimation)patt149009$temp;
                for (LivingEntity e : hitEnemies) {
                    if (!e.isAlive()) continue;
                    LivingEntityPatch targetpatch = EpicFightCapabilities.getEntityPatch((Entity)e, LivingEntityPatch.class);
                    if (targetpatch != null) {
                        EpicFightDamageSource dmgSource = attackAnimation.getEpicFightDamageSource(entitypatch, (Entity)e, attackAnimation.phases[0]);
                        if (!targetpatch.tryHurt((DamageSource)dmgSource, (float)0.0f).resultType.dealtDamage()) continue;
                    }
                    Vec3 toAttacker = e.position().subtract(vec).multiply((double)0.3f, (double)0.3f, (double)0.3f);
                    e.setPos(vec.add(toAttacker));
                }
            }
        }, AnimationEvent.Side.SERVER))).addEvents(AnimationEvent.InTimeEvent.create(0.75f, (entitypatch, animation, params) -> {
            if (entitypatch.isLastAttackSuccess()) {
                entitypatch.playAnimationSynchronized(GRASPING_SPIRAL_SECOND, 0.0f);
            }
        }, AnimationEvent.Side.SERVER)));
        GRASPING_SPIRAL_SECOND = builder.nextAccessor("biped/skill/grasping_spire_second", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.0f, 0.5f, 0.6f, 0.95f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.2f))).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER));
        STEEL_WHIRLWIND = builder.nextAccessor("biped/skill/steel_whirlwind", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.0f, 0.0f, 0.2f, 0.45f, 0.45f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.STEEL_WHIRLWIND), new AttackAnimation.Phase(0.45f, 0.45f, 0.45f, 0.65f, 1.0f, 1.0f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.STEEL_WHIRLWIND), new AttackAnimation.Phase(1.0f, 1.0f, 1.0f, 1.2f, 2.55f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.STEEL_WHIRLWIND))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.0f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 4)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (animation, entitypatch, transformSheet) -> {
            if (!animation.isLinkAnimation()) {
                int chargingPower = ((Animator)entitypatch.getAnimator()).getVariables().get((AnimationVariables.IndependentAnimationVariableKey)SynchedAnimationVariableKeys.CHARGING_TICKS.get(), animation.getRealAnimation()).orElse(0);
                transformSheet.readFrom(animation.getCoord().copyAll().extendsZCoord(0.6666f + (float)chargingPower / 5.0f, 0, 2));
            } else {
                MoveCoordFunctions.RAW_COORD.set(animation, entitypatch, transformSheet);
            }
        })).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, false)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.COMBO_ATTACK_DIRECTION_MODIFIER)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (elapsedTime < 1.05f) {
                int chargingPower = ((Animator)entitypatch.getAnimator()).getVariables().get((AnimationVariables.IndependentAnimationVariableKey)SynchedAnimationVariableKeys.CHARGING_TICKS.get(), self.getRealAnimation()).orElse(0);
                return 0.6666f + (float)chargingPower / 20.0f;
            }
            return 1.0f;
        })).newTimePair(0.0f, 2.55f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        BATTOJUTSU = builder.nextAccessor("biped/skill/battojutsu", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.0f, 0.75f, 0.8f, 1.2f, ColliderPreset.BATTOJUTSU, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.WHOOSH_SHARP.get())).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.05f, ReusableSources.PLAY_SOUND, AnimationEvent.Side.SERVER).params((SoundEvent)EpicFightSounds.SWORD_IN.get())}));
        BATTOJUTSU_DASH = builder.nextAccessor("biped/skill/battojutsu_dash", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.15f, 0.43f, 0.7f, 0.8f, 1.4f, ColliderPreset.BATTOJUTSU_DASH, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (SoundEvent)EpicFightSounds.WHOOSH_SHARP.get())).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.RAW_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).addEvents(new AnimationEvent[]{AnimationEvent.InTimeEvent.create(0.05f, ReusableSources.PLAY_SOUND, AnimationEvent.Side.SERVER).params((SoundEvent)EpicFightSounds.SWORD_IN.get()), AnimationEvent.InTimeEvent.create(0.65f, (entitypatch, animation, params) -> {
            LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
            entity.level().addParticle((ParticleOptions)EpicFightParticles.WHITE_AFTERIMAGE.get(), entity.getX(), entity.getY(), entity.getZ(), Double.longBitsToDouble(entity.getId()), 0.0, 0.0);
            RandomSource random = entity.getRandom();
            double x = entity.getX() + (random.nextDouble() - random.nextDouble()) * 2.0;
            double y = entity.getY();
            double z = entity.getZ() + (random.nextDouble() - random.nextDouble()) * 2.0;
            entity.level().addParticle((ParticleOptions)ParticleTypes.EXPLOSION, x, y, z, random.nextDouble() * 0.005, 0.0, 0.0);
        }, AnimationEvent.Side.CLIENT)}));
        RUSHING_TEMPO1 = builder.nextAccessor("biped/skill/rushing_tempo1", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.05f, 0.0f, 0.15f, 0.25f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 2)).addProperty(AnimationProperty.ActionAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)).newTimePair(0.0f, 0.25f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false));
        RUSHING_TEMPO2 = builder.nextAccessor("biped/skill/rushing_tempo2", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.05f, 0.0f, 0.15f, 0.25f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 2)).addProperty(AnimationProperty.ActionAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)).newTimePair(0.0f, 0.25f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false));
        RUSHING_TEMPO3 = builder.nextAccessor("biped/skill/rushing_tempo3", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.05f, 0.0f, 0.2f, 0.25f, 0.6f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(1.6f))).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, 2)).addProperty(AnimationProperty.ActionAnimationProperty.RESET_PLAYER_COMBO_COUNTER, false)).newTimePair(0.0f, 0.25f)).addStateRemoveOld(EntityState.CAN_BASIC_ATTACK, false));
        RELENTLESS_COMBO = builder.nextAccessor("biped/skill/relentless_combo", accessor -> (AttackAnimation)((StaticAnimation)new AttackAnimation(0.05f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.016f, 0.066f, 0.133f, 0.133f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.133f, 0.133f, 0.183f, 0.25f, 0.25f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.25f, 0.25f, 0.3f, 0.366f, 0.366f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.366f, 0.366f, 0.416f, 0.483f, 0.483f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.483f, 0.483f, 0.533f, 0.6f, 0.6f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.6f, 0.6f, 0.65f, 0.716f, 0.716f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.716f, 0.716f, 0.766f, 0.833f, 0.833f, InteractionHand.OFF_HAND, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED), new AttackAnimation.Phase(0.833f, 0.833f, 0.883f, 1.1f, 1.1f, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, ColliderPreset.FIST_FIXED))).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(4.0f)));
        EVISCERATE_FIRST = builder.nextAccessor("biped/skill/eviscerate_first", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.08f, 0.0f, 0.05f, 0.15f, 0.45f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, Float.valueOf(2.4f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_TARGET_LOCATION_ROTATION)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST));
        EVISCERATE_SECOND = builder.nextAccessor("biped/skill/eviscerate_second", accessor -> (AttackAnimation)((StaticAnimation)((AttackAnimation)new AttackAnimation(0.15f, 0.0f, 0.04f, 0.05f, 0.4f, null, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (SoundEvent)EpicFightSounds.EVISCERATE.get())).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, EpicFightParticles.EVISCERATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Float)Float.valueOf(2.4f)));
        BLADE_RUSH_COMBO1 = builder.nextAccessor("biped/skill/blade_rush_combo1", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.0f, 0.15f, 0.35f, 0.85f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY, HitEntityList.Priority.TARGET)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Float)Float.valueOf(0.0f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.0f, 0.35f))).addProperty(AnimationProperty.ActionAnimationProperty.DEST_LOCATION_PROVIDER, (AnimationProperty.DestLocationProvider)MoveCoordFunctions.SYNCHED_TARGET_ENTITY_LOCATION_VARIABLE)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_UPDATE_TIME, (TimePairList)TimePairList.create(0.0f, 0.25f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_ORIGIN_AS_DESTINATION)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_GET, (MoveCoordFunctions.MoveCoordGetter)MoveCoordFunctions.WORLD_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_START_KEYFRAME_INDEX, 1)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_DEST_KEYFRAME_INDEX, 4)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).newTimePair(0.0f, 0.65f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        BLADE_RUSH_COMBO2 = builder.nextAccessor("biped/skill/blade_rush_combo2", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.0f, 0.15f, 0.35f, 0.85f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY, HitEntityList.Priority.TARGET)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Float)Float.valueOf(0.0f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.0f, 0.35f))).addProperty(AnimationProperty.ActionAnimationProperty.DEST_LOCATION_PROVIDER, (AnimationProperty.DestLocationProvider)MoveCoordFunctions.SYNCHED_TARGET_ENTITY_LOCATION_VARIABLE)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_UPDATE_TIME, (TimePairList)TimePairList.create(0.0f, 0.3f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_ORIGIN_AS_DESTINATION)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_GET, (MoveCoordFunctions.MoveCoordGetter)MoveCoordFunctions.WORLD_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_START_KEYFRAME_INDEX, 1)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_DEST_KEYFRAME_INDEX, 2)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).newTimePair(0.0f, 0.65f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        BLADE_RUSH_COMBO3 = builder.nextAccessor("biped/skill/blade_rush_combo3", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.1f, 0.0f, 0.2f, 0.35f, 0.85f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.HIT_PRIORITY, HitEntityList.Priority.TARGET)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Float)Float.valueOf(0.0f))).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_ON_LINK, false)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.0f, 0.35f))).addProperty(AnimationProperty.ActionAnimationProperty.DEST_LOCATION_PROVIDER, (AnimationProperty.DestLocationProvider)MoveCoordFunctions.SYNCHED_TARGET_ENTITY_LOCATION_VARIABLE)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_UPDATE_TIME, (TimePairList)TimePairList.create(0.0f, 0.25f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, null)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.TRACE_ORIGIN_AS_DESTINATION)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_GET, (MoveCoordFunctions.MoveCoordGetter)MoveCoordFunctions.WORLD_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_START_KEYFRAME_INDEX, 1)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_DEST_KEYFRAME_INDEX, 4)).addProperty(AnimationProperty.ActionAnimationProperty.ENTITY_YROT_PROVIDER, (AnimationProperty.YRotProvider)MoveCoordFunctions.LOOK_DEST)).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).newTimePair(0.0f, 0.6f)).addStateRemoveOld(EntityState.CAN_SKILL_EXECUTION, false));
        BLADE_RUSH_HIT = builder.nextAccessor("biped/interact/blade_rush_hit", accessor -> (LongHitAnimation)new LongHitAnimation(0.1f, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.IS_DEATH_ANIMATION, true));
        BLADE_RUSH_EXECUTE_BIPED = builder.nextAccessor("biped/skill/blade_rush_execute", accessor -> (GrapplingAttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new GrapplingAttackAnimation(0.5f, 1.5f, (AnimationManager.AnimationAccessor<? extends GrapplingAttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(EpicFightDamageTypeTags.EXECUTION, DamageTypeTags.BYPASSES_ARMOR))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_UPDATE_TIME, (TimePairList)TimePairList.create(0.0f, 0.5f))).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.0f, 0.95f))).addEvents(AnimationEvent.InTimeEvent.create(0.1f, (entitypatch, animation, params) -> {
            LivingEntity grapplingTarget = entitypatch.getGrapplingTarget();
            if (grapplingTarget != null) {
                entitypatch.playSound((SoundEvent)EpicFightSounds.BLADE_HIT.get(), 0.0f, 0.0f);
            }
        }, AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.3f, (entitypatch, animation, params) -> {
            LivingEntity grapplingTarget = entitypatch.getGrapplingTarget();
            if (grapplingTarget != null) {
                entitypatch.playSound((SoundEvent)EpicFightSounds.BLADE_HIT.get(), 0.0f, 0.0f);
            }
        }, AnimationEvent.Side.CLIENT)));
        BLADE_RUSH_FAILED = builder.nextAccessor("biped/skill/blade_rush_failed", accessor -> (ActionAnimation)((StaticAnimation)new ActionAnimation(0.0f, 0.85f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.0f, 0.0f)));
        BLADE_RUSH_TRY = builder.nextAccessor("biped/skill/blade_rush_try", accessor -> (GrapplingTryAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new GrapplingTryAnimation(0.1f, 0.0f, 0.4f, 0.4f, 0.45f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends GrapplingTryAnimation>)accessor, (AnimationManager.AnimationAccessor<? extends LongHitAnimation>)BLADE_RUSH_HIT, (AnimationManager.AnimationAccessor<? extends GrapplingAttackAnimation>)BLADE_RUSH_EXECUTE_BIPED, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)BLADE_RUSH_FAILED, (AssetAccessor<? extends Armature>)Armatures.BIPED)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_START_KEYFRAME_INDEX, 1)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.15f, 0.35f))).addProperty(AnimationProperty.ActionAnimationProperty.DEST_LOCATION_PROVIDER, (AnimationProperty.DestLocationProvider)MoveCoordFunctions.SYNCHED_TARGET_ENTITY_LOCATION_VARIABLE));
        WRATHFUL_LIGHTING = builder.nextAccessor("biped/skill/wrathful_lighting", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.15f, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED, new AttackAnimation.Phase(0.0f, 0.0f, 0.3f, 0.36f, 1.0f, Float.MAX_VALUE, ((HumanoidArmature)Armatures.BIPED.get()).toolR, null), new AttackAnimation.Phase(InteractionHand.MAIN_HAND, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, null))).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, ReusableSources.CONSTANT_ONE)).addEvents(AnimationEvent.InTimeEvent.create(0.35f, ReusableSources.SUMMON_THUNDER, AnimationEvent.Side.SERVER)));
        TSUNAMI = builder.nextAccessor("biped/skill/tsunami", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.2f, 0.2f, 0.35f, 1.0f, 1.8f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(10.0f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.RAW_COORD)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.2f, 1.1f))).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.RESTORE_BOUNDING_BOX, AnimationEvent.Side.BOTH))).addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS, new AnimationEvent[]{AnimationEvent.SimpleEvent.create(ReusableSources.RESIZE_BOUNDING_BOX, AnimationEvent.Side.BOTH).params(EntityDimensions.scalable((float)0.6f, (float)1.0f))})).addEvents(AnimationEvent.InPeriodEvent.create(0.35f, 1.0f, (entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    Vec3 rand = new Vec3(Math.random() * (double)x, Math.random(), Math.random() * (double)z).normalize().scale(2.0);
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.TSUNAMI_SPLASH.get(), pos.x + rand.x, pos.y + rand.y - 1.0, pos.z + rand.z, rand.x * 0.1, rand.y * 0.1, rand.z * 0.1);
                }
            }
        }, AnimationEvent.Side.CLIENT))).addEvents(AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.playSound(SoundEvents.TRIDENT_RIPTIDE_3, 0.0f, 0.0f), AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.setAirborneState(true), AnimationEvent.Side.SERVER)));
        TSUNAMI_REINFORCED = builder.nextAccessor("biped/skill/tsunami_reinforced", accessor -> (AttackAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)((StaticAnimation)new AttackAnimation(0.2f, 0.2f, 0.35f, 0.65f, 1.3f, ColliderPreset.BIPED_BODY_COLLIDER, ((HumanoidArmature)Armatures.BIPED.get()).rootJoint, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, ValueModifier.adder(10.0f))).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (MoveCoordFunctions.MoveCoordSetter)MoveCoordFunctions.RAW_COORD_WITH_X_ROT)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, null)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, true)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (TimePairList)TimePairList.create(0.15f, 0.85f))).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (AnimationProperty.PlaybackSpeedModifier)ReusableSources.CONSTANT_ONE)).addProperty(AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, (AnimationProperty.PoseModifier)ReusableSources.ROOT_X_MODIFIER)).addEvents(AnimationProperty.StaticAnimationProperty.ON_END_EVENTS, AnimationEvent.SimpleEvent.create(ReusableSources.RESTORE_BOUNDING_BOX, AnimationEvent.Side.BOTH))).addEvents(AnimationProperty.StaticAnimationProperty.TICK_EVENTS, new AnimationEvent[]{AnimationEvent.SimpleEvent.create(ReusableSources.RESIZE_BOUNDING_BOX, AnimationEvent.Side.BOTH).params(EntityDimensions.scalable((float)0.6f, (float)1.0f))})).addEvents(AnimationEvent.InPeriodEvent.create(0.35f, 1.0f, (entitypatch, animation, params) -> {
            Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).position();
            for (int x = -1; x <= 1; x += 2) {
                for (int z = -1; z <= 1; z += 2) {
                    Vec3 rand = new Vec3(Math.random() * (double)x, Math.random(), Math.random() * (double)z).normalize().scale(2.0);
                    ((LivingEntity)entitypatch.getOriginal()).level().addParticle((ParticleOptions)EpicFightParticles.TSUNAMI_SPLASH.get(), pos.x + rand.x, pos.y + rand.y - 1.0, pos.z + rand.z, rand.x * 0.1, rand.y * 0.1, rand.z * 0.1);
                }
            }
        }, AnimationEvent.Side.CLIENT))).addEvents(AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.playSound(SoundEvents.TRIDENT_RIPTIDE_3, 0.0f, 0.0f), AnimationEvent.Side.CLIENT), AnimationEvent.InTimeEvent.create(0.35f, (entitypatch, animation, params) -> entitypatch.setAirborneState(true), AnimationEvent.Side.SERVER)));
        EVERLASTING_ALLEGIANCE_CALL = builder.nextAccessor("biped/skill/everlasting_allegiance_call", accessor -> (ActionAnimation)new ActionAnimation(0.1f, 0.55f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true));
        EVERLASTING_ALLEGIANCE_CATCH = builder.nextAccessor("biped/skill/everlasting_allegiance_catch", accessor -> (ActionAnimation)new ActionAnimation(0.05f, 0.8f, (AnimationManager.AnimationAccessor<? extends ActionAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, true));
        SHARP_STAB = builder.nextAccessor("biped/skill/sharp_stab", accessor -> new AttackAnimation(0.15f, 0.05f, 0.1f, 0.15f, 0.7f, ColliderPreset.LONGSWORD, ((HumanoidArmature)Armatures.BIPED.get()).toolR, (AnimationManager.AnimationAccessor<? extends AttackAnimation>)accessor, (AssetAccessor<? extends Armature>)Armatures.BIPED));
    }

    public static abstract class ReusableSources {
        public static final AnimationEvent.E1<EntityDimensions> RESIZE_BOUNDING_BOX = (entitypatch, animation, params) -> {
            if (params != null) {
                entitypatch.resetSize((EntityDimensions)params.first());
            }
        };
        public static final AnimationEvent.E1<Boolean> RESTORE_BOUNDING_BOX = (entitypatch, animation, params) -> ((LivingEntity)entitypatch.getOriginal()).refreshDimensions();
        public static final AnimationEvent.E0 WING_FLAP = (entitypatch, animation, params) -> {
            if (entitypatch instanceof EnderDragonPatch) {
                EnderDragonPatch enderDragonPatch = (EnderDragonPatch)entitypatch;
                ((EnderDragon)enderDragonPatch.getOriginal()).onFlap();
            }
        };
        public static final AnimationEvent.E4<Vec3f, Joint, Double, Float> FRACTURE_GROUND_SIMPLE = (entitypatch, animation, params) -> {
            Vec3 slamStartPos;
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).position();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBoundTransformFor(((StaticAnimation)animation.get()).getPoseByTime(entitypatch, ((Float)params.fourth()).floatValue(), 1.0f), (Joint)params.second()).mulFront(OpenMatrix4f.createTranslation((float)position.x, (float)position.y, (float)position.z).mulBack(OpenMatrix4f.createRotatorDeg(180.0f, Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Level level = ((LivingEntity)entitypatch.getOriginal()).level();
            Vec3 weaponEdge = OpenMatrix4f.transform(modelTransform, ((Vec3f)params.first()).toDoubleVector());
            BlockHitResult hitResult = level.clip(new ClipContext(position.add(0.0, 0.1, 0.0), weaponEdge, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entitypatch.getOriginal()));
            if (hitResult.getType() == HitResult.Type.BLOCK) {
                Direction direction = hitResult.getDirection();
                BlockPos collidePos = hitResult.getBlockPos().offset(direction.getStepX(), direction.getStepY(), direction.getStepZ());
                if (!LevelUtil.canTransferShockWave(level, collidePos, level.getBlockState(collidePos))) {
                    collidePos = collidePos.below();
                }
                slamStartPos = new Vec3((double)collidePos.getX(), (double)collidePos.getY(), (double)collidePos.getZ());
            } else {
                slamStartPos = weaponEdge.subtract(0.0, 1.0, 0.0);
            }
            LevelUtil.circleSlamFracture((LivingEntity)entitypatch.getOriginal(), level, slamStartPos, (Double)params.third(), false, false);
        };
        public static final AnimationEvent.E3<Vec3f, Joint, Float> FRACTURE_METEOR_STRIKE = (entitypatch, animation, params) -> {
            PlayerPatch playerpatch;
            Optional<SkillContainer> skill;
            if (entitypatch instanceof PlayerPatch && (skill = (playerpatch = (PlayerPatch)entitypatch).getSkillContainerFor(EpicFightSkills.METEOR_STRIKE)).isPresent()) {
                double slamRadius = Math.log((double)MeteorSlamSkill.getFallDistance(skill.get()) * ((LivingEntity)entitypatch.getOriginal()).getAttributeValue((Attribute)EpicFightAttributes.IMPACT.get()));
                FRACTURE_GROUND_SIMPLE.fire((LivingEntityPatch<?>)entitypatch, (AssetAccessor<StaticAnimation>)animation, AnimationParameters.of((Vec3f)params.first(), (Joint)params.second(), slamRadius, (Float)params.third()));
            }
        };
        public static final AnimationEvent.E0 SUMMON_THUNDER = (entitypatch, animation, params) -> {
            if (entitypatch.isLogicalClient()) {
                return;
            }
            Object patt173240$temp = animation.get();
            if (patt173240$temp instanceof AttackAnimation) {
                AttackAnimation attackAnimation = (AttackAnimation)patt173240$temp;
                AttackAnimation.Phase phase = attackAnimation.phases[1];
                int i = (int)ValueModifier.calculator().attach(phase.getProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER).orElse(ValueModifier.setter(3.0f))).getResult(0.0f);
                float damage = ValueModifier.calculator().attach(phase.getProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER).orElse(ValueModifier.setter(8.0f))).getResult(0.0f);
                LivingEntity original = (LivingEntity)entitypatch.getOriginal();
                ServerLevel level = (ServerLevel)original.level();
                float total = damage + ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]).get(original, original.getItemInHand(InteractionHand.MAIN_HAND), null, damage);
                List<Entity> list = level.getEntities((Entity)original, original.getBoundingBox().inflate(10.0, 4.0, 10.0), e -> !(e.distanceToSqr((Entity)original) > 100.0) && !e.isAlliedTo((Entity)original) && ((LivingEntity)entitypatch.getOriginal()).hasLineOfSight(e));
                list = HitEntityList.Priority.HOSTILITY.sort(entitypatch, list);
                int count = 0;
                while (count < i && count < list.size()) {
                    ServerPlayer serverPlayer;
                    Entity e2 = list.get(count++);
                    BlockPos blockpos = e2.blockPosition();
                    LightningBolt lightningbolt = (LightningBolt)EntityType.LIGHTNING_BOLT.create((Level)level);
                    lightningbolt.setVisualOnly(true);
                    lightningbolt.moveTo(Vec3.atBottomCenterOf((Vec3i)blockpos));
                    lightningbolt.setDamage(0.0f);
                    if (entitypatch instanceof ServerPlayerPatch) {
                        ServerPlayerPatch serverPlayerPatch = (ServerPlayerPatch)entitypatch;
                        serverPlayer = (ServerPlayer)serverPlayerPatch.getOriginal();
                    } else {
                        serverPlayer = null;
                    }
                    lightningbolt.setCause(serverPlayer);
                    DamageSource dmgSource = new DamageSource((Holder)e2.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(DamageTypes.LIGHTNING_BOLT), entitypatch.getOriginal());
                    EpicFightDamageSource damageSource = attackAnimation.getEpicFightDamageSource(dmgSource, entitypatch, e2, phase).setUsedItem(((LivingEntity)entitypatch.getOriginal()).getItemInHand(InteractionHand.MAIN_HAND));
                    e2.hurt((DamageSource)damageSource, total);
                    e2.thunderHit(level, lightningbolt);
                    level.addFreshEntity((Entity)lightningbolt);
                }
                if (count > 0) {
                    if (level.getGameRules().getBoolean(GameRules.RULE_WEATHER_CYCLE) && level.random.nextFloat() < 0.08f && level.getThunderLevel(1.0f) < 1.0f) {
                        level.setWeatherParameters(0, Mth.randomBetweenInclusive((RandomSource)level.random, (int)12000, (int)180000), true, true);
                    }
                    original.playSound(SoundEvents.TRIDENT_THUNDER, 5.0f, 1.0f);
                }
            }
        };
        public static final AnimationEvent.E1<SoundEvent> PLAY_SOUND = (entitypatch, animation, params) -> entitypatch.playSound((SoundEvent)params.first(), 0.0f, 0.0f);
        public static final AnimationVariables.IndependentAnimationVariableKey<Boolean> TOOLS_IN_BACK = AnimationVariables.independent(animator -> false, true);
        public static final AnimationEvent.E0 SET_TOOLS_BACK = (entitypatch, animation, params) -> {
            Armature patt176998$temp = entitypatch.getArmature();
            if (patt176998$temp instanceof ToolHolderArmature) {
                ToolHolderArmature toolArmature = (ToolHolderArmature)((Object)patt176998$temp);
                ReusableSources.moveToolBonesToBack(entitypatch, animation, toolArmature);
            }
        };
        public static final AnimationEvent.E0 SET_TOOLS_BACK_WHEN_MOUNT = (entitypatch, animation, params) -> {
            Armature patt177352$temp;
            if (!entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).availableOnHorse() && (patt177352$temp = entitypatch.getArmature()) instanceof ToolHolderArmature) {
                ToolHolderArmature toolArmature = (ToolHolderArmature)((Object)patt177352$temp);
                ReusableSources.moveToolBonesToBack(entitypatch, animation, toolArmature);
            }
        };
        public static final AnimationEvent.E0 UPDATE_Y_TO_NEARBY_LADDER = (entitypatch, animation, params) -> {
            Direction direction;
            block24: {
                Level level;
                BlockState bs;
                LivingEntity original;
                block23: {
                    block29: {
                        block28: {
                            block27: {
                                block26: {
                                    block25: {
                                        original = (LivingEntity)entitypatch.getOriginal();
                                        bs = original.getFeetBlockState();
                                        level = original.level();
                                        BlockPos bp = original.blockPosition();
                                        boolean isSpectator = entitypatch.getOriginal() instanceof Player && ((LivingEntity)entitypatch.getOriginal()).isSpectator();
                                        direction = null;
                                        if (isSpectator || original.onGround() || !original.isAlive()) {
                                            direction = Direction.UP;
                                        }
                                        if (!((Boolean)ForgeConfig.SERVER.fullBoundingBoxLadders.get()).booleanValue()) break block23;
                                        if (!bs.isLadder((LevelReader)level, bp, original)) break block24;
                                        if (!bs.hasProperty((Property)BlockStateProperties.HORIZONTAL_FACING)) break block25;
                                        direction = (Direction)bs.getValue((Property)BlockStateProperties.HORIZONTAL_FACING);
                                        break block24;
                                    }
                                    if (!bs.hasProperty((Property)BlockStateProperties.UP) || !((Boolean)bs.getValue((Property)BlockStateProperties.UP)).booleanValue()) break block26;
                                    direction = Direction.UP;
                                    break block24;
                                }
                                if (!bs.hasProperty((Property)BlockStateProperties.NORTH) || !((Boolean)bs.getValue((Property)BlockStateProperties.NORTH)).booleanValue()) break block27;
                                direction = Direction.SOUTH;
                                break block24;
                            }
                            if (!bs.hasProperty((Property)BlockStateProperties.WEST) || !((Boolean)bs.getValue((Property)BlockStateProperties.WEST)).booleanValue()) break block28;
                            direction = Direction.EAST;
                            break block24;
                        }
                        if (!bs.hasProperty((Property)BlockStateProperties.SOUTH) || !((Boolean)bs.getValue((Property)BlockStateProperties.SOUTH)).booleanValue()) break block29;
                        direction = Direction.NORTH;
                        break block24;
                    }
                    if (!bs.hasProperty((Property)BlockStateProperties.EAST) || !((Boolean)bs.getValue((Property)BlockStateProperties.EAST)).booleanValue()) break block24;
                    direction = Direction.WEST;
                    break block24;
                }
                AABB bb = original.getBoundingBox();
                int mX = Mth.floor((double)bb.minX);
                int mY = Mth.floor((double)bb.minY);
                int mZ = Mth.floor((double)bb.minZ);
                int y2 = mY;
                while ((double)y2 < bb.maxY) {
                    int x2 = mX;
                    while ((double)x2 < bb.maxX) {
                        int z2 = mZ;
                        while ((double)z2 < bb.maxZ) {
                            BlockPos tmp = new BlockPos(x2, y2, z2);
                            bs = level.getBlockState(tmp);
                            if (bs.isLadder((LevelReader)level, tmp, original)) {
                                if (bs.hasProperty((Property)BlockStateProperties.HORIZONTAL_FACING)) {
                                    direction = (Direction)bs.getValue((Property)BlockStateProperties.HORIZONTAL_FACING);
                                } else if (bs.hasProperty((Property)BlockStateProperties.UP) && ((Boolean)bs.getValue((Property)BlockStateProperties.UP)).booleanValue()) {
                                    direction = Direction.UP;
                                } else if (bs.hasProperty((Property)BlockStateProperties.NORTH) && ((Boolean)bs.getValue((Property)BlockStateProperties.NORTH)).booleanValue()) {
                                    direction = Direction.SOUTH;
                                } else if (bs.hasProperty((Property)BlockStateProperties.WEST) && ((Boolean)bs.getValue((Property)BlockStateProperties.WEST)).booleanValue()) {
                                    direction = Direction.EAST;
                                } else if (bs.hasProperty((Property)BlockStateProperties.SOUTH) && ((Boolean)bs.getValue((Property)BlockStateProperties.SOUTH)).booleanValue()) {
                                    direction = Direction.NORTH;
                                } else if (bs.hasProperty((Property)BlockStateProperties.EAST) && ((Boolean)bs.getValue((Property)BlockStateProperties.EAST)).booleanValue()) {
                                    direction = Direction.WEST;
                                }
                            }
                            ++z2;
                        }
                        ++x2;
                    }
                    ++y2;
                }
            }
            if (direction != null) {
                switch (direction) {
                    case NORTH: {
                        entitypatch.setYRot(0.0f);
                        entitypatch.setYRotO(0.0f);
                        break;
                    }
                    case EAST: {
                        entitypatch.setYRot(90.0f);
                        entitypatch.setYRotO(90.0f);
                        break;
                    }
                    case WEST: {
                        entitypatch.setYRot(-90.0f);
                        entitypatch.setYRotO(-90.0f);
                        break;
                    }
                    case SOUTH: {
                        entitypatch.setYRot(180.0f);
                        entitypatch.setYRotO(180.0f);
                    }
                }
            }
        };
        public static final AnimationEvent.E2<CapabilityItem, CapabilityItem> SET_TOOLS_BACK_WHEN_ITEM_CHANGED = (entitypatch, animation, params) -> {
            Armature patt181498$temp = entitypatch.getArmature();
            if (patt181498$temp instanceof ToolHolderArmature) {
                ToolHolderArmature humanoidArmature = (ToolHolderArmature)((Object)patt181498$temp);
                if (!((CapabilityItem)params.first()).isEmpty()) {
                    ReusableSources.moveToolBonesToBack(entitypatch, animation, humanoidArmature);
                } else {
                    ReusableSources.moveToolBonesToHands(entitypatch, animation, humanoidArmature);
                }
            }
        };
        public static final AnimationEvent.E2<CapabilityItem, CapabilityItem> SET_TOOLS_BACK_WHEN_MOUNT_AND_ITEM_CHANGED = (entitypatch, animation, params) -> {
            Armature patt181952$temp = entitypatch.getArmature();
            if (patt181952$temp instanceof ToolHolderArmature) {
                ToolHolderArmature humanoidArmature = (ToolHolderArmature)((Object)patt181952$temp);
                if (!((CapabilityItem)params.first()).availableOnHorse()) {
                    ReusableSources.moveToolBonesToBack(entitypatch, animation, humanoidArmature);
                } else {
                    ReusableSources.moveToolBonesToHands(entitypatch, animation, humanoidArmature);
                }
            }
        };
        public static final AnimationEvent.E0 REVERT_TO_HANDS = (entitypatch, animation, params) -> {
            Armature patt182439$temp;
            if (((Animator)entitypatch.getAnimator()).getVariables().getOrDefault(TOOLS_IN_BACK, animation).booleanValue() && (patt182439$temp = entitypatch.getArmature()) instanceof ToolHolderArmature) {
                ToolHolderArmature toolArmature = (ToolHolderArmature)((Object)patt182439$temp);
                ReusableSources.moveToolBonesToHands(entitypatch, animation, toolArmature);
            }
        };
        public static final AnimationEvent.E0 SYNC_COORD_ROTATION = (entitypatch, animation, params) -> ((StaticAnimation)animation.get()).getProperty(AnimationProperty.ActionAnimationProperty.COORD).ifPresent(coordTransform -> {
            Quaternionf rotation = coordTransform.getInterpolatedRotation(((StaticAnimation)animation.get()).getTotalTime());
            Vector3f eulerAngles = rotation.getEulerAnglesYXZ(new Vector3f());
            entitypatch.setYRotO(Mth.wrapDegrees((float)(entitypatch.getYRot() + (float)Math.toDegrees(eulerAngles.y))));
            entitypatch.setYRot(Mth.wrapDegrees((float)(entitypatch.getYRot() + (float)Math.toDegrees(eulerAngles.y))));
        });
        public static final AnimationEvent.E0 PLAY_STEPPING_SOUND = (entitypatch, animation, params) -> {
            BlockState state = ((LivingEntity)entitypatch.getOriginal()).level().getBlockState(((LivingEntity)entitypatch.getOriginal()).getOnPos());
            entitypatch.playSound(state.getSoundType().getHitSound(), 0.0f, 0.0f);
        };
        public static final AnimationProperty.PoseModifier COMBO_ATTACK_DIRECTION_MODIFIER = (self, pose, entitypatch, time, partialTicks) -> {
            PlayerPatch playerpatch;
            if (!self.isStaticAnimation() || entitypatch instanceof PlayerPatch && (playerpatch = (PlayerPatch)entitypatch).isFirstPerson()) {
                return;
            }
            float pitch = entitypatch.getAttackDirectionPitch();
            JointTransform chest = pose.orElseEmpty("Chest");
            chest.frontResult(JointTransform.rotation(QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
            if (entitypatch instanceof PlayerPatch) {
                float xRot = MathUtils.lerpBetween(((LivingEntity)entitypatch.getOriginal()).xRotO, ((LivingEntity)entitypatch.getOriginal()).getXRot(), partialTicks);
                OpenMatrix4f toOriginalRotation = entitypatch.getArmature().getBoundTransformFor(pose, entitypatch.getArmature().searchJointByName("Head")).removeScale().removeTranslation().invert();
                Vec3f xAxis = OpenMatrix4f.transform3v(toOriginalRotation, Vec3f.X_AXIS, null);
                OpenMatrix4f headRotation = OpenMatrix4f.createRotatorDeg(-(pitch + xRot), xAxis);
                pose.orElseEmpty("Head").frontResult(JointTransform.fromMatrix(headRotation), OpenMatrix4f::mul);
            }
        };
        public static final AnimationProperty.PoseModifier ROOT_X_MODIFIER = (self, pose, entitypatch, time, partialTicks) -> {
            float pitch = -((LivingEntity)entitypatch.getOriginal()).getXRot();
            JointTransform chest = pose.orElseEmpty("Root");
            chest.frontResult(JointTransform.rotation(QuaternionUtils.XP.rotationDegrees(-pitch)), OpenMatrix4f::mulAsOriginInverse);
        };
        public static final AnimationProperty.PoseModifier FLYING_CORRECTION = (self, pose, entitypatch, elapsedTime, partialTicks) -> {
            Vec3 vec3d = ((LivingEntity)entitypatch.getOriginal()).getViewVector(partialTicks);
            Vec3 vec3d1 = ((LivingEntity)entitypatch.getOriginal()).getDeltaMovement();
            double d0 = vec3d1.horizontalDistanceSqr();
            double d1 = vec3d.horizontalDistanceSqr();
            if (d0 > 0.0 && d1 > 0.0) {
                JointTransform root = pose.orElseEmpty("Root");
                JointTransform head = pose.orElseEmpty("Head");
                double d2 = (vec3d1.x * vec3d.x + vec3d1.z * vec3d.z) / (Math.sqrt(d0) * Math.sqrt(d1));
                double d3 = vec3d1.x * vec3d.z - vec3d1.z * vec3d.x;
                float zRot = Mth.clamp((float)((float)(Math.signum(d3) * Math.acos(d2))), (float)-1.0f, (float)1.0f);
                root.frontResult(JointTransform.rotation(QuaternionUtils.ZP.rotation(zRot)), OpenMatrix4f::mulAsOriginInverse);
                float xRot = (float)MathUtils.getXRotOfVector(vec3d1) * 2.0f;
                MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(xRot), root.rotation(), root.rotation());
                MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(-xRot), head.rotation(), head.rotation());
            }
        };
        public static final AnimationProperty.PoseModifier FLYING_CORRECTION2 = (self, pose, entitypatch, elapsedTime, partialTicks) -> {
            Vec3 vec3d = ((LivingEntity)entitypatch.getOriginal()).getViewVector(partialTicks);
            Vec3 vec3d1 = ((LivingEntity)entitypatch.getOriginal()).getDeltaMovement();
            double d0 = vec3d1.horizontalDistanceSqr();
            double d1 = vec3d.horizontalDistanceSqr();
            if (d0 > 0.0 && d1 > 0.0) {
                JointTransform root = pose.orElseEmpty("Root");
                JointTransform head = pose.orElseEmpty("Head");
                float xRot = (float)MathUtils.getXRotOfVector(vec3d1) * 2.0f;
                MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(-xRot), root.rotation(), root.rotation());
                MathUtils.mulQuaternion(QuaternionUtils.XP.rotationDegrees(xRot), head.rotation(), head.rotation());
            }
        };
        public static final AnimationProperty.PoseModifier MAP_ARMS_CORRECTION = (self, pose, entitypatch, elapsedTime, partialTicks) -> {
            float xRot = 50.0f - (((LivingEntity)entitypatch.getOriginal()).xRotO + (((LivingEntity)entitypatch.getOriginal()).getXRot() - ((LivingEntity)entitypatch.getOriginal()).xRotO) * partialTicks);
            xRot = Mth.clamp((float)xRot, (float)0.0f, (float)50.0f);
            JointTransform shoulderL = pose.orElseEmpty("Shoulder_L");
            JointTransform shoulderR = pose.orElseEmpty("Shoulder_R");
            float trans = xRot / 500.0f;
            shoulderL.jointLocal(JointTransform.translation(new Vec3f(0.0f, trans, -trans)), OpenMatrix4f::mul);
            shoulderR.jointLocal(JointTransform.translation(new Vec3f(0.0f, trans, -trans)), OpenMatrix4f::mul);
            shoulderL.frontResult(JointTransform.rotation(QuaternionUtils.XP.rotationDegrees(xRot)), OpenMatrix4f::mulAsOriginInverse);
            shoulderR.frontResult(JointTransform.rotation(QuaternionUtils.XP.rotationDegrees(xRot)), OpenMatrix4f::mulAsOriginInverse);
        };
        public static final AnimationProperty.PoseModifier APPLY_COORD_ROTATION = (self, pose, entitypatch, elapsedTime, partialTicks) -> {
            if (!((Animator)entitypatch.getAnimator()).getPlayerFor(self.getAccessor()).isEnd()) {
                self.getProperty(AnimationProperty.ActionAnimationProperty.COORD).ifPresent(coordTransform -> {
                    Quaternionf rotation = coordTransform.getInterpolatedRotation(elapsedTime);
                    pose.get("Root").parent(JointTransform.rotation(rotation), OpenMatrix4f::mul);
                });
            }
        };
        public static final AnimationProperty.PlaybackSpeedModifier CONSTANT_ONE = (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> 1.0f;
        public static final AnimationProperty.PlaybackSpeedModifier CHARGING = (self, entitypatch, speed, prevElapsedTime, elapsedTime) -> {
            if (self.isLinkAnimation()) {
                return 1.0f;
            }
            return (float)(-Math.pow((self.getTotalTime() - elapsedTime) / self.getTotalTime() - 1.0f, 2.0)) + 1.0f;
        };

        private static void moveToolBonesToBack(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends StaticAnimation> animation, ToolHolderArmature toolArmature) {
            entitypatch.setParentJointOfHand(InteractionHand.MAIN_HAND, toolArmature.backToolJoint());
            entitypatch.setParentJointOfHand(InteractionHand.OFF_HAND, toolArmature.backToolJoint());
            ((Animator)entitypatch.getAnimator()).getVariables().put(TOOLS_IN_BACK, animation, true);
        }

        private static void moveToolBonesToHands(LivingEntityPatch<?> entitypatch, AssetAccessor<? extends StaticAnimation> animation, ToolHolderArmature toolArmature) {
            entitypatch.setParentJointOfHand(InteractionHand.MAIN_HAND, toolArmature.rightToolJoint());
            entitypatch.setParentJointOfHand(InteractionHand.OFF_HAND, toolArmature.leftToolJoint());
            ((Animator)entitypatch.getAnimator()).getVariables().remove(TOOLS_IN_BACK, animation);
        }
    }
}

