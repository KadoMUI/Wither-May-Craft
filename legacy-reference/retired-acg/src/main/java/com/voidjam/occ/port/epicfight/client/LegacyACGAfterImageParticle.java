package com.voidjam.occ.port.epicfight.client;
import java.awt.Color;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.client.model.SkinnedMesh;
import yesman.epicfight.api.utils.math.OpenMatrix4f;
import yesman.epicfight.api.utils.math.Vec4f;
import yesman.epicfight.client.ClientEngine;
import yesman.epicfight.client.renderer.patched.entity.PatchedEntityRenderer;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.LivingEntityPatch;
/** Original ACG frozen mesh/pose afterimage with the old yaw and CPU skinning semantics. */
public final class LegacyACGAfterImageParticle extends Particle {
 private final SkinnedMesh mesh;
 private final OpenMatrix4f[] poseMatrices;
 private final Matrix4f modelMatrix;
 private float pitch, pitchO, yaw, yawO, scale = 1.0f, scaleO = 1.0f;
 public LegacyACGAfterImageParticle(ClientLevel level, double x, double y, double z, int ticks,
     SkinnedMesh mesh, OpenMatrix4f[] matrices, Matrix4f modelMatrix) {
  super(level, x, y, z, 0.0, 0.0, 0.0);
  this.mesh = mesh; this.poseMatrices = matrices; this.modelMatrix = modelMatrix;
  lifetime = ticks; rCol = 1.0f; gCol = 1.0f; bCol = 1.0f; alpha = 0.3f;
 }
 @Override public ParticleRenderType getRenderType() { return LegacyACGRenderTypes.AFTER_IMAGE; }
 @Override public boolean shouldCull() { return false; }
 @Override public void tick() {
  if (age++ >= lifetime) remove();
  else { pitchO = pitch; yawO = yaw; oRoll = roll; scaleO = scale; }
 }
 @Override public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
  PoseStack stack = new PoseStack();
  // EF 20's CustomModelParticle adds 180-degree yaw; the original ACG effect did not.
  Quaternionf rotation = new Quaternionf(0.0f, 0.0f, 0.0f, 1.0f);
  rotation.rotateY((float)Math.toRadians(Mth.rotLerp(partialTicks, yawO, yaw)));
  rotation.rotateX((float)Math.toRadians(Mth.rotLerp(partialTicks, pitchO, pitch)));
  rotation.rotateZ((float)Math.toRadians(Mth.rotLerp(partialTicks, oRoll, roll)));
  var cameraPos = camera.getPosition();
  float px = (float)(Mth.lerp(partialTicks, xo, x) - cameraPos.x());
  float py = (float)(Mth.lerp(partialTicks, yo, y) - cameraPos.y());
  float pz = (float)(Mth.lerp(partialTicks, zo, z) - cameraPos.z());
  float size = (float)Mth.lerp(partialTicks, scaleO, scale);
  stack.translate(px, py, pz); stack.mulPose(rotation); stack.scale(size, size, size); stack.mulPoseMatrix(modelMatrix);
  // Original mixin: skip hidden parts; emit position/color/UV/light with CPU skinning.
  // Public mesh accessors permit that behavior without patching EF's mesh class.
  float[] positions = mesh.positions(), weights = mesh.weights(), uv = mesh.uvs();
  int[][] joints = mesh.affectingJointIndices(), weightIndices = mesh.affectingWeightIndices();
  for (var part : mesh.getAllParts()) {
   if (part.isHidden()) continue;
   for (var vertex : part.getVertices()) {
    int offset = vertex.position * 3;
    Vec4f position = new Vec4f(positions[offset], positions[offset + 1], positions[offset + 2], 1.0f);
    Vec4f total = new Vec4f(0.0f, 0.0f, 0.0f, 0.0f);
    for (int i = 0; i < joints[vertex.position].length; i++) {
     Vec4f.add(OpenMatrix4f.transform(poseMatrices[joints[vertex.position][i]], position, null)
        .scale(weights[weightIndices[vertex.position][i]]), total, total);
    }
    Vector4f transformed = new Vector4f(total.x, total.y, total.z, 1.0f).mul(stack.last().pose());
    int uvOffset = vertex.uv * 2;
    consumer.vertex(transformed.x(), transformed.y(), transformed.z()).color(rCol, gCol, bCol, alpha)
      .uv(uv[uvOffset], uv[uvOffset + 1]).uv2(0xF000F0).endVertex();
   }
  }
 }
 public static final class Provider implements ParticleProvider<SimpleParticleType> {
  @Override @SuppressWarnings({"rawtypes", "unchecked"})
  public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z,
      double xSpeed, double ySpeed, double zSpeed) {
   var entity = level.getEntity((int)Double.doubleToLongBits(x));
   LivingEntityPatch<?> patch = EpicFightCapabilities.getEntityPatch(entity, LivingEntityPatch.class);
   var animation = AnimationManager.byId((int)Double.doubleToRawLongBits(z));
   Color color = new Color((int)Double.doubleToRawLongBits(ySpeed), true);
   int ticks = (int)Double.doubleToRawLongBits(zSpeed);
   if (patch == null || animation == null || !ClientEngine.getInstance().renderEngine.hasRendererFor(patch.getOriginal())) return null;
   PatchedEntityRenderer renderer = ClientEngine.getInstance().renderEngine.getEntityRenderer(patch.getOriginal());
   var armature = patch.getArmature();
   var pose = animation.get().getPoseByTime(patch, (float)xSpeed, 0.0f);
   PoseStack stack = new PoseStack();
   OpenMatrix4f[] matrices = armature.getPoseAsTransformMatrix(pose, false);
   renderer.mulPoseStack(stack, armature, patch.getOriginal(), patch, 1.0f);
   for (int i = 0; i < matrices.length; i++)
    matrices[i] = OpenMatrix4f.mul(matrices[i], armature.searchJointById(i).getToOrigin(), null);
   SkinnedMesh mesh = (SkinnedMesh)renderer.getMeshProvider(patch).get();
   var pos = entity.getPosition(0.5f);
   var particle = new LegacyACGAfterImageParticle(level, pos.x(), pos.y(), pos.z(), ticks, mesh, matrices, stack.last().pose());
   particle.setColor(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
   particle.setAlpha(color.getAlpha() / 255.0f);
   return particle;
  }
 }
}
