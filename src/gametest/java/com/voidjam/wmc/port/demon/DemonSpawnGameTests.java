package com.voidjam.wmc.port.demon;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("wmc")
@PrefixGameTestTemplate(false)
public final class DemonSpawnGameTests {
    private static CompoundTag spawnData(String id) {
        CompoundTag data=new CompoundTag();
        CompoundTag entity=new CompoundTag();
        entity.putString("id",id);
        data.put("entity",entity);
        return data;
    }
    private static CompoundTag potential(String id,int weight) {
        CompoundTag entry=new CompoundTag();
        entry.put("data",spawnData(id));
        entry.putInt("weight",weight);
        return entry;
    }
    @GameTest(template="empty")
    public static void convertsCaveSpiderSpawnerWithoutResettingItsSettings(GameTestHelper helper) {
        CompoundTag spawner=new CompoundTag();
        spawner.putShort("Delay",(short)73);
        spawner.putShort("MaxNearbyEntities",(short)6);
        spawner.put("SpawnData",spawnData("minecraft:cave_spider"));
        ListTag potentials=new ListTag();
        potentials.add(potential("minecraft:cave_spider",3));
        potentials.add(potential("minecraft:zombie",2));
        spawner.put("SpawnPotentials",potentials);
        helper.assertTrue(DemonSpawns.replaceCaveSpider(spawner),"Cave spider spawn data must be converted");
        helper.assertTrue("wmc:empusa".equals(spawner.getCompound("SpawnData").getCompound("entity").getString("id")),
            "Current spawn must be Empusa");
        helper.assertTrue("wmc:empusa".equals(potentials.getCompound(0).getCompound("data").getCompound("entity").getString("id")),
            "Future cave spider entries must be Empusa");
        helper.assertTrue("minecraft:zombie".equals(potentials.getCompound(1).getCompound("data").getCompound("entity").getString("id")),
            "Other spawner types must be retained");
        helper.assertTrue(spawner.getShort("Delay")==73 && spawner.getShort("MaxNearbyEntities")==6
                && potentials.getCompound(0).getInt("weight")==3,"Timers, limits and weights must be retained");
        helper.assertTrue(!DemonSpawns.replaceCaveSpider(spawner),"Repeated conversion must be idempotent");
        helper.succeed();
    }
}
