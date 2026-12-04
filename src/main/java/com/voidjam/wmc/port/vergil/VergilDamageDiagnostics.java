package com.voidjam.wmc.port.vergil;

import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.slf4j.Logger;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;

/** Temporary observation of Vergil damage to players; never changes an event. */
public final class VergilDamageDiagnostics {
    private static final Logger LOG = LogUtils.getLogger();

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void attack(LivingAttackEvent event) {
        trace("attack", event.getEntity(), event.getSource(), event.getAmount(), event.isCanceled());
    }
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void hurt(LivingHurtEvent event) {
        trace("hurt-before-defenses", event.getEntity(), event.getSource(), event.getAmount(), event.isCanceled());
    }
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void damage(LivingDamageEvent event) {
        trace("damage-after-defenses", event.getEntity(), event.getSource(), event.getAmount(), event.isCanceled());
    }
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public static void death(LivingDeathEvent event) {
        trace("death", event.getEntity(), event.getSource(), Float.NaN, event.isCanceled());
    }

    private static void trace(String stage, LivingEntity victim, DamageSource source, float amount, boolean canceled) {
        if (!(victim instanceof ServerPlayer)) return;
        var owner = source.getEntity();
        if (!(owner instanceof VergilEntity boss)) return;
        var patch = EpicFightCapabilities.getEntityPatch(boss, VergilPatch.class);
        var resistance = victim.getEffect(MobEffects.DAMAGE_RESISTANCE);
        float armorNegation = source instanceof EpicFightDamageSource epic ? epic.calculateArmorNegation() : 0;
        LOG.warn("[WMC Vergil Damage] tick={} stage={} victim={} boss={} phase={} echo={} move={} source={} amount={} hp={} maxHp={} absorption={} resistanceAmplifier={} resistanceTicks={} bypassResistance={} bypassEffects={} armorNegation={} canceled={}",
            victim.level().getGameTime(), stage, victim.getId(), boss.getId(), boss.phase(), boss.isEcho(),
            patch == null ? "unknown" : patch.diagnosticMove(), source.getMsgId(), amount,
            victim.getHealth(), victim.getMaxHealth(), victim.getAbsorptionAmount(),
            resistance == null ? -1 : resistance.getAmplifier(), resistance == null ? 0 : resistance.getDuration(),
            source.is(DamageTypeTags.BYPASSES_RESISTANCE), source.is(DamageTypeTags.BYPASSES_EFFECTS), armorNegation, canceled);
    }

    private VergilDamageDiagnostics() {}
}
