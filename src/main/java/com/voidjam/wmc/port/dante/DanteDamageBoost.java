package com.voidjam.wmc.port.dante;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
/** Scale all owner-attributed attacks once, including native Enderblaster's fixed-damage bullets.
 * LivingHurtEvent runs before armor/Resistance; their normal mitigation remains intact. */
@Mod.EventBusSubscriber(modid="wmc")
public final class DanteDamageBoost {
 @SubscribeEvent(priority=EventPriority.LOWEST) public static void damage(LivingHurtEvent event){
  if(!event.getEntity().level().isClientSide&&event.getSource().getEntity() instanceof DanteEntity boss&&boss.phase()>=2)
   event.setAmount(event.getAmount()*DantePhaseRules.damageMultiplier(boss.phase()));
 }
 private DanteDamageBoost(){}
}
