package com.voidjam.wmc.port.client;

import java.util.Objects;
import com.voidjam.wmc.port.music.CombatMusicNetwork;
import com.voidjam.wmc.port.music.CombatMusicSounds;
import com.voidjam.wmc.port.music.CombatMusicState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wmc", value = Dist.CLIENT)
public final class CombatMusicClient {
    private static final CombatMusicState STATE = new CombatMusicState();
    private static final RandomSource RANDOM = RandomSource.create();
    private static ClientLevel level;
    private static boolean combat, vergil, dante, trish, lady, nero;
    private static String current;
    private static Track sound;
    private static int retryAfter;

    private static final class Track extends AbstractTickableSoundInstance {
        Track(String name) {
            super(CombatMusicSounds.track(name), SoundSource.MUSIC, RandomSource.create());
            looping = true; delay = 0; volume = 1; pitch = 1;
            relative = true; attenuation = SoundInstance.Attenuation.NONE;
        }
        @Override public void tick() {}
    }
    public static void receive(CombatMusicNetwork.State packet) {
        var mc = Minecraft.getInstance();
        if (mc.level == null || !mc.level.dimension().location().equals(packet.dimension())) return;
        if (level != mc.level) { clear(); level = mc.level; }
        combat = packet.combat(); vergil = packet.vergil(); dante = packet.dante();
        trish = packet.trish(); lady = packet.lady(); nero = packet.nero();
    }
    @SubscribeEvent public static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        var mc = Minecraft.getInstance();
        if (level != mc.level) { clear(); level = mc.level; }
        if (mc.player == null || mc.level == null || !mc.player.isAlive() || mc.player.isSpectator()) { clear(); return; }
        if (mc.isPaused()) return;
        String desired = STATE.update(combat, vergil, dante, trish, lady, nero,
            DevilTriggerClient.isActive(mc.player), RANDOM::nextInt);
        if (!Objects.equals(current, desired)) {
            if (sound != null) mc.getSoundManager().stop(sound);
            sound = null; current = desired; retryAfter = 0;
            if (desired != null) mc.getMusicManager().stopPlaying();
        }
        // Also recover after a resource reload, without choosing another song.
        if (current != null && (sound == null || !mc.getSoundManager().isActive(sound))
                && mc.player.tickCount >= retryAfter) {
            sound = new Track(current);
            mc.getSoundManager().play(sound);
            retryAfter = mc.player.tickCount + 40;
        }
    }
    @SubscribeEvent public static void music(PlaySoundEvent event) {
        var incoming = event.getSound();
        if (current != null && incoming != null && incoming.getSource() == SoundSource.MUSIC && !(incoming instanceof Track))
            event.setSound(null);
    }
    @SubscribeEvent public static void logout(ClientPlayerNetworkEvent.LoggingOut event) { clear(); level = null; }
    private static void clear() {
        if (sound != null) Minecraft.getInstance().getSoundManager().stop(sound);
        sound = null; current = null; combat = false; vergil = false; dante = false;
        trish = false; lady = false; nero = false; retryAfter = 0; STATE.reset();
    }
    private CombatMusicClient() {}
}
