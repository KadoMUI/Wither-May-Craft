package com.voidjam.wmc.port.epicfight;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import com.voidjam.wmc.port.epicfight.animation.BasicMultipleAttackAnimation;
import com.voidjam.wmc.port.epicfight.animation.LegacyDamageSource;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.world.damagesource.EpicFightDamageTypeTags;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.api.animation.types.EntityState;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.damagesource.EpicFightDamageSource;
import yesman.epicfight.world.damagesource.StunType;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class LegacyAttackGameTests {
    @GameTest(template = "empty")
    public static void originalCombatClipsAndPhaseBoundaries(GameTestHelper helper) {
        check(helper, LegacyCombatAnimations.AGONY_CLAWSTRIKE, 1.8333F, 0.05F);
        check(helper, LegacyCombatAnimations.HERRSCHER_AUSROTTUNG, 1.5F, 0.05F);
        check(helper, LegacyCombatAnimations.KATANA_DASH, 2.0F, 0.05F);
        check(helper, LegacyCombatAnimations.RUINE_AUTO_2, 1.7667F, 0.1F);
        check(helper, LegacyCombatAnimations.RUINE_AUTO_3, 2.15F, 0.05F);
        check(helper, LegacyCombatAnimations.TORMENT_AUTO_1, 1.3167F, 0.15F);
        check(helper, LegacyCombatAnimations.TORMENT_AUTO_2, 1.65F, 0.2F);
        check(helper, LegacyCombatAnimations.TORMENT_BERSERK_CONVERT, 2.5F, 0.05F);
        check(helper, LegacyCombatAnimations.TORMENT_CHARGED_ATTACK_2, 3.0F, 0.05F);
        BasicMultipleAttackAnimation attack = LegacyCombatAnimations.TORMENT_AUTO_1.get();
        helper.assertTrue(attack.getState(EntityState.ATTACKING, null, 0.605F), "Original contact + 0.01 seconds must remain active");
        helper.assertTrue(!attack.getState(EntityState.ATTACKING, null, 0.611F), "Contact grace must end at the original boundary");
        helper.assertTrue(!attack.getState(EntityState.CAN_SKILL_EXECUTION, null, 0.605F), "Skill lock must include the contact grace");
        helper.assertTrue(attack.getState(EntityState.CAN_SKILL_EXECUTION, null, 0.611F), "Skill lock must end at the original boundary");
        helper.assertTrue(!attack.getState(EntityState.TURNING_LOCKED, null, 0.3F), "WoM overrides the inherited turning lock");
        var ruine = LegacyCombatAnimations.RUINE_AUTO_2.get();
        helper.assertTrue(ruine.getPhaseByTime(0.299F) != ruine.getPhaseByTime(0.3F), "First Ruine phase ends at 0.3");
        helper.assertTrue(ruine.getPhaseByTime(0.649F) != ruine.getPhaseByTime(0.65F), "Second Ruine phase ends at 0.65");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void stunDecayDistinguishesAirGroundAndRepeatedPhases(GameTestHelper helper) {
        Zombie entity = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 2));
        entity.setNoAi(true);
        entity.tickCount = 100;
        LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
        helper.assertTrue(patch != null, "Epic Fight must attach a patch to the fixture");
        BasicMultipleAttackAnimation attack = LegacyCombatAnimations.TORMENT_AUTO_1.get();
        AttackAnimation.Phase phase = attack.getPhaseByTime(0.3F);
        EpicFightDamageSource source = patch.getDamageSource(attack.getAccessor(), InteractionHand.MAIN_HAND);
        source.setStunType(StunType.HOLD);
        String id = Integer.toString(attack.getAccessor().id());
        helper.setBlock(new BlockPos(2, 0, 2), Blocks.STONE);
        decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:999999-0.9", 0.64F);
        helper.setBlock(new BlockPos(2, 0, 2), Blocks.AIR);
        decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:999999-0.9", 0.72F);
        helper.setBlock(new BlockPos(2, 0, 2), Blocks.STONE);
        decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:" + id + "-" + phase.contact, 0.384F);
        decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:" + id + "-0.1", 0.784F);
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void resolvedImpactDoesNotApplyPhaseModifiersTwice(GameTestHelper helper) {
        Zombie entity = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 2));
        entity.setNoAi(true);
        LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
        EpicFightDamageSource original = patch.getDamageSource(LegacyCombatAnimations.TORMENT_AUTO_1, InteractionHand.MAIN_HAND);
        original.setBaseImpact(4.0F).attachImpactModifier(ValueModifier.multiplier(2.0F));
        original.attachDamageModifier(ValueModifier.multiplier(1.5F));
        original.addRuntimeTag(EpicFightDamageTypeTags.WEAPON_INNATE);
        LegacyDamageSource source = new LegacyDamageSource(original);
        helper.assertTrue(source.getImpact() == 8.0F, "Initial phase modifier must apply once");
        source.setImpact(2.4F);
        helper.assertTrue(source.calculateImpact() == 2.4F, "Legacy assignment must replace resolved impact");
        source.setImpact(0.0F);
        source.setImpact(5.0F);
        helper.assertTrue(source.calculateImpact() == 5.0F, "Zero impact must support later direct assignment");
        source.attachImpactModifier(ValueModifier.multiplier(2.0F));
        helper.assertTrue(source.calculateImpact() == 10.0F, "Later impact modifiers must affect the assigned value");
        helper.assertTrue(source.calculateDamageAgainst(entity, entity, 10.0F) == 15.0F, "Damage modifiers must survive the adapter");
        helper.assertTrue(source.is(EpicFightDamageTypeTags.WEAPON_INNATE), "Runtime damage tags must survive the adapter");
        helper.assertTrue(source.getAnimation() == original.getAnimation(), "Animation metadata must survive the adapter");
        helper.succeed();
    }

    private static void decay(GameTestHelper helper, BasicMultipleAttackAnimation attack, Zombie entity,
                              EpicFightDamageSource source, AttackAnimation.Phase phase, String tag, float expected) {
        entity.getTags().removeIf(value -> value.startsWith("anti_stunlock:"));
        entity.addTag(tag);
        float actual = attack.applyAntiStunLock(entity, 1.0F, source, phase, tag, "unused");
        helper.assertTrue(Math.abs(actual - expected) < 0.00001F, "Original stun decay for " + tag + ": " + actual);
        helper.assertTrue(!entity.getTags().contains(tag), "Old history tag must be replaced");
        helper.assertTrue(entity.getTags().stream().filter(value -> value.startsWith("anti_stunlock:")).count() == 1,
                "One updated history tag must remain");
    }

    private static void check(GameTestHelper helper, AnimationAccessor<? extends AttackAnimation> accessor,
                              float duration, float transition) {
        AttackAnimation animation = accessor.get();
        helper.assertTrue(Math.abs(animation.getTotalTime() - duration) < 0.0001F, accessor.registryName() + " original duration");
        helper.assertTrue(animation.getTransitionTime() == transition, accessor.registryName() + " original transition");
        helper.assertTrue(!animation.isRepeat(), accessor.registryName() + " attack must not loop");
    }
}
