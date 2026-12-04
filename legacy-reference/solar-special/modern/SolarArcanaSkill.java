/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.decoration.ArmorStand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  reascer.wom.gameasset.colliders.WOMWeaponColliders
 *  reascer.wom.skill.WOMSkillDataKeys
 *  reascer.wom.world.entity.mob.LupusRex
 *  yesman.epicfight.api.animation.LivingMotions
 *  yesman.epicfight.client.input.EpicFightKeyMappings
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.SkillBuilder
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillDataKey
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.skill.weaponinnate.WeaponInnateSkill
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 *  yesman.epicfight.world.capabilities.item.CapabilityItem
 *  yesman.epicfight.world.effect.EpicFightMobEffects
 *  yesman.epicfight.world.entity.eventlistener.PlayerEventListener$EventType
 */
package reascer.wom.skill.weaponinnate;

import java.util.List;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import reascer.wom.gameasset.animations.weapons.AnimsSolar;
import reascer.wom.gameasset.colliders.WOMWeaponColliders;
import reascer.wom.skill.WOMSkillDataKeys;
import reascer.wom.world.entity.mob.LupusRex;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.client.input.EpicFightKeyMappings;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillBuilder;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataKey;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.effect.EpicFightMobEffects;
import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;

public class SolarArcanaSkill
extends WeaponInnateSkill {
    private static final UUID EVENT_UUID = UUID.fromString("c7a0ee46-56b3-4008-9fba-d2594b1e2676");

    public SolarArcanaSkill(SkillBuilder<? extends WeaponInnateSkill> builder) {
        super(builder);
    }

    public void onInitiate(SkillContainer container) {
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.MODIFY_DAMAGE_EVENT, EVENT_UUID, event -> {});
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.SERVER_ITEM_USE_EVENT, EVENT_UUID, event -> {
            if (((ServerPlayerPatch)event.getPlayerPatch()).getHoldingItemCapability(InteractionHand.MAIN_HAND).getWeaponCollider() == WOMWeaponColliders.SOLAR) {
                container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CHARGE.get(), (Object)4);
            }
        });
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID, event -> ((ServerPlayerPatch)event.getPlayerPatch()).getSkill((Skill)this).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0));
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID, event -> {});
    }

    public void onRemoved(SkillContainer container) {
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.MODIFY_DAMAGE_EVENT, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.SERVER_ITEM_USE_EVENT, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID);
    }

    public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        this.setStackSynchronize(container, 1);
        if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CHARGE.get()) > 0 || ((Boolean)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HOLDING_RMB.get())).booleanValue()) {
            if (((Boolean)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD.get())).booleanValue()) {
                container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.PARTICLE.get(), (Object)false);
                container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD.get(), (Object)false);
                container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_BRASERO_CREMATORIO, 0.0f);
                container.getServerExecutor().modifyLivingMotionByCurrentItem(false);
            } else {
                container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_BRASERO, 0.0f);
            }
        } else {
            switch ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get())) {
                case 0: {
                    ((Player)container.getExecutor().getOriginal()).m_9236_().m_6263_(null, ((Player)container.getExecutor().getOriginal()).m_20185_(), ((Player)container.getExecutor().getOriginal()).m_20186_(), ((Player)container.getExecutor().getOriginal()).m_20189_(), SoundEvents.f_12031_, ((Player)container.getExecutor().getOriginal()).m_5720_(), 1.0f, 2.0f);
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)-1);
                    break;
                }
                case 1: {
                    if (!((Player)container.getExecutor().getOriginal()).m_21023_((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                        ((Player)container.getExecutor().getOriginal()).m_7292_(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 10, 0, true, false, false));
                    }
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_AUTO_1_POLVORA, 0.0f);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)1);
                    break;
                }
                case 2: {
                    if (!((Player)container.getExecutor().getOriginal()).m_21023_((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                        ((Player)container.getExecutor().getOriginal()).m_7292_(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 10, 0, true, false, false));
                    }
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_AUTO_2_POLVORA, 0.0f);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)2);
                    break;
                }
                case 3: {
                    if (!((Player)container.getExecutor().getOriginal()).m_21023_((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                        ((Player)container.getExecutor().getOriginal()).m_7292_(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 10, 0, true, false, false));
                    }
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_AUTO_3_POLVORA, 0.0f);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)3);
                    break;
                }
                case 4: {
                    if (!((Player)container.getExecutor().getOriginal()).m_21023_((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get())) {
                        ((Player)container.getExecutor().getOriginal()).m_7292_(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 10, 0, true, false, false));
                    }
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_AUTO_4_POLVORA, 0.0f);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)4);
                    break;
                }
                case 5: {
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_BRASERO_OBSCURIDAD, 0.0f);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)5);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HEATING_SPEED.get(), (Object)-3);
                    break;
                }
                case 6: {
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_BRASERO_CREMATORIO, 0.0f);
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.STORED_HEAT_LEVEL.get(), (Object)Float.valueOf(0.0f));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HEATING_SPEED.get(), (Object)2);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HEAT_LEVEL.get(), (Object)Float.valueOf(((Float)container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HEAT_LEVEL.get())).floatValue() + 30.0f));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)0);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)((Integer)container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMER_REFRESH.get())));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.PARTICLE.get(), (Object)false);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)6);
                    break;
                }
                case 7: {
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_BRASERO_INFIERNO, 0.0f);
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.STORED_HEAT_LEVEL.get(), (Object)Float.valueOf(0.0f));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HEATING_SPEED.get(), (Object)4);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)0);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)((Integer)container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMER_REFRESH.get())));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.PARTICLE.get(), (Object)false);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)8);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)7);
                    break;
                }
                case 8: {
                    container.getExecutor().playAnimationSynchronized(AnimsSolar.SOLAR_OBSCURIDAD_AUTO_3_A, 0.0f);
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get())));
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)Math.max((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get()) - 1, 0));
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD_TA_TIMER.get(), (Object)4);
                    container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)8);
                    break;
                }
                default: {
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)-1);
                }
            }
        }
    }

    public boolean isExecutableState(PlayerPatch<?> executer) {
        executer.updateEntityState();
        return !((Player)executer.getOriginal()).m_21255_() && executer.currentLivingMotion != LivingMotions.FALL;
    }

    public List<Component> getTooltipOnItem(ItemStack itemStack, CapabilityItem cap, PlayerPatch<?> playerCap) {
        List list = super.getTooltipOnItem(itemStack, cap, playerCap);
        return list;
    }

    public WeaponInnateSkill registerPropertiesToAnimation() {
        return this;
    }

    public void updateContainer(SkillContainer container) {
        super.updateContainer(container);
        if (container.getExecutor().isLogicalClient()) {
            if (EpicFightKeyMappings.GUARD.m_90857_()) {
                container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HOLDING_RMB.get(), (Object)true);
            } else if (((Boolean)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.HOLDING_RMB.get())).booleanValue()) {
                container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.HOLDING_RMB.get(), (Object)false);
            }
        }
        if (((Boolean)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_OBSCURIDAD.get())).booleanValue()) {
            ((Player)container.getExecutor().getOriginal()).m_21120_(InteractionHand.MAIN_HAND).m_41784_().m_128405_("obscuridad", 1);
        } else {
            ((Player)container.getExecutor().getOriginal()).m_21120_(InteractionHand.MAIN_HAND).m_41749_("obscuridad");
        }
        if (!container.getExecutor().isLogicalClient()) {
            if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CHARGE.get()) > 0) {
                container.getDataManager().setData((SkillDataKey)WOMSkillDataKeys.CHARGE.get(), (Object)((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CHARGE.get()) - 1));
            }
            this.setStackSynchronize(container, 1);
            if (container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_INFERNIO.get()) != null && (Integer)container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_INFERNIO.get()) > 0) {
                if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CYCLE.get()) > 0) {
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CYCLE.get()) - 1));
                    if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.CYCLE.get()) == 0) {
                        float power = (float)((Integer)container.getExecutor().getSkill((SkillSlot)SkillSlots.WEAPON_PASSIVE).getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.SOLAR_INFERNIO.get())).intValue() / 200.0f * 9.0f * (float)(1 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())));
                        AABB box = AABB.m_165882_((Vec3)((Player)container.getExecutor().getOriginal()).m_20182_(), (double)(power * 2.0f), (double)(power * 2.0f), (double)(power * 2.0f));
                        List list = ((Player)container.getExecutor().getOriginal()).m_9236_().m_45933_(container.getExecutor().getOriginal(), box);
                        for (Entity entity : list) {
                            LivingEntity livingEntity;
                            LupusRex lupus;
                            if (entity instanceof ArmorStand || entity instanceof LupusRex && (lupus = (LupusRex)entity).m_30614_() || !(entity instanceof LivingEntity) || !(entity.m_20270_(container.getExecutor().getOriginal()) < power) || (livingEntity = (LivingEntity)entity).m_21224_()) continue;
                            if (livingEntity.m_6060_()) {
                                Boolean no_solar_ignited = true;
                                for (String tag : livingEntity.m_19880_()) {
                                    if (!tag.contains("solar_ignited:")) continue;
                                    no_solar_ignited = false;
                                    break;
                                }
                                if (!no_solar_ignited.booleanValue()) continue;
                                livingEntity.m_20049_("solar_ignited:1:" + ((Player)container.getExecutor().getOriginal()).m_19879_());
                                livingEntity.m_20254_(9 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())) * 3);
                                continue;
                            }
                            livingEntity.m_20254_(9 + EnchantmentHelper.m_44836_((Enchantment)Enchantments.f_44983_, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())) * 3);
                        }
                    }
                } else {
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.CYCLE.get(), (Object)40);
                }
            }
            if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMER.get()) > 0) {
                container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMER.get(), (Object)((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMER.get()) - 1));
                if ((Integer)container.getDataManager().getDataValue((SkillDataKey)WOMSkillDataKeys.TIMER.get()) == 0) {
                    container.getDataManager().setDataSync((SkillDataKey)WOMSkillDataKeys.TIMED_ATTACK.get(), (Object)0);
                }
            }
        }
    }
}
