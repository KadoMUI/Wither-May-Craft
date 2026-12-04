package com.voidjam.wmc.port.demon;

import com.voidjam.wmc.port.mephisto.MephistoEntities;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.event.level.ChunkEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Natural spawn rules and vanilla spawn-source replacements. */
@Mod.EventBusSubscriber(modid="wmc")
public final class DemonSpawns {
    private static final Map<ServerLevel,Set<ChunkPos>> PENDING_CHUNKS=new WeakHashMap<>();

    public static void placements(SpawnPlacementRegisterEvent event) {
        event.register(DemonEntities.STYGIAN.get(),SpawnPlacements.Type.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,DemonSpawns::nether,
            SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(DemonEntities.PROTO_ANGELO.get(),SpawnPlacements.Type.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,DemonSpawns::nether,
            SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(DemonEntities.EMPUSA.get(),SpawnPlacements.Type.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,DemonSpawns::underground,
            SpawnPlacementRegisterEvent.Operation.REPLACE);
        event.register(DemonEntities.HELL_CAINA.get(),SpawnPlacements.Type.ON_GROUND,
            Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,DemonSpawns::villageNight,
            SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private static boolean nether(EntityType<? extends Monster> type,ServerLevelAccessor world,
                                  MobSpawnType reason,BlockPos pos,RandomSource random) {
        return world.getLevel().dimension()==Level.NETHER
            && Monster.checkAnyLightMonsterSpawnRules(type,world,reason,pos,random);
    }

    private static boolean underground(EntityType<? extends Monster> type,ServerLevelAccessor world,
                                       MobSpawnType reason,BlockPos pos,RandomSource random) {
        // Converted spawners keep their native spawner rules, including light checks.
        if (reason==MobSpawnType.SPAWNER)
            return Monster.checkMonsterSpawnRules(type,world,reason,pos,random);
        return world.getLevel().dimension()==Level.OVERWORLD && pos.getY()<world.getSeaLevel()
            && !world.canSeeSky(pos) && Monster.checkMonsterSpawnRules(type,world,reason,pos,random);
    }

    private static boolean villageNight(EntityType<? extends Monster> type,ServerLevelAccessor world,
                                        MobSpawnType reason,BlockPos pos,RandomSource random) {
        ServerLevel level=world.getLevel();
        long day=Math.floorMod(level.getDayTime(),24000L);
        return level.dimension()==Level.OVERWORLD && day>=13000 && day<23000
            && world.canSeeSky(pos) && level.isCloseToVillage(pos,2)
            && Monster.checkMonsterSpawnRules(type,world,reason,pos,random);
    }

    /** Queue work until the chunk is fully available; never request a new chunk here. */
    @SubscribeEvent
    public static void chunkLoaded(ChunkEvent.Load event) {
        if (event.getLevel() instanceof ServerLevel level && event.getChunk() instanceof LevelChunk chunk) {
            synchronized(PENDING_CHUNKS) {
                PENDING_CHUNKS.computeIfAbsent(level,ignored->new HashSet<>()).add(chunk.getPos());
            }
        }
    }

    @SubscribeEvent
    public static void tick(TickEvent.LevelTickEvent event) {
        if (event.phase!=TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) return;
        Set<ChunkPos> pending;
        synchronized(PENDING_CHUNKS) { pending=PENDING_CHUNKS.remove(level); }
        if (pending==null) return;
        for (ChunkPos pos:pending) {
            LevelChunk chunk=level.getChunkSource().getChunkNow(pos.x,pos.z);
            if (chunk==null) continue;
            // Includes pending block-entity NBT as well as already instantiated spawners.
            for (BlockPos block: new HashSet<>(chunk.getBlockEntitiesPos())) {
                if (chunk.getBlockEntity(block) instanceof SpawnerBlockEntity spawner)
                    convertSpawner(level,block,spawner.getSpawner());
            }
        }
    }

    /** Covers spawners placed/edited after chunk load, including spawner minecarts. */
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void spawnerAttempt(MobSpawnEvent.PositionCheck event) {
        if (event.getSpawnType()!=MobSpawnType.SPAWNER || event.getEntity().getType()!=EntityType.CAVE_SPIDER) return;
        if (event.getSpawner()==null) return;
        BaseSpawner spawner=event.getSpawner();
        ServerLevel level=event.getLevel().getLevel();
        BlockPos pos=event.getEntity().blockPosition();
        if (spawner.getSpawnerBlockEntity()!=null) pos=spawner.getSpawnerBlockEntity().getBlockPos();
        else if (spawner.getSpawnerEntity()!=null) pos=spawner.getSpawnerEntity().blockPosition();
        convertSpawner(level,pos,spawner);
        // The current spawner loop may still hold the old SpawnData. The next
        // attempt uses the actual Empusa type and vanilla population limits.
        event.setResult(Event.Result.DENY);
    }

    private static void convertSpawner(ServerLevel level,BlockPos pos,BaseSpawner spawner) {
        CompoundTag data=spawner.save(new CompoundTag());
        if (!replaceCaveSpider(data)) return;
        spawner.load(level,pos,data);
        if (spawner.getSpawnerBlockEntity()!=null) {
            spawner.getSpawnerBlockEntity().setChanged();
            var state=level.getBlockState(pos);
            level.sendBlockUpdated(pos,state,state,3);
        }
    }

    static boolean replaceCaveSpider(CompoundTag data) {
        boolean changed=replaceType(data.getCompound("SpawnData").getCompound("entity"));
        for (Tag potential:data.getList("SpawnPotentials",Tag.TAG_COMPOUND)) {
            if (potential instanceof CompoundTag entry)
                changed|=replaceType(entry.getCompound("data").getCompound("entity"));
        }
        return changed;
    }

    private static boolean replaceType(CompoundTag entity) {
        String id=entity.getString("id");
        if ("minecraft:cave_spider".equals(id) || "cave_spider".equals(id)) {
            entity.putString("id","wmc:empusa");
            return true;
        }
        // Existing spawner NBT stores a literal entity ID, outside Forge's
        // saved-registry snapshot. Migrate only known WMC entity types.
        if(id.startsWith("occ:")) {
            var replacement=net.minecraft.resources.ResourceLocation.tryParse("wmc:"+id.substring(4));
            if(replacement!=null && net.minecraftforge.registries.ForgeRegistries.ENTITY_TYPES.containsKey(replacement)) {
                entity.putString("id",replacement.toString());
                return true;
            }
        }
        return false;
    }

    /** Retain vanilla insomnia scheduling and pack size by using the phantom's
     * actual spawn attempt, rather than starting a second independent timer. */
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void replacePhantom(MobSpawnEvent.FinalizeSpawn event) {
        if (event.getSpawnType()!=MobSpawnType.NATURAL || event.getEntity().getType()!=EntityType.PHANTOM
            || event.isSpawnCancelled() || !(event.getLevel() instanceof ServerLevel level)) return;
        event.setSpawnCancelled(true);
        if (level.getDifficulty()==Difficulty.PEACEFUL) return;
        Entity phantom=event.getEntity();
        var mephisto=MephistoEntities.MEPHISTO.get().create(level);
        if (mephisto==null) return;
        // Mephisto needs more clearance than a phantom. Test nearby spaces in
        // the same loaded column; suppress the phantom even if none fits.
        for (int offset=0;offset<=4;offset++) {
            mephisto.moveTo(phantom.getX(),phantom.getY()+offset,phantom.getZ(),phantom.getYRot(),0);
            if (mephisto.getBoundingBox().maxY>level.getMaxBuildHeight()
                || !level.getWorldBorder().isWithinBounds(mephisto.getBoundingBox())
                || !level.noCollision(mephisto) || !level.isUnobstructed(mephisto)) continue;
            ForgeEventFactory.onFinalizeSpawn(mephisto,level,level.getCurrentDifficultyAt(mephisto.blockPosition()),
                MobSpawnType.NATURAL,null,null);
            if (level.addFreshEntity(mephisto)) return;
            break;
        }
        mephisto.discard();
    }

    private DemonSpawns() {}
}
