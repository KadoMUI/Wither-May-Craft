/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  yesman.epicfight.api.animation.LivingMotion
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.utils.AttackResult
 *  yesman.epicfight.network.EpicFightNetworkManager
 *  yesman.epicfight.network.server.SPAddLearnedSkill
 *  yesman.epicfight.network.server.SPAddOrRemoveSkillData
 *  yesman.epicfight.network.server.SPAddOrRemoveSkillData$AddRemove
 *  yesman.epicfight.network.server.SPChangeLivingMotion
 *  yesman.epicfight.network.server.SPChangeSkill
 *  yesman.epicfight.network.server.SPChangeSkill$State
 *  yesman.epicfight.network.server.SPModifyPlayerData
 *  yesman.epicfight.network.server.SPPlayAnimation
 *  yesman.epicfight.network.server.SPSkillExecutionFeedback
 *  yesman.epicfight.skill.ChargeableSkill
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.SkillCategory
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillDataManager$SkillDataKey
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch$AnimationPacketProvider
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch$PlayerMode
 *  yesman.epicfight.world.capabilities.item.CapabilityItem
 *  yesman.epicfight.world.capabilities.skill.CapabilitySkill
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes
 *  yesman.epicfight.world.entity.eventlistener.DodgeSuccessEvent
 *  yesman.epicfight.world.entity.eventlistener.HurtEvent$Pre
 *  yesman.epicfight.world.entity.eventlistener.PlayerEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 *  yesman.epicfight.world.entity.eventlistener.SetTargetEvent
 */
package yesman.epicfight.world.capabilities.entitypatch.player;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.network.EpicFightNetworkManager;
import yesman.epicfight.network.server.SPAddLearnedSkill;
import yesman.epicfight.network.server.SPAddOrRemoveSkillData;
import yesman.epicfight.network.server.SPChangeLivingMotion;
import yesman.epicfight.network.server.SPChangeSkill;
import yesman.epicfight.network.server.SPModifyPlayerData;
import yesman.epicfight.network.server.SPPlayAnimation;
import yesman.epicfight.network.server.SPSkillExecutionFeedback;
import yesman.epicfight.skill.ChargeableSkill;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillCategory;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataManager;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.skill.CapabilitySkill;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
import yesman.epicfight.world.entity.eventlistener.DodgeSuccessEvent;
import yesman.epicfight.world.entity.eventlistener.HurtEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;
import yesman.epicfight.world.entity.eventlistener.SetTargetEvent;

