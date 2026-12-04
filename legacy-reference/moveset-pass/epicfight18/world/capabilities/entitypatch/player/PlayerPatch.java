/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.entity.living.LivingFallEvent
 *  yesman.epicfight.api.animation.LivingMotion
 *  yesman.epicfight.api.animation.LivingMotions
 *  yesman.epicfight.api.animation.types.ActionAnimation
 *  yesman.epicfight.api.animation.types.StaticAnimation
 *  yesman.epicfight.api.client.animation.ClientAnimator
 *  yesman.epicfight.api.utils.AttackResult
 *  yesman.epicfight.api.utils.math.OpenMatrix4f
 *  yesman.epicfight.gameasset.Animations
 *  yesman.epicfight.gameasset.EpicFightSkills
 *  yesman.epicfight.skill.ChargeableSkill
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.SkillCategory
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.world.capabilities.EpicFightCapabilities
 *  yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch$1
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch$PlayerMode
 *  yesman.epicfight.world.capabilities.item.CapabilityItem
 *  yesman.epicfight.world.capabilities.skill.CapabilitySkill
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.damagesource.StunType
 *  yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes
 *  yesman.epicfight.world.entity.eventlistener.AttackSpeedModifyEvent
 *  yesman.epicfight.world.entity.eventlistener.FallEvent
 *  yesman.epicfight.world.entity.eventlistener.ModifyBaseDamageEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEvent
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 *  yesman.epicfight.world.gamerule.EpicFightGamerules
 */
package yesman.epicfight.world.capabilities.entitypatch.player;

import java.util.Collection;
import java.util.UUID;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.types.ActionAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.client.animation.ClientAnimator;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.skill.ChargeableSkill;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillCategory;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.skill.CapabilitySkill;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.entity.ai.attribute.EpicFightAttributes;
import yesman.epicfight.world.entity.eventlistener.AttackSpeedModifyEvent;
import yesman.epicfight.world.entity.eventlistener.FallEvent;
import yesman.epicfight.world.entity.eventlistener.ModifyBaseDamageEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEvent;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;
import yesman.epicfight.world.gamerule.EpicFightGamerules;

