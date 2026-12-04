/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.gui.GuiComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  yesman.epicfight.client.gui.BattleModeGui
 *  yesman.epicfight.skill.Skill
 *  yesman.epicfight.skill.Skill$Builder
 *  yesman.epicfight.skill.SkillContainer
 *  yesman.epicfight.skill.SkillSlot
 *  yesman.epicfight.skill.SkillSlots
 *  yesman.epicfight.skill.passive.PassiveSkill
 */
package reascer.wom.skill.weaponpassive;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import reascer.wom.gameasset.WOMSkills;
import reascer.wom.skill.weaponinnate.SoulSnatchSkill;
import yesman.epicfight.client.gui.BattleModeGui;
import yesman.epicfight.skill.Skill;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.skill.SkillSlot;
import yesman.epicfight.skill.SkillSlots;
import yesman.epicfight.skill.passive.PassiveSkill;

public class RuinePassive
extends PassiveSkill {
    public RuinePassive(Skill.Builder<? extends Skill> builder) {
        super(builder);
    }

    @OnlyIn(value=Dist.CLIENT)
    public boolean shouldDraw(SkillContainer container) {
        if (container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getSkill() instanceof SoulSnatchSkill) {
            return (Integer)container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue(SoulSnatchSkill.TIMER) > 0;
        }
        return false;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void drawOnGui(BattleModeGui gui, SkillContainer container, PoseStack poseStack, float x, float y) {
        poseStack.m_85836_();
        poseStack.m_85837_(0.0, (double)gui.getSlidingProgression(), 0.0);
        RenderSystem.m_157456_((int)0, (ResourceLocation)WOMSkills.SOUL_SNATCH.getSkillTexture());
        GuiComponent.m_93160_((PoseStack)poseStack, (int)((int)x), (int)((int)y), (int)24, (int)24, (float)0.0f, (float)0.0f, (int)1, (int)1, (int)1, (int)1);
        gui.font.m_92750_(poseStack, String.valueOf((Integer)container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue(SoulSnatchSkill.TIMER) / 20 + 1), x + 4.0f, y + 13.0f, 0xFFFFFF);
        float strenght = (float)((Integer)container.getExecuter().getSkill((SkillSlot)SkillSlots.WEAPON_INNATE).getDataManager().getDataValue(SoulSnatchSkill.STRENGHT)).intValue() / 40.0f * 100.0f;
        gui.font.m_92750_(poseStack, String.valueOf(String.format("%.0f", Float.valueOf(strenght)) + "%"), x + 4.0f, y + 4.0f, 0xFFFFFF);
        poseStack.m_85849_();
    }
}

