/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier$Operation
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  yesman.epicfight.gameasset.EpicFightSkills
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.Skill$Builder
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillDataManager$SkillDataKey
 *  yesman.epicfight.skill.SkillDataManager$ValueType
 *  yesman.epicfight.skill.weaponinnate.WeaponInnateSkill
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.capabilities.item.CapabilityItem
 *  yesman.epicfight.world.damagesource.EpicFightDamageSource
 *  yesman.epicfight.world.damagesource.StunType
 *  yesman.epicfight.world.effect.EpicFightMobEffects
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 */
package reascer.wom.skill.weaponinnate;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import reascer.wom.gameasset.WOMAnimations;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataManager;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.effect.EpicFightMobEffects;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class SoulSnatchSkill
extends WeaponInnateSkill {
    private static final UUID EVENT_UUID = UUID.fromString("b9d719ba-bcb8-11ec-8422-0242ac120002");
    public static final SkillDataManager.SkillDataKey<Boolean> BUFFED = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.BOOLEAN);
    public static final SkillDataManager.SkillDataKey<Boolean> BUFFING = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.BOOLEAN);
    public static final SkillDataManager.SkillDataKey<Boolean> EXPIATION = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.BOOLEAN);
    public static final SkillDataManager.SkillDataKey<Boolean> REDEMPTION = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.BOOLEAN);
    public static final SkillDataManager.SkillDataKey<Integer> TIMER = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.INTEGER);
    public static final SkillDataManager.SkillDataKey<Integer> STRENGHT = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.INTEGER);
    protected Boolean registerdata = true;
    public AttributeModifier stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
    public AttributeModifier stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.0, AttributeModifier.Operation.MULTIPLY_TOTAL);

    public SoulSnatchSkill(Skill.Builder<? extends Skill> builder) {
        super(builder);
    }

    public void onInitiate(SkillContainer container) {
        super.onInitiate(container);
        container.getDataManager().registerData(BUFFED);
        container.getDataManager().registerData(BUFFING);
        container.getDataManager().registerData(STRENGHT);
        container.getDataManager().registerData(EXPIATION);
        container.getDataManager().registerData(REDEMPTION);
        container.getDataManager().registerData(TIMER);
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.HURT_EVENT_POST, EVENT_UUID, event -> {
            if (((Boolean)container.getDataManager().getDataValue(BUFFING)).booleanValue()) {
                ((EpicFightDamageSource)event.getDamageSource()).setStunType(StunType.NONE);
            }
        });
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.DEALT_DAMAGE_EVENT_POST, EVENT_UUID, event -> {
            if (((Boolean)container.getDataManager().getDataValue(BUFFING)).booleanValue() && !((Boolean)container.getDataManager().getDataValue(BUFFED)).booleanValue()) {
                if ((Integer)container.getDataManager().getDataValue(STRENGHT) < 40) {
                    container.getDataManager().setDataSync(STRENGHT, (Object)((Integer)container.getDataManager().getDataValue(STRENGHT) + 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                }
                if (event.getTarget().m_21023_(MobEffects.f_19597_)) {
                    event.getTarget().m_21195_(MobEffects.f_19597_);
                    event.getTarget().m_7292_(new MobEffectInstance(MobEffects.f_19597_, (12 + 4 * EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))) * 20, 0, false, true));
                } else {
                    event.getTarget().m_7292_(new MobEffectInstance(MobEffects.f_19597_, (9 + 3 * EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))) * 20, 0, false, true));
                }
                if (event.getTarget().m_21023_(MobEffects.f_19599_)) {
                    event.getTarget().m_21195_(MobEffects.f_19599_);
                    event.getTarget().m_7292_(new MobEffectInstance(MobEffects.f_19599_, (12 + 4 * EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))) * 20, 0, false, true));
                } else {
                    event.getTarget().m_7292_(new MobEffectInstance(MobEffects.f_19599_, (9 + 3 * EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))) * 20, 0, false, true));
                }
                ((ServerPlayerPatch)event.getPlayerPatch()).setStamina(((ServerPlayerPatch)event.getPlayerPatch()).getStamina() + ((ServerPlayerPatch)event.getPlayerPatch()).getMaxStamina() * 0.05f);
                ((ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal()).m_5634_((float)(1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))));
                ((ServerLevel)((Player)container.getExecuter().getOriginal()).f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, event.getTarget().f_19854_, event.getTarget().f_19855_ + (double)0.2f, event.getTarget().f_19856_, 20, 0.0, 0.0, 0.0, 0.4);
                ((ServerLevel)((Player)container.getExecuter().getOriginal()).f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123760_, event.getTarget().f_19854_, event.getTarget().f_19855_ + (double)0.2f, event.getTarget().f_19856_, 20, 0.0, 0.0, 0.0, 0.4);
                ((ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal()).f_19853_.m_6263_(null, ((Player)container.getExecuter().getOriginal()).m_20185_(), ((Player)container.getExecuter().getOriginal()).m_20186_(), ((Player)container.getExecuter().getOriginal()).m_20189_(), SoundEvents.f_11794_, ((Player)container.getExecuter().getOriginal()).m_5720_(), 2.0f, 0.5f);
            }
            if (((Boolean)container.getDataManager().getDataValue(EXPIATION)).booleanValue()) {
                if (!((Boolean)container.getDataManager().getDataValue(BUFFED)).booleanValue()) {
                    container.getDataManager().setDataSync(BUFFED, (Object)true, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                    container.getDataManager().setDataSync(TIMER, (Object)(100 * (1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                } else {
                    container.getDataManager().setDataSync(TIMER, (Object)((Integer)container.getDataManager().getDataValue(TIMER) - 20), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                }
                if ((Integer)container.getDataManager().getDataValue(STRENGHT) < 40) {
                    container.getDataManager().setDataSync(STRENGHT, (Object)((Integer)container.getDataManager().getDataValue(STRENGHT) + 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                }
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22130_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22130_(this.stolen_attack_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22125_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22125_(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
            if (((Boolean)container.getDataManager().getDataValue(REDEMPTION)).booleanValue()) {
                if (!((Boolean)container.getDataManager().getDataValue(BUFFED)).booleanValue()) {
                    container.getDataManager().setDataSync(BUFFED, (Object)true, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                    container.getDataManager().setDataSync(TIMER, (Object)(100 * (1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                } else if ((Integer)container.getDataManager().getDataValue(STRENGHT) > 1) {
                    container.getDataManager().setDataSync(STRENGHT, (Object)((Integer)container.getDataManager().getDataValue(STRENGHT) - 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                    container.getDataManager().setDataSync(TIMER, (Object)((Integer)container.getDataManager().getDataValue(TIMER) + (3 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal()))) * 20), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                }
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22130_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22130_(this.stolen_attack_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22125_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22125_(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
        });
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.DEALT_DAMAGE_EVENT_PRE, EVENT_UUID, event -> {});
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID, event -> {
            if (event.getAnimation().equals((Object)WOMAnimations.RUINE_PLUNDER) && (Integer)container.getDataManager().getDataValue(STRENGHT) > 0 && !container.getExecuter().isLogicalClient()) {
                container.getDataManager().setDataSync(BUFFED, (Object)true, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                container.getDataManager().setDataSync(BUFFING, (Object)false, (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                container.getDataManager().setDataSync(TIMER, (Object)((Integer)container.getDataManager().getDataValue(TIMER) + 200 * (1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecuter().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22130_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22130_(this.stolen_attack_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22125_(this.stolen_move_speed);
                ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22125_(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
        });
        container.getExecuter().getEventListener().addEventListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID, event -> {
            if (!event.getAnimation().equals((Object)WOMAnimations.RUINE_PLUNDER)) {
                container.getDataManager().setData(BUFFING, (Object)false);
            }
            if (!event.getAnimation().equals((Object)WOMAnimations.RUINE_EXPIATION)) {
                container.getDataManager().setData(EXPIATION, (Object)false);
            }
            if (!event.getAnimation().equals((Object)WOMAnimations.RUINE_REDEMPTION)) {
                container.getDataManager().setData(REDEMPTION, (Object)false);
            }
        });
    }

    public void onRemoved(SkillContainer container) {
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.HURT_EVENT_POST, EVENT_UUID);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.DEALT_DAMAGE_EVENT_POST, EVENT_UUID);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.DEALT_DAMAGE_EVENT_PRE, EVENT_UUID);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID);
        container.getExecuter().getEventListener().removeListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID);
        container.getDataManager().setData(BUFFED, (Object)false);
        container.getDataManager().setData(STRENGHT, (Object)0);
        ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22279_).m_22130_(this.stolen_move_speed);
        ((Player)container.getExecuter().getOriginal()).m_21051_(Attributes.f_22283_).m_22130_(this.stolen_attack_speed);
    }

    public void executeOnServer(ServerPlayerPatch executer, FriendlyByteBuf args) {
        ServerPlayer player = (ServerPlayer)executer.getOriginal();
        if (!player.m_20096_() && !player.m_20069_() && player.f_19789_ < 0.1f && (player.f_19853_.m_46859_(player.m_142538_().m_7495_()) || player.f_19855_ - (double)player.m_142538_().m_123342_() > 0.2)) {
            executer.playAnimationSynchronized(WOMAnimations.RUINE_REDEMPTION, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setDataSync(REDEMPTION, (Object)true, (ServerPlayer)executer.getOriginal());
            if (executer.getSkill((Skill)this).getStack() > 1) {
                this.setStackSynchronize(executer, executer.getSkill((Skill)this).getStack() - 1);
            } else if (executer.getSkill(EpicFightSkills.FORBIDDEN_STRENGTH) != null) {
                executer.consumeStamina(24.0f - executer.getSkill((Skill)this).getResource());
                this.setConsumptionSynchronize(executer, 0.0f);
            } else {
                executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION, (Object)false, (ServerPlayer)executer.getOriginal());
            }
        } else if (((ServerPlayer)executer.getOriginal()).m_20142_()) {
            executer.playAnimationSynchronized(WOMAnimations.RUINE_EXPIATION, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION, (Object)true, (ServerPlayer)executer.getOriginal());
            if (executer.getSkill((Skill)this).getStack() > 1) {
                this.setStackSynchronize(executer, executer.getSkill((Skill)this).getStack() - 1);
            } else if (executer.getSkill(EpicFightSkills.FORBIDDEN_STRENGTH) != null) {
                executer.consumeStamina(24.0f - executer.getSkill((Skill)this).getResource());
                this.setConsumptionSynchronize(executer, 0.0f);
            } else {
                executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION, (Object)false, (ServerPlayer)executer.getOriginal());
            }
        } else if (executer.getSkill((Skill)this).getStack() == 10 || ((ServerPlayer)executer.getOriginal()).m_7500_()) {
            this.setStackSynchronize(executer, 0);
            executer.playAnimationSynchronized(WOMAnimations.RUINE_PLUNDER, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setData(BUFFING, (Object)true);
            executer.getSkill((Skill)this).getDataManager().setData(BUFFED, (Object)false);
            executer.getSkill((Skill)this).getDataManager().setData(STRENGHT, (Object)0);
        }
    }

    public List<Component> getTooltipOnItem(ItemStack itemStack, CapabilityItem cap, PlayerPatch<?> playerCap) {
        List list = super.getTooltipOnItem(itemStack, cap, playerCap);
        this.generateTooltipforPhase(list, itemStack, cap, playerCap, (Map)this.properties.get(0), "Thrust :");
        this.generateTooltipforPhase(list, itemStack, cap, playerCap, (Map)this.properties.get(1), "Rip out :");
        return list;
    }

    public WeaponInnateSkill registerPropertiesToAnimation() {
        return this;
    }

    public void cancelOnServer(ServerPlayerPatch executer, FriendlyByteBuf args) {
        super.cancelOnServer(executer, args);
        executer.getSkill((Skill)this).getDataManager().setData(BUFFED, (Object)false);
        executer.getSkill((Skill)this).getDataManager().setData(STRENGHT, (Object)0);
        ((ServerPlayer)executer.getOriginal()).m_21051_(Attributes.f_22279_).m_22130_(this.stolen_move_speed);
        ((ServerPlayer)executer.getOriginal()).m_21051_(Attributes.f_22283_).m_22130_(this.stolen_attack_speed);
        executer.modifyLivingMotionByCurrentItem();
    }

    public void updateContainer(SkillContainer container) {
        super.updateContainer(container);
        if (((Boolean)container.getDataManager().getDataValue(BUFFING)).booleanValue()) {
            ((Player)container.getExecuter().getOriginal()).m_7292_(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 5, 0, true, false, false));
        }
        if (((Boolean)container.getDataManager().getDataValue(BUFFED)).booleanValue()) {
            if ((Integer)container.getDataManager().getDataValue(TIMER) > 0) {
                if (!container.getExecuter().isLogicalClient()) {
                    ((ServerLevel)((Player)container.getExecuter().getOriginal()).f_19853_).m_8767_((ParticleOptions)ParticleTypes.f_123789_, ((Player)container.getExecuter().getOriginal()).m_20185_() - 0.15, ((Player)container.getExecuter().getOriginal()).m_20186_() + 1.05, ((Player)container.getExecuter().getOriginal()).m_20189_() - 0.15, 4, 0.3, 0.4, 0.3, 0.05);
                    if ((Integer)container.getDataManager().getDataValue(TIMER) % 20 == 0) {
                        ((ServerLevel)((Player)container.getExecuter().getOriginal()).f_19853_).m_8767_((ParticleOptions)((Integer)container.getDataManager().getDataValue(STRENGHT) == 40 ? ParticleTypes.f_123810_ : ParticleTypes.f_123745_), ((Player)container.getExecuter().getOriginal()).m_20185_() - 0.15, ((Player)container.getExecuter().getOriginal()).m_20186_() + 1.05, ((Player)container.getExecuter().getOriginal()).m_20189_() - 0.15, ((Integer)container.getDataManager().getDataValue(STRENGHT)).intValue(), 0.3, 0.4, 0.3, 0.01);
                    }
                    container.getDataManager().setDataSync(TIMER, (Object)((Integer)container.getDataManager().getDataValue(TIMER) - 1), (ServerPlayer)((ServerPlayerPatch)container.getExecuter()).getOriginal());
                }
            } else if (!container.getExecuter().isLogicalClient()) {
                container.getSkill().cancelOnServer((ServerPlayerPatch)container.getExecuter(), null);
            }
        }
        if (container.getStack() == 0 && !container.getExecuter().isLogicalClient()) {
            this.setStackSynchronize((ServerPlayerPatch)container.getExecuter(), 1);
        }
    }
}

