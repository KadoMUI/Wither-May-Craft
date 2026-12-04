package com.voidjam.wmc.port.boss;
import java.util.LinkedHashSet;
import java.util.UUID;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
/** Persistent, player-specific retaliation. Damage remains owned by vanilla/EF. */
public final class BossProvocation {
 private static final String KEY="OCCProvokedPlayers";
 private static LinkedHashSet<UUID> read(Mob mob){
  var result=new LinkedHashSet<UUID>();var list=mob.getPersistentData().getList(KEY,Tag.TAG_STRING);
  for(int i=0;i<list.size();i++){try{result.add(UUID.fromString(list.getString(i)));}catch(IllegalArgumentException ignored){}}
  return result;
 }
 private static void write(Mob mob,LinkedHashSet<UUID> players){var list=new ListTag();for(var id:players)list.add(StringTag.valueOf(id.toString()));mob.getPersistentData().put(KEY,list);}
 public static boolean provokedBy(Mob mob,Player player){return read(mob).contains(player.getUUID());}
 /** Called before a defense can reject a genuine player-owned attack. */
 public static void hit(Mob mob,DamageSource source,float amount){
  if(!(mob.level() instanceof ServerLevel)||!mob.isAlive()||!(amount>0))return;
  Player player=source.getEntity() instanceof Player p?p:source.getDirectEntity() instanceof Projectile projectile&&projectile.getOwner() instanceof Player p?p:null;
  if(player==null||!player.isAlive()||player.isSpectator()||player.level()!=mob.level())return;
  var players=read(mob);players.add(player.getUUID());write(mob,players);
  if(eligible(mob,player,4096))mob.setTarget(player);
 }
 // BEGIN EXPLICIT BOSS CHALLENGE
 /** Explicit consent to combat; records provocation without applying damage. */
 public static void challenge(Mob mob,Player player){
  if(!(mob.level() instanceof ServerLevel)||!mob.isAlive()||!player.isAlive()||player.isSpectator()||player.level()!=mob.level())return;
  var players=read(mob);players.add(player.getUUID());write(mob,players);
  if(eligible(mob,player,4096))mob.setTarget(player);
 }
 // END EXPLICIT BOSS CHALLENGE
 private static boolean eligible(Mob mob,Player player,double range){return player!=null&&player.isAlive()&&!player.isRemoved()&&!player.isCreative()&&!player.isSpectator()&&player.level()==mob.level()&&mob.distanceToSqr(player)<=range;}
 public static void refresh(Mob mob){
  if(!(mob.level() instanceof ServerLevel level))return;
  var players=read(mob);var target=mob.getTarget();boolean changed=false;
  // Observe the killed target even if the player list already contains a respawned replacement.
  if(target instanceof Player player&&!target.isAlive())changed=players.remove(player.getUUID());
  var iterator=players.iterator();while(iterator.hasNext()){
   var player=level.getServer().getPlayerList().getPlayer(iterator.next());
   if(player!=null&&!player.isAlive()){iterator.remove();changed=true;}
  }
  if(changed)write(mob,players);
  if(target instanceof Player player&&players.contains(player.getUUID())&&eligible(mob,player,4096))return;
  Player nearest=null;double range=mob.getAttributeValue(net.minecraft.world.entity.ai.attributes.Attributes.FOLLOW_RANGE);double distance=range*range;
  for(var id:players){var player=level.getServer().getPlayerList().getPlayer(id);if(eligible(mob,player,distance)){nearest=player;distance=mob.distanceToSqr(player);}}
  mob.setTarget(nearest);
 }
 private BossProvocation(){}
}
