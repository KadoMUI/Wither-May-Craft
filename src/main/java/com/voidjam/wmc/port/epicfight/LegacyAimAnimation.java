package com.voidjam.wmc.port.epicfight;

import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.JointTransform;
import yesman.epicfight.api.animation.LivingMotions;
import yesman.epicfight.api.animation.Pose;
import yesman.epicfight.api.animation.types.DirectStaticAnimation;
import yesman.epicfight.api.animation.types.DynamicAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.asset.AssetAccessor;
import yesman.epicfight.api.client.animation.Layer;
import yesman.epicfight.api.client.animation.property.JointMaskEntry;
import yesman.epicfight.api.model.Armature;
import yesman.epicfight.api.utils.math.MathUtils;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.QuaternionUtils;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;

/** EF 18.5.26 aiming semantics: pause at the original end threshold and use current yaw. */
public final class LegacyAimAnimation extends StaticAnimation {
    public final DirectStaticAnimation lookUp, lookDown, lying;
    public LegacyAimAnimation(AnimationAccessor<? extends LegacyAimAnimation> accessor,
            String up, String down, String lay, AssetAccessor<? extends Armature> armature) {
        super(0.15f, true, accessor, armature);
        lookUp = child(up, armature);
        lookDown = child(down, armature);
        lying = child(lay, armature);
    }
    private DirectStaticAnimation child(String path, AssetAccessor<? extends Armature> armature) {
        return new DirectStaticAnimation(0.15f, true, new ResourceLocation("wmc", path), armature);
    }
    @Override public void tick(LivingEntityPatch<?> patch) {
        super.tick(patch);
        Layer layer = patch.getClientAnimator().getCompositeLayer(getPriority());
        if (layer.animationPlayer.getElapsedTime() >= getTotalTime() - 0.06f) layer.pause();
    }
    @Override public Pose getPoseByTime(LivingEntityPatch<?> patch, float time, float partialTicks) {
        // A Root/upper-body aiming overlay would replace the authored flip.
        if (isGunFlip(patch)) return new Pose();
        if (!patch.isFirstPerson()) {
            var motion = patch.getCurrentLivingMotion();
            if (motion == LivingMotions.SWIM || motion == LivingMotions.FLY || motion == LivingMotions.CREATIVE_FLY) {
                Pose pose = lying.getPoseByTime(patch, time, partialTicks);
                modifyPose(this, pose, patch, time, partialTicks);
                return pose;
            }
            float pitch = patch.getOriginal().getViewXRot(Minecraft.getInstance().getFrameTime());
            var alternate = pitch > 0.0f ? lookDown : lookUp;
            Pose forward = super.getPoseByTime(patch, time, partialTicks);
            Pose tilted = alternate.getPoseByTime(patch, time, partialTicks);
            modifyPose(this, tilted, patch, time, partialTicks);
            return Pose.interpolatePose(forward, tilted, Math.abs(pitch) / 90.0f);
        }
        return super.getPoseByTime(patch, time, partialTicks);
    }
    private boolean isGunFlip(LivingEntityPatch<?> patch) {
        var playing = patch.getClientAnimator().getPlayerFor(null).getRealAnimation();
        return playing != null && (playing.equals(LegacyShootingAnimations.ENDERBLASTER_ONEHAND_AIRSHOOT)
            || playing.equals(LegacyShootingAnimations.ENDERBLASTER_TWOHAND_AIRSHOOT));
    }
    @Override public Optional<JointMaskEntry> getJointMaskEntry(LivingEntityPatch<?> patch, boolean useCurrentMotion) {
        // An empty pose must also skip Root/upper bind modifiers, which can
        // otherwise counter-rotate the torso even without an aiming transform.
        return isGunFlip(patch) ? Optional.empty() : super.getJointMaskEntry(patch, useCurrentMotion);
    }
    @Override public void modifyPose(DynamicAnimation animation, Pose pose,
            LivingEntityPatch<?> patch, float time, float partialTicks) {
        if (!patch.isFirstPerson()) {
            var entity = patch.getOriginal();
            float ratio = (90.0f - Math.abs(entity.getXRot())) / 90.0f;
            float yaw = entity.getVehicle() != null ? entity.getYHeadRot() : entity.yBodyRot;
            var head = pose.orElseEmpty("Head");
            var chest = pose.orElseEmpty("Chest");
            MathUtils.mulQuaternion(QuaternionUtils.YP.rotationDegrees(
                    Mth.wrapDegrees(yaw - entity.getYHeadRot()) * ratio), head.rotation(), head.rotation());
            chest.frontResult(JointTransform.rotation(QuaternionUtils.YP.rotationDegrees(
                    Mth.wrapDegrees(entity.getYHeadRot() - yaw) * ratio)), OpenMatrix4f::mulAsOriginInverse);
        }
    }
    @Override public void loadAnimation() {
        super.loadAnimation(); lookUp.loadAnimation(); lookDown.loadAnimation(); lying.loadAnimation();
    }
    @Override public List<AssetAccessor<? extends StaticAnimation>> getSubAnimations() {
        // Modern StaticAnimation propagates properties to these direct accessors.
        return List.of(lookUp, lookDown, lying);
    }
    @Override public boolean isClientAnimation() { return true; }
}
