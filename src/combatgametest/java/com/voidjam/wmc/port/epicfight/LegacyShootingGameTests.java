package com.voidjam.wmc.port.epicfight;
import com.voidjam.wmc.port.epicfight.animation.EnderblasterShootAttackAnimation;
import com.voidjam.wmc.port.epicfight.projectile.LegacyEnderBullet;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import yesman.epicfight.api.animation.types.AttackAnimation;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
import yesman.epicfight.world.damagesource.StunType;
@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class LegacyShootingGameTests {
 @GameTest(template = "empty")
 public static void originalAimClipsLoadWithAllPitchVariants(GameTestHelper helper) {
  for (var accessor : java.util.List.of(LegacyLivingAnimations.ENDERBLASTER_ONEHAND_AIMING,
       LegacyLivingAnimations.ENDERBLASTER_TWOHAND_AIMING)) {
   var aim = accessor.get();
   for (var clip : java.util.List.of(aim, aim.lookUp, aim.lookDown, aim.lying)) {
    helper.assertTrue(Math.abs(clip.getTotalTime() - 2.0f) < 0.00001f, "Original aiming clip duration");
    helper.assertTrue(Math.abs(clip.getTransitionTime() - 0.15f) < 0.00001f, "Original aiming transition");
   }
  }
  helper.succeed();
 }
 @GameTest(template = "empty")
 public static void shootingHistoryUsesOriginalDistinctDecay(GameTestHelper helper) {
  Zombie entity = helper.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 2));
  entity.setNoAi(true); entity.tickCount = 100;
  LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
  EnderblasterShootAttackAnimation attack = LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT.get();
  var phase = attack.getPhaseByTime(0.1f);
  var source = patch.getDamageSource(attack.getAccessor(), InteractionHand.MAIN_HAND);
  source.setStunType(StunType.HOLD);
  helper.setBlock(new BlockPos(2, 0, 2), Blocks.AIR);
  decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:999999-0.9", 0.76f);
  helper.setBlock(new BlockPos(2, 0, 2), Blocks.STONE);
  decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:999999-0.9", 0.64f);
  String id = Integer.toString(attack.getAccessor().id());
  decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:" + id + "-" + phase.contact, 0.384f);
  decay(helper, attack, entity, source, phase, "anti_stunlock:0.8:80:" + id + "-0.1", 0.784f);
  helper.succeed();
 }
 @GameTest(template = "empty")
 public static void legacyBulletAcceleratesAndExpiresAtOriginalSpeedThreshold(GameTestHelper helper) {
  var bullet = new LegacyEnderBullet(LegacyEntities.LEGACY_ENDERBLAST.get(), helper.getLevel());
  var pos = helper.absolutePos(new BlockPos(2, 10, 2));
  bullet.setPos(pos.getX(), pos.getY(), pos.getZ());
  bullet.setDeltaMovement(4.0, 0.0, 0.0);
  bullet.tick();
  helper.assertTrue(Math.abs(bullet.getDeltaMovement().x - 6.0) < 0.00001, "Original inertia multiplies launch speed by 1.5");
  helper.assertTrue(!bullet.isRemoved(), "Original launch speed survives the first tick");
  bullet.setDeltaMovement(70.0, 0.0, 0.0);
  bullet.tick();
  helper.assertTrue(bullet.isRemoved(), "Original projectile expires above total absolute speed 100");
  helper.succeed();
 }
 private static void decay(GameTestHelper helper, EnderblasterShootAttackAnimation attack, Zombie entity,
    yesman.epicfight.world.damagesource.EpicFightDamageSource source, AttackAnimation.Phase phase, String tag, float expected) {
  entity.getTags().removeIf(value -> value.startsWith("anti_stunlock:")); entity.addTag(tag);
  float actual = attack.applyAntiStunLock(entity, 1.0f, source, phase, tag, "unused");
  helper.assertTrue(Math.abs(actual - expected) < 0.00001f, "Original shooting decay: " + actual + " != " + expected);
  helper.assertTrue(!entity.getTags().contains(tag), "Original history tag replaced");
 }
 @GameTest(template = "empty")
 public static void originalShootingClipsLoadWithLegacyDurationsAndPhases(GameTestHelper helper) {
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT.get(), 1.0f, 0.05f, 2);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT.get(), 0.75f, 0.05f, 1);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_1.get(), 1.2f, 0.05f, 3);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_ONEHAND_SHOOT_DASH.get(), 1.5f, 0.05f, 3);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT.get(), 2.35f, 0.01f, 6);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_TWOHAND_PISTOLERO.get(), 2.5f, 0.05f, 6);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_2.get(), 1.6333f, 0.05f, 8);
  clip(helper, LegacyShootingAnimations.ENDERBLASTER_TWOHAND_SHOOT_3.get(), 2.0f, 0.05f, 6);
  helper.succeed();
 }
 private static void clip(GameTestHelper helper, AttackAnimation animation, float duration, float transition, int phases) {
  helper.assertTrue(Math.abs(animation.getTotalTime() - duration) < 0.0001f, "Legacy clip duration: " + animation.getAccessor().registryName());
  helper.assertTrue(Math.abs(animation.getTransitionTime() - transition) < 0.0001f, "Legacy transition time");
  helper.assertTrue(animation.phases.length == phases, "Legacy phase count");
 }
 @GameTest(template = "empty")
 public static void legacyProjectileBypassesRecoveryAndRetainsIntegerSweepingMultiplier(GameTestHelper helper) {
  Zombie owner = helper.spawn(EntityType.ZOMBIE, new BlockPos(1, 1, 1));
  Zombie target = helper.spawn(EntityType.ZOMBIE, new BlockPos(3, 1, 3));
  owner.setNoAi(true); target.setNoAi(true);
  target.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR).setBaseValue(0.0);
  var item = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_SWORD);
  item.enchant(net.minecraft.world.item.enchantment.Enchantments.SWEEPING_EDGE, 3);
  owner.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, item);
  var bullet = new TestBullet(helper.getLevel()); bullet.setOwner(owner);
  target.invulnerableTime = 42;
  float before = target.getHealth();
  bullet.hit(target);
  helper.assertTrue(Math.abs(before - target.getHealth() - 7.0f) < 0.0001f,
      "Original integer division means sweeping III retains the seven-damage projectile hit");
  helper.assertTrue(target.invulnerableTime == 42, "Original recovery counter is restored after projectile hit");
  helper.succeed();
 }
 private static final class TestBullet extends LegacyEnderBullet {
  TestBullet(net.minecraft.world.level.Level level) { super(LegacyEntities.LEGACY_ENDERBLAST.get(), level); }
  void hit(Zombie target) { onHitEntity(new net.minecraft.world.phys.EntityHitResult(target)); }
 }
 private LegacyShootingGameTests() {}
}
