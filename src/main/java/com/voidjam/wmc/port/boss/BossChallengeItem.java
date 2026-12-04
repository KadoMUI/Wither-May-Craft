package com.voidjam.wmc.port.boss;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.Difficulty;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
/** Craftable invitation; vanilla spawn lifecycle, then explicit player-only provocation. */
public final class BossChallengeItem extends Item {
 private final Supplier<? extends EntityType<? extends Mob>> type;
 public BossChallengeItem(Supplier<? extends EntityType<? extends Mob>> type,Properties properties){super(properties);this.type=type;}
 @Override public void appendHoverText(ItemStack stack,Level level,List<Component> tooltip,TooltipFlag flag){super.appendHoverText(stack,level,tooltip,flag);tooltip.add(Component.translatable(getDescriptionId()+".desc").withStyle(ChatFormatting.GRAY));}
 @Override public InteractionResult useOn(UseOnContext context){
  var player=context.getPlayer();var level=context.getLevel();var pos=context.getClickedPos().relative(context.getClickedFace());var stack=context.getItemInHand();
  if(player==null||!player.isAlive()||player.isSpectator()||!player.mayUseItemAt(pos,context.getClickedFace(),stack)||!level.mayInteract(player,context.getClickedPos()))return InteractionResult.FAIL;
  if(level.isClientSide)return InteractionResult.SUCCESS;
  var server=(ServerLevel)level;
  if(server.getDifficulty()==Difficulty.PEACEFUL)return fail(player,"message.wmc.challenge.peaceful");
  var entityType=type.get();var dimensions=entityType.getDimensions();
  double x=pos.getX()+.5,y=pos.getY(),z=pos.getZ()+.5,half=dimensions.width*.5;
  var box=new AABB(x-half,y,z-half,x+half,y+dimensions.height,z+half);
  if(box.minY<server.getMinBuildHeight()||box.maxY>server.getMaxBuildHeight()||!server.getWorldBorder().isWithinBounds(box)||!server.noCollision(box))return fail(player,"message.wmc.challenge.no_space");
  // Native EntityType.spawn handles initialization and Forge spawn hooks.
  // No ItemStack/NBT is passed, so this item cannot override the selected boss.
  var boss=entityType.spawn(server,(ItemStack)null,player,pos,MobSpawnType.TRIGGERED,false,false);
  if(boss==null||server.getEntity(boss.getUUID())!=boss){if(boss!=null)boss.discard();return fail(player,"message.wmc.challenge.failed");}
  equip(boss);BossProvocation.challenge(boss,player);
  if(!player.getAbilities().instabuild)stack.shrink(1);
  player.awardStat(Stats.ITEM_USED.get(this));player.getCooldowns().addCooldown(this,20);
  server.gameEvent(player,GameEvent.ENTITY_PLACE,pos);
  return InteractionResult.CONSUME;
 }
 private static InteractionResult fail(Player player,String key){player.displayClientMessage(Component.translatable(key),true);return InteractionResult.FAIL;}
 private static void equip(Mob mob){
  if(mob instanceof com.voidjam.wmc.port.vergil.VergilEntity boss)boss.equipYamato();
  else if(mob instanceof com.voidjam.wmc.port.dante.DanteEntity boss)boss.equip(com.voidjam.wmc.port.dante.DanteCombatState.Weapon.REBELLION);
  else if(mob instanceof com.voidjam.wmc.port.nero.NeroEntity boss)boss.equip(com.voidjam.wmc.port.nero.NeroCombatState.Weapon.RED_QUEEN);
  else if(mob instanceof com.voidjam.wmc.port.lady.LadyEntity boss)boss.equip();
  else if(mob instanceof com.voidjam.wmc.port.trish.TrishEntity boss)boss.equip(com.voidjam.wmc.port.trish.TrishCombatState.Weapon.SPARDA);
  else if(mob instanceof com.voidjam.wmc.port.finalboss.FinalBossEntity boss)boss.equip();
 }
}