public abstract class PlayerPatch<T extends Player>
extends LivingEntityPatch<T> {
    private static final UUID ACTION_EVENT_UUID = UUID.fromString("e6beeac4-77d2-11eb-9439-0242ac130002");
    public static final EntityDataAccessor<Float> STAMINA = new EntityDataAccessor(253, EntityDataSerializers.f_135029_);
    protected float modelYRot;
    protected PlayerEventListener eventListeners;
    protected int tickSinceLastAction;
    protected PlayerMode playerMode = PlayerMode.MINING;
    protected double xo;
    protected double yo;
    protected double zo;
    protected int lastChargingTick;
    protected int chargingAmount;
    protected ChargeableSkill chargingSkill;

    public PlayerPatch() {
        this.eventListeners = new PlayerEventListener(this);
    }

    public void onConstructed(T entityIn) {
        super.onConstructed(entityIn);
        entityIn.m_20088_().m_135372_(STAMINA, (Object)Float.valueOf(0.0f));
    }

    public void onJoinWorld(T entityIn, EntityJoinWorldEvent event) {
        super.onJoinWorld(entityIn, event);
        CapabilitySkill skillCapability = this.getSkillCapability();
        skillCapability.skillContainers[SkillSlots.BASIC_ATTACK.universalOrdinal()].setSkill(EpicFightSkills.BASIC_ATTACK);
        skillCapability.skillContainers[SkillSlots.AIR_ATTACK.universalOrdinal()].setSkill(EpicFightSkills.AIR_ATTACK);
        skillCapability.skillContainers[SkillSlots.KNOCKDOWN_WAKEUP.universalOrdinal()].setSkill(EpicFightSkills.KNOCKDOWN_WAKEUP);
        this.tickSinceLastAction = 0;
        this.eventListeners.addEventListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, ACTION_EVENT_UUID, playerEvent -> this.resetActionTick());
    }

    protected void initAttributes() {
        super.initAttributes();
        ((Player)this.original).m_21051_((Attribute)EpicFightAttributes.MAX_STAMINA.get()).m_22100_(15.0);
        ((Player)this.original).m_21051_((Attribute)EpicFightAttributes.STAMINA_REGEN.get()).m_22100_(1.0);
        ((Player)this.original).m_21051_((Attribute)EpicFightAttributes.OFFHAND_IMPACT.get()).m_22100_(0.5);
    }

    public void initAnimator(ClientAnimator clientAnimator) {
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.IDLE, Animations.BIPED_IDLE);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.WALK, Animations.BIPED_WALK);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.RUN, Animations.BIPED_RUN);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SNEAK, Animations.BIPED_SNEAK);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SWIM, Animations.BIPED_SWIM);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.FLOAT, Animations.BIPED_FLOAT);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.KNEEL, Animations.BIPED_KNEEL);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.FALL, Animations.BIPED_FALL);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.MOUNT, Animations.BIPED_MOUNT);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SIT, Animations.BIPED_SIT);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.FLY, Animations.BIPED_FLYING);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.DEATH, Animations.BIPED_DEATH);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.JUMP, Animations.BIPED_JUMP);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.CLIMB, Animations.BIPED_CLIMBING);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SLEEP, Animations.BIPED_SLEEPING);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.CREATIVE_FLY, Animations.BIPED_CREATIVE_FLYING);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.CREATIVE_IDLE, Animations.BIPED_CREATIVE_IDLE);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.DIGGING, Animations.BIPED_DIG);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.AIM, Animations.BIPED_BOW_AIM);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SHOT, Animations.BIPED_BOW_SHOT);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.DRINK, Animations.BIPED_DRINK);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.EAT, Animations.BIPED_EAT);
        clientAnimator.addLivingAnimation((LivingMotion)LivingMotions.SPECTATE, Animations.BIPED_SPYGLASS_USE);
        clientAnimator.setCurrentMotionsAsDefault();
    }

    public void copySkillsFrom(PlayerPatch<?> old) {
        CapabilitySkill oldSkill = old.getSkillCapability();
        CapabilitySkill newSkill = this.getSkillCapability();
        int i = 0;
        for (SkillContainer container : newSkill.skillContainers) {
            container.setExecuter(this);
            Skill oldone = oldSkill.skillContainers[i].getSkill();
            if (oldone != null && oldone.getCategory().shouldSynchronize()) {
                container.setSkill(oldSkill.skillContainers[i].getSkill());
            }
            ++i;
        }
        for (SkillCategory skillCategory : SkillCategory.ENUM_MANAGER.universalValues()) {
            if (!oldSkill.hasCategory(skillCategory)) continue;
            for (Skill learnedSkill : oldSkill.getLearnedSkills(skillCategory)) {
                newSkill.addLearnedSkill(learnedSkill);
            }
        }
    }

    public void changeModelYRot(float degree) {
        this.modelYRot = degree;
    }

    public OpenMatrix4f getModelMatrix(float partialTicks) {
        OpenMatrix4f mat = super.getModelMatrix(partialTicks);
        return mat.scale(0.9375f, 0.9375f, 0.9375f);
    }

    public void serverTick(LivingEvent.LivingUpdateEvent event) {
        super.serverTick(event);
        if (this.state.canBasicAttack()) {
            ++this.tickSinceLastAction;
        }
        float stamina = this.getStamina();
        float maxStamina = this.getMaxStamina();
        float staminaRegen = (float)((Player)this.original).m_21133_((Attribute)EpicFightAttributes.STAMINA_REGEN.get());
        int regenStandbyTime = 900 / (int)(30.0f * staminaRegen);
        if (stamina < maxStamina && this.tickSinceLastAction > regenStandbyTime) {
            float staminaFactor = 1.0f + (float)Math.pow(stamina / (maxStamina - stamina * 0.5f), 2.0);
            this.setStamina(stamina + maxStamina * 0.01f * staminaFactor * staminaRegen);
        }
        if (maxStamina < stamina) {
            this.setStamina(maxStamina);
        }
        this.xo = ((Player)this.original).m_20185_();
        this.yo = ((Player)this.original).m_20186_();
        this.zo = ((Player)this.original).m_20189_();
    }

    public void tick(LivingEvent.LivingUpdateEvent event) {
        if (((Player)this.original).m_20202_() == null) {
            for (SkillContainer container : this.getSkillCapability().skillContainers) {
                if (container == null) continue;
                container.update();
            }
        }
        super.tick(event);
    }

    public SkillContainer getSkill(Skill skill) {
        if (skill == null) {
            return null;
        }
        return this.getSkillCapability().getSkillContainer(skill);
    }

    public SkillContainer getSkill(SkillSlot slot) {
        return this.getSkill(slot.universalOrdinal());
    }

    public SkillContainer getSkill(int slotIndex) {
        return this.getSkillCapability().skillContainers[slotIndex];
    }

    public CapabilitySkill getSkillCapability() {
        return (CapabilitySkill)((Player)this.original).getCapability(EpicFightCapabilities.CAPABILITY_SKILL).orElse((Object)CapabilitySkill.EMPTY);
    }

    public PlayerEventListener getEventListener() {
        return this.eventListeners;
    }

    public float getModifiedBaseDamage(float baseDamage) {
        ModifyBaseDamageEvent event = new ModifyBaseDamageEvent(this, baseDamage);
        this.getEventListener().triggerEvents(PlayerEventListener.EventType.MODIFY_DAMAGE_EVENT, (PlayerEvent)event);
        return event.getDamage();
    }

    public float getAttackSpeed(InteractionHand hand) {
        float baseSpeed = hand == InteractionHand.MAIN_HAND ? (float)((Player)this.original).m_21133_(Attributes.f_22283_) : (float)(this.isOffhandItemValid() ? ((Player)this.original).m_21133_((Attribute)EpicFightAttributes.OFFHAND_ATTACK_SPEED.get()) : ((Player)this.original).m_21172_(Attributes.f_22283_));
        return this.getModifiedAttackSpeed(this.getAdvancedHoldingItemCapability(hand), baseSpeed);
    }

    public float getModifiedAttackSpeed(CapabilityItem itemCapability, float baseSpeed) {
        AttackSpeedModifyEvent event = new AttackSpeedModifyEvent(this, itemCapability, baseSpeed);
        this.eventListeners.triggerEvents(PlayerEventListener.EventType.MODIFY_ATTACK_SPEED_EVENT, (PlayerEvent)event);
        float weight = this.getWeight();
        if (weight > 40.0f) {
            float attenuation = (float)Mth.m_14045_((int)((Player)this.getOriginal()).f_19853_.m_46469_().m_46215_(EpicFightGamerules.WEIGHT_PENALTY), (int)0, (int)100) / 100.0f;
            return event.getAttackSpeed() + -0.1f * (weight / 40.0f) * (Math.max(event.getAttackSpeed() - 0.8f, 0.0f) * 1.5f) * attenuation;
        }
        return event.getAttackSpeed();
    }

    public double getWeaponAttribute(Attribute attribute, ItemStack itemstack) {
        AttributeInstance attrInstance = new AttributeInstance(attribute, ai -> {});
        Collection itemModifiers = itemstack.m_41638_(EquipmentSlot.MAINHAND).get((Object)attribute);
        double baseValue = ((Player)this.original).m_21051_(attribute) == null ? attribute.m_22082_() : ((Player)this.original).m_21051_(attribute).m_22115_();
        attrInstance.m_22100_(baseValue);
        for (AttributeModifier modifier : ((Player)this.original).m_21051_(attribute).m_22122_()) {
            if (itemModifiers.contains(modifier)) continue;
            attrInstance.m_22118_(modifier);
        }
        for (AttributeModifier modifier : itemModifiers) {
            if (attrInstance.m_22109_(modifier)) continue;
            attrInstance.m_22118_(modifier);
        }
        CapabilityItem itemCapability = EpicFightCapabilities.getItemStackCapabilityOr((ItemStack)itemstack, null);
        if (itemCapability != null) {
            for (AttributeModifier modifier : itemCapability.getAttributeModifiers(EquipmentSlot.MAINHAND, (LivingEntityPatch)this).get((Object)attribute)) {
                if (attrInstance.m_22109_(modifier)) continue;
                attrInstance.m_22118_(modifier);
            }
        }
        return attrInstance.m_22135_();
    }

    public AttackResult attack(EpicFightDamageSource damageSource, Entity target, InteractionHand hand) {
        float fallDist = ((Player)this.original).f_19789_;
        boolean isOnGround = ((Player)this.original).f_19861_;
        boolean shouldSwap = hand == InteractionHand.OFF_HAND;
        this.epicFightDamageSource = damageSource;
        ((Player)this.original).f_20922_ = Integer.MAX_VALUE;
        ((Player)this.original).f_19789_ = 0.0f;
        ((Player)this.original).f_19861_ = false;
        this.setOffhandDamage(shouldSwap);
        ((Player)this.original).m_5706_(target);
        this.recoverMainhandDamage(shouldSwap);
        this.epicFightDamageSource = null;
        ((Player)this.original).f_19789_ = fallDist;
        ((Player)this.original).f_19861_ = isOnGround;
        return super.attack(damageSource, target, hand);
    }

    public EpicFightDamageSource getDamageSource(StaticAnimation animation, InteractionHand hand) {
        EpicFightDamageSource damagesource = EpicFightDamageSource.commonEntityDamageSource((String)"player", (LivingEntity)((LivingEntity)this.original), (StaticAnimation)animation);
        damagesource.setImpact(this.getImpact(hand));
        damagesource.setArmorNegation(this.getArmorNegation(hand));
        damagesource.setHurtItem(((Player)this.getOriginal()).m_21120_(hand));
        return damagesource;
    }

    public void cancelAnyAction() {
        super.cancelAnyAction();
        this.resetSkillCharging();
    }

    public float getMaxStamina() {
        AttributeInstance maxStamina = ((Player)this.original).m_21051_((Attribute)EpicFightAttributes.MAX_STAMINA.get());
        return (float)(maxStamina == null ? 0.0 : maxStamina.m_22135_());
    }

    public float getStamina() {
        return this.getMaxStamina() == 0.0f ? 0.0f : ((Float)((Player)this.original).m_20088_().m_135370_(STAMINA)).floatValue();
    }

    public float getModifiedStaminaConsume(float amount) {
        float attenuation = (float)Mth.m_14045_((int)((Player)this.original).f_19853_.m_46469_().m_46215_(EpicFightGamerules.WEIGHT_PENALTY), (int)0, (int)100) / 100.0f;
        float weight = this.getWeight();
        return ((weight / 40.0f - 1.0f) * attenuation + 1.0f) * amount;
    }

    public void setStamina(float value) {
        float f1 = Math.max(Math.min(value, this.getMaxStamina()), 0.0f);
        ((Player)this.original).m_20088_().m_135381_(STAMINA, (Object)Float.valueOf(f1));
    }

    public abstract boolean consumeStamina(float var1);

    public void consumeStaminaAlways(float amount) {
        float currentStamina = this.getStamina();
        this.setStamina(currentStamina - amount);
        this.resetActionTick();
    }

    public boolean hasStamina(float amount) {
        return this.getStamina() > amount;
    }

    public void resetActionTick() {
        this.tickSinceLastAction = 0;
    }

    public int getTickSinceLastAction() {
        return this.tickSinceLastAction;
    }

    public void startSkillCharging(ChargeableSkill chargingSkill) {
        chargingSkill.startCharging(this);
        this.lastChargingTick = ((Player)this.original).f_19797_;
        this.chargingSkill = chargingSkill;
    }

    public void resetSkillCharging() {
        if (this.chargingSkill != null) {
            this.chargingAmount = 0;
            this.chargingSkill.resetCharging(this);
            this.chargingSkill = null;
        }
    }

    public boolean isChargingSkill() {
        return this.chargingSkill != null;
    }

    public boolean isChargingSkill(Skill chargingSkill) {
        return this.chargingSkill == chargingSkill;
    }

    public int getLastChargingTick() {
        return this.lastChargingTick;
    }

    public void setChargingAmount(int amount) {
        this.chargingAmount = this.isChargingSkill() ? Math.min(amount, this.getChargingSkill().getMaxChargingTicks()) : 0;
    }

    public int getChargingAmount() {
        return this.chargingAmount;
    }

    public float getSkillChargingTicks(float partialTicks) {
        return this.isChargingSkill() ? (float)(((Player)this.original).f_19797_ - this.getLastChargingTick()) - 1.0f + partialTicks : 0.0f;
    }

    public int getSkillChargingTicks() {
        return this.isChargingSkill() ? Math.min(((Player)this.original).f_19797_ - this.getLastChargingTick(), this.chargingSkill.getMaxChargingTicks()) : 0;
    }

    public int getAccumulatedChargeAmount() {
        return this.getChargingSkill() != null ? this.getChargingSkill().getChargingAmount(this) : 0;
    }

    public ChargeableSkill getChargingSkill() {
        return this.chargingSkill;
    }

    public boolean isUnstable() {
        return ((Player)this.original).m_21255_() || this.currentLivingMotion == LivingMotions.FALL;
    }

    public boolean shouldMoveOnCurrentSide(ActionAnimation actionAnimation) {
        return this.isLogicalClient();
    }

    public void openSkillBook(ItemStack itemstack, InteractionHand hand) {
    }

    public void onFall(LivingFallEvent event) {
        FallEvent fallEvent = new FallEvent(this, event);
        this.getEventListener().triggerEvents(PlayerEventListener.EventType.FALL_EVENT, (PlayerEvent)fallEvent);
        this.setAirborneState(false);
    }

    public void toggleMode() {
        switch (1.$SwitchMap$yesman$epicfight$world$capabilities$entitypatch$player$PlayerPatch$PlayerMode[this.playerMode.ordinal()]) {
            case 1: {
                this.toBattleMode(true);
                break;
            }
            case 2: {
                this.toMiningMode(true);
            }
        }
    }

    public void toMode(PlayerMode playerMode, boolean synchronize) {
        switch (1.$SwitchMap$yesman$epicfight$world$capabilities$entitypatch$player$PlayerPatch$PlayerMode[playerMode.ordinal()]) {
            case 1: {
                this.toMiningMode(synchronize);
                break;
            }
            case 2: {
                this.toBattleMode(synchronize);
            }
        }
    }

    public PlayerMode getPlayerMode() {
        return this.playerMode;
    }

    public void toMiningMode(boolean synchronize) {
        this.playerMode = PlayerMode.MINING;
    }

    public void toBattleMode(boolean synchronize) {
        this.playerMode = PlayerMode.BATTLE;
    }

    public boolean isBattleMode() {
        return this.playerMode == PlayerMode.BATTLE;
    }

    public double getXOld() {
        return this.xo;
    }

    public double getYOld() {
        return this.yo;
    }

    public double getZOld() {
        return this.zo;
    }

    public StaticAnimation getHitAnimation(StunType stunType) {
        if (((Player)this.original).m_20202_() != null) {
            return Animations.BIPED_HIT_ON_MOUNT;
        }
        switch (1.$SwitchMap$yesman$epicfight$world$damagesource$StunType[stunType.ordinal()]) {
            case 1: {
                return Animations.BIPED_HIT_LONG;
            }
            case 2: {
                return Animations.BIPED_HIT_SHORT;
            }
            case 3: {
                return Animations.BIPED_HIT_SHORT;
            }
            case 4: {
                return Animations.BIPED_KNOCKDOWN;
            }
            case 5: {
                return Animations.BIPED_COMMON_NEUTRALIZED;
            }
            case 6: {
                return Animations.BIPED_LANDING;
            }
            case 7: {
                return null;
            }
        }
        return null;
    }
}
