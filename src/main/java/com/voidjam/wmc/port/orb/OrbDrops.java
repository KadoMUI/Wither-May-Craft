package com.voidjam.wmc.port.orb;

import com.voidjam.wmc.port.dante.DanteEntity;
import com.voidjam.wmc.port.finalboss.FinalBossEntity;
import com.voidjam.wmc.port.lady.LadyEntity;
import com.voidjam.wmc.port.nero.NeroEntity;
import com.voidjam.wmc.port.trish.TrishEntity;
import com.voidjam.wmc.port.vergil.VergilDoppelgangerEntity;
import com.voidjam.wmc.port.vergil.VergilEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wmc")
public final class OrbDrops {
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void drops(LivingDropsEvent event) {
        var entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel level)
            || !(event.getSource().getEntity() instanceof ServerPlayer player)
            || player.isSpectator() || !(entity instanceof Enemy)
            || entity instanceof VergilDoppelgangerEntity) return;

        boolean boss = entity instanceof DanteEntity || entity instanceof VergilEntity
            || entity instanceof NeroEntity || entity instanceof LadyEntity || entity instanceof TrishEntity
            || entity instanceof FinalBossEntity;
        Vec3 position = entity.position().add(0, .15, 0);
        OrbEntity.spawn(level, OrbKind.RED, position, boss ? 10 : 1);
        if (boss) {
            OrbEntity.spawn(level, OrbKind.BLUE, position.add(.5, 0, 0), 1);
            OrbEntity.spawn(level, OrbKind.PURPLE, position.add(-.5, 0, 0), 1);
            OrbEntity.spawn(level, OrbKind.GOLD, position.add(0, 0, .5), 1);
        } else {
            if (level.random.nextFloat() < .15F) OrbEntity.spawn(level, OrbKind.GREEN, position.add(.3, 0, 0), 1);
            if (level.random.nextFloat() < .15F) OrbEntity.spawn(level, OrbKind.WHITE, position.add(-.3, 0, 0), 1);
        }
    }
    private OrbDrops() {}
}
