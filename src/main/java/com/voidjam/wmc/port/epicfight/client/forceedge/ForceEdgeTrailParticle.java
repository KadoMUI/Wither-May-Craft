package com.voidjam.wmc.port.epicfight.client.forceedge;



import com.google.common.collect.Lists;
import com.mojang.blaze3d.vertex.VertexConsumer;



import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.api.animation.AnimationPlayer;
import yesman.epicfight.api.animation.Joint;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.client.animation.property.ClientAnimationProperties;
import yesman.epicfight.api.client.animation.property.TrailInfo;


import yesman.epicfight.api.physics.bezier.CubicBezierCurve;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec3f;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

/** ACG ribbon sampling/timing port; rendered through AAA rather than the stock EF particle. */
@OnlyIn(value=Dist.CLIENT)
public class ForceEdgeTrailParticle
extends Particle {
    private final Joint joint;
    private final TrailInfo trailInfo;
    private final StaticAnimation animation;
    private final LivingEntityPatch<?> entitypatch;
    private final List<TrailEdge> invisibleTrailEdges;
    private final List<TrailEdge> visibleTrailEdges;
    private boolean animationEnd;
    private float startEdgeCorrection = 0.0f;

    protected ForceEdgeTrailParticle(ClientLevel level, LivingEntityPatch<?> entitypatch, Joint joint, StaticAnimation animation, TrailInfo trailInfo) {
        super(level, 0.0, 0.0, 0.0);
        this.joint = joint;
        this.entitypatch = entitypatch;
        this.animation = animation;
        this.invisibleTrailEdges = Lists.newLinkedList();
        this.visibleTrailEdges = Lists.newLinkedList();
        this.hasPhysics = false;
        this.trailInfo = trailInfo;
        Vec3 entityPos = ((LivingEntity)entitypatch.getOriginal()).position();
        float size = (float)Math.max(this.trailInfo.start().length(), this.trailInfo.end().length()) * 2.0f;
        this.setSize(size, size);
        this.setPos(entityPos.x, entityPos.y + (double)((LivingEntity)entitypatch.getOriginal()).getBbHeight(), entityPos.z);
        Pose prevPose = this.entitypatch.getAnimator().getPose(0.0F);
        Pose middlePose = this.entitypatch.getAnimator().getPose(0.5F);
        Pose currentPose = this.entitypatch.getAnimator().getPose(1.0F);
        Vec3 posOld = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(0.0f);
        Vec3 posMid = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(0.5f);
        Vec3 posCur = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(1.0f);
        OpenMatrix4f prvmodelTf = OpenMatrix4f.createTranslation((float)((float)posOld.x), (float)((float)posOld.y), (float)((float)posOld.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(0.0f)));
        OpenMatrix4f middleModelTf = OpenMatrix4f.createTranslation((float)((float)posMid.x), (float)((float)posMid.y), (float)((float)posMid.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(0.5f)));
        OpenMatrix4f curModelTf = OpenMatrix4f.createTranslation((float)((float)posCur.x), (float)((float)posCur.y), (float)((float)posCur.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(1.0f)));
        OpenMatrix4f prevJointTf = this.entitypatch.getArmature().getBoundTransformFor(prevPose, this.joint).mulFront(prvmodelTf);
        OpenMatrix4f middleJointTf = this.entitypatch.getArmature().getBoundTransformFor(middlePose, this.joint).mulFront(middleModelTf);
        OpenMatrix4f currentJointTf = this.entitypatch.getArmature().getBoundTransformFor(currentPose, this.joint).mulFront(curModelTf);
        Vec3 prevStartPos = OpenMatrix4f.transform((OpenMatrix4f)prevJointTf, (Vec3)trailInfo.start());
        Vec3 prevEndPos = OpenMatrix4f.transform((OpenMatrix4f)prevJointTf, (Vec3)trailInfo.end());
        Vec3 middleStartPos = OpenMatrix4f.transform((OpenMatrix4f)middleJointTf, (Vec3)trailInfo.start());
        Vec3 middleEndPos = OpenMatrix4f.transform((OpenMatrix4f)middleJointTf, (Vec3)trailInfo.end());
        Vec3 currentStartPos = OpenMatrix4f.transform((OpenMatrix4f)currentJointTf, (Vec3)trailInfo.start());
        Vec3 currentEndPos = OpenMatrix4f.transform((OpenMatrix4f)currentJointTf, (Vec3)trailInfo.end());
        this.invisibleTrailEdges.add(new TrailEdge(prevStartPos, prevEndPos, this.trailInfo.trailLifetime()));
        this.invisibleTrailEdges.add(new TrailEdge(middleStartPos, middleEndPos, this.trailInfo.trailLifetime()));
        this.invisibleTrailEdges.add(new TrailEdge(currentStartPos, currentEndPos, this.trailInfo.trailLifetime()));
        this.rCol = this.trailInfo.rCol();
        this.gCol = this.trailInfo.gCol();
        this.bCol = this.trailInfo.bCol();
    }

    public void tick() {
        boolean visibleTrail;
        List<Vec3> finalEndPositions;
        List<Vec3> finalStartPositions;
        boolean needCorrection;
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (((LivingEntity)this.entitypatch.getOriginal()).isAlive()) {
            Vec3 pos = ((LivingEntity)this.entitypatch.getOriginal()).position();
            this.setPos(pos.x, pos.y, pos.z);
        }
        AnimationPlayer animPlayer = this.entitypatch.getAnimator().getPlayerFor(this.animation.getAccessor());
        this.visibleTrailEdges.removeIf(v -> !v.isAlive());
        if (this.animationEnd) {
            if (this.lifetime-- == 0) {
                this.remove();
            }
        } else if (!((LivingEntity)this.entitypatch.getOriginal()).isAlive() || !this.animation.getAccessor().equals(animPlayer.getRealAnimation()) || animPlayer.getElapsedTime() > this.trailInfo.endTime()) {
            this.animationEnd = true;
            this.lifetime = this.trailInfo.trailLifetime();
        }
        boolean isTrailInvisible = animPlayer.getAnimation().get().isLinkAnimation() || animPlayer.getElapsedTime() <= this.trailInfo.startTime();
        boolean isFirstTrail = this.visibleTrailEdges.size() == 0;
        boolean bl = needCorrection = !isTrailInvisible && isFirstTrail;
        if (needCorrection) {
            float startCorrection = Math.max((this.trailInfo.startTime() - animPlayer.getPrevElapsedTime()) / (animPlayer.getElapsedTime() - animPlayer.getPrevElapsedTime()), 0.0f);
            this.startEdgeCorrection = (float)(this.trailInfo.interpolateCount() * 2) * startCorrection;
        }
        TrailInfo trailInfo = this.trailInfo;
        Pose prevPose = this.entitypatch.getAnimator().getPose(0.0F);
        Pose middlePose = this.entitypatch.getAnimator().getPose(0.5F);
        Pose currentPose = this.entitypatch.getAnimator().getPose(1.0F);
        Vec3 posOld = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(0.0f);
        Vec3 posMid = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(0.5f);
        Vec3 posCur = ((LivingEntity)this.entitypatch.getOriginal()).getPosition(1.0f);
        OpenMatrix4f prvmodelTf = OpenMatrix4f.createTranslation((float)((float)posOld.x), (float)((float)posOld.y), (float)((float)posOld.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(0.0f)));
        OpenMatrix4f middleModelTf = OpenMatrix4f.createTranslation((float)((float)posMid.x), (float)((float)posMid.y), (float)((float)posMid.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(0.5f)));
        OpenMatrix4f curModelTf = OpenMatrix4f.createTranslation((float)((float)posCur.x), (float)((float)posCur.y), (float)((float)posCur.z)).mulBack(OpenMatrix4f.createRotatorDeg((float)180.0f, (Vec3f)Vec3f.Y_AXIS).mulBack(this.entitypatch.getModelMatrix(1.0f)));
        OpenMatrix4f prevJointTf = this.entitypatch.getArmature().getBoundTransformFor(prevPose, this.joint).mulFront(prvmodelTf);
        OpenMatrix4f middleJointTf = this.entitypatch.getArmature().getBoundTransformFor(middlePose, this.joint).mulFront(middleModelTf);
        OpenMatrix4f currentJointTf = this.entitypatch.getArmature().getBoundTransformFor(currentPose, this.joint).mulFront(curModelTf);
        Vec3 prevStartPos = OpenMatrix4f.transform((OpenMatrix4f)prevJointTf, (Vec3)trailInfo.start());
        Vec3 prevEndPos = OpenMatrix4f.transform((OpenMatrix4f)prevJointTf, (Vec3)trailInfo.end());
        Vec3 middleStartPos = OpenMatrix4f.transform((OpenMatrix4f)middleJointTf, (Vec3)trailInfo.start());
        Vec3 middleEndPos = OpenMatrix4f.transform((OpenMatrix4f)middleJointTf, (Vec3)trailInfo.end());
        Vec3 currentStartPos = OpenMatrix4f.transform((OpenMatrix4f)currentJointTf, (Vec3)trailInfo.start());
        Vec3 currentEndPos = OpenMatrix4f.transform((OpenMatrix4f)currentJointTf, (Vec3)trailInfo.end());
        if (isTrailInvisible) {
            finalStartPositions = Lists.newArrayList();
            finalEndPositions = Lists.newArrayList();
            finalStartPositions.add(prevStartPos);
            finalStartPositions.add(middleStartPos);
            finalEndPositions.add(prevEndPos);
            finalEndPositions.add(middleEndPos);
            this.invisibleTrailEdges.clear();
            visibleTrail = false;
        } else {
            TrailEdge edge2;
            TrailEdge edge1;
            ArrayList<Vec3> startPosList = Lists.newArrayList();
            ArrayList<Vec3> endPosList = Lists.newArrayList();
            if (isFirstTrail) {
                int lastIdx = this.invisibleTrailEdges.size() - 1;
                edge1 = this.invisibleTrailEdges.get(lastIdx);
                edge2 = new TrailEdge(prevStartPos, prevEndPos, -1);
            } else {
                edge1 = this.visibleTrailEdges.get(this.visibleTrailEdges.size() - (this.trailInfo.interpolateCount() / 2 + 1));
                edge2 = this.visibleTrailEdges.get(this.visibleTrailEdges.size() - 1);
                ++edge2.lifetime;
            }
            startPosList.add(edge1.start);
            endPosList.add(edge1.end);
            startPosList.add(edge2.start);
            endPosList.add(edge2.end);
            startPosList.add(middleStartPos);
            endPosList.add(middleEndPos);
            startPosList.add(currentStartPos);
            endPosList.add(currentEndPos);
            finalStartPositions = CubicBezierCurve.getBezierInterpolatedPoints(startPosList, (int)1, (int)3, (int)this.trailInfo.interpolateCount());
            finalEndPositions = CubicBezierCurve.getBezierInterpolatedPoints(endPosList, (int)1, (int)3, (int)this.trailInfo.interpolateCount());
            if (!isFirstTrail) {
                finalStartPositions.remove(0);
                finalEndPositions.remove(0);
            }
            visibleTrail = true;
        }
        this.makeTrailEdges(finalStartPositions, finalEndPositions, visibleTrail ? this.visibleTrailEdges : this.invisibleTrailEdges);
    }

    @Override public void render(VertexConsumer ignored, Camera camera, float partialTick) {}

    public boolean shouldCull() { return false; }
    @Override public ParticleRenderType getRenderType() { return ParticleRenderType.NO_RENDER; }
    boolean belongsTo(ClientLevel world) { return this.level == world; }

    void appendModel(ForceEdgeTrailModel model, Camera camera, float partialTick) {
        if (this.visibleTrailEdges.size() < 2 || !this.entitypatch.getOriginal().isAlive()) return;
        int edges = this.visibleTrailEdges.size() - 1;
        boolean startFade = this.visibleTrailEdges.get(0).lifetime == 1;
        boolean endFade = this.visibleTrailEdges.get(edges).lifetime == this.trailInfo.trailLifetime();
        float startEdge = (startFade ? this.trailInfo.interpolateCount() * 2 * partialTick : 0) + this.startEdgeCorrection;
        float endEdge = endFade ? Math.min(edges - this.trailInfo.interpolateCount() * 2 * (1 - partialTick), edges - 1) : edges - 1;
        if (endEdge <= startEdge) return; // avoid an empty/degenerate native mesh
        float interval = 1 / (endEdge - startEdge);
        float fading = this.animationEnd ? Mth.clamp((this.lifetime + 1 - partialTick) / this.trailInfo.trailLifetime(), 0, 1) : 1;
        float from = -interval * (startEdge % 1);
        float to = from + interval;
        Vec3 cameraPos = camera.getPosition();
        for (int i = (int)startEdge; i < (int)endEdge + 1; i++) {
            TrailEdge e1 = this.visibleTrailEdges.get(i), e2 = this.visibleTrailEdges.get(i + 1);
            // ACG applies sqrt AFTER clamping the product, unlike modern EF's stock fade.
            float alphaFrom = Mth.sqrt(Mth.clamp(Mth.clamp(from, 0, 1) * this.alpha * fading, 0, 1));
            float alphaTo = Mth.sqrt(Mth.clamp(Mth.clamp(to, 0, 1) * this.alpha * fading, 0, 1));
            model.quad(e1.start, e1.end, e2.end, e2.start, cameraPos,
                       from, to, this.rCol, this.gCol, this.bCol, alphaFrom, alphaTo);
            from += interval;
            to += interval;
        }
    }

    private void makeTrailEdges(List<Vec3> startPositions, List<Vec3> endPositions, List<TrailEdge> dest) {
        for (int i = 0; i < startPositions.size(); ++i) {
            dest.add(new TrailEdge(startPositions.get(i), endPositions.get(i), this.trailInfo.trailLifetime()));
        }
    }

    private static class TrailEdge {
        final Vec3 start;
        final Vec3 end;
        int lifetime;

        public TrailEdge(Vec3 start, Vec3 end, int lifetime) {
            this.start = start;
            this.end = end;
            this.lifetime = lifetime;
        }

        boolean isAlive() {
            return --this.lifetime > 0;
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        @Override public Particle createParticle(SimpleParticleType type, ClientLevel level,
                double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            int entityId = (int)Double.doubleToRawLongBits(x);
            int animationId = (int)Double.doubleToRawLongBits(z); // EF 20 global accessor ID; y is no longer a namespace ID
            int jointId = (int)Double.doubleToRawLongBits(xSpeed);
            int index = (int)Double.doubleToRawLongBits(ySpeed);
            Entity entity = level.getEntity(entityId);
            if (entity == null) return null;
            LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
            var accessor = yesman.epicfight.api.animation.AnimationManager.byId(animationId);
            if (patch == null || accessor == null) return null;
            StaticAnimation animation = accessor.get();
            var trails = animation.getProperty(ClientAnimationProperties.TRAIL_EFFECT);
            if (trails.isEmpty() || index < 0 || index >= trails.get().size()) return null;
            TrailInfo result = trails.get().get(index);
            if (result.hand() != null) {
                ItemStack stack = patch.getOriginal().getItemInHand(result.hand());
                var renderer = yesman.epicfight.client.ClientEngine.getInstance().renderEngine.getItemRenderer(stack);
                if (renderer != null && renderer.trailInfo() != null) result = renderer.trailInfo().overwrite(result);
            }
            result = patch.getEntityDecorations().getModifiedTrailInfo(result, result.hand() == null
                    ? yesman.epicfight.world.capabilities.item.CapabilityItem.EMPTY
                    : patch.getAdvancedHoldingItemCapability(result.hand()));
            Joint joint = patch.getArmature().searchJointById(jointId);
            if (!result.playable() || joint == null) return null;
            var particle = new ForceEdgeTrailParticle(level, patch, joint, animation, result);
            ForceEdgeAAARenderer.track(particle);
            return particle;
        }
    }
}
