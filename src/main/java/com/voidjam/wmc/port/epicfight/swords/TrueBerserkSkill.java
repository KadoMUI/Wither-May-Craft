package com.voidjam.wmc.port.epicfight.swords;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import com.voidjam.wmc.port.epicfight.LegacyCombatAnimations;
import yesman.epicfight.client.world.capabilites.entitypatch.player.LocalPlayerPatch;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataKey;
import yesman.epicfight.api.utils.PacketBufferCodec;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import yesman.epicfight.world.entity.eventlistener.SkillCastEvent;
import yesman.epicfight.skill.weaponinnate.WeaponInnateSkill;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import net.minecraft.tags.DamageTypeTags;
import yesman.epicfight.world.damagesource.StunType;
import yesman.epicfight.world.effect.EpicFightMobEffects;

import yesman.epicfight.world.entity.eventlistener.PlayerEventListener;
import yesman.epicfight.world.entity.eventlistener.SkillConsumeEvent;

public class TrueBerserkSkill
extends WeaponInnateSkill {
    public static final DeferredRegister<SkillDataKey<?>> DATA_KEYS = DeferredRegister.create(new ResourceLocation("epicfight", "skill_data_keys"), "wmc");
    public static final RegistryObject<SkillDataKey<Integer>> TIMER = DATA_KEYS.register("berserk_timer", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.INTEGER, 0, TrueBerserkSkill.class));
    public static final RegistryObject<SkillDataKey<Boolean>> ACTIVE = DATA_KEYS.register("berserk_active", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, TrueBerserkSkill.class));
    public static final RegistryObject<SkillDataKey<Boolean>> SUPER_ARMOR = DATA_KEYS.register("berserk_super_armor", () -> SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN, false, TrueBerserkSkill.class));
    private static final UUID EVENT_UUID = UUID.fromString("16c6748a-1c74-4681-9edb-e9ea4d69e54f");

    public TrueBerserkSkill(yesman.epicfight.skill.SkillBuilder<? extends TrueBerserkSkill> builder) {
        super(builder.setActivateType(Skill.ActivateType.DURATION_INFINITE));
    }

    @Override public boolean resourcePredicate(PlayerPatch<?> executer, SkillCastEvent event) {
        return this.resource.predicate.canExecute(event.getSkillContainer(), executer, this.getDefaultConsumptionAmount(executer));
    }
    public static EpicFightDamageSource heartAttackDamage(Player player) {
        var holder = player.level().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE)
            .getHolderOrThrow(net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.DAMAGE_TYPE, new ResourceLocation("wmc", "heartattack_from_wrath")));
        return new EpicFightDamageSource(holder, player, player, null).setAnimation(LegacyCombatAnimations.TORMENT_BERSERK_CONVERT)
            .setStunType(StunType.NONE).addRuntimeTag(DamageTypeTags.BYPASSES_ARMOR).addRuntimeTag(DamageTypeTags.BYPASSES_ENCHANTMENTS).addRuntimeTag(DamageTypeTags.BYPASSES_EFFECTS);
    }

    public void onInitiate(SkillContainer container) {
        if (!container.getExecutor().isLogicalClient()) {
            this.setMaxDurationSynchronize(container, this.maxDuration + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())));
        }
    }

    public void onRemoved(SkillContainer container) {
        if (!container.getExecutor().isLogicalClient()) {
            container.getSkill().cancelOnServer(container, null);
        }
        container.deactivate();
    }

    public void executeOnServer(SkillContainer container, FriendlyByteBuf args) {
        ServerPlayerPatch executer = container.getServerExecutor();
        if (executer.getSkill((Skill)this).isActivated()) {
            super.cancelOnServer(container, args);
            executer.getSkill((Skill)this).getDataManager().setDataSync(ACTIVE.get(), false, (ServerPlayer)executer.getOriginal());
            this.setDurationSynchronize(container, 0);
            this.setStackSynchronize(container, executer.getSkill((Skill)this).getStack() - 1);
            executer.getSkill((Skill)this).deactivate();
            executer.modifyLivingMotionByCurrentItem();
        } else {
            executer.playAnimationSynchronized(LegacyCombatAnimations.TORMENT_BERSERK_CONVERT, 0.0f);
            ((ServerPlayer)executer.getOriginal()).level().playSound(null, ((ServerPlayer)executer.getOriginal()).xo, ((ServerPlayer)executer.getOriginal()).yo, ((ServerPlayer)executer.getOriginal()).zo, SoundEvents.DRAGON_FIREBALL_EXPLODE, ((ServerPlayer)executer.getOriginal()).getSoundSource(), 1.0f, 0.5f);
            ((ServerLevel)((ServerPlayer)executer.getOriginal()).level()).sendParticles((ParticleOptions)ParticleTypes.LARGE_SMOKE, ((ServerPlayer)executer.getOriginal()).getX() - 0.15, ((ServerPlayer)executer.getOriginal()).getY() + 1.2, ((ServerPlayer)executer.getOriginal()).getZ() - 0.15, 150, 0.3, 0.6, 0.3, 0.1);
            executer.getSkill((Skill)this).getDataManager().setData(TIMER.get(), 2);
            executer.getSkill((Skill)this).getDataManager().setDataSync(ACTIVE.get(), true, (ServerPlayer)executer.getOriginal());
            // Modern setSkill writes the base maximum after onInitiate; restore the enchanted maximum before clamping.
            this.setMaxDurationSynchronize(container, this.maxDuration + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)executer.getOriginal()));
            this.setDurationSynchronize(container, this.maxDuration + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)executer.getOriginal())));
            executer.getSkill((Skill)this).activate();
            executer.modifyLivingMotionByCurrentItem();
            SkillConsumeEvent event = new SkillConsumeEvent((PlayerPatch)executer, (Skill)this, this.resource, args);
            executer.getEventListener().triggerEvents(PlayerEventListener.EventType.SKILL_CONSUME_EVENT, event);
            if (!event.isCanceled()) {
                event.getResourceType().consumer.consume(container, executer, event.getAmount());
                // EF18 resource consumers restore the base duration after stack depletion; modern consumers omit it.
                if (event.getResourceType() != Skill.Resource.NONE) this.setDurationSynchronize(container, this.maxDuration);
            }
            this.setStackSynchronize(container, 1);
        }
    }

    public void cancelOnServer(SkillContainer container, FriendlyByteBuf args) {
        ServerPlayerPatch executer = container.getServerExecutor();
        super.cancelOnServer(container, args);
        executer.getSkill((Skill)this).getDataManager().setDataSync(ACTIVE.get(), false, (ServerPlayer)executer.getOriginal());
        this.setStackSynchronize(container, executer.getSkill((Skill)this).getStack() - 1);
        this.setDurationSynchronize(container, 0);
        executer.modifyLivingMotionByCurrentItem();
    }

    public boolean canExecute(SkillContainer container) {
        PlayerPatch<?> executer = container.getExecutor();
        if (executer.isLogicalClient()) {
            // EF18 client checks only the generic execution condition; modern innate blocks an active infinite skill.
            return this.checkExecuteCondition(container);
        }
        ItemStack itemstack = ((Player)executer.getOriginal()).getMainHandItem();
        return EpicFightCapabilities.getItemStackCapability((ItemStack)itemstack).getInnateSkill(executer, itemstack) == this && ((Player)executer.getOriginal()).getVehicle() == null;
    }

    public WeaponInnateSkill registerPropertiesToAnimation() {
        return this;
    }

    public List<Component> getTooltipOnItem(ItemStack itemStack, CapabilityItem cap, PlayerPatch<?> playerCap) {
        List list = super.getTooltipOnItem(itemStack, cap, playerCap);
        this.generateTooltipforPhase(list, itemStack, cap, playerCap, (Map)this.properties.get(0), "Auto attack :");
        this.generateTooltipforPhase(list, itemStack, cap, playerCap, (Map)this.properties.get(1), "Dash attack :");
        return list;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void onScreen(LocalPlayerPatch playerpatch, float resolutionX, float resolutionY) {
        if (((Boolean)playerpatch.getSkill((Skill)this).getDataManager().getDataValue(ACTIVE.get())).booleanValue()) {
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderTexture((int)0, (ResourceLocation)new ResourceLocation("wmc", "textures/gui/overlay/true_berserk.png"));
            GlStateManager._enableBlend();
            GlStateManager._disableDepthTest();
            GlStateManager._blendFunc((int)770, (int)771);
            Tesselator tessellator = Tesselator.getInstance();
            BufferBuilder bufferbuilder = tessellator.getBuilder();
            bufferbuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
            bufferbuilder.vertex(0.0, 0.0, 1.0).uv(0.0f, 0.0f).endVertex();
            bufferbuilder.vertex(0.0, (double)resolutionY, 1.0).uv(0.0f, 1.0f).endVertex();
            bufferbuilder.vertex((double)resolutionX, (double)resolutionY, 1.0).uv(1.0f, 1.0f).endVertex();
            bufferbuilder.vertex((double)resolutionX, 0.0, 1.0).uv(1.0f, 0.0f).endVertex();
            tessellator.end();
        }
    }

    public void updateContainer(SkillContainer container) {
        if (container.isActivated()) {
            if (((Boolean)container.getDataManager().getDataValue(ACTIVE.get())).booleanValue()) {
                ((Player)container.getExecutor().getOriginal()).addEffect(new MobEffectInstance((MobEffect)EpicFightMobEffects.STUN_IMMUNITY.get(), 2, 0, true, false, false));
                if ((Integer)container.getDataManager().getDataValue(TIMER.get()) > 0) {
                    container.getDataManager().setData(TIMER.get(), ((Integer)container.getDataManager().getDataValue(TIMER.get()) - 1));
                } else {
                    container.getDataManager().setData(TIMER.get(), 3);
                    if (container.getRemainDuration() > 1) {
                        if (!container.getExecutor().isLogicalClient()) {
                            this.setDurationSynchronize(container, container.getRemainDuration() - 1);
                        }
                    } else if (((Player)container.getExecutor().getOriginal()).getHealth() - ((Player)container.getExecutor().getOriginal()).getMaxHealth() * 0.04f > 0.0f) {
                        DamageSource damage = heartAttackDamage((Player)container.getExecutor().getOriginal());
                        ((Player)container.getExecutor().getOriginal()).hurt(damage, ((Player)container.getExecutor().getOriginal()).getMaxHealth() * 0.04f);
                        if (!container.getExecutor().isLogicalClient()) {
                            if (!((Player)container.getExecutor().getOriginal()).isCreative()) {
                                ((ServerLevel)((Player)container.getExecutor().getOriginal()).level()).sendParticles((ParticleOptions)ParticleTypes.SMOKE, ((Player)container.getExecutor().getOriginal()).getX() - 0.2, ((Player)container.getExecutor().getOriginal()).getY() + 1.3, ((Player)container.getExecutor().getOriginal()).getZ() - 0.2, 40, 0.6, 0.8, 0.6, 0.05);
                            }
                            this.setDurationSynchronize(container, this.maxDuration + EnchantmentHelper.getEnchantmentLevel((Enchantment)Enchantments.SWEEPING_EDGE, (LivingEntity)((LivingEntity)container.getExecutor().getOriginal())));
                        }
                    } else {
                        if (!container.getExecutor().isLogicalClient()) {
                            container.getSkill().cancelOnServer(container, null);
                            this.setDurationSynchronize(container, 0);
                        }
                        container.deactivate();
                    }
                }
            } else if (!container.getExecutor().isLogicalClient()) {
                container.getSkill().cancelOnServer(container, null);
            }
        }
    }
}

