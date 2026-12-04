/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.resources.ResourceLocation
 */
package com.dfdyz.epicacg.client.render.pipeline;

import com.dfdyz.epicacg.client.render.targets.TargetManager;
import com.google.common.collect.Queues;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.PriorityQueue;
import java.util.Queue;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

public class PostEffectPipelines {
    public static RenderTarget rtRecord;
    public static final Queue<Pipeline> PostEffectQueue;
    public static final PriorityQueue<Pipeline> PostEffectQueueInternal;
    static ResourceLocation depth_target;
    public static RenderTarget depth;
    private static boolean Active;

    public static void RenderPost() {
        if (!PostEffectQueue.isEmpty()) {
            RenderSystem.m_69478_();
            depth = TargetManager.getTarget(depth_target);
            depth.m_83945_(Minecraft.m_91087_().m_91385_());
            depth.m_83970_();
            PostEffectQueue.removeIf(ppl -> {
                PostEffectQueueInternal.add((Pipeline)ppl);
                return true;
            });
            while (!PostEffectQueueInternal.isEmpty()) {
                Pipeline renderType = PostEffectQueueInternal.poll();
                renderType.HandlePostEffect();
            }
            Minecraft.m_91087_().m_91385_().m_83945_(depth);
            Minecraft.m_91087_().m_91385_().m_83947_(false);
        }
        PostEffectPipelines.close();
        TargetManager.ReleaseAll();
    }

    public static boolean isActive() {
        return Active;
    }

    public static void active() {
        Active = true;
    }

    public static void close() {
        Active = false;
    }

    public static RenderTarget getSource() {
        if (Minecraft.m_91087_().f_91060_.f_109418_ == null) {
            return Minecraft.m_91087_().m_91385_();
        }
        return Minecraft.m_91087_().f_91060_.m_109830_();
    }

    static {
        PostEffectQueue = Queues.newConcurrentLinkedQueue();
        PostEffectQueueInternal = Queues.newPriorityQueue();
        depth_target = new ResourceLocation("epicacg:depth_target");
        Active = false;
    }

    public static abstract class Pipeline
    implements Comparable<Pipeline> {
        protected boolean called = false;
        protected boolean started = false;
        protected RenderTarget bufferTarget;
        protected final ResourceLocation name;
        public int priority = 0;

        @Override
        public int compareTo(Pipeline o) {
            if (this.priority > o.priority) {
                return 1;
            }
            if (this.priority == o.priority) {
                return 0;
            }
            return -1;
        }

        public Pipeline(ResourceLocation name) {
            this.name = name;
        }

        public void start() {
            if (this.started) {
                if (Active) {
                    this.bufferTarget.m_83945_(PostEffectPipelines.getSource());
                }
                this.bufferTarget.m_83947_(false);
            } else {
                if (this.bufferTarget == null) {
                    this.bufferTarget = TargetManager.getTarget(this.name);
                    this.bufferTarget.m_83954_(Minecraft.f_91002_);
                }
                RenderTarget main = PostEffectPipelines.getSource();
                if (Active) {
                    this.bufferTarget.m_83945_(main);
                }
                PostEffectQueue.add(this);
                this.bufferTarget.m_83947_(false);
                this.started = true;
            }
        }

        public void call() {
            if (Active) {
                this.called = true;
            }
        }

        public void suspend() {
            if (Active) {
                this.bufferTarget.m_83970_();
                this.bufferTarget.m_83963_();
                RenderTarget rt = PostEffectPipelines.getSource();
                rt.m_83945_(this.bufferTarget);
                rt.m_83947_(false);
            } else {
                PostEffectPipelines.getSource().m_83947_(false);
            }
        }

        public abstract void PostEffectHandler();

        public void HandlePostEffect() {
            if (this.called) {
                this.PostEffectHandler();
            }
            this.bufferTarget = null;
            this.started = false;
            this.called = false;
        }
    }
}

