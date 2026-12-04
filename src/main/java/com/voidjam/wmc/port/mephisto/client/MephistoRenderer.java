package com.voidjam.wmc.port.mephisto.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.voidjam.wmc.port.mephisto.MephistoEntity;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Renders the authored non-humanoid rig and independently removable cloak. */
public final class MephistoRenderer extends EntityRenderer<MephistoEntity> {
    private static final ResourceLocation TEXTURE=new ResourceLocation("wmc","textures/entities/mephisto.png");
    private static final ResourceLocation MESH=new ResourceLocation("wmc","mephisto/model.bin");
    private final float scale,minimumY,duration;
    private final Bone root;

    public MephistoRenderer(EntityRendererProvider.Context context) {
        super(context);
        shadowRadius=.6F;
        try (var input=new DataInputStream(new BufferedInputStream(
                Minecraft.getInstance().getResourceManager().getResourceOrThrow(MESH).open()))) {
            scale=input.readFloat();
            minimumY=input.readFloat();
            duration=input.readFloat();
            root=Bone.read(input);
        } catch (IOException ex) {
            throw new UncheckedIOException("Unable to read Mephisto rig",ex);
        }
    }

    @Override public ResourceLocation getTextureLocation(MephistoEntity entity) { return TEXTURE; }

    @Override public void render(MephistoEntity entity,float yaw,float partialTick,PoseStack stack,
                                 MultiBufferSource buffers,int light) {
        stack.pushPose();
        stack.mulPose(Axis.YP.rotationDegrees(-yaw-90));
        stack.scale(scale,scale,scale);
        stack.translate(0,-minimumY,0);
        float time=entity.cloaked() ? ((entity.tickCount+partialTick)/20F)%duration : 0;
        int overlay=OverlayTexture.pack(OverlayTexture.u(0),OverlayTexture.v(entity.hurtTime>0 || entity.deathTime>0));
        root.render(stack,buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),light,overlay,time,entity.cloaked(),entity.diving());
        stack.popPose();
        super.render(entity,yaw,partialTick,stack,buffers,light);
    }

    private record Track(float[][] frames) {
        static Track read(DataInputStream input) throws IOException {
            float[][] frames=new float[input.readInt()][4];
            for (float[] frame:frames) for (int i=0;i<4;i++) frame[i]=input.readFloat();
            return new Track(frames);
        }

        float value(float time,int axis) {
            if (frames.length==0) return 0;
            for (int i=1;i<frames.length;i++) {
                if (time<=frames[i][0]) {
                    float fraction=Mth.clamp((time-frames[i-1][0])/(frames[i][0]-frames[i-1][0]),0,1);
                    return Mth.lerp(fraction,frames[i-1][axis+1],frames[i][axis+1]);
                }
            }
            return frames[frames.length-1][axis+1];
        }
    }

    public record Bone(String name,float x,float y,float z,Track position,Track rotation,float[] vertices,Bone[] children) {
        public static Bone read(DataInputStream input) throws IOException {
            String name=input.readUTF();
            float x=input.readFloat(), y=input.readFloat(), z=input.readFloat();
            Track position=Track.read(input), rotation=Track.read(input);
            float[] vertices=new float[input.readInt()*8];
            for (int i=0;i<vertices.length;i++) vertices[i]=input.readFloat();
            Bone[] children=new Bone[input.readInt()];
            for (int i=0;i<children.length;i++) children[i]=read(input);
            return new Bone(name,x,y,z,position,rotation,vertices,children);
        }

        public void render(PoseStack stack,VertexConsumer buffer,int light,int overlay,float time,boolean cloaked,boolean diving) {
            render(stack,buffer,light,overlay,time,cloaked,diving,0);
        }

        public void render(PoseStack stack,VertexConsumer buffer,int light,int overlay,float time,boolean cloaked,boolean diving,float gait) {
            if (!cloaked && name.equals("black_cloak")) return;
            float stride=switch(name) {
                case "left_leg","left_forelimb","right_hind_leg" -> gait;
                case "right_leg","right_forelimb","left_hind_leg" -> -gait;
                default -> 0;
            };
            stack.pushPose();
            stack.translate(x+position.value(time,0),y+position.value(time,1),z+position.value(time,2));
            stack.mulPose(Axis.ZP.rotationDegrees(rotation.value(time,2)+stride+(diving && name.equals("root") ? -18 : 0)));
            stack.mulPose(Axis.YP.rotationDegrees(rotation.value(time,1)));
            stack.mulPose(Axis.XP.rotationDegrees(rotation.value(time,0)));
            stack.translate(-x,-y,-z);
            PoseStack.Pose pose=stack.last();
            for (int i=0;i<vertices.length;i+=8) {
                buffer.vertex(pose.pose(),vertices[i],vertices[i+1],vertices[i+2])
                    .color(255,255,255,255).uv(vertices[i+3],vertices[i+4])
                    .overlayCoords(overlay).uv2(light)
                    .normal(pose.normal(),vertices[i+5],vertices[i+6],vertices[i+7]).endVertex();
            }
            for (Bone child:children) child.render(stack,buffer,light,overlay,time,cloaked,diving,gait);
            stack.popPose();
        }
    }
}
