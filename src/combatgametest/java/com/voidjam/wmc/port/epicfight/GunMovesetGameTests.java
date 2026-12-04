package com.voidjam.wmc.port.epicfight;

import java.util.List;
import java.util.Map;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.item.CapabilityItem;
import yesman.epicfight.world.capabilities.item.WeaponCapability;
import yesman.epicfight.world.damagesource.StunType;

@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class GunMovesetGameTests {
    @GameTest(template="empty") public static void allThreeFirearmsResolveTheirOriginalSlots(GameTestHelper h) throws Exception {
        check(h, EpicFightCapabilities.getItemStackCapability(WMCContentPort.BLUE_ROSE.get().getDefaultInstance()), List.of(
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_DASH,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT));
        check(h, EpicFightCapabilities.getItemStackCapability(WMCContentPort.COYOTE.get().getDefaultInstance()), List.of(
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT));
        check(h, EpicFightCapabilities.getItemStackCapability(WMCContentPort.RPG.get().getDefaultInstance()), List.of(
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_3,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_DASH,
            LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT));
        h.succeed();
    }

    @GameTest(template="empty") public static void chargedLaserRetainsOriginalPhaseAndDamage(GameTestHelper h) {
        var animation = LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_3.get();
        h.assertTrue(animation.phases.length == 1, "Original laser has one phase");
        var phase = animation.phases[0];
        h.assertTrue(phase.preDelay == 0.7F && phase.contact == 0.75F && phase.recovery == 1.2F, "Original laser phase timings");
        h.assertTrue(ValueModifier.calculator().attach(phase.getProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER).orElseThrow()).getResult(10) == 20, "Original 2x damage");
        h.assertTrue(ValueModifier.calculator().attach(phase.getProperty(AnimationProperty.AttackPhaseProperty.MAX_STRIKES_MODIFIER).orElseThrow()).getResult(3) == 12, "Original 4x maximum strikes");
        h.assertTrue(phase.getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).orElseThrow() == StunType.NONE, "Original no-stun laser");
        h.succeed();
    }

    private static void check(GameTestHelper h, CapabilityItem capability, List<?> expected) throws Exception {
        var field = WeaponCapability.class.getDeclaredField("autoAttackMotions");
        field.setAccessible(true);
        var combos = (Map<?, ?>)field.get(capability);
        h.assertTrue(expected.equals(combos.get(CapabilityItem.Styles.TWO_HAND)), "Original ordered gun attack slots");
        h.assertTrue(List.of(Animations.SWORD_MOUNT_ATTACK).equals(combos.get(CapabilityItem.Styles.MOUNT)), "Original mounted attack");
    }
}
