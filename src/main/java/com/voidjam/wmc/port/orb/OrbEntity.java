package com.voidjam.wmc.port.orb;

import java.util.Comparator;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;

public final class OrbEntity extends Entity {
    private final OrbKind kind;
    private int age;
    private int amount = 1;

    public OrbEntity(EntityType<? extends OrbEntity> type, Level level, OrbKind kind) {
        super(type, level);
        this.kind = kind;
        setNoGravity(true);
    }

    public OrbKind kind() { return kind; }
    @Override protected void defineSynchedData() {}
    @Override protected void readAdditionalSaveData(CompoundTag tag) {
        age = Math.max(0, tag.getInt("Age"));
        amount = Math.max(1, Math.min(10000, tag.getInt("Amount")));
    }
    @Override protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Age", age);
        tag.putInt("Amount", amount);
    }
    @Override public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }

    public static void spawn(ServerLevel level, OrbKind kind, Vec3 position, int amount) {
        OrbEntity orb = OrbEntities.TYPES.get(kind).get().create(level);
        if (orb == null) return;
        orb.amount = Math.max(1, Math.min(10000, amount));
        orb.setPos(position.x, position.y, position.z);
        level.addFreshEntity(orb);
    }

    private static boolean eligible(ServerPlayer player) {
        return player.isAlive() && !player.isSpectator();
    }

    @Override public void tick() {
        super.tick();
        if (!(level() instanceof ServerLevel server) || isRemoved()) return;
        if (++age >= 6000) { discard(); return; }
        if (age < 10) { move(MoverType.SELF, new Vec3(0, -.12, 0)); return; }
        var target = server.getEntitiesOfClass(ServerPlayer.class, getBoundingBox().inflate(3), OrbEntity::eligible)
            .stream().min(Comparator.comparingDouble(this::distanceToSqr)).orElse(null);
        if (target == null) { move(MoverType.SELF, new Vec3(0, -.12, 0)); return; }
        Vec3 difference = target.position().add(0, .5, 0).subtract(position());
        if (difference.lengthSqr() < .81) {
            collect(target);
        } else {
            move(MoverType.SELF, difference.normalize().scale(.25));
        }
    }

    @Override public void playerTouch(net.minecraft.world.entity.player.Player player) {
        if (age >= 10 && player instanceof ServerPlayer server && eligible(server)) collect(server);
    }
    private void collect(ServerPlayer player) {
        if (isRemoved()) return;
        OrbProgress.collect(player, kind, amount);
        playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, .5F, 1.15F);
        discard();
    }
}
