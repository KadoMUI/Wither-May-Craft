package com.voidjam.wmc.port.epicfight.client.forceedge;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import mod.chloeprime.aaaparticles.api.client.effekseer.EffekseerEffect;
import mod.chloeprime.aaaparticles.api.client.effekseer.EffekseerManager;
import mod.chloeprime.aaaparticles.api.client.effekseer.TextureType;
import mod.chloeprime.aaaparticles.client.installer.NativePlatform;
import mod.chloeprime.aaaparticles.client.render.EffekRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

/** AAA renders the actual ribbon model; WMC supplies ACG's original bloom math. */
@Mod.EventBusSubscriber(modid = "wmc", value = Dist.CLIENT)
public final class ForceEdgeAAARenderer {
    private static final List<net.minecraft.client.particle.Particle> TRAILS = new ArrayList<>();
    private static EffekseerManager manager;
    private static EffekseerEffect effect;
    private static ForceEdgeBloom bloom;
    private static boolean failed;
    // Avoid AAA's Matrix4f overload: it wraps a heap FloatBuffer, which can
    // reach JOML Unsafe address writes under the game's runtime configuration.
    private static final float[] CAMERA_MATRIX = new float[16];
    private static final float[] PROJECTION_MATRIX = new float[16];
    private static final org.slf4j.Logger LOG = com.mojang.logging.LogUtils.getLogger();

    static void track(net.minecraft.client.particle.Particle particle) { TRAILS.add(particle); }

    @SubscribeEvent public static void render(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_PARTICLES || !ModList.get().isLoaded("epicfight")) return;
        var mc = Minecraft.getInstance();
        TRAILS.removeIf(p -> !p.isAlive() || !((ForceEdgeTrailParticle)p).belongsTo(mc.level));
        if (mc.level == null) { release(); return; }
        if (TRAILS.isEmpty() || failed || NativePlatform.isRunningOnUnsupportedPlatform()) return;
        var model = new ForceEdgeTrailModel();
        for (var trail : TRAILS) ((ForceEdgeTrailParticle)trail).appendModel(model, event.getCamera(), event.getPartialTick());
        if (model.quadCount() == 0) return;
        // The native renderer changes raw OpenGL state. Restore both GL state and Minecraft's cache.
        int program = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        int vao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        int activeTexture = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        int[] textures = new int[8];
        int[] samplers = new int[8];
        for (int unit = 0; unit < 8; unit++) {
            GL13.glActiveTexture(GL13.GL_TEXTURE0 + unit);
            textures[unit] = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
            samplers[unit] = GL11.glGetInteger(org.lwjgl.opengl.GL33.GL_SAMPLER_BINDING);
        }
        GL13.glActiveTexture(activeTexture);
        try {
            if (manager == null) initialize(mc.getResourceManager(), model.encode());
            byte[] data = model.encode();
            if (!effect.loadModel(data, data.length, 0)) throw new IllegalStateException("AAA rejected Force Edge ribbon model");
            bloom.begin(mc.getMainRenderTarget());
            manager.setCameraMatrix(new Matrix4f(event.getPoseStack().last().pose()).transpose().get(CAMERA_MATRIX));
            manager.setProjectionMatrix(new Matrix4f(RenderSystem.getProjectionMatrix()).transpose().get(PROJECTION_MATRIX));
            manager.update(0); // paused geometry carrier; animation/lifetime are controlled by the EF particle
            manager.draw();
            bloom.finish(mc.getMainRenderTarget());
        } catch (Throwable error) {
            if (error instanceof OutOfMemoryError oom) throw oom;
            failed = true;
            LOG.error("Force Edge AAA trail failed; reload resources after correcting the error", error);
            releaseNative();
        } finally {
            mc.getMainRenderTarget().bindWrite(true);
            GL30.glBindVertexArray(vao);
            GL20.glUseProgram(program);
            GL13.glActiveTexture(activeTexture);
            // Restore raw bindings to the values represented by Minecraft's untouched texture cache.
            for (int unit = 0; unit < 8; unit++) {
                GL13.glActiveTexture(GL13.GL_TEXTURE0 + unit);
                GL11.glBindTexture(GL11.GL_TEXTURE_2D, textures[unit]);
                org.lwjgl.opengl.GL33.glBindSampler(unit, samplers[unit]);
            }
            GL13.glActiveTexture(activeTexture);
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(GL11.GL_LEQUAL);
            RenderSystem.depthMask(true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            RenderSystem.defaultBlendFunc();
        }
    }

    @SubscribeEvent public static void logout(net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut event) {
        RenderSystem.recordRenderCall(ForceEdgeAAARenderer::release);
    }

    private static void initialize(ResourceManager resources, byte[] firstModel) throws IOException {
        EffekRenderer.init();
        manager = new EffekseerManager();
        if (!manager.init(256, false)) throw new IllegalStateException("AAA manager initialization failed");
        effect = new EffekseerEffect();
        try (var input = resources.open(new ResourceLocation("wmc", "aaa/forceedge_ribbon.efkefc"))) {
            if (!effect.load(input, 1)) throw new IOException("Invalid Force Edge Effekseer effect");
        }
        if (effect.modelCount() != 1 || effect.textureCount(TextureType.COLOR) != 1) throw new IOException("Unexpected Force Edge effect resources");
        if (!effect.loadModel(firstModel, firstModel.length, 0)) throw new IOException("Invalid Force Edge model");
        try (var input = resources.open(new ResourceLocation("wmc", "textures/trail/trail2.png"))) {
            if (!effect.loadTexture(input, 0, TextureType.COLOR)) throw new IOException("Invalid Force Edge trail texture");
        }
        var emitter = manager.createParticle(effect);
        manager.update(2); // root and child require separate native instance chunks
        if (!emitter.exists()) throw new IOException("Force Edge carrier failed to spawn");
        emitter.pause();
        manager.update(0);
        bloom = new ForceEdgeBloom(resources);
    }

    private static void releaseNative() {
        if (manager != null) { manager.stopAllEffects(); manager.close(); manager = null; }
        if (effect != null) { effect.close(); effect = null; }
        if (bloom != null) { bloom.close(); bloom = null; }
    }
    static void release() { releaseNative(); TRAILS.clear(); }

    @Mod.EventBusSubscriber(modid = "wmc", bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class Reload {
        @SubscribeEvent public static void register(RegisterClientReloadListenersEvent event) {
            event.registerReloadListener((net.minecraft.server.packs.resources.ResourceManagerReloadListener)resources -> {
                RenderSystem.recordRenderCall(() -> { release(); failed = false; });
            });
        }
    }
    private ForceEdgeAAARenderer() {}
}
