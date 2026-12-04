package com.voidjam.wmc.port.epicfight.rebellion;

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
import com.voidjam.wmc.port.epicfight.RebellionAnimations;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataKey;
import yesman.epicfight.api.utils.PacketBufferCodec;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.resources.ResourceLocation;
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
    public static final DeferredRegister<SkillDataKey<?>> DATA_KEYS = DeferredRegister.create(new ResourceLocation("epicfight", "skill_data_keys"), "wmc");
    public static final RegistryObject<SkillDataKey<Boolean>> BUFFED = DATA_KEYS.register("ruine_buffed", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, SoulSnatchSkill.class));
    public static final RegistryObject<SkillDataKey<Boolean>> BUFFING = DATA_KEYS.register("ruine_buffing", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, SoulSnatchSkill.class));
    public static final RegistryObject<SkillDataKey<Boolean>> EXPIATION = DATA_KEYS.register("ruine_expiation", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, SoulSnatchSkill.class));
    public static final RegistryObject<SkillDataKey<Boolean>> REDEMPTION = DATA_KEYS.register("ruine_redemption", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, SoulSnatchSkill.class));
    public static final RegistryObject<SkillDataKey<Integer>> TIMER = DATA_KEYS.register("ruine_timer", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.INTEGER, 0, SoulSnatchSkill.class));
    public static final RegistryObject<SkillDataKey<Integer>> STRENGHT = DATA_KEYS.register("ruine_strenght", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.INTEGER, 0, SoulSnatchSkill.class));
    protected Boolean registerdata = true;
    public AttributeModifier stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.0, AttributeModifier.Operation.MULTIPLY_TOTAL);
    public AttributeModifier stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.0, AttributeModifier.Operation.MULTIPLY_TOTAL);

    public SoulSnatchSkill(yesman.epicfight.skill.SkillBuilder<? extends SoulSnatchSkill> builder) {
        super(builder);
    }

    public void onInitiate(SkillContainer container) {
        super.onInitiate(container);
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.TAKE_DAMAGE_EVENT_HURT, EVENT_UUID, event -> {
            if (container.getDataManager().getDataValue(BUFFING.get()) && event.getDamageSource() instanceof EpicFightDamageSource source) {
                source.setStunType(StunType.NONE);
            }
        });
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.DEAL_DAMAGE_EVENT_DAMAGE, EVENT_UUID, event -> {
            if (((Boolean)container.getDataManager().getDataValue(BUFFING.get())).booleanValue() && !((Boolean)container.getDataManager().getDataValue(BUFFED.get())).booleanValue()) {
                if ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) < 40) {
                    container.getDataManager().setDataSync(STRENGHT.get(), ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) + 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                }
                if (event.getTarget().hasEffect(MobEffects.MOVEMENT_SLOWDOWN)) {
                    event.getTarget().removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                    event.getTarget().addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, (12 + 4 * EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))) * 20, 0, false, true));
                } else {
                    event.getTarget().addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, (9 + 3 * EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))) * 20, 0, false, true));
                }
                if (event.getTarget().hasEffect(MobEffects.DIG_SLOWDOWN)) {
                    event.getTarget().removeEffect(MobEffects.DIG_SLOWDOWN);
                    event.getTarget().addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, (12 + 4 * EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))) * 20, 0, false, true));
                } else {
                    event.getTarget().addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, (9 + 3 * EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))) * 20, 0, false, true));
                }
                ((ServerPlayerPatch)event.getPlayerPatch()).setStamina(((ServerPlayerPatch)event.getPlayerPatch()).getStamina() + ((ServerPlayerPatch)event.getPlayerPatch()).getMaxStamina() * 0.05f);
                ((ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal()).heal((float)(1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))));
                ((ServerLevel)((Player)container.getExecutor().getOriginal()).level()).sendParticles((ParticleOptions)ParticleTypes.REVERSE_PORTAL, event.getTarget().xo, event.getTarget().yo + (double)0.2f, event.getTarget().zo, 20, 0.0, 0.0, 0.0, 0.4);
                ((ServerLevel)((Player)container.getExecutor().getOriginal()).level()).sendParticles((ParticleOptions)ParticleTypes.PORTAL, event.getTarget().xo, event.getTarget().yo + (double)0.2f, event.getTarget().zo, 20, 0.0, 0.0, 0.0, 0.4);
                ((ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal()).level().playSound(null, ((Player)container.getExecutor().getOriginal()).getX(), ((Player)container.getExecutor().getOriginal()).getY(), ((Player)container.getExecutor().getOriginal()).getZ(), SoundEvents.CHAIN_BREAK, ((Player)container.getExecutor().getOriginal()).getSoundSource(), 2.0f, 0.5f);
            }
            if (((Boolean)container.getDataManager().getDataValue(EXPIATION.get())).booleanValue()) {
                if (!((Boolean)container.getDataManager().getDataValue(BUFFED.get())).booleanValue()) {
                    container.getDataManager().setDataSync(BUFFED.get(), true, (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                    container.getDataManager().setDataSync(TIMER.get(), (100 * (1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                } else {
                    container.getDataManager().setDataSync(TIMER.get(), ((Integer)container.getDataManager().getDataValue(TIMER.get()) - 20), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                }
                if ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) < 40) {
                    container.getDataManager().setDataSync(STRENGHT.get(), ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) + 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                }
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).removeModifier(this.stolen_attack_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).addPermanentModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).addPermanentModifier(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
            if (((Boolean)container.getDataManager().getDataValue(REDEMPTION.get())).booleanValue()) {
                if (!((Boolean)container.getDataManager().getDataValue(BUFFED.get())).booleanValue()) {
                    container.getDataManager().setDataSync(BUFFED.get(), true, (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                    container.getDataManager().setDataSync(TIMER.get(), (100 * (1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                } else if ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) > 1) {
                    container.getDataManager().setDataSync(STRENGHT.get(), ((Integer)container.getDataManager().getDataValue(STRENGHT.get()) - 1), (ServerPlayer)((ServerPlayerPatch)event.getPlayerPatch()).getOriginal());
                    container.getDataManager().setDataSync(TIMER.get(), ((Integer)container.getDataManager().getDataValue(TIMER.get()) + (3 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal()))) * 20), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                }
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).removeModifier(this.stolen_attack_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).addPermanentModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).addPermanentModifier(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
        });
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.DEAL_DAMAGE_EVENT_HURT, EVENT_UUID, event -> {});
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID, event -> {
            if (event.getAnimation().equals(RebellionAnimations.RUINE_PLUNDER) && (Integer)container.getDataManager().getDataValue(STRENGHT.get()) > 0 && !container.getExecutor().isLogicalClient()) {
                container.getDataManager().setDataSync(BUFFED.get(), true, (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                container.getDataManager().setDataSync(BUFFING.get(), false, (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                container.getDataManager().setDataSync(TIMER.get(), ((Integer)container.getDataManager().getDataValue(TIMER.get()) + 200 * (1 + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())))), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                this.stolen_move_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_move_speed", 0.03 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                this.stolen_attack_speed = new AttributeModifier(EVENT_UUID, "ruine.stolen_attack_speed", 0.015 * (double)((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), AttributeModifier.Operation.MULTIPLY_TOTAL);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).removeModifier(this.stolen_attack_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).addPermanentModifier(this.stolen_move_speed);
                ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).addPermanentModifier(this.stolen_attack_speed);
                ((ServerPlayerPatch)event.getPlayerPatch()).modifyLivingMotionByCurrentItem();
            }
        });
        container.getExecutor().getEventListener().addEventListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID, event -> {
            if (!event.getAnimation().equals(RebellionAnimations.RUINE_PLUNDER)) {
                container.getDataManager().setData(BUFFING.get(), false);
            }
            if (!event.getAnimation().equals(RebellionAnimations.RUINE_EXPIATION)) {
                container.getDataManager().setData(EXPIATION.get(), false);
            }
            if (!event.getAnimation().equals(RebellionAnimations.RUINE_REDEMPTION)) {
                container.getDataManager().setData(REDEMPTION.get(), false);
            }
        });
    }

    public void onRemoved(SkillContainer container) {
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.TAKE_DAMAGE_EVENT_HURT, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.DEAL_DAMAGE_EVENT_DAMAGE, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.DEAL_DAMAGE_EVENT_HURT, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.ATTACK_ANIMATION_END_EVENT, EVENT_UUID);
        container.getExecutor().getEventListener().removeListener(PlayerEventListener.EventType.ACTION_EVENT_SERVER, EVENT_UUID);
        container.getDataManager().setData(BUFFED.get(), false);
        container.getDataManager().setData(STRENGHT.get(), 0);
        ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(this.stolen_move_speed);
        ((Player)container.getExecutor().getOriginal()).getAttribute(Attributes.ATTACK_SPEED).removeModifier(this.stolen_attack_speed);
    }

    @Override public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        ServerPlayerPatch executer=(ServerPlayerPatch)container.getExecutor();
        ServerPlayer player = (ServerPlayer)executer.getOriginal();
        if (!player.onGround() && !player.isInWater() && player.fallDistance < 0.1f && (player.level().isEmptyBlock(player.blockPosition().below()) || player.yo - (double)player.blockPosition().getY() > 0.2)) {
            executer.playAnimationSynchronized(RebellionAnimations.RUINE_REDEMPTION, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setDataSync(REDEMPTION.get(), true, (ServerPlayer)executer.getOriginal());
            if (executer.getSkill((Skill)this).getStack() > 1) {
                this.setStackSynchronize(container, executer.getSkill((Skill)this).getStack() - 1);
            } else if (executer.getSkill(EpicFightSkills.FORBIDDEN_STRENGTH) != null) {
                RebellionSkills.consumeStamina(executer,24.0f - executer.getSkill((Skill)this).getResource());
                this.setConsumptionSynchronize(container, 0.0f);
            } else {
                executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION.get(), false, (ServerPlayer)executer.getOriginal());
            }
        } else if (((ServerPlayer)executer.getOriginal()).isSprinting()) {
            executer.playAnimationSynchronized(RebellionAnimations.RUINE_EXPIATION, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION.get(), true, (ServerPlayer)executer.getOriginal());
            if (executer.getSkill((Skill)this).getStack() > 1) {
                this.setStackSynchronize(container, executer.getSkill((Skill)this).getStack() - 1);
            } else if (executer.getSkill(EpicFightSkills.FORBIDDEN_STRENGTH) != null) {
                RebellionSkills.consumeStamina(executer,24.0f - executer.getSkill((Skill)this).getResource());
                this.setConsumptionSynchronize(container, 0.0f);
            } else {
                executer.getSkill((Skill)this).getDataManager().setDataSync(EXPIATION.get(), false, (ServerPlayer)executer.getOriginal());
            }
        } else if (executer.getSkill((Skill)this).getStack() == 10 || ((ServerPlayer)executer.getOriginal()).isCreative()) {
            this.setStackSynchronize(container, 0);
            executer.playAnimationSynchronized(RebellionAnimations.RUINE_PLUNDER, 0.0f);
            executer.getSkill((Skill)this).getDataManager().setData(BUFFING.get(), true);
            executer.getSkill((Skill)this).getDataManager().setData(BUFFED.get(), false);
            executer.getSkill((Skill)this).getDataManager().setData(STRENGHT.get(), 0);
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

    @Override public void cancelOnServer(SkillContainer container, FriendlyByteBuf args) {
        ServerPlayerPatch executer=(ServerPlayerPatch)container.getExecutor();
        super.cancelOnServer(container, args);
        executer.getSkill((Skill)this).getDataManager().setData(BUFFED.get(), false);
        executer.getSkill((Skill)this).getDataManager().setData(STRENGHT.get(), 0);
        ((ServerPlayer)executer.getOriginal()).getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(this.stolen_move_speed);
        ((ServerPlayer)executer.getOriginal()).getAttribute(Attributes.ATTACK_SPEED).removeModifier(this.stolen_attack_speed);
        executer.modifyLivingMotionByCurrentItem();
    }

    public void updateContainer(SkillContainer container) {
        super.updateContainer(container);
        if (((Boolean)container.getDataManager().getDataValue(BUFFING.get())).booleanValue()) {
            ((Player)container.getExecutor().getOriginal()).addEffect(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 5, 0, true, false, false));
        }
        if (((Boolean)container.getDataManager().getDataValue(BUFFED.get())).booleanValue()) {
            if ((Integer)container.getDataManager().getDataValue(TIMER.get()) > 0) {
                if (!container.getExecutor().isLogicalClient()) {
                    ((ServerLevel)((Player)container.getExecutor().getOriginal()).level()).sendParticles((ParticleOptions)ParticleTypes.REVERSE_PORTAL, ((Player)container.getExecutor().getOriginal()).getX() - 0.15, ((Player)container.getExecutor().getOriginal()).getY() + 1.05, ((Player)container.getExecutor().getOriginal()).getZ() - 0.15, 4, 0.3, 0.4, 0.3, 0.05);
                    if ((Integer)container.getDataManager().getDataValue(TIMER.get()) % 20 == 0) {
                        ((ServerLevel)((Player)container.getExecutor().getOriginal()).level()).sendParticles((ParticleOptions)((Integer)container.getDataManager().getDataValue(STRENGHT.get()) == 40 ? ParticleTypes.END_ROD : ParticleTypes.SOUL_FIRE_FLAME), ((Player)container.getExecutor().getOriginal()).getX() - 0.15, ((Player)container.getExecutor().getOriginal()).getY() + 1.05, ((Player)container.getExecutor().getOriginal()).getZ() - 0.15, ((Integer)container.getDataManager().getDataValue(STRENGHT.get())).intValue(), 0.3, 0.4, 0.3, 0.01);
                    }
                    container.getDataManager().setDataSync(TIMER.get(), ((Integer)container.getDataManager().getDataValue(TIMER.get()) - 1), (ServerPlayer)((ServerPlayerPatch)container.getExecutor()).getOriginal());
                }
            } else if (!container.getExecutor().isLogicalClient()) {
                container.getSkill().cancelOnServer(container, null);
            }
        }
        if (container.getStack() == 0 && !container.getExecutor().isLogicalClient()) {
            this.setStackSynchronize(container, 1);
        }
    }
}

