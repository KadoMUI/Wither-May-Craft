/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.Window
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.BufferBuilder
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.Tesselator
 *  com.mojang.blaze3d.vertex.VertexFormat$Mode
 *  com.mojang.math.Matrix4f
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.FastColor$ARGB32
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.client.gui.BattleModeGui
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.Skill$Builder
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillDataManager
 *  yesman.epicfight.skill.SkillDataManager$SkillDataKey
 *  yesman.epicfight.skill.SkillDataManager$ValueType
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.skill.passive.PassiveSkill
 *  yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch
 *  yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch
 */
package com.dfdyz.epicacg.efmextra.skills;

import com.dfdyz.epicacg.client.render.EpicACGRenderType;
import com.dfdyz.epicacg.efmextra.skills.EpicACGSkillSlot;
import com.dfdyz.epicacg.efmextra.skills.IMutiSpecialSkill;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Matrix4f;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.FastColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import yesman.epicfight.client.gui.BattleModeGui;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillDataManager;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.skill.passive.PassiveSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

public class MutiSpecialSkill
extends PassiveSkill {
    public static final SkillDataManager.SkillDataKey<Integer> CHILD_SKILL_INDEX = SkillDataManager.SkillDataKey.createDataKey((SkillDataManager.ValueType)SkillDataManager.ValueType.INTEGER);

    public MutiSpecialSkill(Skill.Builder<? extends Skill> builder) {
        super(builder);
    }

    public void RollSelect(ServerPlayerPatch playerPatch, int dir) {
        SkillContainer container = playerPatch.getSkill((SkillSlot)EpicACGSkillSlot.SKILL_SELECTOR);
        SkillDataManager datas = container.getDataManager();
        if (!datas.hasData(CHILD_SKILL_INDEX)) {
            datas.registerData(CHILD_SKILL_INDEX);
        }
        int selected = 0;
        IMutiSpecialSkill sai = this.getSAInstance(container);
        if (sai != null) {
            int size = sai.getSkillTextures((PlayerPatch<?>)playerPatch).size();
            selected = Math.max(0, Math.min((Integer)datas.getDataValue(CHILD_SKILL_INDEX) + dir, size - 1));
        }
        datas.setDataSync(CHILD_SKILL_INDEX, (Object)selected, (ServerPlayer)playerPatch.getOriginal());
    }

    public void onInitiate(SkillContainer container) {
        container.getDataManager().registerData(CHILD_SKILL_INDEX);
        container.getDataManager().setData(CHILD_SKILL_INDEX, (Object)0);
    }

    public void onRemoved(SkillContainer container) {
        container.getDataManager().setData(CHILD_SKILL_INDEX, (Object)0);
    }

    @OnlyIn(value=Dist.CLIENT)
    public boolean shouldDraw(SkillContainer container) {
        SkillContainer sa = container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE);
        return sa != null && sa.getSkill() instanceof IMutiSpecialSkill;
    }

    protected IMutiSpecialSkill getSAInstance(SkillContainer container) {
        Skill sa = container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill();
        if (sa != null && sa instanceof IMutiSpecialSkill) {
            return (IMutiSpecialSkill)sa;
        }
        return null;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void drawOnGui(BattleModeGui gui, SkillContainer container, PoseStack matStackIn, float _x, float _y) {
        Skill sa = container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill();
        if (sa == null) {
            return;
        }
        if (!(sa instanceof IMutiSpecialSkill)) {
            return;
        }
        float x = 42.0f;
        float y = 48.0f;
        Window sr = Minecraft.m_91087_().m_91268_();
        int width = sr.m_85445_();
        int height = sr.m_85446_();
        IMutiSpecialSkill saInstance = (IMutiSpecialSkill)sa;
        ArrayList<ResourceLocation> textures = saInstance.getSkillTextures(container.getExecuter());
        int active = Math.min(textures.size() - 1, (Integer)container.getDataManager().getDataValue(CHILD_SKILL_INDEX));
        for (int i = 0; i < textures.size(); ++i) {
            ResourceLocation t = textures.get(i);
            matStackIn.m_85836_();
            boolean actived = active == i;
            float scale = actived ? 0.085f : 0.078f;
            double r = actived ? 35.0 : 30.0;
            matStackIn.m_85841_(scale, scale, 1.0f);
            matStackIn.m_85837_(0.0, (double)((float)gui.getSlidingProgression() * 1.0f / scale), 0.0);
            float scaleMultiply = 1.0f / scale;
            double a = (160.0 - (double)(40 * i)) / 180.0 * Math.PI;
            double ox = r * Math.cos(a);
            double oy = -r * Math.sin(a);
            int canExeCol = FastColor.ARGB32.m_13660_((int)255, (int)50, (int)249, (int)255);
            int cannotExeCol = FastColor.ARGB32.m_13660_((int)160, (int)255, (int)255, (int)255);
            RenderSystem.m_157456_((int)0, (ResourceLocation)(actived ? EpicACGRenderType.ChildSkillSelected : EpicACGRenderType.ChildSkillnoSelected));
            this.drawTexturedModalRectFixCoord(gui, matStackIn.m_85850_().m_85861_(), (float)((double)((float)width - x) + ox) * scaleMultiply, (float)((double)((float)height - y) + oy) * scaleMultiply, 0, 0, 255, 255, FastColor.ARGB32.m_13660_((int)200, (int)200, (int)200, (int)200));
            boolean canExe = saInstance.isSkillActive(container.getExecuter(), i);
            RenderSystem.m_157456_((int)0, (ResourceLocation)t);
            this.drawTexturedModalRectFixCoord(gui, matStackIn.m_85850_().m_85861_(), (float)((double)((float)width - x) + ox) * scaleMultiply, (float)((double)((float)height - y) + oy) * scaleMultiply, 0, 0, 255, 255, canExe ? canExeCol : cannotExeCol);
            matStackIn.m_85849_();
        }
    }

    public void drawTexturedModalRectFixCoord(BattleModeGui ingameGui, Matrix4f matrix, float xCoord, float yCoord, int minU, int minV, int maxU, int maxV, int col) {
        MutiSpecialSkill.drawTexturedModalRectFixCoord(matrix, xCoord, yCoord, maxU, maxV, ingameGui.m_93252_(), minU, minV, maxU, maxV, col);
    }

    public static void drawTexturedModalRectFixCoord(Matrix4f matrix, float minX, float minY, float maxX, float maxY, float z, float minU, float minV, float maxU, float maxV, int col) {
        float cor = 0.00390625f;
        RenderSystem.m_157427_(GameRenderer::m_172820_);
        Tesselator tessellator = Tesselator.m_85913_();
        BufferBuilder bufferbuilder = tessellator.m_85915_();
        bufferbuilder.m_166779_(VertexFormat.Mode.QUADS, DefaultVertexFormat.f_85819_);
        bufferbuilder.m_85982_(matrix, minX, minY + maxX, z).m_7421_(minU * cor, (minV + maxV) * cor).m_193479_(col).m_5752_();
        bufferbuilder.m_85982_(matrix, minX + maxY, minY + maxX, z).m_7421_((minU + maxU) * cor, (minV + maxV) * cor).m_193479_(col).m_5752_();
        bufferbuilder.m_85982_(matrix, minX + maxY, minY, z).m_7421_((minU + maxU) * cor, minV * cor).m_193479_(col).m_5752_();
        bufferbuilder.m_85982_(matrix, minX, minY, z).m_7421_(minU * cor, minV * cor).m_193479_(col).m_5752_();
        tessellator.m_85914_();
    }
}

