package com.voidjam.wmc.port.music;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import com.voidjam.wmc.port.vergil.VergilEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Server-authoritative encounters; proximity alone never starts a soundtrack. */
@Mod.EventBusSubscriber(modid = "wmc")
public final class CombatMusicCombat {
    private static final Map<ServerPlayer, Encounter> ENCOUNTERS = new WeakHashMap<>();
    private static final double RANGE_SQUARED = 48 * 48;
    private record Threat(Mob mob, int touched) {}
    private static final class Encounter {
        final Map<UUID, Threat> threats = new HashMap<>();
        boolean combat, vergil, dante, trish, lady, nero;
    }
    private static boolean hostile(Mob mob, ServerPlayer player) {
        return mob instanceof Enemy || mob.getTarget() == player;
    }
    private static void engage(ServerPlayer player, Mob mob, boolean targeted) {
        if (!player.isAlive() || player.isSpectator() || player.level() != mob.level() || !mob.isAlive()
                || player.distanceToSqr(mob) > RANGE_SQUARED || (!targeted && !hostile(mob, player))) return;
        var encounter = ENCOUNTERS.computeIfAbsent(player, ignored -> new Encounter());
        encounter.threats.put(mob.getUUID(), new Threat(mob, player.tickCount));
        publish(player, encounter, false);
    }
    private static void publish(ServerPlayer player, Encounter encounter, boolean heartbeat) {
        boolean combat = !encounter.threats.isEmpty();
        boolean vergil = encounter.threats.values().stream()
            .anyMatch(threat -> threat.mob() instanceof VergilEntity boss && !boss.isEcho());
        boolean dante = encounter.threats.values().stream().anyMatch(threat -> threat.mob() instanceof com.voidjam.wmc.port.dante.DanteEntity);
        boolean trish = encounter.threats.values().stream().anyMatch(threat -> threat.mob() instanceof com.voidjam.wmc.port.trish.TrishEntity);
        boolean lady = encounter.threats.values().stream().anyMatch(threat -> threat.mob() instanceof com.voidjam.wmc.port.lady.LadyEntity);
        boolean nero = encounter.threats.values().stream().anyMatch(threat -> threat.mob() instanceof com.voidjam.wmc.port.nero.NeroEntity);
        if (combat != encounter.combat || vergil != encounter.vergil || dante != encounter.dante
                || trish != encounter.trish || lady != encounter.lady || nero != encounter.nero || heartbeat) {
            encounter.combat = combat; encounter.vergil = vergil; encounter.dante = dante;
            encounter.trish = trish; encounter.lady = lady; encounter.nero = nero;
            CombatMusicNetwork.sync(player, combat, vergil, dante, trish, lady, nero);
        }
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void target(LivingChangeTargetEvent event) {
        if (event.getEntity() instanceof Mob mob && event.getNewTarget() instanceof ServerPlayer player)
            engage(player, mob, true);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void attack(AttackEntityEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getTarget() instanceof Mob mob)
            engage(player, mob, false);
    }
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void damage(LivingAttackEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getSource().getEntity() instanceof Mob mob)
            engage(player, mob, true);
        if (event.getEntity() instanceof Mob mob && event.getSource().getEntity() instanceof ServerPlayer player)
            engage(player, mob, false);
    }
    @SubscribeEvent public static void tick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.tickCount % 10 != 0) return;
        var encounter = ENCOUNTERS.computeIfAbsent(player, ignored -> new Encounter());
        if (!player.isAlive() || player.isSpectator()) encounter.threats.clear();
        else {
            // Catch targets already set before login, tracking, or dimension entry.
            for (Mob mob : player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(48),
                    candidate -> candidate.isAlive() && candidate.getTarget() == player
                        && player.distanceToSqr(candidate) <= RANGE_SQUARED)) {
                encounter.threats.put(mob.getUUID(), new Threat(mob, player.tickCount));
            }
            encounter.threats.entrySet().removeIf(entry -> {
                var threat = entry.getValue(); var mob = threat.mob();
                return !mob.isAlive() || mob.isRemoved() || mob.level() != player.level()
                    || player.distanceToSqr(mob) > RANGE_SQUARED
                    || (mob.getTarget() != player && player.tickCount - threat.touched() >= 200);
            });
        }
        publish(player, encounter, player.tickCount % 40 == 0);
    }
    @SubscribeEvent public static void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) ENCOUNTERS.remove(player);
    }
    @SubscribeEvent public static void dimension(PlayerEvent.PlayerChangedDimensionEvent event) { reset(event); }
    @SubscribeEvent public static void respawn(PlayerEvent.PlayerRespawnEvent event) { reset(event); }
    @SubscribeEvent public static void stopped(ServerStoppedEvent event) { ENCOUNTERS.clear(); }
    private static void reset(PlayerEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            ENCOUNTERS.remove(player); CombatMusicNetwork.sync(player, false, false, false, false, false, false);
        }
    }
    private CombatMusicCombat() {}
}
