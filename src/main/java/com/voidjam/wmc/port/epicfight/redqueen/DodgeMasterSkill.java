package com.voidjam.wmc.port.epicfight.redqueen;
import java.util.Random;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.registries.*;
import yesman.epicfight.api.utils.AttackResult;
import yesman.epicfight.api.utils.PacketBufferCodec;
import yesman.epicfight.gameasset.EpicFightSkills;
import yesman.epicfight.skill.*;
import yesman.epicfight.skill.dodge.DodgeSkill;
import yesman.epicfight.world.capabilities.entitypatch.player.*;
import yesman.epicfight.world.entity.eventlistener.*;
import com.voidjam.wmc.port.epicfight.rebellion.RebellionSkills;
/** Original WoM Dodgemaster mechanics; modern slot/input adapter is explicitly isolated. */
public final class DodgeMasterSkill extends DodgeSkill {
 private static final UUID EVENT_UUID=UUID.fromString("691d9d1e-05ce-11ed-b939-0242ac120002");
 public static final DeferredRegister<SkillDataKey<?>> DATA_KEYS=DeferredRegister.create(new ResourceLocation("epicfight","skill_data_keys"),"wmc");
 public static final RegistryObject<SkillDataKey<Integer>> TIMER=DATA_KEYS.register("dodgemaster_timer",()->SkillDataKey.createSkillDataKey(PacketBufferCodec.INTEGER,0,DodgeMasterSkill.class));
 public static final RegistryObject<SkillDataKey<Boolean>> DODGE=DATA_KEYS.register("dodgemaster_success",()->SkillDataKey.createSkillDataKey(PacketBufferCodec.BOOLEAN,false,DodgeMasterSkill.class));
 public DodgeMasterSkill(DodgeSkill.Builder builder) { super(builder); }
 @Override public void onInitiate(SkillContainer container) {
  // EF registers declared keys before this callback. Original deliberately omits super.onInitiate.
  var listener=container.getExecutor().getEventListener();
  listener.addEventListener(PlayerEventListener.EventType.TAKE_DAMAGE_EVENT_ATTACK,EVENT_UUID,event -> {
   var data=container.getDataManager();
   if (DodgeMasterWindow.misses(data.getDataValue(TIMER.get()))) {
    if (!data.getDataValue(DODGE.get())) {
     var player=event.getPlayerPatch();
     player.getEventListener().triggerEvents(PlayerEventListener.EventType.DODGE_SUCCESS_EVENT,
      new DodgeSuccessEvent(player,event.getDamageSource(),player.getOriginal().position()));
     data.setDataSync(DODGE.get(),true,player.getOriginal());
    }
    event.setCanceled(true); event.setResult(AttackResult.ResultType.MISSED);
   }
  });
  listener.addEventListener(PlayerEventListener.EventType.BASIC_ATTACK_EVENT,EVENT_UUID,event -> {
   var data=container.getDataManager();
   data.setDataSync(DODGE.get(),false,event.getPlayerPatch().getOriginal());
   data.setDataSync(TIMER.get(),0,event.getPlayerPatch().getOriginal());
  });
 }
 @Override public void onRemoved(SkillContainer container) {
  super.onRemoved(container);
  var listener=container.getExecutor().getEventListener();
  listener.removeListener(PlayerEventListener.EventType.TAKE_DAMAGE_EVENT_ATTACK,EVENT_UUID);
  listener.removeListener(PlayerEventListener.EventType.BASIC_ATTACK_EVENT,EVENT_UUID);
 }
 @Override public boolean resourcePredicate(PlayerPatch<?> executor,SkillCastEvent event) {
  // Do not apply modern automatic STAMINA consumption; original owns all deductions below.
  return true;
 }
 @Override public boolean isExecutableState(PlayerPatch<?> executor) {
  var player=executor.getOriginal();
  boolean ready=!(executor.isInAir() || !executor.getEntityState().canUseSkill()
   || player.isInWater() || player.onClimbable() || executor.getStamina()<8.0f);
  player.playSound(ready?SoundEvents.BLAZE_SHOOT:SoundEvents.LAVA_EXTINGUISH,ready?0.3f:1.0f,2.0f);
  return ready;
 }
 @Override public Skill getPriorSkill() { return EpicFightSkills.STEP; }
 @Override public void executeOnServer(SkillContainer container,FriendlyByteBuf args) {
  // Bounds/finite checks reject malformed packets without changing legitimate input.
  if (args==null || args.readableBytes()<8) return;
  int index=args.readInt(); float yaw=args.readFloat();
  if (index<0 || index>=animations.length || !Float.isFinite(yaw) || Math.abs(yaw)>45.0f) return;
  var executor=container.getServerExecutor();var data=container.getDataManager();
  if (DodgeMasterWindow.manualDodge(data.getDataValue(TIMER.get()),data.getDataValue(DODGE.get()))) {
   executor.playAnimationSynchronized(animations[index],0.0f);
   // EF18 stored a relative rotation; modern EF stores an absolute model rotation.
   executor.setModelYRot(executor.getOriginal().getYRot()+yaw,true);
   if (!RebellionSkills.consumeStamina(executor,consumption*3.0f)) executor.setStamina(0.0f);
  }
  data.setDataSync(TIMER.get(),DodgeMasterWindow.WINDOW,executor.getOriginal());
  data.setDataSync(DODGE.get(),false,executor.getOriginal());
 }
 @Override public void updateContainer(SkillContainer container) {
  super.updateContainer(container);
  var data=container.getDataManager();var executor=container.getExecutor();
  if (data.getDataValue(TIMER.get())>0 && !executor.isLogicalClient()) {
   var server=container.getServerExecutor();
   data.setDataSync(TIMER.get(),data.getDataValue(TIMER.get())-1,server.getOriginal());
   float staminaBeforeDodge=executor.getStamina();
   if (DodgeMasterWindow.automaticDodge(data.getDataValue(TIMER.get()),data.getDataValue(DODGE.get()),staminaBeforeDodge)) {
    executor.playAnimationSynchronized(animations[Math.abs(new Random().nextInt())%2+2],0.0f);
    data.setDataSync(TIMER.get(),DodgeMasterWindow.WINDOW,server.getOriginal());
    if (!RebellionSkills.consumeStamina(executor,consumption+1.0f)) executor.setStamina(0.0f);
   }
   if (DodgeMasterWindow.clearSuccess(data.getDataValue(TIMER.get()),data.getDataValue(DODGE.get()),staminaBeforeDodge))
    data.setDataSync(DODGE.get(),false,server.getOriginal());
  }
 }
 @Override @net.minecraftforge.api.distmarker.OnlyIn(net.minecraftforge.api.distmarker.Dist.CLIENT)
 public FriendlyByteBuf gatherArguments(SkillContainer container,yesman.epicfight.client.events.engine.ControlEngine engine) {
  return com.voidjam.wmc.port.epicfight.client.RedQueenDodgeInput.arguments();
 }
 @Override @net.minecraftforge.api.distmarker.OnlyIn(net.minecraftforge.api.distmarker.Dist.CLIENT)
 public Object getExecutionPacket(SkillContainer container,FriendlyByteBuf args) {
  return com.voidjam.wmc.port.epicfight.client.RedQueenDodgeInput.packet(container,args);
 }
}
