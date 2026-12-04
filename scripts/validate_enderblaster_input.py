"""Execute production native-routing code against EF/Forge API fixtures."""
from pathlib import Path
import subprocess,tempfile
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port'
sources={
'com/voidjam/wmc/port/epicfight/EbonyIvoryAttackInput.java':'package com.voidjam.wmc.port.epicfight;public class EbonyIvoryAttackInput {public static void install(yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch patch){}}',
'net/minecraft/world/entity/player/Player.java':'''package net.minecraft.world.entity.player; public class Player {
 public net.minecraft.world.item.ItemStack main=new net.minecraft.world.item.ItemStack();
 public boolean alive=true,spectator,using;public Object patch;
 public net.minecraft.world.item.ItemStack getMainHandItem(){return main;}
 public boolean isAlive(){return alive;}public boolean isSpectator(){return spectator;}public boolean isUsingItem(){return using;}}
''',
'net/minecraft/server/level/ServerPlayer.java':'''package net.minecraft.server.level;public class ServerPlayer extends net.minecraft.world.entity.player.Player {public int tickCount;}
''',
'net/minecraft/world/item/ItemStack.java':'''package net.minecraft.world.item;public class ItemStack {public Object item=new com.voidjam.wmc.port.FirearmItem();public Object getItem(){return item;}}
''',
'com/voidjam/wmc/port/FirearmItem.java':'package com.voidjam.wmc.port;public class FirearmItem {}',
'net/minecraftforge/fml/ModList.java':'''package net.minecraftforge.fml;public class ModList {public static boolean loaded=true;public static ModList get(){return new ModList();}public boolean isLoaded(String id){return loaded;}}
''',
'io/netty/buffer/Unpooled.java':'package io.netty.buffer;public class Unpooled {public static Object buffer(){return new Object();}}',
'net/minecraft/network/FriendlyByteBuf.java':'''package net.minecraft.network;public class FriendlyByteBuf {public static int releases;public FriendlyByteBuf(Object b){}public void release(){releases++;}}
''',
'yesman/epicfight/skill/SkillSlots.java':'package yesman.epicfight.skill;public class SkillSlots {public static final Object BASIC_ATTACK=new Object();}',
'yesman/epicfight/world/capabilities/EpicFightCapabilities.java':'''package yesman.epicfight.world.capabilities;public class EpicFightCapabilities {
 public static <T> T getEntityPatch(net.minecraft.world.entity.player.Player player,Class<T> type){return type.isInstance(player.patch)?type.cast(player.patch):null;}}
''',
'yesman/epicfight/world/capabilities/entitypatch/player/PlayerPatch.java':'''package yesman.epicfight.world.capabilities.entitypatch.player;public class PlayerPatch<T> {public boolean combat=true;public boolean isEpicFightMode(){return combat;}}
''',
'yesman/epicfight/world/capabilities/entitypatch/player/ServerPlayerPatch.java':'''package yesman.epicfight.world.capabilities.entitypatch.player;public class ServerPlayerPatch extends PlayerPatch<Object> {
 public final Container container=new Container();public Container getSkill(Object slot){if(slot!=yesman.epicfight.skill.SkillSlots.BASIC_ATTACK)throw new AssertionError();return container;}
 public static class Container {public boolean skill=true,allowed=true;public int attempts,casts;public Object getSkill(){return skill?this:null;}
 public boolean requestCasting(ServerPlayerPatch patch,net.minecraft.network.FriendlyByteBuf args){attempts++;if(allowed)casts++;return allowed;}}
}
''',
'RoutingTest.java':'''import com.voidjam.wmc.port.epicfight.EnderblasterFireInput;
public class RoutingTest {
 static void check(boolean value){if(!value)throw new AssertionError();}
 public static void main(String[] args){
  var player=new net.minecraft.server.level.ServerPlayer();
  var patch=new yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch();player.patch=patch;
  check(EnderblasterFireInput.fire(player,player.main));check(patch.container.casts==1);
  check(EnderblasterFireInput.fire(player,player.main));check(patch.container.casts==1);
  player.tickCount++;patch.container.allowed=false;
  check(EnderblasterFireInput.fire(player,player.main));check(patch.container.attempts==2 && patch.container.casts==1);
  check(net.minecraft.network.FriendlyByteBuf.releases==2);
  player.tickCount++;player.using=true;check(EnderblasterFireInput.fire(player,player.main));check(patch.container.attempts==2);
  player.using=false;player.alive=false;check(EnderblasterFireInput.fire(player,player.main));check(patch.container.attempts==2);
  player.alive=true;patch.combat=false;check(!EnderblasterFireInput.fire(player,player.main));
  patch.combat=true;check(!EnderblasterFireInput.fire(player,new net.minecraft.world.item.ItemStack()));
  player.main.item=new Object();check(!EnderblasterFireInput.fire(player,player.main));
  System.out.println("PASS: actual native gun router: one cast per tick, rejected casts stay native, buffer cleanup, dead/use guards, vanilla/wrong-weapon/offhand exclusions.");
 }
}
'''}
with tempfile.TemporaryDirectory() as tmp:
 p=Path(tmp)
 for name,text in sources.items():
  dest=p/name;dest.parent.mkdir(parents=True,exist_ok=True);dest.write_text(text)
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',tmp,
  *[str(p/name) for name in sources],str(j/'epicfight/EnderblasterFireInput.java')],check=True)
 subprocess.run(['java','-cp',tmp,'RoutingTest'],check=True)
item=(j/'FirearmItem.java').read_text()
assert item.index('EnderblasterFireInput.fire(player, stack)')<item.index('Ballistics.fire(')
assert item.index('EnderblasterFireInput.handles(player, stack)')<item.index('player.startUsingItem(hand)')
client=(j/'client/FirearmClient.java').read_text()
assert 'client.options.keyUse.isDown()' in client and 'EnderblasterFireInput.handles' in client
assert 'FirearmClient.register(bus)' in (j/'WMCContentPort.java').read_text()
assert 'EVENT_BUS.register(ServerTicks.class)' in (j/'FirearmNetwork.java').read_text()
print('PASS: right-click/held input, explicit registration and suppression of parallel hitscan path in combat mode.')
print('API contract fixture only; full Forge/EF compilation and animated shooting remain unverified.')
