package com.voidjam.wmc.port.epicfight;

import java.util.UUID;
import com.mojang.authlib.GameProfile;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.deviltrigger.DevilTrigger;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class DevilTriggerGameTests {
    @GameTest(template="empty") public static void toggleBoostsWithoutStackingAndRestoresEquipment(GameTestHelper h) {
        var player = player(h, 1, 100);
        var equipment = net.minecraft.world.item.Items.DIAMOND_CHESTPLATE.getDefaultInstance();
        equipment.setDamageValue(7); player.setItemSlot(EquipmentSlot.CHEST, equipment);
        double damage = player.getAttributeValue(Attributes.ATTACK_DAMAGE);
        double speed = player.getAttributeValue(Attributes.MOVEMENT_SPEED);
        h.assertTrue(DevilTrigger.toggle(player), "Ready gauge activates");
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.ATTACK_DAMAGE) - damage * 1.5) < .00001, "50% melee bonus");
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.MOVEMENT_SPEED) - speed * 1.25) < .00001, "25% speed bonus");
        DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(player.getItemBySlot(EquipmentSlot.CHEST).is(WMCContentPort.DT_CHESTPLATE.get()), "DT armor equips");
        DevilTrigger.toggle(player);
        h.assertTrue(player.getItemBySlot(EquipmentSlot.CHEST).is(net.minecraft.world.item.Items.DIAMOND_CHESTPLATE) && player.getItemBySlot(EquipmentSlot.CHEST).getDamageValue() == 7, "Original armor restored");
        DevilTrigger.toggle(player);
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.ATTACK_DAMAGE) - damage * 1.5) < .00001, "Repeated toggles do not stack");
        DevilTrigger.death(new LivingDeathEvent(player, player.damageSources().generic()));
        h.assertTrue(player.getAttributeValue(Attributes.ATTACK_DAMAGE) == damage && player.getAttributeValue(Attributes.MOVEMENT_SPEED) == speed,
            "Death removes temporary modifiers");
        h.assertTrue(DevilTrigger.meter(player).charge() == 0 && !DevilTrigger.meter(player).active(), "Death clears gauge and form");
        h.succeed();
    }
    @GameTest(template="empty") public static void inventorySwordUpgradesAndDowngradesActiveDT(GameTestHelper h) {
        var player = player(h, 3, 100);
        double damage = player.getAttributeValue(Attributes.ATTACK_DAMAGE);
        double speed = player.getAttributeValue(Attributes.MOVEMENT_SPEED);
        DevilTrigger.toggle(player);
        player.getInventory().setItem(20, WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
        DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.ATTACK_DAMAGE) - damage * 2) < .00001, "Inventory DSD grants Sin damage");
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.MOVEMENT_SPEED) - speed * 1.35) < .00001, "Sin adds ten speed percentage points");
        player.getInventory().setItem(21, WMCContentPort.DEVIL_SWORD_DANTE.get().getDefaultInstance());
        DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.ATTACK_DAMAGE) - damage * 2) < .00001, "Multiple DSDs do not stack");
        player.getInventory().setItem(20, net.minecraft.world.item.ItemStack.EMPTY);
        player.getInventory().setItem(21, net.minecraft.world.item.ItemStack.EMPTY);
        DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(Math.abs(player.getAttributeValue(Attributes.ATTACK_DAMAGE) - damage * 1.5) < .00001, "Removing DSD restores ordinary DT");
        DevilTrigger.toggle(player);
        h.assertTrue(player.getAttributeValue(Attributes.ATTACK_DAMAGE) == damage && player.getAttributeValue(Attributes.MOVEMENT_SPEED) == speed, "Exiting removes all DT/Sin modifiers");
        h.succeed();
    }
    @GameTest(template="empty") public static void serverTicksDrainHealAndEndTheForm(GameTestHelper h) {
        var player = player(h, 2, 30); player.setHealth(5);
        h.assertTrue(DevilTrigger.toggle(player), "Minimum charge activates");
        for (int i = 0; i < 19; i++) DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(player.getHealth() == 5, "No healing before twentieth tick");
        DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(player.getHealth() == 7 && DevilTrigger.meter(player).charge() == 25, "One second heals two HP and drains five charge");
        for (int i = 20; i < 120; i++) DevilTrigger.tick(new TickEvent.PlayerTickEvent(TickEvent.Phase.END, player));
        h.assertTrue(!DevilTrigger.meter(player).active() && DevilTrigger.meter(player).charge() == 0 && player.getHealth() == 17,
            "Six-second minimum transformation drains completely and heals once per second");
        h.succeed();
    }
    @GameTest(template="empty") public static void damagePipelineChargesFromAvailableTargetHealth(GameTestHelper h) {
        var player = player(h, 3, 0);
        var zombie = new Zombie(h.getLevel()); zombie.setHealth(10);
        zombie.setPos(player.getX(), player.getY(), player.getZ()); h.getLevel().addFreshEntity(zombie);
        zombie.hurt(player.damageSources().playerAttack(player), 100);
        h.assertTrue(DevilTrigger.meter(player).charge() == 10, "Overkill charges only the target's available health");
        h.assertTrue(!DevilTrigger.toggle(player), "Sub-threshold gauge cannot transform");
        zombie.discard(); h.succeed();
    }
    @GameTest(template="empty") public static void orbEffectsAndGoldRevival(GameTestHelper h) {
        var player = player(h, 8, 0);
        player.getPersistentData().remove("wmc.orbs");
        var base = player.getMaxHealth();
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.BLUE, 2);
        h.assertTrue(player.getMaxHealth() == base + 2, "Blue orbs add one max HP each");
        player.setHealth(5);
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.GREEN, 1);
        h.assertTrue(player.getHealth() == 11, "Green restores six HP");
        int capacity = DevilTrigger.meter(player).capacity();
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.PURPLE, 1);
        h.assertTrue(DevilTrigger.meter(player).capacity() == Math.min(999, capacity + 25), "Purple adds capacity");
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.WHITE, 1);
        h.assertTrue(DevilTrigger.meter(player).charge() == 50, "White grants 50 charge");
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.RED, 10);
        h.assertTrue(com.voidjam.wmc.port.orb.OrbProgress.red(player) == 10, "Red increments currency");
        com.voidjam.wmc.port.orb.OrbProgress.collect(player, com.voidjam.wmc.port.orb.OrbKind.GOLD, 1);
        player.setHealth(0);
        var death = new LivingDeathEvent(player, player.damageSources().generic());
        com.voidjam.wmc.port.orb.OrbProgress.revive(death);
        h.assertTrue(death.isCanceled() && player.getHealth() == player.getMaxHealth(), "Gold prevents death with full HP");
        h.assertTrue(player.getEffect(net.minecraft.world.effect.MobEffects.ABSORPTION).getAmplifier() == 1, "Absorption II");
        h.assertTrue(DevilTrigger.meter(player).charge() == DevilTrigger.meter(player).capacity(), "Gold fills DT");
        h.assertTrue(com.voidjam.wmc.port.orb.OrbProgress.gold(player) == 0, "One gold consumed");
        h.succeed();
    }
    private static ServerPlayer player(GameTestHelper h, int id, double charge) {
        var player = FakePlayerFactory.get(h.getLevel(), new GameProfile(new UUID(0x443354L, id), "OccDT" + id));
        var state = new CompoundTag(); state.putDouble("charge", charge);
        player.getPersistentData().put("occ.devil_trigger", state);
        player.getAbilities().invulnerable = false;
        return player;
    }
}
