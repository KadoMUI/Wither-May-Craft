package com.voidjam.wmc.port.epicfight.client.forceedge;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;

/** Effekseer model v5: one frame, unlit vertex colors, exact ACG quad UVs. */
public final class ForceEdgeTrailModel {
    private final List<Vertex> vertices = new ArrayList<>();
    private record Vertex(float x, float y, float z, float u, float v, int rgba) {}

    public void quad(Vec3 a, Vec3 b, Vec3 c, Vec3 d, Vec3 camera,
                     float from, float to, float red, float green, float blue,
                     float alphaFrom, float alphaTo) {
        vertex(a, camera, from, 1, red, green, blue, alphaFrom);
        vertex(b, camera, from, 0, red, green, blue, alphaFrom);
        vertex(c, camera, to, 0, red, green, blue, alphaTo);
        vertex(d, camera, to, 1, red, green, blue, alphaTo);
    }

    private void vertex(Vec3 p, Vec3 camera, float u, float v, float r, float g, float b, float a) {
        // ACG casts the world coordinate and camera translation to float independently.
        int rgba = channel(r) | channel(g) << 8 | channel(b) << 16 | channel(a) << 24;
        vertices.add(new Vertex((float)p.x - (float)camera.x, (float)p.y - (float)camera.y,
                                (float)p.z - (float)camera.z, u, v, rgba));
    }

    private static int channel(float x) { return Math.max(0, Math.min(255, (int)(x * 255))); }
    public int quadCount() { return vertices.size() / 4; }

    public byte[] encode() {
        int quads = quadCount();
        // version, scale, model count, frame count, vertex count, vertices, face count, faces.
        var out = ByteBuffer.allocate(24 + vertices.size() * 60 + quads * 24).order(ByteOrder.LITTLE_ENDIAN);
        out.putInt(5).putFloat(1).putInt(1).putInt(1).putInt(vertices.size());
        for (Vertex p : vertices) {
            out.putFloat(p.x).putFloat(p.y).putFloat(p.z);
            out.putFloat(0).putFloat(0).putFloat(1); // normal (unlit)
            out.putFloat(0).putFloat(1).putFloat(0); // binormal
            out.putFloat(1).putFloat(0).putFloat(0); // tangent
            out.putFloat(p.u).putFloat(p.v).putInt(p.rgba);
        }
        out.putInt(quads * 2);
        for (int i = 0; i < vertices.size(); i += 4) {
            out.putInt(i).putInt(i + 1).putInt(i + 2);
            out.putInt(i).putInt(i + 2).putInt(i + 3);
        }
        return out.array();
    }
}
