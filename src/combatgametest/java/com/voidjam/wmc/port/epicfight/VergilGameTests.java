package com.voidjam.wmc.port.epicfight;

import com.voidjam.wmc.port.vergil.*;
import com.hm.efn.registries.EFNItem;
import net.minecraft.gametest.framework.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraftforge.gametest.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;

@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class VergilGameTests {
    @GameTest(template="empty") public static void suppliedModelUpperAndSideHitsReachRealEntityBox(GameTestHelper h) {
        // Exercise actual entity dimensions, broad-phase lookup and ray clipping,
        // rather than changing an attack's collider or forcing its damage result.
        for (var type : java.util.List.of(VergilEntities.VERGIL.get(), VergilEntities.DOPPELGANGER.get())) {
            var boss = type.create(h.getLevel());
            boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2, 2, 2)));
            boss.setNoAi(true); h.getLevel().addFreshEntity(boss);
            var origin = boss.position(); var box = boss.getBoundingBox();
            for (var contact : java.util.List.of(origin.add(0, 2.1, 0), origin.add(.44, 1, 0), origin.add(0, 1, .44))) {
                h.assertTrue(box.contains(contact), "Visible upper and outer body lie in real hitbox");
                var probe = new net.minecraft.world.phys.AABB(contact, contact).inflate(.01);
                h.assertTrue(h.getLevel().getEntities((net.minecraft.world.entity.Entity)null, probe, e -> e == boss).contains(boss),
                    "Small contacting attack volume includes boss in broad-phase query");
                h.assertTrue(box.clip(contact.add(0, 0, -2), contact.add(0, 0, 2)).isPresent(),
                    "Projectile ray intersects same body region");
            }
            h.assertTrue(!box.contains(origin.add(.6, 1, 0)) && !box.contains(origin.add(0, 2.3, 0)),
                "Distant near misses remain outside the box");
            var tag = new CompoundTag(); boss.saveWithoutId(tag);
            var restored = type.create(h.getLevel()); restored.load(tag);
            h.assertTrue(Math.abs(restored.getBbWidth() - .95F) < 1e-6 && Math.abs(restored.getBbHeight() - 2.18F) < 1e-6,
                "World reload uses corrected type dimensions");
            boss.discard(); restored.discard();
        }
        var boss = VergilEntities.VERGIL.get().create(h.getLevel());
        boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2, 2, 2)));boss.setNoAi(true);
        h.getLevel().addFreshEntity(boss);
        var patch = EpicFightCapabilities.getEntityPatch(boss, VergilPatch.class);
        h.assertTrue(patch != null, "Real boss patch attached");
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.PHASE_LEVEL, 0);
        float health = boss.getHealth();
        h.assertTrue(boss.hurt(boss.damageSources().generic(), 20) && boss.getHealth() < health,
            "Idle unprotected boss accepts ordinary damage after contact");
        boss.discard();h.succeed();
    }
    @GameTest(template="empty") public static void phantomAscentUsesOneExtraJumpAndPreservesAirborneSaveState(GameTestHelper h) {
        var boss = VergilEntities.VERGIL.get().create(h.getLevel());
        boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2, 4, 2))); boss.equipYamato(); boss.setNoAi(true);
        h.getLevel().addFreshEntity(boss);
        var patch = EpicFightCapabilities.getEntityPatch(boss, VergilPatch.class);
        h.assertTrue(patch != null, "Mob patch attached");
        boss.setOnGround(true); boss.combatJump(); boss.setOnGround(false);
        boss.setDeltaMovement(.1, -.01, .2);
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION, false);
        h.assertTrue(patch.requestPhantomAscent(false), "Second jump accepted");
        h.assertTrue(Math.abs(boss.getDeltaMovement().y - .6) < 1e-6
            && boss.getDeltaMovement().x == .1 && boss.getDeltaMovement().z == .2, "Native jump power with stationary input momentum");
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.INACTION, false);
        h.assertTrue(!patch.requestPhantomAscent(false), "A third jump is rejected even outside animation lock");
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.CAN_SKILL_EXECUTION, true);
        h.assertTrue(patch.requestStep(VergilAbilityState.Step.U) && boss.abilities().stepJumpCount() == 0,
            "Upward Step spends its separate normal-jump allowance");
        h.assertTrue(boss.getDeltaMovement().y == 0, "Native upward Step resets incoming vertical velocity");
        var tag = new CompoundTag(); boss.saveWithoutId(tag);
        var restored = VergilEntities.VERGIL.get().create(h.getLevel()); restored.load(tag);
        h.assertTrue(restored.abilities().jumpCount() == 2 && restored.abilities().stepJumpCount() == 0
            && restored.abilities().protectsNextFall(), "Airborne abilities survive save/reload");
        boss.discard(); restored.discard(); h.succeed();
    }
    @GameTest(template="empty") public static void mobParryRejectsRearFireAndIdleAndEmitsNativeProtection(GameTestHelper h) {
        var boss = VergilEntities.VERGIL.get().create(h.getLevel());
        boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2, 2, 2))); boss.setYRot(0); boss.equipYamato(); boss.setNoAi(true);
        h.getLevel().addFreshEntity(boss);
        var attacker = net.minecraft.world.entity.EntityType.ZOMBIE.create(h.getLevel());
        attacker.moveTo(boss.position().add(0, 0, -2)); h.getLevel().addFreshEntity(attacker);
        var patch = EpicFightCapabilities.getEntityPatch(boss, VergilPatch.class);
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.PHASE_LEVEL, 1);
        h.assertTrue(!patch.tryParry(boss.damageSources().mobAttack(attacker), 4), "Rear attack is not parried");
        attacker.moveTo(boss.position().add(0, 0, 2));
        h.assertTrue(!patch.tryParry(boss.damageSources().inFire(), 4), "Native fire exclusion");
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.PHASE_LEVEL, 0);
        h.assertTrue(!patch.tryParry(boss.damageSources().mobAttack(attacker), 4), "Idle is not a held guard");
        patch.getEntityState().setState(yesman.epicfight.api.animation.types.EntityState.PHASE_LEVEL, 2);
        h.assertTrue(!patch.tryHurt(boss.damageSources().mobAttack(attacker), 4).resultType.dealtDamage(), "EF damage entry returns a miss on parry");
        boss.removeEffect(com.hm.efn.registries.EFNMobEffectRegistry.INVINCIBILITY_EFFECT.get());
        boss.abilities().restore(0, 0, 0, false);
        float health = boss.getHealth();
        h.assertTrue(!boss.hurt(boss.damageSources().mobAttack(attacker), 4) && boss.getHealth() == health, "Vanilla damage entry is also parried");
        var protection = boss.getEffect(com.hm.efn.registries.EFNMobEffectRegistry.INVINCIBILITY_EFFECT.get());
        h.assertTrue(protection != null && protection.getDuration() == 30 && protection.getAmplifier() == 1,
            "Native parry protection effect duration/amplifier");
        h.assertTrue(boss.abilities().parryCooldown() == 20 && !patch.tryParry(boss.damageSources().mobAttack(attacker), 4),
            "One parry event starts cooldown");
        boss.discard(); attacker.discard(); h.succeed();
    }
    @GameTest(template="empty") public static void acceptedLethalDamageRefillsOnlyOneBarAndPersistsPhase(GameTestHelper h) {
        var boss = VergilEntities.VERGIL.get().create(h.getLevel());
        boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));
        boss.finalizeSpawn(h.getLevel(), h.getLevel().getCurrentDifficultyAt(boss.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
        h.getLevel().addFreshEntity(boss);
        h.assertTrue(boss.getMainHandItem().is(EFNItem.YAMATO_DMC.get()), "Nightfall's actual Yamato is equipped");
        h.assertTrue(EpicFightCapabilities.getEntityPatch(boss, VergilPatch.class) != null, "Dedicated humanoid boss patch registered");
        h.assertTrue(boss.hurt(boss.damageSources().generic(), 100000), "Lethal hit accepted");
        h.assertTrue(boss.phase()==2 && boss.isAlive() && boss.getHealth()==500, "One hit consumes one bar, never skips phases");
        h.assertTrue(!boss.hurt(boss.damageSources().generic(),100000) && boss.phase()==2, "Transition prevents consuming the next bar immediately");
        var tag = new CompoundTag(); boss.saveWithoutId(tag);
        var restored = VergilEntities.VERGIL.get().create(h.getLevel()); restored.load(tag);
        h.assertTrue(restored.phase()==2 && restored.getHealth()==500 && restored.isTransitioning(), "Save/reload preserves phase, health and transition");
        boss.discard(); restored.discard(); h.succeed();
    }
    @GameTest(template="empty") public static void phaseFourCloneIsMobOwnedAndRemovedWithBoss(GameTestHelper h) {
        var boss = VergilEntities.VERGIL.get().create(h.getLevel());
        var tag = new CompoundTag(); tag.putInt("OCCVergilPhase",4);tag.putFloat("Health",500);
        boss.readAdditionalSaveData(tag); boss.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(2,2,2)));boss.equipYamato();
        h.getLevel().addFreshEntity(boss); boss.tick();
        var echo = boss.echo();
        h.assertTrue(echo != null && echo.owner()==boss, "Fourth phase creates one boss-owned clone");
        h.assertTrue(!echo.hurt(echo.damageSources().generic(),100000), "Native Doppelganger damage immunity retained");
        boss.tick();h.assertTrue(boss.echo()==echo, "Repeated tick does not duplicate the clone");
        boss.discard();h.assertTrue(echo.isRemoved(), "Boss removal cleans up clone");h.succeed();
    }
}
