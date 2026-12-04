/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.commands.arguments.EntityAnchorArgument$Anchor
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.BushBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 *  yesman.epicfight.api.animation.Joint
 *  yesman.epicfight.api.animation.Keyframe
 *  yesman.epicfight.api.animation.TransformSheet
 *  yesman.epicfight.api.animation.property.AnimationEvent$AnimationEventConsumer
 *  yesman.epicfight.api.animation.property.AnimationEvent$Side
 *  yesman.epicfight.api.animation.property.AnimationEvent$TimePeriodEvent
 *  yesman.epicfight.api.animation.property.AnimationEvent$TimeStampedEvent
 *  yesman.epicfight.api.animation.property.AnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$ActionAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackAnimationProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$AttackPhaseProperty
 *  yesman.epicfight.api.animation.property.AnimationProperty$StaticAnimationProperty
 *  yesman.epicfight.api.animation.types.AimAnimation
 *  yesman.epicfight.api.animation.types.AttackAnimation$Phase
 *  yesman.epicfight.api.animation.types.DodgeAnimation
 *  yesman.epicfight.api.animation.types.DynamicAnimation
 *  yesman.epicfight.api.animation.types.EntityState
 *  yesman.epicfight.api.animation.types.GuardAnimation
 *  yesman.epicfight.api.animation.types.LongHitAnimation
 *  yesman.epicfight.api.animation.types.MovementAnimation
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.forgeevent.AnimationRegistryEvent
 *  yesman.epicfight.api.model.Armature
 *  yesman.epicfight.api.utils.LevelUtil
 *  yesman.epicfight.api.utils.TimePairList
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.api.utils.math.ValueModifier
 *  yesman.epicfight.api.utils.math.Vec3f
 *  yesman.epicfight.gameasset.Armatures
 *  yesman.epicfight.gameasset.EpicFightSkills
 *  yesman.epicfight.gameasset.EpicFightSounds
 *  yesman.epicfight.model.armature.HumanoidArmature
 *  yesman.epicfight.particle.EpicFightParticles
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.damagesource.ExtraDamageInstance
 *  yesman.epicfight.world.damagesource.SourceTags
 *  yesman.epicfight.world.damagesource.StunType
 */
package reascer.wom.gameasset;

import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import reascer.wom.animation.attacks.AntitheusShootAttackAnimation;
import reascer.wom.animation.attacks.BasicAttackNoAntiStunAnimation;
import reascer.wom.animation.attacks.BasicMultipleAttackAnimation;
import reascer.wom.animation.attacks.EnderblasterShootAttackAnimation;
import reascer.wom.animation.attacks.SpecialAttackAnimation;
import reascer.wom.animation.dodges.CancelableDodgeAnimation;
import reascer.wom.gameasset.WOMColliders;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.gameasset.WOMSounds;
import reascer.wom.particle.WOMParticles;
import reascer.wom.skill.dodges.BullChargeSkill;
import reascer.wom.skill.dodges.EnderObscurisSkill;
import reascer.wom.skill.weaponinnate.AgonyPlungeSkill;
import reascer.wom.skill.weaponinnate.DemonicAscensionSkill;
import reascer.wom.skill.weaponinnate.LunarEclipseSkill;
import reascer.wom.skill.weaponinnate.RegierungSkill;
import reascer.wom.skill.weaponpassive.DemonMarkPassiveSkill;
import reascer.wom.skill.weaponpassive.LunarEchoPassiveSkill;
import reascer.wom.skill.weaponpassive.SatsujinPassive;
import reascer.wom.world.capabilities.item.WOMWeaponCategories;
import reascer.wom.world.damagesources.WOMExtraDamageInstance;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.Keyframe;
import yesman.epicfight.api.animation.TransformSheet;
import yesman.epicfight.api.animation.property.AnimationEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.animation.types.AimAnimation;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.DodgeAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.api.animation.types.GuardAnimation;
import yesman.epicfight.api.animation.types.LongHitAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.forgeevent.AnimationRegistryEvent;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.LevelUtil;
import yesman.epicfight.api.utils.TimePairList;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.gameasset.EpicFightSounds;
import yesman.epicfight.model.armature.HumanoidArmature;
import yesman.epicfight.particle.EpicFightParticles;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.damagesource.ExtraDamageInstance;
import yesman.epicfight.world.damagesource.SourceTags;
import yesman.epicfight.world.damagesource.StunType;

@Mod.EventBusSubscriber(modid="wom", bus=Mod.EventBusSubscriber.Bus.MOD)
public class WOMAnimations {
    public static StaticAnimation EATING;
    public static StaticAnimation BIPED_HIT_EXTRA_LONG;
    public static StaticAnimation ENDERSTEP_FORWARD;
    public static StaticAnimation ENDERSTEP_BACKWARD;
    public static StaticAnimation ENDERSTEP_LEFT;
    public static StaticAnimation ENDERSTEP_RIGHT;
    public static StaticAnimation ENDERSTEP_OBSCURIS;
    public static StaticAnimation MOB_ENDERSTEP_OBSCURIS;
    public static StaticAnimation DODGEMASTER_BACKWARD;
    public static StaticAnimation DODGEMASTER_LEFT;
    public static StaticAnimation DODGEMASTER_RIGHT;
    public static StaticAnimation KNIGHT_ROLL_FORWARD;
    public static StaticAnimation KNIGHT_ROLL_BACKWARD;
    public static StaticAnimation KNIGHT_ROLL_LEFT;
    public static StaticAnimation KNIGHT_ROLL_RIGHT;
    public static StaticAnimation SHADOWSTEP_FORWARD;
    public static StaticAnimation SHADOWSTEP_BACKWARD;
    public static StaticAnimation MOB_SHADOWSTEP_FORWARD;
    public static StaticAnimation MOB_SHADOWSTEP_BACKWARD;
    public static StaticAnimation BULL_CHARGE;
    public static StaticAnimation MEDITATION_SITING;
    public static StaticAnimation MEDITATION_BREATHING;
    public static StaticAnimation KICK_AUTO_1;
    public static StaticAnimation KICK_AUTO_2;
    public static StaticAnimation KICK_AUTO_3;
    public static StaticAnimation STAFF_AUTO_1;
    public static StaticAnimation STAFF_AUTO_2;
    public static StaticAnimation STAFF_AUTO_3;
    public static StaticAnimation STAFF_DASH;
    public static StaticAnimation STAFF_KINKONG;
    public static StaticAnimation STAFF_CHARYBDIS;
    public static StaticAnimation STAFF_IDLE;
    public static StaticAnimation STAFF_RUN;
    public static StaticAnimation AGONY_AUTO_1;
    public static StaticAnimation AGONY_AUTO_2;
    public static StaticAnimation AGONY_AUTO_3;
    public static StaticAnimation AGONY_AUTO_4;
    public static StaticAnimation AGONY_HEAVY_1;
    public static StaticAnimation AGONY_HEAVY_2;
    public static StaticAnimation AGONY_HEAVY_3;
    public static StaticAnimation AGONY_HEAVY_CHARGE_1;
    public static StaticAnimation AGONY_HEAVY_CHARGE_2;
    public static StaticAnimation AGONY_HEAVY_CHARGE_3;
    public static StaticAnimation AGONY_AIR_SLASH;
    public static StaticAnimation AGONY_CLAWSTRIKE;
    public static StaticAnimation AGONY_COUNTER;
    public static StaticAnimation AGONY_IDLE;
    public static StaticAnimation AGONY_RUN;
    public static StaticAnimation AGONY_WALK;
    public static StaticAnimation AGONY_GUARD;
    public static StaticAnimation AGONY_GUARD_HIT_1;
    public static StaticAnimation AGONY_GUARD_HIT_2;
    public static StaticAnimation AGONY_PLUNGE_FORWARD;
    public static StaticAnimation AGONY_PLUNGE_FORWARD_X;
    public static StaticAnimation RUINE_AUTO_1;
    public static StaticAnimation RUINE_AUTO_2;
    public static StaticAnimation RUINE_AUTO_3;
    public static StaticAnimation RUINE_AUTO_4;
    public static StaticAnimation RUINE_COMET;
    public static StaticAnimation RUINE_DASH;
    public static StaticAnimation RUINE_COUNTER;
    public static StaticAnimation RUINE_BLOCK;
    public static StaticAnimation RUINE_IDLE;
    public static StaticAnimation RUINE_BOOSTED_IDLE;
    public static StaticAnimation RUINE_RUN;
    public static StaticAnimation RUINE_WALK;
    public static StaticAnimation RUINE_BOOSTED_WALK;
    public static StaticAnimation RUINE_PLUNDER;
    public static StaticAnimation RUINE_EXPIATION;
    public static StaticAnimation RUINE_REDEMPTION;
    public static StaticAnimation TORMENT_AUTO_1;
    public static StaticAnimation TORMENT_AUTO_2;
    public static StaticAnimation TORMENT_AUTO_3;
    public static StaticAnimation TORMENT_AUTO_4;
    public static StaticAnimation TORMENT_DASH;
    public static StaticAnimation TORMENT_AIRSLAM;
    public static StaticAnimation TORMENT_IDLE;
    public static StaticAnimation TORMENT_RUN;
    public static StaticAnimation TORMENT_WALK;
    public static StaticAnimation TORMENT_CHARGE;
    public static StaticAnimation TORMENT_CHARGED_ATTACK_1;
    public static StaticAnimation TORMENT_CHARGED_ATTACK_2;
    public static StaticAnimation TORMENT_CHARGED_ATTACK_3;
    public static StaticAnimation TORMENT_BERSERK_AUTO_1;
    public static StaticAnimation TORMENT_BERSERK_AUTO_2;
    public static StaticAnimation TORMENT_BERSERK_DASH;
    public static StaticAnimation TORMENT_BERSERK_AIRSLAM;
    public static StaticAnimation TORMENT_BERSERK_CONVERT;
    public static StaticAnimation TORMENT_BERSERK_IDLE;
    public static StaticAnimation TORMENT_BERSERK_RUN;
    public static StaticAnimation TORMENT_BERSERK_WALK;
    public static StaticAnimation KATANA_AUTO_1;
    public static StaticAnimation KATANA_AUTO_2;
    public static StaticAnimation KATANA_AUTO_3;
    public static StaticAnimation KATANA_DASH;
    public static StaticAnimation KATANA_IDLE;
    public static StaticAnimation KATANA_WALK;
    public static StaticAnimation KATANA_RUN;
    public static StaticAnimation KATANA_GUARD;
    public static StaticAnimation KATANA_GUARD_HIT;
    public static StaticAnimation KATANA_SHEATHED_AUTO_1;
    public static StaticAnimation KATANA_SHEATHED_AUTO_2;
    public static StaticAnimation KATANA_SHEATHED_AUTO_3;
    public static StaticAnimation KATANA_SHEATHED_DASH;
    public static StaticAnimation KATANA_SHEATHED_COUNTER;
    public static StaticAnimation KATANA_SAKURA_TIMED_SLASH;
    public static StaticAnimation KATANA_SHEATHE;
    public static StaticAnimation KATANA_SHEATHED_IDLE;
    public static StaticAnimation KATANA_SHEATHED_RUN;
    public static StaticAnimation KATANA_FATAL_DRAW;
    public static StaticAnimation KATANA_FATAL_DRAW_SECOND;
    public static StaticAnimation KATANA_FATAL_DRAW_DASH;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AUTO_1;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AUTO_2;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AUTO_3;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AUTO_4;
    public static StaticAnimation ENDERBLASTER_ONEHAND_DASH;
    public static StaticAnimation ENDERBLASTER_ONEHAND_JUMPKICK;
    public static StaticAnimation ENDERBLASTER_ONEHAND_IDLE;
    public static StaticAnimation ENDERBLASTER_ONEHAND_WALK;
    public static StaticAnimation ENDERBLASTER_ONEHAND_RUN;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_1;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_2;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_2_FORWARD;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_2_LEFT;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_2_RIGHT;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_3;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_DASH;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AIRSHOOT;
    public static StaticAnimation ENDERBLASTER_ONEHAND_AIMING;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT;
    public static StaticAnimation ENDERBLASTER_ONEHAND_SHOOT_LAYED;
    public static StaticAnimation ENDERBLASTER_ONEHAND_RELOAD;
    public static StaticAnimation ENDERBLASTER_TWOHAND_TISHNAW;
    public static StaticAnimation ENDERBLASTER_TWOHAND_TOMAHAWK;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AUTO_1;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AUTO_2;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AUTO_3;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AUTO_4;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_1;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_2;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_3;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_4;
    public static StaticAnimation ENDERBLASTER_TWOHAND_EVADE_LEFT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_EVADE_RIGHT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AIRSHOOT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_PISTOLERO;
    public static StaticAnimation ENDERBLASTER_TWOHAND_IDLE;
    public static StaticAnimation ENDERBLASTER_TWOHAND_AIMING;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_RIGHT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_LEFT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_LAYED_RIGHT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_SHOOT_LAYED_LEFT;
    public static StaticAnimation ENDERBLASTER_TWOHAND_RELOAD;
    public static StaticAnimation ANTITHEUS_AGRESSION;
    public static StaticAnimation ANTITHEUS_GUILLOTINE;
    public static StaticAnimation ANTITHEUS_AUTO_1;
    public static StaticAnimation ANTITHEUS_AUTO_2;
    public static StaticAnimation ANTITHEUS_AUTO_3;
    public static StaticAnimation ANTITHEUS_AUTO_4;
    public static StaticAnimation ANTITHEUS_IDLE;
    public static StaticAnimation ANTITHEUS_IDLE_TWIST;
    public static StaticAnimation ANTITHEUS_RUN;
    public static StaticAnimation ANTITHEUS_WALK;
    public static StaticAnimation ANTITHEUS_AIMING;
    public static StaticAnimation ANTITHEUS_SHOOT;
    public static StaticAnimation ANTITHEUS_PULL;
    public static StaticAnimation ANTITHEUS_ASCENSION;
    public static StaticAnimation ANTITHEUS_LAPSE;
    public static StaticAnimation ANTITHEUS_ASCENDED_AUTO_1;
    public static StaticAnimation ANTITHEUS_ASCENDED_AUTO_2;
    public static StaticAnimation ANTITHEUS_ASCENDED_AUTO_3;
    public static StaticAnimation ANTITHEUS_ASCENDED_DEATHFALL;
    public static StaticAnimation ANTITHEUS_ASCENDED_BLINK;
    public static StaticAnimation ANTITHEUS_ASCENDED_BLACKHOLE;
    public static StaticAnimation ANTITHEUS_ASCENDED_IDLE;
    public static StaticAnimation ANTITHEUS_ASCENDED_RUN;
    public static StaticAnimation ANTITHEUS_ASCENDED_WALK;
    public static StaticAnimation HERRSCHER_IDLE;
    public static StaticAnimation HERRSCHER_WALK;
    public static StaticAnimation HERRSCHER_RUN;
    public static StaticAnimation HERRSCHER_AUTO_1;
    public static StaticAnimation HERRSCHER_AUTO_2;
    public static StaticAnimation HERRSCHER_AUTO_3;
    public static StaticAnimation HERRSCHER_BEFREIUNG;
    public static StaticAnimation HERRSCHER_AUSROTTUNG;
    public static StaticAnimation HERRSCHER_GUARD;
    public static StaticAnimation HERRSCHER_GUARD_HIT;
    public static StaticAnimation HERRSCHER_GUARD_PARRY;
    public static StaticAnimation HERRSCHER_TRANE;
    public static StaticAnimation GESETZ_AUTO_1;
    public static StaticAnimation GESETZ_AUTO_2;
    public static StaticAnimation GESETZ_AUTO_3;
    public static StaticAnimation GESETZ_SPRENGKOPF;
    public static StaticAnimation GESETZ_KRUMMEN;
    public static StaticAnimation MOONLESS_IDLE;
    public static StaticAnimation MOONLESS_WALK;
    public static StaticAnimation MOONLESS_RUN;
    public static StaticAnimation MOONLESS_BYPASS;
    public static StaticAnimation MOONLESS_REVERSED_BYPASS;
    public static StaticAnimation MOONLESS_CRESCENT;
    public static StaticAnimation MOONLESS_FULLMOON;
    public static StaticAnimation MOONLESS_AUTO_1;
    public static StaticAnimation MOONLESS_AUTO_2;
    public static StaticAnimation MOONLESS_AUTO_3;
    public static StaticAnimation MOONLESS_AUTO_1_VERSO;
    public static StaticAnimation MOONLESS_AUTO_2_VERSO;
    public static StaticAnimation MOONLESS_AUTO_3_VERSO;
    public static StaticAnimation MOONLESS_LUNAR_ECHO;
    public static StaticAnimation MOONLESS_LUNAR_ECLIPSE;
    public static StaticAnimation MOONLESS_GUARD;
    public static StaticAnimation MOONLESS_GUARD_HIT_1;
    public static StaticAnimation MOONLESS_GUARD_HIT_2;
    public static StaticAnimation MOONLESS_GUARD_HIT_3;
    public static StaticAnimation MOONLESS_REWINDER;
    public static StaticAnimation SOLAR_IDLE;
    public static StaticAnimation SOLAR_WALK;
    public static StaticAnimation SOLAR_RUN;
    public static StaticAnimation SOLAR_AUTO_1;
    public static StaticAnimation SOLAR_AUTO_2;
    public static StaticAnimation SOLAR_AUTO_3;
    public static StaticAnimation SOLAR_AUTO_4;
    public static StaticAnimation SOLAR_AUTO_1_POLVORA;
    public static StaticAnimation SOLAR_AUTO_2_POLVORA;
    public static StaticAnimation SOLAR_AUTO_3_POLVORA;
    public static StaticAnimation SOLAR_AUTO_4_POLVORA;
    public static StaticAnimation SOLAR_QUEMADURA;
    public static StaticAnimation SOLAR_HORNO;

