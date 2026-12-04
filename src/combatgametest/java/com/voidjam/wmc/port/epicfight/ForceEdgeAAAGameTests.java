package com.voidjam.wmc.port.epicfight;

import com.voidjam.wmc.port.epicfight.client.forceedge.ForceEdgeTrailModel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraft.resources.ResourceLocation;

@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class ForceEdgeAAAGameTests {
    @GameTest(template="empty") public static void forceEdgeUsesOwnedTrailWithoutACG(GameTestHelper helper) {
        helper.assertTrue(!ModList.get().isLoaded("epicacg"), "ACG is absent from the runtime");
        helper.assertTrue(ForgeRegistries.PARTICLE_TYPES.getValue(new ResourceLocation("wmc", "forceedge_aaa_trail")) == LegacyParticles.FORCE_EDGE_TRAIL.get(), "WMC trail registry resolves");
        helper.succeed();
    }
    @GameTest(template="empty") public static void ribbonEncodingPreservesACGVertices(GameTestHelper helper) {
        var model = new ForceEdgeTrailModel();
        var camera = new Vec3(10, 20, 30);
        model.quad(new Vec3(11,22,33), new Vec3(11,23,33), new Vec3(12,23,33), new Vec3(12,22,33),
                camera, -.1F, .9F, 0, 190F/255, 1, .5F, 1);
        var data = ByteBuffer.wrap(model.encode()).order(ByteOrder.LITTLE_ENDIAN);
        helper.assertTrue(data.getInt()==5 && data.getFloat()==1 && data.getInt()==1 && data.getInt()==1 && data.getInt()==4, "Model v5 header has one frame and four vertices");
        helper.assertTrue(data.getFloat()==1 && data.getFloat()==2 && data.getFloat()==3, "World and camera coordinates retain original float conversion");
        data.position(20+48);
        helper.assertTrue(data.getFloat()==-.1F && data.getFloat()==1 && data.getInt()==0x7FFFBE00, "Original UV and fullbright cyan color/alpha encoded without color correction");
        data.position(20+4*60);
        helper.assertTrue(data.getInt()==2, "Two triangles per original quad");
        int[] expected={0,1,2,0,2,3};for(int index:expected) helper.assertTrue(data.getInt()==index,"Original quad diagonal preserved");
        helper.assertTrue(data.position()==data.capacity(), "No unexpected model trailing data");
        helper.succeed();
    }
}