public class ServerPlayerPatch
extends PlayerPatch<ServerPlayer> {
    private LivingEntity attackTarget;
    private boolean updatedMotionCurrentTick;

    @Override
    public void onJoinWorld(ServerPlayer player, EntityJoinWorldEvent event) {
        super.onJoinWorld(player, event);
        CapabilitySkill skillCapability = this.getSkillCapability();
        for (SkillContainer skill2 : skillCapability.skillContainers) {
            if (skill2.getSkill() == null || !skill2.getSkill().getCategory().shouldSynchronize()) continue;
            EpicFightNetworkManager.sendToPlayer((Object)new SPChangeSkill(skill2.getSlot(), skill2.getSkill().toString(), SPChangeSkill.State.ENABLE), (ServerPlayer)((ServerPlayer)this.original));
        }
        ArrayList learnedSkill = Lists.newArrayList();
        for (SkillCategory category : SkillCategory.ENUM_MANAGER.universalValues()) {
            if (!skillCapability.hasCategory(category)) continue;
            learnedSkill.addAll(Lists.newArrayList(skillCapability.getLearnedSkills(category).stream().map(skill -> skill.toString()).iterator()));
        }
        EpicFightNetworkManager.sendToPlayer((Object)new SPAddLearnedSkill(learnedSkill.toArray(new String[0])), (ServerPlayer)((ServerPlayer)this.original));
        EpicFightNetworkManager.sendToPlayer((Object)new SPModifyPlayerData(((ServerPlayer)this.getOriginal()).m_142049_(), this.playerMode), (ServerPlayer)((ServerPlayer)this.original));
    }

    public void onStartTracking(ServerPlayer trackingPlayer) {
        SPChangeLivingMotion msg = new SPChangeLivingMotion(((ServerPlayer)this.getOriginal()).m_142049_());
        msg.putEntries(this.getAnimator().getLivingAnimationEntrySet());
        for (SkillContainer container : this.getSkillCapability().skillContainers) {
            for (SkillDataManager.SkillDataKey key : container.getDataManager().keySet()) {
                if (!key.shouldSyncAllClients()) continue;
                EpicFightNetworkManager.sendToPlayer((Object)new SPAddOrRemoveSkillData(key, container.getSlot().universalOrdinal(), container.getDataManager().getDataValue(key), SPAddOrRemoveSkillData.AddRemove.ADD, ((ServerPlayer)this.original).m_142049_()), (ServerPlayer)trackingPlayer);
            }
        }
        EpicFightNetworkManager.sendToPlayer((Object)msg, (ServerPlayer)trackingPlayer);
        EpicFightNetworkManager.sendToPlayer((Object)new SPModifyPlayerData(((ServerPlayer)this.getOriginal()).m_142049_(), this.playerMode), (ServerPlayer)trackingPlayer);
    }

    public void gatherDamageDealt(EpicFightDamageSource source, float amount) {
        if (source.isBasicAttack()) {
            float value;
            SkillContainer container = this.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE);
            ItemStack mainHandItem = ((ServerPlayer)this.getOriginal()).m_21205_();
            if (!container.isFull() && !container.isActivated() && container.hasSkill(EpicFightCapabilities.getItemStackCapability((ItemStack)mainHandItem).getInnateSkill((PlayerPatch)this, mainHandItem)) && (value = container.getResource() + amount) > 0.0f) {
                this.getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill().setConsumptionSynchronize(this, value);
            }
        }
    }

    @Override
    public void tick(LivingEvent.LivingUpdateEvent event) {
        super.tick(event);
        this.updatedMotionCurrentTick = false;
    }

    public void updateMotion(boolean considerInaction) {
    }

    public void updateHeldItem(CapabilityItem fromCap, CapabilityItem toCap, ItemStack from, ItemStack to, InteractionHand hand) {
        if (this.isChargingSkill()) {
            Skill skill = this.chargingSkill.asSkill();
            skill.cancelOnServer(this, null);
            this.resetSkillCharging();
            EpicFightNetworkManager.sendToPlayer((Object)SPSkillExecutionFeedback.expired((int)this.getSkill(skill).getSlotId()), (ServerPlayer)((ServerPlayer)this.original));
        }
        CapabilityItem mainHandCap = hand == InteractionHand.MAIN_HAND ? toCap : this.getHoldingItemCapability(InteractionHand.MAIN_HAND);
        mainHandCap.changeWeaponInnateSkill((PlayerPatch)this, hand == InteractionHand.MAIN_HAND ? to : ((ServerPlayer)this.original).m_21205_());
        if (hand == InteractionHand.OFF_HAND) {
            Multimap modifiers;
            if (!from.m_41619_()) {
                modifiers = from.m_41638_(EquipmentSlot.MAINHAND);
                modifiers.get((Object)Attributes.f_22283_).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ATTACK_SPEED.get())).m_22130_(arg_0));
            }
            if (!fromCap.isEmpty()) {
                modifiers = fromCap.getAllAttributeModifiers(EquipmentSlot.MAINHAND);
                modifiers.get((Object)((Attribute)EpicFightAttributes.ARMOR_NEGATION.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ARMOR_NEGATION.get())).m_22130_(arg_0));
                modifiers.get((Object)((Attribute)EpicFightAttributes.IMPACT.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_IMPACT.get())).m_22130_(arg_0));
                modifiers.get((Object)((Attribute)EpicFightAttributes.MAX_STRIKES.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_MAX_STRIKES.get())).m_22130_(arg_0));
                modifiers.get((Object)Attributes.f_22283_).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ATTACK_SPEED.get())).m_22130_(arg_0));
            }
            if (!to.m_41619_()) {
                modifiers = to.m_41638_(EquipmentSlot.MAINHAND);
                modifiers.get((Object)Attributes.f_22283_).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ATTACK_SPEED.get())).m_22118_(arg_0));
            }
            if (!toCap.isEmpty()) {
                modifiers = toCap.getAttributeModifiers(EquipmentSlot.MAINHAND, (LivingEntityPatch)this);
                modifiers.get((Object)((Attribute)EpicFightAttributes.ARMOR_NEGATION.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ARMOR_NEGATION.get())).m_22118_(arg_0));
                modifiers.get((Object)((Attribute)EpicFightAttributes.IMPACT.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_IMPACT.get())).m_22118_(arg_0));
                modifiers.get((Object)((Attribute)EpicFightAttributes.MAX_STRIKES.get())).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_MAX_STRIKES.get())).m_22118_(arg_0));
                modifiers.get((Object)Attributes.f_22283_).forEach(arg_0 -> ((AttributeInstance)((ServerPlayer)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_ATTACK_SPEED.get())).m_22118_(arg_0));
            }
        }
        this.modifyLivingMotionByCurrentItem();
        super.updateHeldItem(fromCap, toCap, from, to, hand);
    }

    public void modifyLivingMotionByCurrentItem() {
        if (this.updatedMotionCurrentTick) {
            return;
        }
        this.getAnimator().resetLivingAnimations();
        CapabilityItem mainhandCap = this.getHoldingItemCapability(InteractionHand.MAIN_HAND);
        CapabilityItem offhandCap = this.getAdvancedHoldingItemCapability(InteractionHand.OFF_HAND);
        HashMap motionModifier = Maps.newHashMap();
        offhandCap.getLivingMotionModifier((LivingEntityPatch)this, InteractionHand.OFF_HAND).forEach(motionModifier::put);
        mainhandCap.getLivingMotionModifier((LivingEntityPatch)this, InteractionHand.MAIN_HAND).forEach(motionModifier::put);
        for (Map.Entry entry : motionModifier.entrySet()) {
            this.getAnimator().addLivingAnimation((LivingMotion)entry.getKey(), (StaticAnimation)entry.getValue());
        }
        SPChangeLivingMotion msg = new SPChangeLivingMotion(((ServerPlayer)this.original).m_142049_());
        msg.putEntries(this.getAnimator().getLivingAnimationEntrySet());
        EpicFightNetworkManager.sendToAllPlayerTrackingThisEntityWithSelf((Object)msg, (ServerPlayer)((ServerPlayer)this.original));
        this.updatedMotionCurrentTick = true;
    }

    public void playAnimationSynchronized(StaticAnimation animation, float convertTimeModifier, LivingEntityPatch.AnimationPacketProvider packetProvider) {
        super.playAnimationSynchronized(animation, convertTimeModifier, packetProvider);
        EpicFightNetworkManager.sendToPlayer((Object)packetProvider.get(animation, convertTimeModifier, (LivingEntityPatch)this), (ServerPlayer)((ServerPlayer)this.original));
    }

    public void reserveAnimation(StaticAnimation animation) {
        super.reserveAnimation(animation);
        EpicFightNetworkManager.sendToPlayer((Object)new SPPlayAnimation(animation, ((ServerPlayer)this.original).m_142049_(), 0.0f), (ServerPlayer)((ServerPlayer)this.original));
    }

    @Override
    public void changeModelYRot(float amount) {
        super.changeModelYRot(amount);
        EpicFightNetworkManager.sendToAllPlayerTrackingThisEntityWithSelf((Object)new SPModifyPlayerData(((ServerPlayer)this.original).m_142049_(), this.modelYRot), (ServerPlayer)((ServerPlayer)this.original));
    }

    @Override
    public boolean consumeStamina(float amount) {
        float currentStamina = this.getStamina();
        if (currentStamina < amount) {
            return false;
        }
        this.setStamina(currentStamina - amount);
        this.resetActionTick();
        return true;
    }

    public AttackResult tryHurt(DamageSource damageSource, float amount) {
        HurtEvent.Pre hurtEvent = new HurtEvent.Pre(this, damageSource, amount);
        if (this.getEventListener().triggerEvents(PlayerEventListener.EventType.HURT_EVENT_PRE, (PlayerEvent)hurtEvent)) {
            return new AttackResult(hurtEvent.getResult(), hurtEvent.getAmount());
        }
        return super.tryHurt(damageSource, amount);
    }

    public void onDodgeSuccess(DamageSource damageSource) {
        super.onDodgeSuccess(damageSource);
        DodgeSuccessEvent dodgeSuccessEvent = new DodgeSuccessEvent(this, damageSource);
        this.getEventListener().triggerEvents(PlayerEventListener.EventType.DODGE_SUCCESS_EVENT, (PlayerEvent)dodgeSuccessEvent);
    }

    @Override
    public void toMiningMode(boolean synchronize) {
        super.toMiningMode(synchronize);
        if (synchronize) {
            EpicFightNetworkManager.sendToAllPlayerTrackingThisEntityWithSelf((Object)new SPModifyPlayerData(((ServerPlayer)this.original).m_142049_(), PlayerPatch.PlayerMode.MINING), (ServerPlayer)((ServerPlayer)this.original));
        }
    }

    @Override
    public void toBattleMode(boolean synchronize) {
        super.toBattleMode(synchronize);
        if (synchronize) {
            EpicFightNetworkManager.sendToAllPlayerTrackingThisEntityWithSelf((Object)new SPModifyPlayerData(((ServerPlayer)this.original).m_142049_(), PlayerPatch.PlayerMode.BATTLE), (ServerPlayer)((ServerPlayer)this.original));
        }
    }

    public boolean isTeammate(Entity entityIn) {
        if (entityIn instanceof Player && !((ServerPlayer)this.getOriginal()).f_8924_.m_129799_()) {
            return true;
        }
        return super.isTeammate(entityIn);
    }

    public void setLastAttackSuccess(boolean setter) {
        if (setter) {
            EpicFightNetworkManager.sendToPlayer((Object)new SPModifyPlayerData(((ServerPlayer)this.original).m_142049_(), true), (ServerPlayer)((ServerPlayer)this.original));
        }
        this.isLastAttackSuccess = setter;
    }

    public void setAttackTarget(LivingEntity entity) {
        SetTargetEvent setTargetEvent = new SetTargetEvent(this, entity);
        this.getEventListener().triggerEvents(PlayerEventListener.EventType.SET_TARGET_EVENT, (PlayerEvent)setTargetEvent);
        this.attackTarget = setTargetEvent.getTarget();
    }

    @Override
    public void startSkillCharging(ChargeableSkill chargingSkill) {
        super.startSkillCharging(chargingSkill);
        EpicFightNetworkManager.sendToPlayer((Object)SPSkillExecutionFeedback.chargingBegin((int)this.getSkill((Skill)chargingSkill).getSlotId()), (ServerPlayer)((ServerPlayer)this.getOriginal()));
    }

    public LivingEntity getTarget() {
        return this.attackTarget;
    }

    public void setGrapplingTarget(LivingEntity grapplingTarget) {
        super.setGrapplingTarget(grapplingTarget);
        EpicFightNetworkManager.sendToPlayer((Object)new SPModifyPlayerData(((ServerPlayer)this.original).m_142049_(), (Entity)grapplingTarget), (ServerPlayer)((ServerPlayer)this.original));
    }
}
