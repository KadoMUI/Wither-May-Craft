package com.voidjam.wmc.port.epicfight;
import com.mojang.authlib.GameProfile;
import com.voidjam.wmc.port.WMCContentPort;
import com.voidjam.wmc.port.epicfight.redqueen.*;
import io.netty.buffer.Unpooled;
import java.util.UUID;
import net.minecraft.gametest.framework.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.gametest.*;
import yesman.epicfight.skill.*;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;
import yesman.epicfight.world.entity.eventlistener.SkillCastEvent;
import yesman.epicfight.api.animation.property.AnimationProperty;
import yesman.epicfight.api.utils.math.ValueModifier;
import yesman.epicfight.world.damagesource.StunType;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class RedQueenMovesetGameTests {
 @GameTest(template="empty") public static void dodgemasterPreservesArmingManualCostAndAutomaticExhaustion(GameTestHelper h) {
  var entity=FakePlayerFactory.get(h.getLevel(),new GameProfile(new UUID(0x524544515545454eL,1L),"OccRedQueen"));
  entity.setItemSlot(EquipmentSlot.MAINHAND,WMCContentPort.RED_QUEEN.get().getDefaultInstance());entity.setOnGround(true);
  var patch=EpicFightCapabilities.getEntityPatch(entity,ServerPlayerPatch.class);var container=patch.getSkill(SkillSlots.WEAPON_PASSIVE);
  var skill=RedQueenSkills.DODGEMASTER;h.assertTrue(container.setSkill(skill,true) || container.getSkill()==skill,"Modern passive-category adapter is accepted");
  h.assertTrue(skill.getConsumption()==2.0f,"Original cost parameter");patch.setStamina(8.0f);
  h.assertTrue(skill.resourcePredicate(patch,new SkillCastEvent(patch,container,null)) && patch.getStamina()==8.0f,"Validation does not pre-consume modern stamina");
  var first=arguments(1,0.0f);try { skill.executeOnServer(container,first); } finally { first.release(); }
  var data=container.getDataManager();h.assertTrue(data.getDataValue(DodgeMasterSkill.TIMER.get())==14 && patch.getStamina()==8.0f,"First input arms the window without an animation/cost");
  var second=arguments(1,0.0f);try { skill.executeOnServer(container,second); } finally { second.release(); }
  h.assertTrue(patch.getStamina()==2.0f,"Repeated manual dodge costs original 2 x 3");
  patch.setStamina(3.0f);data.setData(DodgeMasterSkill.DODGE.get(),true);skill.updateContainer(container);
  h.assertTrue(patch.getStamina()==0.0f && data.getDataValue(DodgeMasterSkill.TIMER.get())==14 && !data.getDataValue(DodgeMasterSkill.DODGE.get()),"Automatic dodge costs 2 + 1, refreshes the window and clears success even on exhaustion");
  for(int i=0;i<14;i++)skill.updateContainer(container);
  h.assertTrue(data.getDataValue(DodgeMasterSkill.TIMER.get())==0,"Original window counts down at zero stamina");
  container.setSkill(null);h.succeed();
 }
 @GameTest(template="empty") public static void solarAndCometRetainOriginalPhasesAndProperties(GameTestHelper h) {
  var slam=RedQueenAnimations.SOLAR_AUTO_2.get();var p=slam.phases[0];
  h.assertTrue(p.preDelay==0.65f && p.contact==0.8f && p.recovery==1.0f,"Original Solar slam times");
  h.assertTrue(!slam.getProperty(AnimationProperty.AttackAnimationProperty.FIXED_MOVE_DISTANCE).orElseThrow(),"Solar slam originally permits variable movement");
  h.assertTrue(p.getProperty(AnimationProperty.AttackPhaseProperty.PARTICLE).orElseThrow()==LegacyParticles.SOLAR_HIT_UP,"Original upward hit provider");
  var polvora=RedQueenAnimations.SOLAR_AUTO_4_POLVORA.get();
  h.assertTrue(ValueModifier.calculator().attach(polvora.phases[0].getProperty(AnimationProperty.AttackPhaseProperty.DAMAGE_MODIFIER).orElseThrow()).getResult(10)==20,"Original doubled Polvora damage");
  var comet=RedQueenAnimations.RUINE_COMET.get();
  h.assertTrue(comet.phases[0].contact==0.55f && comet.phases[0].recovery==0.75f && comet.getProperty(AnimationProperty.AttackAnimationProperty.EXTRA_COLLIDERS).orElseThrow()==20,"Original Comet times and collider interpolation count");
  h.assertTrue(comet.phases[0].getProperty(AnimationProperty.AttackPhaseProperty.STUN_TYPE).orElseThrow()==StunType.HOLD,"Original Comet hold stun");
  h.assertTrue(comet.getTotalTime()>0.75f && RedQueenSkills.BACK.get().getTotalTime()>0.2f,"Copied Comet and dodge clips fully load");h.succeed();
 }
 private static FriendlyByteBuf arguments(int index,float yaw) { return new FriendlyByteBuf(Unpooled.buffer()).writeInt(index).writeFloat(yaw); }
}