    @SubscribeEvent
    public static void registerAnimations(AnimationRegistryEvent event) {
        event.getRegistryMap().put("wom", WOMAnimations::build);
    }

    /*
     * Opcode count of 14499 triggered aggressive code reduction.  Override with --aggressivesizethreshold.
     */
    private static void build() {
        HumanoidArmature biped = Armatures.BIPED;
        EATING = new StaticAnimation(0.11f, true, "biped/living/eating", (Armature)biped);
        BIPED_HIT_EXTRA_LONG = new LongHitAnimation(0.0f, "biped/living/biped_hit_extra_long", (Armature)biped);
        KICK_AUTO_1 = new BasicMultipleAttackAnimation(0.1f, 0.05f, 0.15f, 0.2f, null, biped.toolR, "biped/skill/kick", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)5.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.0f));
        DODGEMASTER_BACKWARD = new CancelableDodgeAnimation(0.05f, 0.0f, 0.2f, "biped/skill/dodgemaster_back", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).m_5496_(EpicFightSounds.WHOOSH_BIG, 1.0f, 2.0f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        DODGEMASTER_LEFT = new CancelableDodgeAnimation(0.05f, 0.0f, 0.2f, "biped/skill/dodgemaster_left", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).m_5496_(EpicFightSounds.WHOOSH_BIG, 1.0f, 2.0f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        DODGEMASTER_RIGHT = new CancelableDodgeAnimation(0.05f, 0.0f, 0.2f, "biped/skill/dodgemaster_right", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).m_5496_(EpicFightSounds.WHOOSH_BIG, 1.0f, 2.0f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERSTEP_FORWARD = new DodgeAnimation(0.05f, "biped/skill/enderstep_forward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        ENDERSTEP_BACKWARD = new DodgeAnimation(0.05f, "biped/skill/enderstep_backward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        ENDERSTEP_LEFT = new DodgeAnimation(0.05f, "biped/skill/enderstep_left", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        ENDERSTEP_RIGHT = new DodgeAnimation(0.05f, "biped/skill/enderstep_right", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        ENDERSTEP_OBSCURIS = new CancelableDodgeAnimation(0.05f, "biped/skill/ender_obscuris", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_OBSCURIS, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        MOB_ENDERSTEP_OBSCURIS = new DodgeAnimation(0.05f, "biped/skill/mob_ender_obscuris", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDER_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.MOB_ENDER_OBSCURIS, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        SHADOWSTEP_FORWARD = new CancelableDodgeAnimation(0.05f, "biped/skill/shadow_step_forward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)0.05f, (float)1.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP_ENTER, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        SHADOWSTEP_BACKWARD = new CancelableDodgeAnimation(0.05f, "biped/skill/shadow_step_backward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)0.05f, (float)1.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP_ENTER, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        MOB_SHADOWSTEP_FORWARD = new DodgeAnimation(0.05f, "biped/skill/mob_shadow_step_forward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)0.05f, (float)1.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP_ENTER, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        MOB_SHADOWSTEP_BACKWARD = new DodgeAnimation(0.05f, "biped/skill/mob_shadow_step_backward", 0.6f, 1.65f, (Armature)biped).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)0.05f, (float)1.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHADOW_STEP_ENTER, (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        BULL_CHARGE = new BasicMultipleAttackAnimation(0.2f, "biped/skill/bull_charge", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.25f, 0.26f, 0.26f, biped.rootJoint, WOMColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.26f, 0.3f, 0.4f, 0.41f, 0.41f, biped.rootJoint, WOMColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.41f, 0.45f, 0.55f, 0.56f, 0.56f, biped.rootJoint, WOMColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.56f, 0.6f, 0.7f, 0.8f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.SHOULDER_BUMP)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)2.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)5.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 3).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            ServerPlayerPatch serverPlayerPatch;
            if (entitypatch instanceof ServerPlayerPatch && (serverPlayerPatch = (ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.DODGE) != null) {
                serverPlayerPatch.getSkill((SkillSlot)SkillSlots.DODGE).getDataManager().setDataSync(BullChargeSkill.SUPER_ARMOR, (Object)true, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.7f, (entitypatch, self, params) -> {
            ServerPlayerPatch serverPlayerPatch;
            if (entitypatch instanceof ServerPlayerPatch && (serverPlayerPatch = (ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.DODGE) != null) {
                serverPlayerPatch.getSkill((SkillSlot)SkillSlots.DODGE).getDataManager().setDataSync(BullChargeSkill.SUPER_ARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KNIGHT_ROLL_FORWARD = new DodgeAnimation(0.1f, "biped/skill/roll_forward", 0.6f, 0.8f, (Armature)biped);
        KNIGHT_ROLL_BACKWARD = new DodgeAnimation(0.1f, "biped/skill/roll_backward", 0.6f, 0.8f, (Armature)biped);
        KNIGHT_ROLL_LEFT = new DodgeAnimation(0.1f, "biped/skill/roll_left", 0.6f, 0.8f, (Armature)biped);
        KNIGHT_ROLL_RIGHT = new DodgeAnimation(0.1f, "biped/skill/roll_right", 0.6f, 0.8f, (Armature)biped);
        MEDITATION_SITING = new StaticAnimation(0.2f, false, "biped/skill/meditation_siting", (Armature)biped);
        MEDITATION_BREATHING = new StaticAnimation(0.1f, true, "biped/skill/meditation_breathing", (Armature)biped);
        AGONY_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, 0.05f, 0.15f, 0.2f, null, biped.toolR, "biped/combat/agony_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f));
        AGONY_AUTO_2 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/agony_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.45f, 0.5f, 0.5f, biped.toolR, null), new AttackAnimation.Phase(0.5f, 0.5f, 0.65f, 0.8f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.25f, 0.4f}));
        AGONY_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/agony_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.5f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.75f, 1.0f, 1.2f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.5f})).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        AGONY_AUTO_4 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/agony_auto_4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.25f, 0.25f, biped.toolR, null), new AttackAnimation.Phase(0.25f, 0.25f, 0.35f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.55f, 0.7f, 0.95f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)1.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)2.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_CLAWSTRIKE = new BasicMultipleAttackAnimation(0.05f, "biped/combat/agony_clawstrike", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.6f, 0.95f, Float.MAX_VALUE, biped.toolR, WOMColliders.AGONY_AIRSLASH)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.BLADE_RUSH_SKILL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        AGONY_COUNTER = new BasicMultipleAttackAnimation(0.2f, 0.2f, 0.5f, 0.75f, WOMColliders.AGONY_AIRSLASH, biped.toolR, "biped/combat/agony_counter", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        AGONY_AIR_SLASH = new BasicMultipleAttackAnimation(0.05f, "biped/combat/agony_airslash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.25f, 0.3f, 0.3f, biped.toolR, WOMColliders.AGONY_AIRSLASH), new AttackAnimation.Phase(0.3f, 0.35f, 0.45f, 0.49f, 0.49f, biped.toolR, WOMColliders.AGONY_AIRSLASH), new AttackAnimation.Phase(0.49f, 0.5f, 0.75f, 0.85f, Float.MAX_VALUE, biped.toolR, WOMColliders.AGONY_AIRSLASH)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.3f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.2f})).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)0.2f, (float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.LOOPED_FALLING_MOVE, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.LOOPED_FALLING, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_IDLE = new StaticAnimation(0.1f, true, "biped/living/agony_idle", (Armature)biped);
        AGONY_RUN = new MovementAnimation(0.1f, true, "biped/living/agony_run", (Armature)biped);
        AGONY_WALK = new MovementAnimation(0.1f, true, "biped/living/agony_walk", (Armature)biped);
        AGONY_GUARD = new StaticAnimation(0.05f, true, "biped/skill/agony_guard", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_GUARD_HIT_1 = new GuardAnimation(0.05f, 0.5f, "biped/skill/agony_guard_hit1", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_GUARD_HIT_2 = new GuardAnimation(0.05f, 0.5f, "biped/skill/agony_guard_hit2", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_PLUNGE_FORWARD = new SpecialAttackAnimation(0.05f, "biped/skill/agony_plunge_forward", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.25f, 0.25f, biped.rootJoint, WOMColliders.AGONY_PLUNGE), new AttackAnimation.Phase(0.25f, 1.1f, 1.45f, 1.7f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.AGONY_PLUNGE)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.WHOOSH_BIG, 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 0).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)9.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.5f}), WOMExtraDamageInstance.TARGET_LOST_HEALTH.create(new float[]{0.2f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.BLADE_RUSH_SKILL, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.3f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_AIRBURST_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_PLUNGE_GROUNDTHRUST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.45f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(AgonyPlungeSkill.PLUNGING, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(AgonyPlungeSkill.STACK, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        AGONY_PLUNGE_FORWARD_X = new SpecialAttackAnimation(0.05f, "biped/skill/agony_plunge_forward_x", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.25f, 0.25f, biped.rootJoint, WOMColliders.AGONY_PLUNGE), new AttackAnimation.Phase(0.25f, 1.1f, 1.45f, 1.7f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.AGONY_PLUNGE)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.WHOOSH_BIG, 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 0).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)9.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.5f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.BLADE_RUSH_SKILL, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.3f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_AIRBURST_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_PLUNGE_GROUNDTHRUST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.45f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(AgonyPlungeSkill.PLUNGING, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(AgonyPlungeSkill.STACK, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_ENCHANTED_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        RUINE_AUTO_1 = new BasicMultipleAttackAnimation(0.15f, 0.25f, 0.45f, 0.55f, null, biped.toolR, "biped/combat/ruine_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.6f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.35f));
        RUINE_AUTO_2 = new BasicMultipleAttackAnimation(0.1f, "biped/combat/ruine_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.05f, 0.25f, 0.3f, 0.3f, biped.toolR, null), new AttackAnimation.Phase(0.3f, 0.35f, 0.6f, 0.65f, 0.65f, biped.toolR, null), new AttackAnimation.Phase(0.65f, 0.65f, 0.75f, 0.8f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.3f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.55f));
        RUINE_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/ruine_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.5f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.65f, 0.85f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.35f));
        RUINE_AUTO_4 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/ruine_auto_4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.5f, 0.55f, 0.55f, biped.toolR, WOMColliders.RUINE_COMET), new AttackAnimation.Phase(0.55f, 0.8f, 1.05f, 1.45f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.TARGET_LOST_HEALTH.create(new float[]{0.1f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * (1.0f + 1.0f / playerPatch.getAttackSpeed(InteractionHand.MAIN_HAND)) - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.RUINE_COMET_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        RUINE_COUNTER = new BasicMultipleAttackAnimation(0.05f, "biped/skill/ruine_counterattack", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.25f, 0.3f, 0.3f, biped.rootJoint, WOMColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.3f, 0.5f, 0.7f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.25f));
        RUINE_DASH = new BasicMultipleAttackAnimation(0.1f, 0.15f, 0.65f, 0.75f, null, biped.toolR, "biped/combat/ruine_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.35f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        RUINE_COMET = new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.55f, 0.75f, WOMColliders.RUINE_COMET, biped.toolR, "biped/combat/ruine_comet", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_TARGET_CURRENT_HEALTH.create(new float[]{0.05f}))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)20).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.25f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.35f && elapsedTime < 0.45f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)dpy, (double)dpz));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)(dpy -= 1.0f), (double)dpz));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(2.5f, -0.25f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                AABB box = AABB.m_165882_((Vec3)((LivingEntity)entitypatch.getOriginal()).m_20318_(1.0f), (double)3.0, (double)3.0, (double)3.0);
                List list = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_45933_(entitypatch.getOriginal(), box);
                if (distanceToGround > 0.5f && list.size() == 0) {
                    livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
                    return 0.05f;
                }
                return 1.0f;
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.RUINE_COMET_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.RUINE_COMET_GROUNDTHRUST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        RUINE_BLOCK = new StaticAnimation(0.05f, true, "biped/skill/ruine_block", (Armature)biped);
        RUINE_IDLE = new StaticAnimation(0.1f, true, "biped/living/ruine_idle", (Armature)biped);
        RUINE_BOOSTED_IDLE = new StaticAnimation(0.2f, true, "biped/living/ruine_boosted_idle", (Armature)biped);
        RUINE_RUN = new MovementAnimation(0.1f, true, "biped/living/ruine_run", (Armature)biped);
        RUINE_WALK = new MovementAnimation(0.1f, true, "biped/living/ruine_walk", (Armature)biped);
        RUINE_BOOSTED_WALK = new MovementAnimation(0.1f, true, "biped/living/ruine_boosted_walk", (Armature)biped);
        RUINE_PLUNDER = new SpecialAttackAnimation(0.05f, "biped/skill/ruine_plunder", (Armature)biped, new AttackAnimation.Phase(0.0f, 1.1f, 1.25f, 1.85f, 1.85f, biped.rootJoint, WOMColliders.PLUNDER_PERDITION), new AttackAnimation.Phase(1.85f, 1.85f, 2.2f, 3.35f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.PLUNDER_PERDITION)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, EpicFightSounds.BLADE_HIT, 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.RUINE_PLUNDER_SWORD, 0).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f), 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.3f), 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f));
        RUINE_EXPIATION = new SpecialAttackAnimation(0.1f, "biped/skill/ruine_expiation", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.35f, 0.4f, 0.4f, biped.rootJoint, WOMColliders.SHOULDER_BUMP), new AttackAnimation.Phase(0.4f, 0.65f, 0.8f, 1.2f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f), 0).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 0).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT, 0).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.RUINE_PLUNDER_SWORD, 0).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f})), 0).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 0).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 0).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.3f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 1.5f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 1.5f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                boolean hypervitality;
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                boolean bl = hypervitality = playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null;
                if (((LivingEntity)entitypatch.getOriginal()).m_21214_() != null && (playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1 || ((ServerPlayer)entitypatch.getOriginal()).m_7500_() || hypervitality && playerPatch.hasStamina(6.0f))) {
                    LivingEntity target = ((LivingEntity)entitypatch.getOriginal()).m_21214_();
                    if (playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null && playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() == 1) {
                        playerPatch.consumeStamina(6.0f);
                    }
                    if (target != null) {
                        double offset = 4.0;
                        double referenceX = target.m_20185_();
                        double referenceY = target.m_20186_();
                        double referenceZ = target.m_20189_();
                        float referenceYaw = entity.f_20885_;
                        double newX = referenceX + offset * Math.sin(Math.toRadians(referenceYaw));
                        double newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                        double newY = referenceY;
                        entity.m_6021_(newX, newY, newZ);
                        entity.m_20256_(target.m_20184_());
                    }
                    ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 60, 0.05, 0.05, 0.05, 0.5);
                    entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_11852_, entity.m_5720_(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (((LivingEntity)entitypatch.getOriginal()).m_21214_() != null && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1) {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        RUINE_REDEMPTION = new SpecialAttackAnimation(0.05f, "biped/skill/ruine_redemption", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.6f, 0.75f, 1.0f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.RUINE_REDEMPTION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.RUINE_PLUNDER_SWORD).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f}))).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.45f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.8f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.15f, (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient() && entitypatch instanceof PlayerPatch) {
                boolean hypervitality;
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                boolean bl = hypervitality = playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null;
                if (((LivingEntity)entitypatch.getOriginal()).m_21214_() != null && (playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() > 1 || ((ServerPlayer)entitypatch.getOriginal()).m_7500_() || hypervitality && playerPatch.hasStamina(6.0f))) {
                    LivingEntity target = ((LivingEntity)entitypatch.getOriginal()).m_21214_();
                    if (playerPatch.getSkill(EpicFightSkills.HYPERVITALITY) != null && playerPatch.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getStack() == 1) {
                        playerPatch.consumeStamina(6.0f);
                    }
                    if (target != null) {
                        double offset = 4.0;
                        double referenceX = target.m_20185_();
                        double referenceY = target.m_20186_();
                        double referenceZ = target.m_20189_();
                        double newX = referenceX;
                        double newZ = referenceZ;
                        double newY = referenceY + offset;
                        entity.m_6021_(newX, newY, newZ);
                        entity.m_20256_(target.m_20184_());
                    }
                }
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient() && entitypatch instanceof PlayerPatch) {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 60, 0.05, 0.05, 0.05, 0.5);
                entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_11852_, entity.m_5720_(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            } else {
                LivingEntity entity = (LivingEntity)entitypatch.getOriginal();
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            Vec3 bodyFloorPos = WOMAnimations.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.rootJoint);
            ((LivingEntity)entitypatch.getOriginal()).m_6021_(bodyFloorPos.f_82479_, (double)((int)bodyFloorPos.f_82480_ + 1), bodyFloorPos.f_82481_);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        TORMENT_AUTO_1 = new BasicMultipleAttackAnimation(0.15f, 0.2f, 0.6f, 0.65f, null, biped.toolR, "biped/combat/torment_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f));
        TORMENT_AUTO_2 = new BasicMultipleAttackAnimation(0.2f, 0.2f, 0.5f, 0.6f, null, biped.toolR, "biped/combat/torment_auto_2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f));
        TORMENT_AUTO_3 = new BasicMultipleAttackAnimation(0.25f, 0.05f, 0.3f, 0.3f, null, biped.toolR, "biped/combat/torment_auto_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f));
        TORMENT_AUTO_4 = new BasicMultipleAttackAnimation(0.25f, "biped/combat/torment_auto_4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.3f, 0.4f, 0.4f, biped.toolR, null), new AttackAnimation.Phase(0.4f, 0.4f, 0.55f, 0.9f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_DASH = new BasicMultipleAttackAnimation(0.1f, 0.15f, 0.35f, 0.6f, null, biped.toolR, "biped/combat/torment_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_AIRSLAM = new BasicMultipleAttackAnimation(0.1f, "biped/combat/torment_airslam", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.45f, 0.55f, 0.6f, 0.6f, biped.toolR, null), new AttackAnimation.Phase(0.6f, 0.5f, 0.65f, 0.8f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.TORMENT_AIRSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.0f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.3f && elapsedTime < 0.55f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_IDLE = new StaticAnimation(0.1f, true, "biped/living/torment_idle", (Armature)biped);
        TORMENT_RUN = new MovementAnimation(0.1f, true, "biped/living/torment_run", (Armature)biped);
        TORMENT_WALK = new MovementAnimation(0.1f, true, "biped/living/torment_walk", (Armature)biped);
        TORMENT_CHARGE = new StaticAnimation(0.05f, true, "biped/living/torment_charge", (Armature)biped);
        TORMENT_CHARGED_ATTACK_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/torment_charged_attack_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.5f, 0.55f, 0.55f, biped.toolR, null), new AttackAnimation.Phase(0.55f, 0.6f, 0.85f, 0.9f, 0.9f, biped.toolR, null), new AttackAnimation.Phase(0.9f, 1.2f, 1.35f, 1.55f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.TORMENT_BERSERK_AIRSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.7f, 1.0f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 1.0f && elapsedTime < 1.3f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)1.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_CHARGED_ATTACK_2 = new BasicMultipleAttackAnimation(0.05f, 0.25f, 0.4f, 1.0f, null, biped.toolR, "biped/combat/torment_charged_attack_2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.15f, 0.65f})).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                PlayerPatch playerPatch = (PlayerPatch)entitypatch;
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * (1.0f + 1.0f / playerPatch.getAttackSpeed(InteractionHand.MAIN_HAND)) - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        });
        TORMENT_CHARGED_ATTACK_3 = new BasicMultipleAttackAnimation(0.05f, 1.0f, 1.2f, 1.5f, WOMColliders.TORMENT_BERSERK_AIRSLAM, biped.rootJoint, "biped/combat/torment_charged_attack_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.35f, 0.9f})).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.9f && elapsedTime < 1.15f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.AGONY_AIRBURST_JUMP, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_BERSERK_IDLE = new StaticAnimation(true, "biped/living/torment_berserk_idle", (Armature)biped);
        TORMENT_BERSERK_AUTO_1 = new BasicMultipleAttackAnimation(0.2f, 0.1f, 0.35f, 0.65f, null, biped.toolR, "biped/skill/torment_berserk_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.1f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.OVERBLOOD_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.75f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.5f));
        TORMENT_BERSERK_AUTO_2 = new BasicMultipleAttackAnimation(0.2f, 0.1f, 0.55f, 0.7f, null, biped.toolR, "biped/skill/torment_berserk_auto_2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.1f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.OVERBLOOD_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.75f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.5f));
        TORMENT_BERSERK_DASH = new BasicMultipleAttackAnimation(0.15f, "biped/skill/torment_berserk_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.3f, 0.35f, 0.35f, biped.rootJoint, WOMColliders.TORMENT_BERSERK_DASHSLAM), new AttackAnimation.Phase(0.35f, 0.5f, 0.6f, 0.65f, 0.65f, biped.rootJoint, WOMColliders.TORMENT_BERSERK_DASHSLAM), new AttackAnimation.Phase(0.65f, 0.9f, 1.0f, 1.2f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.TORMENT_BERSERK_DASHSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0])), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_BERSERK_AIRSLAM = new BasicMultipleAttackAnimation(0.05f, 0.5f, 0.7f, 1.2f, WOMColliders.TORMENT_BERSERK_AIRSLAM, biped.rootJoint, "biped/skill/torment_berserk_airslam", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.KNOCKDOWN).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.3f && elapsedTime < 0.35f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).setStamina(((PlayerPatch)entitypatch).getStamina() - 2.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        TORMENT_BERSERK_CONVERT = new BasicMultipleAttackAnimation(0.05f, 0.6f, 1.35f, 1.7f, WOMColliders.PLUNDER_PERDITION, biped.rootJoint, "biped/skill/torment_berserk_convert", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, SoundEvents.f_11850_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11715_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)8.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.5f));
        TORMENT_BERSERK_RUN = new MovementAnimation(0.1f, true, "biped/living/torment_berserk_run", (Armature)biped);
        TORMENT_BERSERK_WALK = new MovementAnimation(0.1f, true, "biped/living/torment_berserk_walk", (Armature)biped);
        KATANA_SHEATHED_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/katana_sheathed_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, biped.rootJoint, WOMColliders.KATANA_SHEATHED_AUTO), new AttackAnimation.Phase(0.25f, 0.3f, 0.4f, 0.55f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.KATANA_SHEATHED_AUTO)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.9f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 5.0f);
                }
                entitypatch.updateMotion(true);
            }
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SHEATHED_AUTO_2 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/katana_sheathed_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, biped.rootJoint, WOMColliders.KATANA_SHEATHED_AUTO), new AttackAnimation.Phase(0.25f, 0.3f, 0.39f, 0.4f, 0.4f, biped.rootJoint, WOMColliders.KATANA_SHEATHED_AUTO), new AttackAnimation.Phase(0.4f, 0.5f, 0.59f, 0.7f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.KATANA_SHEATHED_AUTO)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 5.0f);
                }
                entitypatch.updateMotion(true);
            }
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SHEATHED_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, 0.2f, 0.4f, 0.65f, WOMColliders.KATANA_SHEATHED_AUTO, biped.rootJoint, "biped/combat/katana_sheathed_auto_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.5f}))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.1f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 5.0f);
                }
                entitypatch.updateMotion(true);
            }
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SHEATHED_DASH = new BasicMultipleAttackAnimation(0.15f, 0.16f, 0.4f, 1.0f, WOMColliders.KATANA_SHEATHED_DASH, biped.rootJoint, "biped/combat/katana_sheathed_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.75f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.75f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            ServerPlayerPatch serverPlayerPatch;
            if (entitypatch instanceof PlayerPatch && !(serverPlayerPatch = (ServerPlayerPatch)entitypatch).consumeStamina(4.0f)) {
                serverPlayerPatch.setStamina(0.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.12f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.ENTITY_AFTER_IMAGE_WEAPON.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.8f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 5.0f);
                entitypatch.updateMotion(true);
            }
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SHEATHED_COUNTER = new BasicMultipleAttackAnimation(0.15f, 0.16f, 0.4f, 0.6f, WOMColliders.KATANA_SHEATHED_DASH, biped.rootJoint, "biped/combat/katana_sheathed_counter", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.95f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.12f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.ENTITY_AFTER_IMAGE_WEAPON.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 5.0f);
                entitypatch.updateMotion(true);
            }
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SHEATHE = new StaticAnimation(0.1f, false, "biped/living/katana_sheathe", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.KATANA_IN, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        KATANA_SHEATHED_IDLE = new StaticAnimation(0.1f, true, "biped/living/katana_sheathed_idle", (Armature)biped);
        KATANA_SHEATHED_RUN = new MovementAnimation(0.1f, true, "biped/living/katana_sheathed_run", (Armature)biped);
        KATANA_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, 0.0f, 0.2f, 0.3f, null, biped.toolR, "biped/combat/katana_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f));
        KATANA_AUTO_2 = new BasicMultipleAttackAnimation(0.1f, "biped/combat/katana_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.4f, 0.5f, 0.5f, biped.toolR, null), new AttackAnimation.Phase(0.5f, 0.5f, 0.75f, 0.75f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f));
        KATANA_AUTO_3 = new BasicMultipleAttackAnimation(0.2f, 0.25f, 0.4f, 0.75f, null, biped.toolR, "biped/combat/katana_auto_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f));
        KATANA_DASH = new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.7f, 0.95f, null, biped.toolR, "biped/combat/katana_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f));
        KATANA_IDLE = new StaticAnimation(0.2f, true, "biped/living/katana_idle", (Armature)biped);
        KATANA_WALK = new MovementAnimation(0.1f, true, "biped/living/katana_walk", (Armature)biped);
        KATANA_RUN = new MovementAnimation(0.1f, true, "biped/living/katana_run", (Armature)biped);
        KATANA_GUARD = new StaticAnimation(0.05f, true, "biped/skill/katana_guard", (Armature)biped);
        KATANA_GUARD_HIT = new GuardAnimation(0.05f, 0.5f, "biped/skill/katana_guard_hit", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.ENTITY_AFTER_IMAGE_WEAPON.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
            entitypatch.playSound(EpicFightSounds.WHOOSH, 0.0f, 0.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.15f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            entitypatch.playSound(EpicFightSounds.WHOOSH, 0.0f, 0.0f);
            entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.KATANA_SHEATHED_CUT.get(), entity.m_20185_(), entity.m_20186_() + (double)(entity.m_20206_() / 2.0f), entity.m_20189_(), 0.0, 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        KATANA_FATAL_DRAW = new SpecialAttackAnimation(0.15f, 0.0f, 0.5f, 0.7f, 0.7f, WOMColliders.FATAL_DRAW, biped.rootJoint, "biped/skill/katana_fatal_draw", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.KATANA_IN, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.5f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 3.0f);
                }
                entitypatch.updateMotion(true);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)2.05f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.WHOOSH, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)3.45f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_FATAL_DRAW_SECOND = new SpecialAttackAnimation(0.15f, 0.0f, 0.5f, 0.7f, 0.7f, WOMColliders.FATAL_DRAW, biped.rootJoint, "biped/skill/katana_fatal_draw_second", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.KATANA_IN, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.5f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 3.0f);
                }
                entitypatch.updateMotion(true);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)2.05f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.WHOOSH, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)3.45f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_FATAL_DRAW_DASH = new SpecialAttackAnimation(0.15f, 0.35f, 0.5f, 0.7f, 1.05f, WOMColliders.FATAL_DRAW_DASH, biped.rootJoint, "biped/skill/katana_fatal_draw_dash", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, EpicFightSounds.WHOOSH_SHARP).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.KATANA_SHEATHED_HIT).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.KATANA_IN, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.5f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.ENTITY_AFTER_IMAGE_WEAPON.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.8f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                if (entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill() != null) {
                    ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(SatsujinPassive.SHEATH, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                    entitypatch.getAdvancedHoldingItemCapability(InteractionHand.MAIN_HAND).getPassiveSkill().setConsumption(((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE), 3.0f);
                }
                entitypatch.updateMotion(true);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.9f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.WHOOSH, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)3.35f, (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f), (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        KATANA_SAKURA_TIMED_SLASH = new SpecialAttackAnimation(0.05f, 0.0f, 0.0f, 0.0f, 0.0f, null, biped.rootJoint, "biped/skill/katana_sakura_timed_slash", (Armature)biped);
        ENDERBLASTER_ONEHAND_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/enderblaster_onehand_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, biped.legL, WOMColliders.KICK), new AttackAnimation.Phase(0.25f, 0.3f, 0.34f, 0.35f, Float.MAX_VALUE, biped.legL, WOMColliders.KICK)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f));
        ENDERBLASTER_ONEHAND_AUTO_2 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, biped.legR, WOMColliders.KICK), new AttackAnimation.Phase(0.25f, 0.3f, 0.44f, 0.45f, 0.45f, biped.toolR, null), new AttackAnimation.Phase(0.45f, 0.5f, 0.6f, 0.75f, Float.MAX_VALUE, biped.elbowL, WOMColliders.KNEE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f));
        ENDERBLASTER_ONEHAND_AUTO_3 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.05f, 0.19f, 0.2f, 0.2f, biped.toolR, null), new AttackAnimation.Phase(0.2f, 0.3f, 0.4f, 0.45f, Float.MAX_VALUE, biped.toolL, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f));
        ENDERBLASTER_ONEHAND_AUTO_4 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.4f, 0.95f, Float.MAX_VALUE, biped.legL, WOMColliders.KICK_HUGE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 2.0f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        });
        ENDERBLASTER_ONEHAND_DASH = new BasicMultipleAttackAnimation(0.05f, "biped/combat/enderblaster_onehand_dash", (Armature)biped, false, new AttackAnimation.Phase(0.0f, 0.15f, 0.2f, 0.45f, 0.45f, biped.legL, WOMColliders.KICK_HUGE), new AttackAnimation.Phase(0.45f, 0.45f, 0.75f, 1.0f, Float.MAX_VALUE, biped.legL, WOMColliders.KICK_HUGE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.05f, 0.75f})).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 1.0f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        });
        ENDERBLASTER_ONEHAND_JUMPKICK = new BasicMultipleAttackAnimation(0.05f, "biped/combat/enderblaster_onehand_jumpkick", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.19f, 0.2f, 0.2f, biped.legL, WOMColliders.KICK_HUGE), new AttackAnimation.Phase(0.2f, 0.25f, 0.29f, 0.3f, 0.3f, biped.legR, WOMColliders.KICK_HUGE), new AttackAnimation.Phase(0.3f, 0.35f, 0.39f, 0.6f, 0.6f, biped.legL, WOMColliders.KICK_HUGE), new AttackAnimation.Phase(0.6f, 0.6f, 0.7f, 0.8f, Float.MAX_VALUE, biped.legR, WOMColliders.KICK_HUGE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 3).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false);
        ENDERBLASTER_ONEHAND_SHOOT_1 = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.25f, 0.25f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.25f, 0.3f, 0.45f, 0.55f, 0.55f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.55f, 0.6f, 0.7f, 0.75f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_2 = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.35f, 0.5f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_2_FORWARD = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_2_forward", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.35f, 0.5f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_2_LEFT = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_2_left", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.35f, 0.5f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_2_RIGHT = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_2_right", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.35f, 0.5f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_3 = new SpecialAttackAnimation(0.05f, 0.7f, 0.7f, 0.75f, 1.2f, WOMColliders.ENDER_LASER, biped.toolR, "biped/skill/enderblaster_onehand_shoot_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.0f}))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.BUZZ, SoundSource.PLAYERS, 0.6f, 1.5f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.7f, 1.0f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            OpenMatrix4f transformMatrix2 = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrix.translate(new Vec3f(0.0f, -0.6f, -0.3f));
            transformMatrix2.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix2, (OpenMatrix4f)transformMatrix2);
            int n = 40;
            double r = 0.2;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)(transformMatrix2.m30 - transformMatrix.m30 + direction.x), (double)(transformMatrix2.m31 - transformMatrix.m31 + direction.y), (double)(transformMatrix2.m32 - transformMatrix.m32 + direction.z));
            }
            HitResult ray = ((LivingEntity)entitypatch.getOriginal()).m_19907_(10.0, 0.7f, false);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.LASER.get(), (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), ray.m_82450_().f_82479_, ray.m_82450_().f_82480_, ray.m_82450_().f_82481_);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_AIRSHOOT = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_airshoot", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.2f, 0.25f, 0.25f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.25f, 0.3f, 0.35f, 0.4f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_DASH = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_onehand_shoot_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.0f, 0.25f, 0.55f, 0.55f, biped.rootJoint, WOMColliders.ENDER_DASH), new AttackAnimation.Phase(0.55f, 0.6f, 0.65f, 0.7f, 0.7f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.7f, 0.85f, 0.9f, 1.0f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)6.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.85f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_IDLE = new StaticAnimation(0.1f, true, "biped/living/enderblaster_onehand_idle", (Armature)biped);
        ENDERBLASTER_ONEHAND_WALK = new MovementAnimation(0.1f, true, "biped/living/enderblaster_onehand_walk", (Armature)biped);
        ENDERBLASTER_ONEHAND_RUN = new MovementAnimation(0.1f, true, "biped/living/enderblaster_onehand_run", (Armature)biped);
        ENDERBLASTER_ONEHAND_AIMING = new AimAnimation(true, "biped/skill/enderblaster_onehand_aiming", "biped/skill/enderblaster_onehand_aiming_up", "biped/skill/enderblaster_onehand_aiming_down", "biped/skill/enderblaster_onehand_aiming_layed", (Armature)biped);
        ENDERBLASTER_ONEHAND_SHOOT = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.5f, WOMColliders.ENDER_SHOOT, biped.toolR, "biped/skill/enderblaster_onehand_shoot", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_SHOOT_LAYED = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.5f, WOMColliders.ENDER_SHOOT, biped.toolR, "biped/skill/enderblaster_onehand_shoot_layed", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_ONEHAND_RELOAD = new StaticAnimation(0.1f, false, "biped/skill/enderblaster_onehand_reload", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDERBLASTER_RELOAD, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ENDERBLASTER_TWOHAND_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/enderblaster_onehand_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, InteractionHand.OFF_HAND, biped.legL, WOMColliders.KICK), new AttackAnimation.Phase(0.25f, 0.3f, 0.34f, 0.35f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.legL, WOMColliders.KICK)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT, 1);
        ENDERBLASTER_TWOHAND_AUTO_2 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.24f, 0.25f, 0.25f, biped.legR, WOMColliders.KICK), new AttackAnimation.Phase(0.25f, 0.3f, 0.44f, 0.45f, 0.45f, biped.toolR, null), new AttackAnimation.Phase(0.45f, 0.5f, 0.6f, 0.75f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.elbowL, WOMColliders.KNEE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 2);
        ENDERBLASTER_TWOHAND_AUTO_3 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.05f, 0.19f, 0.2f, 0.2f, biped.toolR, null), new AttackAnimation.Phase(0.2f, 0.3f, 0.4f, 0.45f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1);
        ENDERBLASTER_TWOHAND_AUTO_4 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/enderblaster_onehand_auto_4", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.4f, 0.95f, Float.MAX_VALUE, biped.legL, WOMColliders.KICK_HUGE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 2.0f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        });
        ENDERBLASTER_TWOHAND_TISHNAW = new BasicMultipleAttackAnimation(0.05f, 0.3f, 0.5f, 0.65f, WOMColliders.KICK_HUGE, biped.legR, "biped/combat/enderblaster_twohand_tishnaw", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.65f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)3.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)20).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.35f && elapsedTime < 0.45f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)dpy, (double)dpz));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_((BlockPos)new BlockPos.MutableBlockPos((double)dpx, (double)(dpy -= 1.0f), (double)dpz));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(2.5f, -0.25f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                AABB box = AABB.m_165882_((Vec3)((LivingEntity)entitypatch.getOriginal()).m_20318_(1.0f), (double)3.0, (double)3.0, (double)3.0);
                List list = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_45933_(entitypatch.getOriginal(), box);
                if (distanceToGround > 0.5f && list.size() == 0) {
                    livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
                    return 0.05f;
                }
                return 1.0f;
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.RUINE_COMET_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.GROUND_BODYSCRAPE_LAND, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_TOMAHAWK = new BasicMultipleAttackAnimation(0.05f, "biped/combat/enderblaster_twohand_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.44f, 0.45f, 0.45f, biped.legL, WOMColliders.KICK_HUGE), new AttackAnimation.Phase(0.45f, 0.5f, 0.6f, 0.65f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.TORMENT_AIRSLAM)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.3f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)5.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)5.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.GROUND_BODYSCRAPE_LAND, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_1 = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_twohand_shoot_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.05f, 0.15f, 0.3f, 0.3f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.3f, 0.35f, 0.4f, 0.55f, 0.55f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.55f, 0.6f, 0.65f, 0.7f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_2 = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_twohand_shoot_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.4f, 0.44f, 0.45f, 0.45f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.45f, 0.5f, 0.54f, 0.55f, 0.55f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.55f, 0.6f, 0.64f, 0.65f, 0.65f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.65f, 0.7f, 0.74f, 0.75f, 0.75f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.75f, 0.8f, 0.84f, 0.85f, 0.85f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.85f, 0.9f, 0.94f, 0.95f, 0.95f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.95f, 1.0f, 1.04f, 1.05f, 1.05f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(1.05f, 1.1f, 1.14f, 1.2f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 4).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 5).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 6).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 6).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 6).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 6).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 6).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 6).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 7).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 7).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 7).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 7).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 7).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 7).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.85f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.95f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_3 = new EnderblasterShootAttackAnimation(0.05f, "biped/skill/enderblaster_twohand_shoot_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.05f, 0.25f, 0.3f, 0.3f, biped.rootJoint, WOMColliders.ENDER_DASH), new AttackAnimation.Phase(0.3f, 0.35f, 0.39f, 0.4f, 0.4f, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_BULLET_WIDE), new AttackAnimation.Phase(0.4f, 0.45f, 0.49f, 0.5f, 0.5f, biped.rootJoint, WOMColliders.ENDER_BULLET_WIDE), new AttackAnimation.Phase(0.5f, 0.55f, 0.59f, 0.6f, 0.6f, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_BULLET_WIDE), new AttackAnimation.Phase(0.6f, 0.65f, 0.69f, 0.7f, 0.7f, biped.rootJoint, WOMColliders.ENDER_BULLET_WIDE), new AttackAnimation.Phase(0.7f, 0.75f, 0.85f, 0.9f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_BULLET_WIDE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)6.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 4).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 5).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 5).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.LONG, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_BOTH, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_BOTH, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_BOTH, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_BOTH, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.8f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_BOTH, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_4 = new SpecialAttackAnimation(0.05f, 0.3f, 0.3f, 0.45f, 0.8f, WOMColliders.ENDER_LASER, biped.toolR, "biped/skill/enderblaster_twohand_shoot_4", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.8f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.8f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.35f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.7f, 1.0f);
            }
            OpenMatrix4f transformMatrixR = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            OpenMatrix4f transformMatrixR2 = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrixR.translate(new Vec3f(0.0f, -0.6f, -0.3f));
            transformMatrixR2.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrixR, (OpenMatrix4f)transformMatrixR);
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrixR2, (OpenMatrix4f)transformMatrixR2);
            int n = 40;
            double r = 0.2;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixR.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrixR.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixR.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixR.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)(transformMatrixR2.m30 - transformMatrixR.m30 + direction.x), (double)(transformMatrixR2.m31 - transformMatrixR.m31 + direction.y), (double)(transformMatrixR2.m32 - transformMatrixR.m32 + direction.z));
            }
            HitResult ray = ((LivingEntity)entitypatch.getOriginal()).m_19907_(20.0, 0.7f, false);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.LASER.get(), (double)transformMatrixR.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixR.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixR.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), ray.m_82450_().f_82479_, ray.m_82450_().f_82480_, ray.m_82450_().f_82481_);
            OpenMatrix4f transformMatrixL = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            OpenMatrix4f transformMatrixL2 = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            transformMatrixL.translate(new Vec3f(0.0f, -0.6f, -0.3f));
            transformMatrixL2.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION2 = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION2, (OpenMatrix4f)transformMatrixL, (OpenMatrix4f)transformMatrixL);
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION2, (OpenMatrix4f)transformMatrixL2, (OpenMatrix4f)transformMatrixL2);
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixL.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrixL.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixL.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixL.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)(transformMatrixL2.m30 - transformMatrixL.m30 + direction.x), (double)(transformMatrixL2.m31 - transformMatrixL.m31 + direction.y), (double)(transformMatrixL2.m32 - transformMatrixL.m32 + direction.z));
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.LASER.get(), (double)transformMatrixL.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixL.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixL.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), ray.m_82450_().f_82479_, ray.m_82450_().f_82480_, ray.m_82450_().f_82481_);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_EVADE_LEFT = new EnderblasterShootAttackAnimation(0.01f, "biped/skill/enderblaster_twohand_evade_left", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.35f, 0.4f, 0.44f, 0.45f, 0.45f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.45f, 0.5f, 0.55f, 0.55f, Float.MAX_VALUE, biped.toolR, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.55f, 0.7f, 0.75f, 0.75f, 1.3f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_BULLET_DASH)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_EVADE_RIGHT = new EnderblasterShootAttackAnimation(0.01f, "biped/skill/enderblaster_twohand_evade_right", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.3f, 0.35f, 0.35f, biped.toolL, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.35f, 0.4f, 0.44f, 0.45f, 0.45f, InteractionHand.OFF_HAND, biped.toolR, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.45f, 0.5f, 0.55f, 0.55f, Float.MAX_VALUE, biped.toolL, WOMColliders.ENDER_BULLET_DASH), new AttackAnimation.Phase(0.55f, 0.7f, 0.75f, 0.75f, 1.3f, InteractionHand.OFF_HAND, biped.toolR, WOMColliders.ENDER_BULLET_DASH)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_AIRSHOOT = new EnderblasterShootAttackAnimation(0.01f, "biped/skill/enderblaster_twohand_airshoot", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.4f, 0.45f, 0.49f, 0.49f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.49f, 0.5f, 0.55f, 0.59f, 0.59f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.59f, 0.6f, 0.65f, 0.69f, 0.69f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.69f, 0.7f, 0.75f, 0.79f, 0.79f, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.79f, 0.8f, 0.85f, 0.89f, 0.89f, biped.toolR, WOMColliders.ENDER_SHOOT), new AttackAnimation.Phase(0.89f, 0.9f, 0.95f, 1.3f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.ENDER_SHOOT)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 4).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 5).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.95f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.85f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.95f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_PISTOLERO = new SpecialAttackAnimation(0.05f, "biped/skill/enderblaster_twohand_shoot_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.39f, 0.4f, 0.4f, biped.rootJoint, WOMColliders.ENDER_PISTOLERO), new AttackAnimation.Phase(0.4f, 0.45f, 0.49f, 0.5f, 0.5f, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_PISTOLERO), new AttackAnimation.Phase(0.5f, 0.55f, 0.59f, 0.6f, 0.6f, biped.rootJoint, WOMColliders.ENDER_PISTOLERO), new AttackAnimation.Phase(0.6f, 0.65f, 0.69f, 0.7f, 0.7f, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_PISTOLERO), new AttackAnimation.Phase(0.7f, 0.75f, 0.79f, 0.8f, 0.8f, biped.rootJoint, WOMColliders.ENDER_PISTOLERO), new AttackAnimation.Phase(0.8f, 0.85f, 0.9f, 1.5f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ENDER_PISTOLERO)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 2).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 3).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 3).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 3).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 3).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 4).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 4).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 4).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 4).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 5).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 5).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 5).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f})), 5).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_, 5).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_, 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT, 5).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 5).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(0.5f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.5f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.8f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.9f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOTGUN_SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_IDLE = new StaticAnimation(0.15f, true, "biped/living/enderblaster_twohand_idle", (Armature)biped);
        ENDERBLASTER_TWOHAND_AIMING = new AimAnimation(true, "biped/skill/enderblaster_twohand_aiming", "biped/skill/enderblaster_twohand_aiming_up", "biped/skill/enderblaster_twohand_aiming_down", "biped/skill/enderblaster_twohand_aiming_layed", (Armature)biped);
        ENDERBLASTER_TWOHAND_SHOOT_RIGHT = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.25f, WOMColliders.ENDER_SHOOT, biped.toolR, "biped/skill/enderblaster_twohand_shoot_right", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_LEFT = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.25f, InteractionHand.OFF_HAND, WOMColliders.ENDER_SHOOT, biped.toolL, "biped/skill/enderblaster_twohand_shoot_left", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_LAYED_RIGHT = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.25f, WOMColliders.ENDER_SHOOT, biped.toolR, "biped/skill/enderblaster_twohand_shoot_layed_right", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_RIGHT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_SHOOT_LAYED_LEFT = new EnderblasterShootAttackAnimation(0.05f, 0.0f, 0.05f, 0.25f, InteractionHand.OFF_HAND, WOMColliders.ENDER_SHOOT, biped.toolL, "biped/skill/enderblaster_twohand_shoot_layed_left", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{0.4f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_11705_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_11928_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ENDERBLASTER_BULLET_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SHOOT_LEFT, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ENDERBLASTER_TWOHAND_RELOAD = new StaticAnimation(0.1f, false, "biped/skill/enderblaster_twohand_reload", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.2f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.FAST_SPINING, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ENDERBLASTER_RELOAD_BOTH, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        STAFF_AUTO_1 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/staff_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.19f, 0.2f, 0.2f, biped.toolR, null), new AttackAnimation.Phase(0.2f, 0.25f, 0.34f, 0.35f, 0.35f, biped.toolR, null), new AttackAnimation.Phase(0.35f, 0.4f, 0.49f, 0.5f, 0.5f, biped.toolR, null), new AttackAnimation.Phase(0.5f, 0.55f, 0.7f, 0.7f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 3).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 3).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f));
        STAFF_AUTO_2 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/staff_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.25f, 0.35f, 0.35f, biped.toolR, WOMColliders.STAFF_EXTENTION), new AttackAnimation.Phase(0.35f, 0.35f, 0.45f, 0.55f, 0.55f, biped.toolR, WOMColliders.STAFF_EXTENTION), new AttackAnimation.Phase(0.55f, 0.55f, 0.65f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.STAFF_EXTENTION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f));
        STAFF_AUTO_3 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/staff_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.45f, 0.5f, 0.5f, biped.toolR, null), new AttackAnimation.Phase(0.5f, 0.55f, 0.85f, 1.5f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.95f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.95f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.0f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 1.75f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 2.0f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        });
        STAFF_DASH = new BasicMultipleAttackAnimation(0.05f, "biped/combat/staff_dash", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.19f, 0.2f, 0.2f, biped.toolR, WOMColliders.STAFF_EXTENTION), new AttackAnimation.Phase(0.2f, 0.25f, 0.4f, 0.5f, Float.MAX_VALUE, biped.toolR, WOMColliders.STAFF_EXTENTION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.3f));
        STAFF_KINKONG = new BasicMultipleAttackAnimation(0.05f, "biped/combat/staff_kingkong", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.45f, 0.95f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.AIR_BURST).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.NEUTRALIZE_MOBS).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(4.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.3f, 0.6f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.6f && elapsedTime < 0.85f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        });
        STAFF_CHARYBDIS = new SpecialAttackAnimation(0.1f, "biped/skill/staff_charybdisandscylla", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.14f, 0.15f, 0.15f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.15f, 0.2f, 0.24f, 0.25f, 0.25f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.25f, 0.3f, 0.34f, 0.35f, 0.35f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.35f, 0.4f, 0.44f, 0.45f, 0.45f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.45f, 0.55f, 0.59f, 0.6f, 0.6f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.6f, 0.65f, 0.69f, 0.7f, 0.7f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.7f, 0.75f, 0.79f, 0.8f, 0.8f, biped.toolR, WOMColliders.STAFF_CHARYBDIS), new AttackAnimation.Phase(0.8f, 0.85f, 0.89f, 0.9f, Float.MAX_VALUE, biped.toolR, WOMColliders.STAFF_CHARYBDIS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.35f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 4).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 5).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 6).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.35f), 7).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 7).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 5).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 6).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 7).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 3).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 4).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 5).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 6).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT, 7).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(2.65f));
        STAFF_IDLE = new StaticAnimation(0.1f, true, "biped/living/staff_idle", (Armature)biped);
        STAFF_RUN = new MovementAnimation(0.1f, true, "biped/living/staff_run", (Armature)biped);
        ANTITHEUS_AGRESSION = new BasicMultipleAttackAnimation(0.05f, "biped/combat/antitheus_agression", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.35f, 0.59f, 0.59f, biped.toolR, WOMColliders.ANTITHEUS_AGRESSION), new AttackAnimation.Phase(0.59f, 0.6f, 0.65f, 0.85f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.ANTITHEUS_AGRESSION_REAP)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_DOWN).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f), 1).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.TARGET_LOST_HEALTH.create(new float[]{0.2f})), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.EVISCERATE, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_UP, 1).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE), 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_AIRBURST, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_GROUND_SLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.8f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_GUILLOTINE = new BasicMultipleAttackAnimation(0.05f, "biped/combat/antitheus_guillotine", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.6f, 0.75f, 0.8f, 0.8f, biped.rootJoint, WOMColliders.ANTITHEUS_GUILLOTINE), new AttackAnimation.Phase(0.8f, 0.9f, 1.0f, 1.1f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.ANTITHEUS_GUILLOTINE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE, 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.3f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.4f && elapsedTime < 0.55f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.0f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_AUTO_1 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/antitheus_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.55f, 0.6f, 0.6f, biped.toolR, null), new AttackAnimation.Phase(0.6f, 0.7f, 0.9f, 0.9f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.55f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.75f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.25f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.9f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_AUTO_2 = new BasicMultipleAttackAnimation(0.15f, 0.15f, 0.45f, 0.45f, null, biped.toolR, "biped/combat/antitheus_auto_2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.45f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_AUTO_3 = new BasicMultipleAttackAnimation(0.15f, "biped/combat/antitheus_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.35f, 0.5f, 0.5f, biped.toolR, null), new AttackAnimation.Phase(0.5f, 0.55f, 0.7f, 0.75f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE, 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)5).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_AUTO_4 = new BasicMultipleAttackAnimation(0.15f, 0.5f, 0.75f, 0.9f, null, biped.toolR, "biped/combat/antitheus_auto_4", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.6f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)2).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.55f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_IDLE = new StaticAnimation(0.2f, true, "biped/living/antitheus_idle", (Armature)biped).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)6.0f, (entitypatch, self, params) -> {
            ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(DemonMarkPassiveSkill.IDLE, (Object)true);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 0.2f, 0.5f);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)8.6f, (entitypatch, self, params) -> {
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.5f);
            ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(DemonMarkPassiveSkill.IDLE, (Object)false);
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(0.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 70;
            double r = 0.1;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = Math.acos(2.0 * new Random().nextDouble() - 1.0);
                double x = r * Math.sin(phi) * Math.cos(theta);
                double y = r * Math.sin(phi) * Math.sin(theta);
                double z = r * Math.cos(phi);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123762_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)((float)x), (double)((float)y), (double)((float)z));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_RUN = new MovementAnimation(0.2f, true, "biped/living/antitheus_run", (Armature)biped);
        ANTITHEUS_WALK = new MovementAnimation(0.2f, true, "biped/living/antitheus_walk", (Armature)biped);
        ANTITHEUS_AIMING = new AimAnimation(true, "biped/skill/antitheus_aiming", "biped/skill/antitheus_aiming_up", "biped/skill/antitheus_aiming_down", "biped/skill/antitheus_aiming", (Armature)biped);
        ANTITHEUS_SHOOT = new AntitheusShootAttackAnimation(0.0f, 0.0f, 0.05f, 0.5f, WOMColliders.ANTITHEUS_SHOOT, biped.toolL, "biped/skill/antitheus_shoot", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.0f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_12558_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12555_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        ANTITHEUS_PULL = new SpecialAttackAnimation(0.0f, 0.0f, 0.05f, 0.5f, WOMColliders.NONE, biped.toolL, "biped/skill/antitheus_pull", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.WOM_SWEEPING_EDGE_ENCHANTMENT.create(new float[]{1.0f}))).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_12560_).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)SoundEvents.f_12555_).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false);
        ANTITHEUS_ASCENSION = new SpecialAttackAnimation(0.1f, "biped/skill/antitheus_ascension", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.5f, 0.6f, 0.65f, 0.65f, biped.rootJoint, WOMColliders.PLUNDER_PERDITION), new AttackAnimation.Phase(0.65f, 1.75f, 2.05f, 2.85f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.PLUNDER_PERDITION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.5f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 1.0f, 0.5f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(DemonMarkPassiveSkill.PARTICLE, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.ACTIVE, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.ASCENDING, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), SoundEvents.f_12555_, SoundSource.PLAYERS, 1.0f, 0.5f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), SoundEvents.f_12554_, SoundSource.PLAYERS, 1.0f, 0.5f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.75f, (entitypatch, self, params) -> {
            OpenMatrix4f rotation;
            Vec3f direction;
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            float target_x = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float target_y = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_() + 0.2f;
            float target_z = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            int n = 80;
            double r = 0.6;
            double t = 0.05;
            for (i = 0; i < n * 2; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                direction = new Vec3f((float)x, (float)y, (float)z);
                rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)target_x, (double)target_y, (double)target_z, (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                direction = new Vec3f((float)x * (new Random().nextFloat() + 0.5f) * 0.8f, (float)y * (new Random().nextFloat() + 0.5f) * 0.8f, (float)z * (new Random().nextFloat() + 0.5f) * 0.8f);
                rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)target_x, (double)target_y, (double)target_z, (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < 60; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)(target_x + (new Random().nextFloat() - 0.5f) * 1.2f), (double)(target_y + 0.2f), (double)(target_z + (new Random().nextFloat() - 0.5f) * 1.2f), 0.0, (double)(new Random().nextFloat() * 1.5f), 0.0);
            }
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.rootJoint);
            Vec3 weaponEdge = new Vec3(floorPos.f_82479_, floorPos.f_82480_, floorPos.f_82481_);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)4.0, (boolean)true, (boolean)true);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_LAPSE = new SpecialAttackAnimation(0.1f, "biped/skill/antitheus_lapse", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.65f, 0.75f, 0.8f, 0.8f, biped.rootJoint, WOMColliders.PLUNDER_PERDITION), new AttackAnimation.Phase(0.8f, 1.3f, 1.4f, 1.45f, 1.45f, biped.rootJoint, WOMColliders.PLUNDER_PERDITION), new AttackAnimation.Phase(1.45f, 1.75f, 1.85f, 2.3f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.PLUNDER_PERDITION)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_12557_).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.setter((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.setter((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)SoundEvents.f_12557_, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.7f)).addProperty(AnimationProperty.AttackAnimationProperty.ATTACK_SPEED_FACTOR, (Object)Float.valueOf(1.0f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.2f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 1.0f, 0.5f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(DemonMarkPassiveSkill.LAPSE, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(DemonMarkPassiveSkill.PARTICLE, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.ACTIVE, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), SoundEvents.f_12555_, SoundSource.PLAYERS, 1.0f, 0.5f);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), SoundEvents.f_12556_, SoundSource.PLAYERS, 1.0f, 2.0f);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)2.25f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.75f, (entitypatch, self, params) -> {
            OpenMatrix4f rotation;
            Vec3f direction;
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            float target_x = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float target_y = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_() + 0.2f;
            float target_z = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            int n = 80;
            double r = 0.6;
            double t = 0.05;
            for (i = 0; i < n * 2; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                direction = new Vec3f((float)x, (float)y, (float)z);
                rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)target_x, (double)target_y, (double)target_z, (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                direction = new Vec3f((float)x * (new Random().nextFloat() + 0.5f) * 0.8f, (float)y * (new Random().nextFloat() + 0.5f) * 0.8f, (float)z * (new Random().nextFloat() + 0.5f) * 0.8f);
                rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)target_x, (double)target_y, (double)target_z, (double)direction.x, (double)direction.y, (double)direction.z);
            }
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.rootJoint);
            Vec3 weaponEdge = new Vec3(floorPos.f_82479_, floorPos.f_82480_, floorPos.f_82481_);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)4.0, (boolean)true, (boolean)true);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_ASCENDED_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, 0.3f, 0.4f, 0.4f, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES, biped.rootJoint, "biped/skill/antitheus_ascended_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.9f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 1.5f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_ASCENDED_AUTO_2 = new BasicMultipleAttackAnimation(0.05f, "biped/skill/antitheus_ascended_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.4f, 0.5f, 0.5f, biped.rootJoint, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES), new AttackAnimation.Phase(0.5f, 0.6f, 0.7f, 0.7f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.7f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.7f), 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_ASCENDED_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, "biped/skill/antitheus_ascended_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.3f, 0.35f, 0.35f, biped.rootJoint, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES), new AttackAnimation.Phase(0.35f, 0.4f, 0.5f, 0.55f, 0.55f, biped.rootJoint, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES), new AttackAnimation.Phase(0.55f, 0.7f, 0.8f, 0.85f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.ANTITHEUS_ASCENDED_PUNCHES)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.9f), 2).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT, 2).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD, 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_ASCENDED_DEATHFALL = new BasicMultipleAttackAnimation(0.05f, 0.5f, 0.55f, 0.75f, WOMColliders.ANTITHEUS_ASCENDED_DEATHFALL, biped.rootJoint, "biped/skill/antitheus_ascended_deathfall", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.75f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.35f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)true, (ServerPlayer)entitypatch.getOriginal());
            }
            ((LivingEntity)entitypatch.getOriginal()).m_183634_();
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.45f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
            float floor_x = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float floor_y = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float floor_z = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            while (((LivingEntity)entitypatch.getOriginal()).f_19853_.m_46859_(new BlockPos(new Vec3((double)floor_x, (double)floor_y, (double)floor_z)))) {
                floor_y -= 1.0f;
            }
            for (int i = 0; i < 24; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)(new Random().nextFloat() - 0.5f), ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)2.2f, ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)(new Random().nextFloat() - 0.5f), (double)((new Random().nextFloat() - 0.5f) * 0.05f), -((double)new Random().nextFloat() * ((((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)floor_y) * (double)0.4f)), (double)((new Random().nextFloat() - 0.5f) * 0.05f));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.5f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).m_183634_(), (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 0.7f, 0.5f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.BLUNT_HIT_HARD, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            float floor_x = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float floor_y = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float floor_z = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            while (((LivingEntity)entitypatch.getOriginal()).f_19853_.m_46859_(new BlockPos(new Vec3((double)floor_x, (double)floor_y, (double)floor_z)))) {
                floor_y -= 1.0f;
            }
            Vec3 position = new Vec3(0.0, (double)(floor_y - 2.0f) - ((LivingEntity)entitypatch.getOriginal()).m_20186_(), 0.0);
            ((LivingEntity)entitypatch.getOriginal()).m_6478_(MoverType.SELF, position);
            int n = 80;
            double r = 0.6;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                float randomVelocity = new Random().nextFloat() + 0.4f;
                Vec3f direction = new Vec3f((float)x * randomVelocity, (float)y * randomVelocity, (float)z * randomVelocity);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)direction.x, (double)((float)((int)((LivingEntity)entitypatch.getOriginal()).m_20186_()) + direction.y + 0.02f), ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)direction.z, (double)direction.x, (double)direction.y, (double)direction.z);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
            ((LivingEntity)entitypatch.getOriginal()).m_183634_();
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_ASCENDED_BLINK = new BasicAttackNoAntiStunAnimation(0.05f, 0.3f, 0.4f, 0.4f, WOMColliders.ANTITHEUS_ASCENDED_BLINK, biped.rootJoint, "biped/skill/antitheus_ascended_blink", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.4f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_HIT_REVERSE).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_SHARP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.9f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_ON, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.ANTITHEUS_WEAPON_TRAIL_OFF, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        ANTITHEUS_ASCENDED_BLACKHOLE = new BasicMultipleAttackAnimation(0.05f, 1.45f, 1.5f, 1.7f, WOMColliders.PLUNDER_PERDITION, biped.rootJoint, "biped/skill/antitheus_ascended_blackhole", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(ExtraDamageInstance.SWEEPING_EDGE_ENCHANTMENT.create(new float[0]))).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)30.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.ANTITHEUS_PUNCH_HIT).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.7f})).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), WOMSounds.ANTITHEUS_BLACKKHOLE_CHARGEUP, SoundSource.PLAYERS, 2.0f, 1.0f);
            if (entitypatch instanceof ServerPlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.05f, (entitypatch, self, params) -> {
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 70;
            double r = 5.0;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = Math.acos(2.0 * new Random().nextDouble() - 1.0);
                double x = r * Math.sin(phi) * Math.cos(theta);
                double y = r * Math.sin(phi) * Math.sin(theta);
                double z = r * Math.cos(phi);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123762_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_() + x, (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + y, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_() + z, (double)((float)(-x * (double)0.15f)), (double)((float)(-y * (double)0.15f)), (double)((float)(-z * (double)0.15f)));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.05f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH_BIG, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)1.45f, (entitypatch, self, params) -> {
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), SoundEvents.f_12555_, SoundSource.PLAYERS, 1.0f, 0.5f);
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.handR);
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            CORRECTION.translate(new Vec3f(0.0f, 0.0f, -1.5f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            if (entitypatch instanceof ServerPlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(DemonicAscensionSkill.SUPERARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                SkillContainer skill = ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE);
                skill.getDataManager().setDataSync(DemonicAscensionSkill.BLACKHOLE_X, (Object)Float.valueOf((float)((double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_())), (ServerPlayer)entitypatch.getOriginal());
                skill.getDataManager().setDataSync(DemonicAscensionSkill.BLACKHOLE_Y, (Object)Float.valueOf((float)((double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_())), (ServerPlayer)entitypatch.getOriginal());
                skill.getDataManager().setDataSync(DemonicAscensionSkill.BLACKHOLE_Z, (Object)Float.valueOf((float)((double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_())), (ServerPlayer)entitypatch.getOriginal());
            }
            ((ServerLevel)((LivingEntity)entitypatch.getOriginal()).f_19853_).m_8767_((ParticleOptions)((SimpleParticleType)WOMParticles.ANTITHEUS_BLACKHOLE_START.get()), (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 1, 0.0, 0.0, 0.0, 0.0);
            ((ServerLevel)((LivingEntity)entitypatch.getOriginal()).f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123755_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 48, 0.0, 0.0, 0.0, 0.5);
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.45f, (entitypatch, self, params) -> {
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.handR);
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            CORRECTION.translate(new Vec3f(0.5f, 0.0f, -1.5f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            Level level = ((LivingEntity)entitypatch.getOriginal()).m_183503_();
            Vec3 FractureCenter = new Vec3((double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() - 2.0, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_());
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)FractureCenter, (double)4.0, (boolean)true, (boolean)true);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        ANTITHEUS_ASCENDED_IDLE = new StaticAnimation(0.1f, true, "biped/living/antitheus_ascended_idle", (Armature)biped);
        ANTITHEUS_ASCENDED_RUN = new MovementAnimation(0.1f, true, "biped/living/antitheus_ascended_run", (Armature)biped);
        ANTITHEUS_ASCENDED_WALK = new MovementAnimation(0.1f, true, "biped/living/antitheus_ascended_walk", (Armature)biped);
        HERRSCHER_IDLE = new StaticAnimation(0.1f, true, "biped/living/herrscher_idle", (Armature)biped);
        HERRSCHER_WALK = new MovementAnimation(0.1f, true, "biped/living/herrscher_walk", (Armature)biped);
        HERRSCHER_RUN = new MovementAnimation(0.1f, true, "biped/living/herrscher_run", (Armature)biped);
        HERRSCHER_GUARD = new StaticAnimation(0.05f, true, "biped/skill/herrscher_guard", (Armature)biped);
        HERRSCHER_GUARD_HIT = new GuardAnimation(0.05f, 0.2f, "biped/skill/herrscher_guard_hit", (Armature)biped);
        HERRSCHER_GUARD_PARRY = new GuardAnimation(0.05f, 0.5f, "biped/skill/herrscher_guard_parry", (Armature)biped);
        HERRSCHER_TRANE = new BasicMultipleAttackAnimation(0.05f, "biped/skill/herrscher_trane", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.4f, 0.45f, 0.45f, biped.toolR, null), new AttackAnimation.Phase(0.45f, 0.5f, 0.65f, 0.7f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)4).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.65f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)6, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.35f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        HERRSCHER_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/herrscher_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.25f, 0.3f, 0.3f, biped.toolR, null), new AttackAnimation.Phase(0.3f, 0.35f, 0.5f, 0.5f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL, 1).addProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS, (Object)4).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.8f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)1, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.6f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        HERRSCHER_AUTO_2 = new BasicMultipleAttackAnimation(0.2f, "biped/combat/herrscher_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.45f, 0.55f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.HERSCHER_THRUST)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_BEGIN, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                Keyframe[] keyframes = transform.getKeyframes();
                int startFrame = 0;
                int endFrame = transform.getKeyframes().length - 1;
                Vec3f keyLast = keyframes[endFrame].transform().translation();
                Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                Vec3 targetpos = attackTarget.m_20182_();
                float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                for (int i = startFrame; i <= endFrame; ++i) {
                    Vec3f translation = keyframes[i].transform().translation();
                    translation.z *= scale;
                }
                transformSheet.readFrom(transform);
            } else {
                transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
            }
        }).addProperty(AnimationProperty.ActionAnimationProperty.COORD_SET_TICK, (self, entitypatch, transformSheet) -> {
            LivingEntity attackTarget = entitypatch.getTarget();
            if (entitypatch instanceof PlayerPatch) {
                if (!self.getRealAnimation().getProperty((AnimationProperty)AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElse(false).booleanValue() && attackTarget != null) {
                    TransformSheet transform = ((TransformSheet)self.getTransfroms().get("Root")).copyAll();
                    Keyframe[] keyframes = transform.getKeyframes();
                    int startFrame = 0;
                    int endFrame = transform.getKeyframes().length - 1;
                    Vec3f keyLast = keyframes[endFrame].transform().translation();
                    Vec3 pos = ((LivingEntity)entitypatch.getOriginal()).m_146892_();
                    Vec3 targetpos = attackTarget.m_20182_();
                    float horizontalDistance = Math.max((float)targetpos.m_82546_(pos).m_165924_() * 2.0f - (attackTarget.m_20205_() + ((LivingEntity)entitypatch.getOriginal()).m_20205_()) * 0.75f, 0.0f);
                    Vec3f worldPosition = new Vec3f(keyLast.x, 0.0f, -horizontalDistance);
                    float scale = Math.min(worldPosition.length() / keyLast.length(), 2.0f);
                    for (int i = startFrame; i <= endFrame; ++i) {
                        Vec3f translation = keyframes[i].transform().translation();
                        translation.z *= scale;
                    }
                    transformSheet.readFrom(transform);
                } else {
                    transformSheet.readFrom((TransformSheet)self.getTransfroms().get("Root"));
                }
            }
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)2, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.2f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        HERRSCHER_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/herrscher_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.45f, 0.55f, 0.75f, Float.MAX_VALUE, biped.toolR, WOMColliders.HERSCHER_CHARGE_1)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.6f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)5.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)3, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.3f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        HERRSCHER_BEFREIUNG = new BasicMultipleAttackAnimation(0.05f, "biped/combat/herrscher_befreiung", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.5f, 0.7f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)4, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.3f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        HERRSCHER_AUSROTTUNG = new BasicMultipleAttackAnimation(0.05f, "biped/combat/herrscher_ausrottung", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.3f, 0.35f, 0.35f, biped.toolR, null), new AttackAnimation.Phase(0.35f, 0.45f, 0.6f, 0.65f, 0.65f, biped.toolR, null), new AttackAnimation.Phase(0.65f, 0.85f, 1.0f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.0f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 1.15f && elapsedTime < 1.5f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        });
        GESETZ_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/skill/gezets_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.3f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.GESETZ)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)5, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.2f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE) != null) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GUARD_POINT_RESULT, (Object)0, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        GESETZ_AUTO_2 = new BasicMultipleAttackAnimation(0.2f, "biped/skill/gezets_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.1f, 0.2f, 0.3f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.GESETZ_INSET_LARGE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.3f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11668_, SoundSource.MASTER, 0.3f, 1.2f - (new Random().nextFloat() - 0.5f) * 0.2f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        GESETZ_AUTO_3 = new BasicMultipleAttackAnimation(0.15f, "biped/skill/gezets_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.5f, 0.55f, 0.55f, InteractionHand.OFF_HAND, biped.handL, WOMColliders.PUNCH), new AttackAnimation.Phase(0.55f, 0.7f, 0.85f, 1.0f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.GESETZ)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.6f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.33f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.84f), 1).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG, 1).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT, 1).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.8f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11668_, SoundSource.MASTER, 0.3f, 1.2f - (new Random().nextFloat() - 0.5f) * 0.2f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        GESETZ_SPRENGKOPF = new BasicMultipleAttackAnimation(0.05f, "biped/skill/gezets_sprengkopf", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.65f, 0.75f, 1.65f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.rootJoint, WOMColliders.ANTITHEUS_GUILLOTINE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.2f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.16f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)4.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLUNT_HIT_HARD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLUNT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.35f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.55f && elapsedTime < 0.65f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.65f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.BODY_BIG_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.65f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GESETZ_SPRENGKOPF, (Object)true, (ServerPlayer)entitypatch.getOriginal());
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.GESETZ_SPRENGKOPF, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setDataSync(RegierungSkill.SUPER_ARMOR, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill().setDurationSynchronize((ServerPlayerPatch)entitypatch, 0);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)1.35f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.CLASH, SoundSource.MASTER, 0.3f, 1.2f - (new Random().nextFloat() - 0.5f) * 0.2f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)2.65f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH, SoundSource.MASTER, 1.0f, 0.6f - (new Random().nextFloat() - 0.5f) * 0.1f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)3.25f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH, SoundSource.MASTER, 1.0f, 0.9f - (new Random().nextFloat() - 0.5f) * 0.1f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)3.45f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11668_, SoundSource.MASTER, 0.3f, 1.2f - (new Random().nextFloat() - 0.5f) * 0.2f), (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        GESETZ_KRUMMEN = new BasicMultipleAttackAnimation(0.05f, "biped/skill/gezets_krummen", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.45f, 0.6f, Float.MAX_VALUE, InteractionHand.OFF_HAND, biped.toolL, WOMColliders.GESETZ_KRUMMEN)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.33f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f));
        MOONLESS_IDLE = new StaticAnimation(0.1f, true, "biped/living/moonless_idle", (Armature)biped);
        MOONLESS_WALK = new MovementAnimation(0.1f, true, "biped/living/moonless_walk", (Armature)biped);
        MOONLESS_RUN = new MovementAnimation(0.1f, true, "biped/living/moonless_run", (Armature)biped);
        MOONLESS_REVERSED_BYPASS = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_reversed_bypass", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.65f, 0.75f, Float.MAX_VALUE, biped.toolR, WOMColliders.MOONLESS_BYPASS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(LunarEchoPassiveSkill.VERSO, (Object)true, (ServerPlayer)entitypatch.getOriginal());
                ((ServerPlayerPatch)entitypatch).modifyLivingMotionByCurrentItem();
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        MOONLESS_BYPASS = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_bypass", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.65f, 0.75f, Float.MAX_VALUE, biped.toolR, WOMColliders.MOONLESS_BYPASS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            if (entitypatch instanceof ServerPlayerPatch) {
                ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(LunarEchoPassiveSkill.VERSO, (Object)false, (ServerPlayer)entitypatch.getOriginal());
                ((ServerPlayerPatch)entitypatch).modifyLivingMotionByCurrentItem();
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER)});
        MOONLESS_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_1", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.25f, 0.4f, 0.45f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f));
        MOONLESS_AUTO_2 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_2", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.3f, 0.4f, 0.45f, 0.45f, biped.toolR, null), new AttackAnimation.Phase(0.45f, 0.5f, 0.6f, 0.65f, 0.65f, biped.toolR, null), new AttackAnimation.Phase(0.65f, 0.7f, 1.0f, 1.0f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.6f), 2).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)10.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f));
        MOONLESS_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_3", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.5f, 0.7f, 0.8f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.BODY_CLOSE)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.5f)).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.8f})).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        MOONLESS_AUTO_1_VERSO = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_1_verso", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.3f, 0.35f, 0.35f, biped.toolR, null), new AttackAnimation.Phase(0.35f, 0.45f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.0f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        MOONLESS_AUTO_2_VERSO = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_2_verso", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.15f, 0.3f, 0.34f, 0.34f, biped.toolR, null), new AttackAnimation.Phase(0.34f, 0.35f, 0.5f, 0.54f, 0.54f, biped.toolR, null), new AttackAnimation.Phase(0.54f, 0.55f, 0.75f, 0.75f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.4f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 2).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f));
        MOONLESS_AUTO_3_VERSO = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_auto_3_verso", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.45f, 0.7f, Float.MAX_VALUE, biped.toolR, WOMColliders.MOONLESS_BYPASS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.BLADE_RUSH_SKILL).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false);
        MOONLESS_LUNAR_ECHO = new SpecialAttackAnimation(0.05f, "biped/skill/moonless_lunar_echo", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.6f, 0.7f, 0.85f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.LUNAR_ECHO)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(LunarEchoPassiveSkill.IDLE, (Object)true);
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 0.2f, 0.5f);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.55f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setData(LunarEclipseSkill.ECHO, (Object)true);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setData(LunarEclipseSkill.ECHO, (Object)false);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_5496_(SoundEvents.f_11928_, 0.7f, 0.5f);
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(LunarEchoPassiveSkill.IDLE, (Object)false);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(0.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 70;
            double r = 0.3;
            double t = 0.01;
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123747_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 0.0, 0.0, 0.0);
            for (i = 0; i < n; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 0.0, (double)(new Random().nextFloat() * 10.0f), 0.0);
            }
            for (i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x * 1.8f, (float)y * 1.8f, (float)z * 1.8f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)(direction.x * 2.0f), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)(direction.y * 2.0f) + (double)0.8f, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)(direction.z * 2.0f), (double)(direction.x / 2.0f), (double)(direction.y / 2.0f), (double)(direction.z / 2.0f));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        MOONLESS_LUNAR_ECLIPSE = new SpecialAttackAnimation(0.05f, "biped/skill/moonless_lunar_eclipse", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.6f, 0.7f, 0.85f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.LUNAR_ECHO)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)20.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.6f)).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.1f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(LunarEchoPassiveSkill.IDLE, (Object)true);
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_12558_, SoundSource.PLAYERS, 0.2f, 0.5f);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT), AnimationEvent.TimeStampedEvent.create((float)0.6f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setData(LunarEclipseSkill.ECHO, (Object)true);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.7f, (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().setData(LunarEclipseSkill.ECHO, (Object)false);
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.SERVER), AnimationEvent.TimeStampedEvent.create((float)0.75f, (entitypatch, self, params) -> {
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).m_5496_(SoundEvents.f_11928_, 0.7f, 0.5f);
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setData(LunarEchoPassiveSkill.IDLE, (Object)false);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(0.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 70;
            double r = 0.3;
            double t = 0.01;
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123747_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 0.0, 0.0, 0.0);
            for (i = 0; i < n; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), 0.0, (double)(new Random().nextFloat() * 10.0f), 0.0);
            }
            for (i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x * 1.8f, (float)y * 1.8f, (float)z * 1.8f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)(direction.x * 2.0f), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)(direction.y * 2.0f) + (double)0.8f, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)(direction.z * 2.0f), (double)(direction.x / 2.0f), (double)(direction.y / 2.0f), (double)(direction.z / 2.0f));
            }
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        MOONLESS_CRESCENT = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_crescent", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.4f, 0.5f, 0.7f, Float.MAX_VALUE, biped.toolR, null)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.EXTRA_DAMAGE, Set.of(WOMExtraDamageInstance.TARGET_LOST_HEALTH.create(new float[]{0.2f}))).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.5f)).addProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER, (Object)ValueModifier.setter((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.0f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.25f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.25f && elapsedTime < 0.4f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        });
        MOONLESS_FULLMOON = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_fullmoon", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.0f, 0.1f, 0.15f, 0.15f, biped.toolR, WOMColliders.MOONLESS_BYPASS), new AttackAnimation.Phase(0.15f, 0.2f, 0.3f, 0.35f, 0.35f, biped.toolR, WOMColliders.MOONLESS_BYPASS), new AttackAnimation.Phase(0.35f, 0.4f, 0.5f, 0.55f, 0.55f, biped.toolR, WOMColliders.MOONLESS_BYPASS), new AttackAnimation.Phase(0.55f, 0.6f, 0.7f, 0.75f, 0.75f, biped.toolR, WOMColliders.MOONLESS_BYPASS), new AttackAnimation.Phase(0.75f, 0.8f, 1.0f, 2.0f, Float.MAX_VALUE, biped.toolR, WOMColliders.MOONLESS_BYPASS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 1).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 1).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 1).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f), 2).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 2).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)0.5f), 3).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f), 3).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD, 3).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f), 4).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE, 4).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f)).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 1.0f})).addEvents(new AnimationEvent.TimePeriodEvent[]{AnimationEvent.TimePeriodEvent.create((float)1.5f, (float)1.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.LOOPED_FALLING_MOVE, (AnimationEvent.Side)AnimationEvent.Side.BOTH)}).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)1.7f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.LOOPED_FALLING, (AnimationEvent.Side)AnimationEvent.Side.BOTH), AnimationEvent.TimeStampedEvent.create((float)1.5f, (entitypatch, self, params) -> ((LivingEntity)entitypatch.getOriginal()).m_183634_(), (AnimationEvent.Side)AnimationEvent.Side.BOTH)});
        MOONLESS_GUARD = new StaticAnimation(0.2f, true, "biped/skill/moonless_guard", (Armature)biped);
        MOONLESS_GUARD_HIT_1 = new GuardAnimation(0.05f, 0.2f, "biped/skill/moonless_guard_hit_1", (Armature)biped);
        MOONLESS_GUARD_HIT_2 = new GuardAnimation(0.05f, 0.2f, "biped/skill/moonless_guard_hit_2", (Armature)biped);
        MOONLESS_GUARD_HIT_3 = new GuardAnimation(0.05f, 0.2f, "biped/skill/moonless_guard_hit_3", (Armature)biped);
        MOONLESS_REWINDER = new BasicMultipleAttackAnimation(0.05f, "biped/combat/moonless_rewinder", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.2f, 0.55f, 0.65f, Float.MAX_VALUE, biped.toolR, WOMColliders.MOONLESS_BYPASS)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.4f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SWING_SOUND, (Object)EpicFightSounds.WHOOSH_BIG).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_HIT).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, (Object)EpicFightParticles.HIT_BLADE).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.4f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.2f, (entitypatch, self, params) -> {
            Entity entity = entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        }, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_IDLE = new StaticAnimation(0.1f, true, "biped/living/solar_idle", (Armature)biped);
        SOLAR_WALK = new MovementAnimation(0.1f, true, "biped/living/solar_walk", (Armature)biped);
        SOLAR_RUN = new MovementAnimation(0.1f, true, "biped/living/solar_run", (Armature)biped);
        SOLAR_AUTO_1 = new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.7f, 0.75f, null, biped.toolR, "biped/combat/solar_auto_1", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true);
        SOLAR_AUTO_2 = new BasicMultipleAttackAnimation(0.15f, 0.65f, 0.8f, 1.0f, null, biped.toolR, "biped/combat/solar_auto_2", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.8f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SOLAR_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_AUTO_3 = new BasicMultipleAttackAnimation(0.05f, 0.4f, 0.75f, 0.85f, null, biped.toolR, "biped/combat/solar_auto_3", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.3f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true);
        SOLAR_AUTO_4 = new BasicMultipleAttackAnimation(0.15f, 0.25f, 0.4f, 0.45f, null, biped.toolR, "biped/combat/solar_auto_4", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true);
        SOLAR_AUTO_1_POLVORA = new BasicAttackNoAntiStunAnimation(0.05f, 0.35f, 0.4f, 0.45f, WOMColliders.SOLAR_POLVORA, biped.rootJoint, "biped/skill/solar_auto_1_polvora", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)WOMSounds.SOLAR_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(0.9f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.4f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SOLAR_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_AUTO_2_POLVORA = new BasicAttackNoAntiStunAnimation(0.05f, 0.3f, 0.35f, 0.35f, WOMColliders.SOLAR_HORNO, biped.rootJoint, "biped/skill/solar_auto_2_polvora", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.3f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)WOMSounds.SOLAR_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.3f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_AUTO_3_POLVORA = new BasicAttackNoAntiStunAnimation(0.05f, 0.15f, 0.25f, 0.35f, WOMColliders.SOLAR_POLVORA, biped.rootJoint, "biped/skill/solar_auto_3_polvora", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.5f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_POLVORA_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)WOMSounds.SOLAR_HIT).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.15f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SOLAR_POLVORA, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_AUTO_4_POLVORA = new BasicAttackNoAntiStunAnimation(0.05f, 0.25f, 0.5f, 0.75f, WOMColliders.SOLAR_CHISPEAR, biped.toolR, "biped/skill/solar_auto_4_polvora", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)2.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.FALL).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.SOLAR_CHISPEAR, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
        SOLAR_QUEMADURA = new BasicMultipleAttackAnimation(0.05f, 0.1f, 0.4f, 0.45f, null, biped.toolR, "biped/combat/solar_quemadura", (Armature)biped).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)0.4f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)0.2f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.NONE).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.1f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)false);
        SOLAR_HORNO = new BasicMultipleAttackAnimation(0.05f, "biped/combat/solar_horno", (Armature)biped, new AttackAnimation.Phase(0.0f, 0.35f, 0.65f, 0.8f, Float.MAX_VALUE, biped.rootJoint, WOMColliders.SOLAR_HORNO)).addProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER, ValueModifier.multiplier((float)1.0f)).addProperty(AnimationProperty.AttackPhaseProperty.IMPACT_MODIFIER, (Object)ValueModifier.multiplier((float)1.8f)).addProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE, (Object)StunType.HOLD).addProperty(AnimationProperty.AttackPhaseProperty.SOURCE_TAG, Set.of(SourceTags.WEAPON_INNATE)).addProperty(AnimationProperty.AttackPhaseProperty.PARTICLE, WOMParticles.SOLAR_HIT_UP).addProperty(AnimationProperty.AttackPhaseProperty.HIT_SOUND, (Object)EpicFightSounds.BLADE_RUSH_FINISHER).addProperty(AnimationProperty.AttackAnimationProperty.BASIS_ATTACK_SPEED, (Object)Float.valueOf(1.2f)).addProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.MOVE_VERTICAL, (Object)true).addProperty(AnimationProperty.ActionAnimationProperty.STOP_MOVEMENT, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.CANCELABLE_MOVE, (Object)false).addProperty(AnimationProperty.ActionAnimationProperty.NO_GRAVITY_TIME, (Object)TimePairList.create((float[])new float[]{0.0f, 0.15f})).addProperty(AnimationProperty.StaticAnimationProperty.PLAY_SPEED_MODIFIER, (self, entitypatch, speed, elapsedTime) -> {
            if (elapsedTime >= 0.15f && elapsedTime < 0.25f) {
                float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
                float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
                float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
                BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
                while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                    block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
                }
                float distanceToGround = (float)Math.max(Math.abs(((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy) - 1.0, 0.0);
                return 1.0f - (1.0f / (-distanceToGround - 1.0f) + 1.0f);
            }
            return 1.0f;
        }).addEvents(new AnimationEvent.TimeStampedEvent[]{AnimationEvent.TimeStampedEvent.create((float)0.35f, (AnimationEvent.AnimationEventConsumer)ReuseableEvents.TORMENT_GROUNDSLAM_SMALL, (AnimationEvent.Side)AnimationEvent.Side.CLIENT)});
    }

    public static Vec3 getfloor(LivingEntityPatch<?> entitypatch, StaticAnimation self, Vec3f WeaponOffset, Joint joint) {
        OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), joint);
        transformMatrix.translate(WeaponOffset);
        OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
        OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
        float dpx = transformMatrix.m30 + (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
        float dpy = transformMatrix.m31 + (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
        float dpz = transformMatrix.m32 + (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
        BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
        while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
            block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
        }
        return new Vec3((double)dpx, (double)dpy, (double)dpz);
    }

    private static class ReuseableEvents {
        public static final AnimationEvent.AnimationEventConsumer KATANA_IN = (entitypatch, self, params) -> entitypatch.playSound(EpicFightSounds.SWORD_IN, 0.0f, 0.0f);
        public static final AnimationEvent.AnimationEventConsumer FAST_SPINING = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.WHOOSH, SoundSource.MASTER, 0.5f, 1.1f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
        };
        public static final AnimationEvent.AnimationEventConsumer LOOPED_FALLING_MOVE = (entitypatch, self, params) -> {
            float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
            while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
            }
            dpy = (int)dpy;
            float A = 4.0f;
            float B = 0.01f;
            float vertical_distance = (float)((double)A * (1.0 - Math.exp((double)(-B) * (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy))));
            if (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy > 4.0 && ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82480_ < (double)-0.08f) {
                LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                Vec3f direction = new Vec3f(0.5f * vertical_distance, 0.0f, 0.0f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
            }
        };
        public static final AnimationEvent.AnimationEventConsumer LOOPED_FALLING = (entitypatch, self, params) -> {
            float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
            while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
            }
            dpy = (int)dpy;
            if (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy > 4.0 && ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82480_ < (double)-0.08f) {
                entitypatch.getAnimator().getPlayerFor((DynamicAnimation)self).setElapsedTimeCurrent(entitypatch.getAnimator().getPlayerFor((DynamicAnimation)self).getElapsedTime() - 0.2f);
            } else if (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy > 1.0) {
                ((LivingEntity)entitypatch.getOriginal()).m_6478_(MoverType.SELF, new Vec3(0.0, -1.0, 0.0));
            }
        };
        public static final AnimationEvent.AnimationEventConsumer ANGLED_FALLING = (entitypatch, self, params) -> {
            float dpx = (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float dpy = (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float dpz = (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
            while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
            }
            dpy = (int)dpy;
            float A = 0.051f * self.getPlaySpeed(entitypatch);
            float B = 0.18f;
            float time_to_rewind = (float)Math.min((double)A * (1.0 - Math.exp((double)(-B) * (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy))), (double)(0.05f * self.getPlaySpeed(entitypatch) * 0.995f));
            A = 4.0f;
            B = 0.02f;
            float vertical_distance = (float)((double)A * (1.0 - Math.exp((double)(-B) * (((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)dpy))));
            if (time_to_rewind > 0.01f && ((LivingEntity)entitypatch.getOriginal()).m_20184_().f_82480_ < (double)-0.08f) {
                EntityState state = self.getState(entitypatch, entitypatch.getAnimator().getPlayerFor((DynamicAnimation)self).getElapsedTime());
                if (state.inaction()) {
                    LivingEntity livingentity = (LivingEntity)entitypatch.getOriginal();
                    Vec3 coordvector = ((BasicMultipleAttackAnimation)self).getCoordVector(entitypatch, (DynamicAnimation)self);
                    Vec3f direction = new Vec3f((float)coordvector.m_165924_() * vertical_distance, -0.2f, 0.0f);
                    OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 90.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                    OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                    livingentity.m_6478_(MoverType.SELF, direction.toDoubleVector());
                }
                entitypatch.getAnimator().getPlayerFor((DynamicAnimation)self).setElapsedTimeCurrent(entitypatch.getAnimator().getPlayerFor((DynamicAnimation)self).getElapsedTime() - time_to_rewind);
            }
        };
        public static final AnimationEvent.AnimationEventConsumer ENDERBLASTER_RELOAD = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getWeaponCategory() == WOMWeaponCategories.ENDERBLASTER) {
                if (entitypatch instanceof PlayerPatch) {
                    ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), WOMSounds.ENDERBLASTER_RELOAD, SoundSource.PLAYERS, 0.8f, 1.0f);
                }
                SkillContainer skill = ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE);
                skill.getSkill().setStackSynchronize((ServerPlayerPatch)entitypatch, skill.getStack() + 1);
                if (skill.getStack() == skill.getSkill().getMaxStack()) {
                    skill.getSkill().setConsumptionSynchronize((ServerPlayerPatch)entitypatch, 6.0f);
                }
            }
        };
        public static final AnimationEvent.AnimationEventConsumer ENDERBLASTER_RELOAD_BOTH = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch && entitypatch.getHoldingItemCapability(InteractionHand.MAIN_HAND).getWeaponCategory() == WOMWeaponCategories.ENDERBLASTER) {
                if (entitypatch instanceof PlayerPatch) {
                    ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_(null, entitypatch.getOriginal(), WOMSounds.ENDERBLASTER_RELOAD, SoundSource.PLAYERS, 0.8f, 1.0f);
                }
                SkillContainer skill = ((ServerPlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_INNATE);
                skill.getSkill().setStackSynchronize((ServerPlayerPatch)entitypatch, skill.getStack() + 2);
                if (skill.getStack() == skill.getSkill().getMaxStack()) {
                    skill.getSkill().setConsumptionSynchronize((ServerPlayerPatch)entitypatch, 12.0f);
                }
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHOOT_RIGHT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHOTGUN_SHOOT_RIGHT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 30;
            double r = 0.15;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, -0.1f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHOOT_LEFT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHOTGUN_SHOOT_LEFT = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            transformMatrix.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 30;
            double r = 0.15;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrix.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, -0.1f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHOTGUN_SHOOT_BOTH = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 0.7f - (new Random().nextFloat() - 0.5f) * 0.2f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.LASER_BLAST, SoundSource.PLAYERS, 0.6f, 0.7f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            OpenMatrix4f transformMatrixl = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolL);
            transformMatrixl.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrixl, (OpenMatrix4f)transformMatrixl);
            int n = 20;
            double r = 0.1;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixl.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrixl.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixl.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixl.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            OpenMatrix4f transformMatrixr = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrixr.translate(new Vec3f(0.0f, -0.8f, -0.3f));
            OpenMatrix4f.mul((OpenMatrix4f)new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f)), (OpenMatrix4f)transformMatrixr, (OpenMatrix4f)transformMatrixr);
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((transformMatrixr.m11 + 0.07f) * 1.5f, new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123799_, (double)transformMatrixr.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrixr.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrixr.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer BODY_BIG_GROUNDSLAM = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.rootJoint).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -0.0f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.rootJoint);
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.3f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.7, 40.0, 0.6);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)false);
        };
        private static final AnimationEvent.AnimationEventConsumer AGONY_GROUNDSLAM = (entitypatch, self, params) -> {
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -1.5f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.8f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.6, 25.0, 0.6);
        };
        private static final AnimationEvent.AnimationEventConsumer AGONY_AIRBURST_JUMP = (entitypatch, self, params) -> {
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.rootJoint);
            transformMatrix.translate(new Vec3f(0.0f, 0.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 80;
            double r = 0.8;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123759_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            for (i = 0; i < 24; ++i) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123796_, ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)(new Random().nextFloat() - 0.5f), ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)0.2f, ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)(new Random().nextFloat() - 0.5f), (double)((new Random().nextFloat() - 0.5f) * 0.05f), (double)(new Random().nextFloat() * 0.5f + 0.05f), (double)((new Random().nextFloat() - 0.5f) * 0.05f));
            }
        };
        private static final AnimationEvent.AnimationEventConsumer AGONY_ENCHANTED_JUMP = (entitypatch, self, params) -> {
            float lineXpos = 0.0f;
            float lineYpos = 0.0f;
            float lineZpos = 0.0f;
            for (int i = 0; i < 10; ++i) {
                lineXpos = (new Random().nextFloat() - 0.5f) * 16.0f;
                lineYpos = new Random().nextFloat() * 2.5f;
                lineZpos = (new Random().nextFloat() - 0.5f) * 16.0f;
                for (int j = 0; j < 10; ++j) {
                    ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7107_((ParticleOptions)ParticleTypes.f_123809_, ((LivingEntity)entitypatch.getOriginal()).m_20185_() + (double)lineXpos, ((LivingEntity)entitypatch.getOriginal()).m_20186_() + (double)(0.3f * (float)j) + (double)lineYpos + 5.0, ((LivingEntity)entitypatch.getOriginal()).m_20189_() + (double)lineZpos, 0.0, -7.5, 0.0);
                }
            }
        };
        private static final AnimationEvent.AnimationEventConsumer AGONY_PLUNGE_GROUNDTHRUST = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -1.0f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 bodyFloorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.0f), Armatures.BIPED.rootJoint);
            Vec3 position2 = new Vec3(0.0, bodyFloorPos.f_82480_ - 2.0 - ((LivingEntity)entitypatch.getOriginal()).m_20186_(), 0.0);
            ((LivingEntity)entitypatch.getOriginal()).m_6478_(MoverType.SELF, position2);
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -0.5f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.2f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 1.0, 50.0, 1.0);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)3.0, (boolean)true, (boolean)false);
        };
        private static final AnimationEvent.AnimationEventConsumer TORMENT_GROUNDSLAM = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, -0.0f, -1.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.1f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 1.0, 50.0, 1.0);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)3.5, (boolean)true, (boolean)false);
        };
        private static final AnimationEvent.AnimationEventConsumer TORMENT_GROUNDSLAM_SMALL = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -1.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)false);
        };
        private static final AnimationEvent.AnimationEventConsumer RUINE_COMET_GROUNDTHRUST = (entitypatch, self, params) -> {
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.8f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.4, 25.0, 0.4);
        };
        private static final AnimationEvent.AnimationEventConsumer RUINE_COMET_AIRBURST = (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.rootJoint);
            transformMatrix.translate(new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.2;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123759_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 40;
            r = 0.5;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * randomVelocity, (float)y * randomVelocity, (float)z * randomVelocity * 1.5f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.2f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123759_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)0.8f, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer GROUND_BODYSCRAPE_LAND = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.0f, 1.8f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, 0.4f), Armatures.BIPED.rootJoint);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.5, 35.0, 0.5);
        };
        private static final AnimationEvent.AnimationEventConsumer ENDER_STEP = (entitypatch, self, params) -> {
            Entity entity;
            if (!entitypatch.isLogicalClient()) {
                entity = entitypatch.getOriginal();
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, 60, 0.65, 0.65, 0.65, 0.25);
                entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_11852_, entity.m_5720_(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            entity = (LivingEntity)entitypatch.getOriginal();
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)EpicFightParticles.ENTITY_AFTER_IMAGE.get(), entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), Double.longBitsToDouble(entity.m_142049_()), 0.0, 0.0);
        };
        private static final AnimationEvent.AnimationEventConsumer MOB_ENDER_OBSCURIS = (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient()) {
                LivingEntity target;
                Entity entity = entitypatch.getOriginal();
                if (((LivingEntity)entitypatch.getOriginal()).m_21214_() != null && (target = ((LivingEntity)entitypatch.getOriginal()).m_21214_()) != null) {
                    double offset = 2.0;
                    double referenceX = target.m_20185_();
                    double referenceY = target.m_20186_();
                    double referenceZ = target.m_20189_();
                    float referenceYaw = target.f_20885_;
                    double newX = referenceX + offset * Math.sin(Math.toRadians(referenceYaw));
                    double newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                    double newY = referenceY;
                    BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3(newX, newY, newZ)));
                    while (!(block.m_60734_() instanceof BushBlock) && !block.m_60795_() || block.m_60713_(Blocks.f_50626_)) {
                        newX = referenceX + (offset -= 1.0) * Math.sin(Math.toRadians(referenceYaw));
                        newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                        newY = referenceY;
                        block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3(newX, newY, newZ)));
                    }
                    entity.m_6021_(newX, newY, newZ);
                    entity.m_20256_(target.m_20184_());
                    entity.m_7618_(EntityAnchorArgument.Anchor.EYES, target.m_20182_());
                }
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 60, 0.05, 0.05, 0.05, 0.5);
                entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_11852_, entity.m_5720_(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer ENDER_OBSCURIS = (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient()) {
                LivingEntity target;
                ServerPlayer entity = (ServerPlayer)entitypatch.getOriginal();
                ServerPlayerPatch playerPatch = (ServerPlayerPatch)entitypatch;
                if (playerPatch.getSkill(WOMSkills.ENDEROBSCURIS) != null && (target = (LivingEntity)entity.f_19853_.m_6815_(((Integer)playerPatch.getSkill(WOMSkills.ENDEROBSCURIS).getDataManager().getDataValue(EnderObscurisSkill.TARGET_ID)).intValue())) != null) {
                    double offset = 2.0;
                    double referenceX = target.m_20185_();
                    double referenceY = target.m_20186_();
                    double referenceZ = target.m_20189_();
                    float referenceYaw = target.f_20885_;
                    double newX = referenceX + offset * Math.sin(Math.toRadians(referenceYaw));
                    double newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                    double newY = referenceY;
                    BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3(newX, newY, newZ)));
                    while (!(block.m_60734_() instanceof BushBlock) && !block.m_60795_() || block.m_60713_(Blocks.f_50626_)) {
                        newX = referenceX + (offset -= 1.0) * Math.sin(Math.toRadians(referenceYaw));
                        newZ = referenceZ - offset * Math.cos(Math.toRadians(referenceYaw));
                        newY = referenceY;
                        block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3(newX, newY, newZ)));
                    }
                    entity.m_8999_((ServerLevel)entity.f_19853_, newX, newY, newZ, target.f_20885_, entity.m_5686_(1.0f));
                    entity.m_20256_(target.m_20184_());
                }
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, entity.m_20185_(), entity.m_20186_() + 1.0, entity.m_20189_(), 60, 0.05, 0.05, 0.05, 0.5);
                entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_11852_, entity.m_5720_(), 2.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHADOW_STEP_ENTER = (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient()) {
                Entity entity = entitypatch.getOriginal();
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123755_, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, 40, 0.0, 0.0, 0.0, 0.1);
                entity.f_19853_.m_6263_(null, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, SoundEvents.f_12558_, entity.m_5720_(), 1.0f, 1.0f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SHADOW_STEP = (entitypatch, self, params) -> {
            if (!entitypatch.isLogicalClient()) {
                Entity entity = entitypatch.getOriginal();
                ((ServerLevel)entity.f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123762_, entity.f_19854_, entity.f_19855_ + 1.0, entity.f_19856_, 10, 0.45, 0.45, 0.45, 0.05);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer ANTITHEUS_WEAPON_TRAIL_ON = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(DemonMarkPassiveSkill.BASIC_ATTACK, (Object)true, (ServerPlayer)entitypatch.getOriginal());
            }
        };
        private static final AnimationEvent.AnimationEventConsumer ANTITHEUS_WEAPON_TRAIL_OFF = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((PlayerPatch)entitypatch).getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync(DemonMarkPassiveSkill.BASIC_ATTACK, (Object)false, (ServerPlayer)entitypatch.getOriginal());
            }
        };
        private static final AnimationEvent.AnimationEventConsumer ANTITHEUS_AIRBURST = (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.7f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11928_, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.rootJoint);
            transformMatrix.translate(new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 20;
            double r = 0.2;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 40;
            r = 0.5;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * randomVelocity, (float)y * randomVelocity, (float)z * randomVelocity * 1.5f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.2f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_() - (double)0.8f, (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer ANTITHEUS_GROUND_SLAM = (entitypatch, self, params) -> {
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), EpicFightSounds.BLUNT_HIT_HARD, SoundSource.PLAYERS, 0.7f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR);
            transformMatrix.translate(new Vec3f(0.0f, 0.2f, -1.6f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.4;
            double t = 0.01;
            for (int i = 0; i < n; ++i) {
                double theta = Math.PI * 2 * new Random().nextDouble();
                double phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                double x = r * Math.cos(phi) * Math.cos(theta);
                double y = r * Math.cos(phi) * Math.sin(theta);
                double z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.rotate((float)Math.toRadians(90.0), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123755_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SOLAR_GROUNDSLAM_SMALL = (entitypatch, self, params) -> {
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.toolR).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.0f, 0.0f, -2.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.0f, 0.0f, -1.4f), Armatures.BIPED.toolR);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, weaponEdge.f_82479_, (double)((int)weaponEdge.f_82480_), weaponEdge.f_82481_, 0.0, 0.0, 0.0);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), floorPos.f_82479_, (double)((int)floorPos.f_82480_ + 1), floorPos.f_82481_, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)2.0, (boolean)true, (boolean)false);
        };
        private static final AnimationEvent.AnimationEventConsumer SOLAR_POLVORA = (entitypatch, self, params) -> {
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.5f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11937_, SoundSource.PLAYERS, 0.5f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(0.0f), Armatures.BIPED.rootJoint);
            transformMatrix.translate(new Vec3f(-1.4f, 1.0f, -0.5f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.1;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123744_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 80;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                Vec3f direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 2.5f);
                OpenMatrix4f rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123744_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
        };
        private static final AnimationEvent.AnimationEventConsumer SOLAR_CHISPEAR = (entitypatch, self, params) -> {
            OpenMatrix4f rotation;
            Vec3f direction;
            double z;
            double y;
            double x;
            double phi;
            double theta;
            int i;
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11896_, SoundSource.PLAYERS, 0.5f, 0.7f);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), SoundEvents.f_11937_, SoundSource.PLAYERS, 0.5f, 0.7f);
            }
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), Armatures.BIPED.rootJoint);
            transformMatrix.translate(new Vec3f(-0.8f, 0.5f, -1.8f));
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ - 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            int n = 40;
            double r = 0.3;
            double t = 0.01;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = (new Random().nextDouble() - 0.5) * Math.PI * t / r;
                x = r * Math.cos(phi) * Math.cos(theta);
                y = r * Math.cos(phi) * Math.sin(theta);
                z = r * Math.sin(phi);
                Vec3f direction2 = new Vec3f((float)x, (float)y, (float)z);
                OpenMatrix4f rotation2 = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation2 = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation2, (Vec3f)direction2, (Vec3f)direction2);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123744_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction2.x, (double)direction2.y, (double)direction2.z);
            }
            n = 80;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 3.5f);
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123744_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            n = 40;
            r = 0.2;
            for (i = 0; i < n; ++i) {
                theta = Math.PI * 2 * new Random().nextDouble();
                phi = Math.acos(new Random().nextDouble());
                x = r * Math.sin(phi) * Math.cos(theta);
                y = r * Math.sin(phi) * Math.sin(theta);
                z = r * Math.cos(phi);
                float randomVelocity = new Random().nextFloat();
                direction = new Vec3f((float)x * randomVelocity * 0.8f, (float)y * randomVelocity * 0.8f, (float)z * randomVelocity * 3.5f);
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_20884_)), new Vec3f(0.0f, 1.0f, 0.0f));
                rotation = new OpenMatrix4f().rotate(-((float)Math.toRadians(90.0)), new Vec3f(1.0f, 0.0f, 0.0f));
                rotation.translate(new Vec3f(0.0f, 0.0f, 0.05f));
                OpenMatrix4f.transform3v((OpenMatrix4f)rotation, (Vec3f)direction, (Vec3f)direction);
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123756_, (double)transformMatrix.m30 + ((LivingEntity)entitypatch.getOriginal()).m_20185_(), (double)transformMatrix.m31 + ((LivingEntity)entitypatch.getOriginal()).m_20186_(), (double)transformMatrix.m32 + ((LivingEntity)entitypatch.getOriginal()).m_20189_(), (double)direction.x, (double)direction.y, (double)direction.z);
            }
            Vec3 position = ((LivingEntity)entitypatch.getOriginal()).m_20182_();
            OpenMatrix4f modelTransform = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(0.0f), Armatures.BIPED.rootJoint).mulFront(OpenMatrix4f.createTranslation((float)((float)position.f_82479_), (float)((float)position.f_82480_), (float)((float)position.f_82481_)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(entitypatch.getModelMatrix(1.0f))));
            Vec3 weaponEdge = OpenMatrix4f.transform((OpenMatrix4f)modelTransform, (Vec3)new Vec3f(0.8f, 0.0f, -2.4f).toDoubleVector());
            Level level = ((LivingEntity)entitypatch.getOriginal()).f_19853_;
            Vec3 floorPos = ReuseableEvents.getfloor(entitypatch, self, new Vec3f(0.8f, 0.0f, -2.4f), Armatures.BIPED.rootJoint);
            BlockState blockState = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(floorPos));
            if (entitypatch instanceof PlayerPatch) {
                ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_6269_((Player)entitypatch.getOriginal(), entitypatch.getOriginal(), blockState.m_60713_(Blocks.f_49990_) ? SoundEvents.f_11917_ : EpicFightSounds.GROUND_SLAM, SoundSource.PLAYERS, 1.5f, 1.5f - (new Random().nextFloat() - 0.5f) * 0.2f);
            }
            weaponEdge = new Vec3(weaponEdge.f_82479_, floorPos.f_82480_, weaponEdge.f_82481_);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123810_, weaponEdge.f_82479_, (double)((int)weaponEdge.f_82480_), weaponEdge.f_82481_, 0.0, 0.0, 0.0);
            ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_7106_((ParticleOptions)WOMParticles.WOM_GROUND_SLAM.get(), weaponEdge.f_82479_, (double)((int)floorPos.f_82480_ + 1), weaponEdge.f_82481_, 0.7, 35.0, 0.7);
            LevelUtil.circleSlamFracture((LivingEntity)((LivingEntity)entitypatch.getOriginal()), (Level)level, (Vec3)weaponEdge, (double)1.2f, (boolean)true, (boolean)false);
        };

        private ReuseableEvents() {
        }

        public static Vec3 getfloor(LivingEntityPatch<?> entitypatch, StaticAnimation self, Vec3f WeaponOffset, Joint joint) {
            OpenMatrix4f transformMatrix = entitypatch.getArmature().getBindedTransformFor(entitypatch.getArmature().getPose(1.0f), joint);
            transformMatrix.translate(WeaponOffset);
            OpenMatrix4f CORRECTION = new OpenMatrix4f().rotate(-((float)Math.toRadians(((LivingEntity)entitypatch.getOriginal()).f_19859_ + 180.0f)), new Vec3f(0.0f, 1.0f, 0.0f));
            OpenMatrix4f.mul((OpenMatrix4f)CORRECTION, (OpenMatrix4f)transformMatrix, (OpenMatrix4f)transformMatrix);
            float dpx = transformMatrix.m30 + (float)((LivingEntity)entitypatch.getOriginal()).m_20185_();
            float dpy = transformMatrix.m31 + (float)((LivingEntity)entitypatch.getOriginal()).m_20186_();
            float dpz = transformMatrix.m32 + (float)((LivingEntity)entitypatch.getOriginal()).m_20189_();
            BlockState block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)dpy, (double)dpz)));
            while ((block.m_60734_() instanceof BushBlock || block.m_60795_()) && !block.m_60713_(Blocks.f_50626_)) {
                block = ((LivingEntity)entitypatch.getOriginal()).f_19853_.m_8055_(new BlockPos(new Vec3((double)dpx, (double)(dpy -= 1.0f), (double)dpz)));
            }
            return new Vec3((double)dpx, (double)dpy, (double)dpz);
        }
    }
}

