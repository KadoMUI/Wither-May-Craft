package com.voidjam.wmc.port.deviltrigger;

import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.world.entity.player.Player;

public final class SinDevilTrigger {
    public static boolean hasSword(Player player) {
        var inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            if (inventory.getItem(slot).is(WMCContentPort.DEVIL_SWORD_DANTE.get())) return true;
        }
        return false;
    }
    public static void jump(Player player) {
        var motion = player.getDeltaMovement();
        player.setDeltaMovement(motion.x, SinDevilTriggerRules.jumpVelocity(motion.y), motion.z);
    }
    private SinDevilTrigger() {}
}
