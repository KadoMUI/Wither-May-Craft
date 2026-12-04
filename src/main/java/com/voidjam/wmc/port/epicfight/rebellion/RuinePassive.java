package com.voidjam.wmc.port.epicfight.rebellion;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraftforge.api.distmarker.*;
import yesman.epicfight.client.gui.BattleModeGui;
import yesman.epicfight.skill.*;
import yesman.epicfight.skill.passive.PassiveSkill;
/** Original Ruine passive is a buff timer/strength display; bonuses belong to Soul Snatch. */
public final class RuinePassive extends PassiveSkill {
 public RuinePassive(SkillBuilder<? extends RuinePassive> builder) { super(builder); }
 @Override @OnlyIn(Dist.CLIENT) public boolean shouldDraw(SkillContainer container) {
  var innate=container.getExecutor().getSkill(SkillSlots.WEAPON_INNATE);
  return innate.getSkill() instanceof SoulSnatchSkill && innate.getDataManager().getDataValue(SoulSnatchSkill.TIMER.get())>0;
 }
 @Override @OnlyIn(Dist.CLIENT) public void drawOnGui(BattleModeGui gui, SkillContainer container, GuiGraphics graphics, float x, float y, float partialTick) {
  var data=container.getExecutor().getSkill(SkillSlots.WEAPON_INNATE).getDataManager();
  graphics.pose().pushPose();
  graphics.pose().translate(0,gui.getSlidingProgression(),0);
  graphics.blit(RebellionSkills.SOUL_SNATCH.getSkillTexture(),(int)x,(int)y,24,24,0,0,1,1,1,1);
  graphics.drawString(gui.getFont(),String.valueOf(data.getDataValue(SoulSnatchSkill.TIMER.get())/20+1),(int)(x+4),(int)(y+13),0xFFFFFF,false);
  graphics.drawString(gui.getFont(),String.format("%.0f",data.getDataValue(SoulSnatchSkill.STRENGHT.get())/40.0f*100.0f)+"%",(int)(x+4),(int)(y+4),0xFFFFFF,false);
  graphics.pose().popPose();
 }
}
