package com.voidjam.wmc.port;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class FirearmGameTests {
    private static Player shooter(GameTestHelper helper) {
        Player player = helper.makeMockPlayer();
        BlockPos origin = helper.absolutePos(new BlockPos(2, 1, 2));
        player.setPos(origin.getX() + 0.5, origin.getY(), origin.getZ() + 0.5);
        player.setYRot(0);
        player.setXRot(0);
        player.getAbilities().instabuild = false;
        player.getAbilities().invulnerable = false;
        return player;
    }

    private static IronGolem target(GameTestHelper helper) {
        IronGolem target = helper.spawn(EntityType.IRON_GOLEM, new BlockPos(2, 1, 7));
        target.setNoAi(true);
        return target;
    }

    @GameTest(template = "empty")
    public static void pairedRoundsAndPelletsAccumulate(GameTestHelper helper) {
        Player player = shooter(helper);
        IronGolem target = target(helper);
        Ballistics.fire(helper.getLevel(), player, 2, 10, 8, 0, false);
        helper.assertTrue(Math.abs(target.getHealth() - 84) < 0.01, "All eight pellets must contribute damage");
        helper.assertTrue(player.getHealth() == player.getMaxHealth(), "Shooter must not hit self");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void bulletsStopAtWalls(GameTestHelper helper) {
        Player player = shooter(helper);
        IronGolem target = target(helper);
        helper.setBlock(new BlockPos(2, 2, 4), Blocks.STONE);
        Ballistics.fire(helper.getLevel(), player, 10, 10, 1, 0, false);
        helper.assertTrue(target.getHealth() == target.getMaxHealth(), "Bullets must not hit through solid blocks");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void bulletsRespectRange(GameTestHelper helper) {
        Player player = shooter(helper);
        IronGolem target = target(helper);
        Ballistics.fire(helper.getLevel(), player, 10, 3, 1, 0, false);
        helper.assertTrue(target.getHealth() == target.getMaxHealth(), "Out-of-range entity must not be hit");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void rapidFireDoesNotLoseShotsToHurtImmunity(GameTestHelper helper) {
        Player player = shooter(helper);
        IronGolem target = target(helper);
        Ballistics.fire(helper.getLevel(), player, 3, 10, 1, 0, false);
        Ballistics.fire(helper.getLevel(), player, 3, 10, 1, 0, false);
        helper.assertTrue(Math.abs(target.getHealth() - 94) < 0.01, "Rapid rounds must each apply their damage");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void gunCooldownAndDurabilityAreEnforced(GameTestHelper helper) {
        Player player = shooter(helper);
        ItemStack stack = new ItemStack(WMCContentPort.IVORY.get());
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        FirearmItem gun = (FirearmItem) stack.getItem();
        gun.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        gun.onUseTick(helper.getLevel(), player, stack, 71999);
        gun.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        helper.assertTrue(stack.getDamageValue() == 1, "Repeated use during cooldown must not consume extra durability");
        helper.assertTrue(player.getCooldowns().isOnCooldown(gun), "Gun cooldown must be active");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void blueRoseChargeOnlyFiresOnRelease(GameTestHelper helper) {
        Player player = shooter(helper);
        ItemStack stack = new ItemStack(WMCContentPort.BLUE_ROSE.get());
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        player.setShiftKeyDown(true);
        FirearmItem gun = (FirearmItem) stack.getItem();
        gun.use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        gun.onUseTick(helper.getLevel(), player, stack, 71960);
        helper.assertTrue(stack.getDamageValue() == 0, "Charging must not fire early");
        gun.releaseUsing(stack, helper.getLevel(), player, 72000 - FirearmConfig.CHARGE_TICKS.get());
        helper.assertTrue(stack.getDamageValue() == 1, "Release must fire one charged round");
        helper.assertTrue(FirearmItem.chargeMultiplier(40, 40) == 2.25, "Full charge multiplier must be correct");
        helper.succeed();
    }

    @GameTest(template = "empty")
    public static void fireKeySessionDoesNotNeedVanillaUseFlag(GameTestHelper helper) {
        Player player = shooter(helper);
        ItemStack stack = new ItemStack(WMCContentPort.BLUE_ROSE.get());
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        FirearmItem gun = (FirearmItem) stack.getItem();
        gun.beginHeld(helper.getLevel(), player, stack, true);
        gun.tickHeld(helper.getLevel(), player, stack, true, 40);
        helper.assertTrue(!player.isUsingItem(), "Dedicated fire key must not depend on the vanilla use-item flag");
        helper.assertTrue(stack.getDamageValue() == 0, "Key charging must not fire early");
        gun.endHeld(helper.getLevel(), player, stack, true, 40);
        helper.assertTrue(stack.getDamageValue() == 1, "Releasing fire key must discharge charged round");
        helper.succeed();
    }

    @GameTest(template = "empty", timeoutTicks = 30)
    public static void rocketCollisionDamagesEntitiesAndPreservesBlocks(GameTestHelper helper) {
        for (int x = 0; x < 12; x++) for (int z = 0; z < 12; z++) helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE);
        helper.setBlock(new BlockPos(2, 2, 5), Blocks.STONE);
        Player player = shooter(helper);
        IronGolem target = helper.spawn(EntityType.IRON_GOLEM, new BlockPos(3, 1, 5));
        target.setNoAi(true);
        RocketEntity rocket = new RocketEntity(helper.getLevel(), player);
        rocket.setDeltaMovement(new Vec3(0, 0, 1.5));
        helper.getLevel().addFreshEntity(rocket);
        helper.runAtTickTime(6, () -> {
            helper.assertTrue(rocket.isRemoved(), "Rocket must detonate on collision");
            helper.assertTrue(target.getHealth() < target.getMaxHealth(), "Explosion must damage nearby entities");
            helper.assertBlockPresent(Blocks.STONE, new BlockPos(2, 2, 5));
            helper.succeed();
        });
    }
}
