"""Run production Sin rules and modifier updates; audit native weapon bindings."""
from pathlib import Path
import subprocess,tempfile,json
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port';res=r/'src/main/resources'
source=(j/'WMCContentPort.java').read_text()
assert source.count('new reascer.wom.world.item.NapoleonItem(new Item.Properties().rarity(net.minecraft.world.item.Rarity.EPIC))')==2
assert 'weapon("devil_sword_dante", 2000, 3, 11, -2.15F, false)' in source
assert 'item == REBELLION.get() || item == DEVIL_SWORD_DANTE.get()' in source
for id in ['kalina_ann','kalina_ann_ii']:
 assert (res/f'data/wmc/capabilities/weapons/{id}.json').read_bytes()==(r/'legacy-reference/sin-napoleon-pass/napoleon-capability.json').read_bytes()
 assert (res/f'assets/wmc/item_skins/{id}.json').read_bytes()==(r/'legacy-reference/sin-napoleon-pass/napoleon-skin.json').read_bytes()
assert (res/'data/wmc/capabilities/weapons/devil_sword_dante.json').read_bytes()==(res/'data/wmc/capabilities/weapons/rebellion.json').read_bytes()
assert (res/'assets/wmc/item_skins/devil_sword_dante.json').read_bytes()==(res/'assets/wmc/item_skins/rebellion.json').read_bytes()
assert 'wom' in (res/'META-INF/mods.toml').read_text() and '8632596' in (r/'build.gradle').read_text()
for name in ['epicfight/client/HeartpiercerClient.java','epicfight/heartpiercer/HeartpiercerNetwork.java']:
 s=(j/name).read_text();assert 'supportsMillionStabs' in s and 'WMCContentPort.REBELLION.get()' not in s
server=(j/'deviltrigger/DevilTrigger.java').read_text();start=server.index('    private static void attributes(');end=server.index('    private static void stop(',start);method=server[start:end]
for s in [server,(j/'client/DevilTriggerClient.java').read_text()]:
 assert 'LivingEvent.LivingJumpEvent' in s and 'SinDevilTrigger.hasSword(player)' in s and 'SinDevilTrigger.jump(player)' in s
inventory=(j/'deviltrigger/SinDevilTrigger.java').read_text();assert 'getContainerSize()' in inventory and '.is(WMCContentPort.DEVIL_SWORD_DANTE.get())' in inventory
fixture='''import java.util.*;
import com.voidjam.wmc.port.deviltrigger.SinDevilTriggerRules;
public class SinFixture {
 static final UUID DAMAGE_ID=UUID.randomUUID(), SPEED_ID=UUID.randomUUID();
 static class Attributes {static final int ATTACK_DAMAGE=0, MOVEMENT_SPEED=1;}
 static class AttributeModifier {
  enum Operation { MULTIPLY_TOTAL }
  final UUID id; final double amount;
  AttributeModifier(UUID id,String name,double amount,Operation operation){this.id=id;this.amount=amount;}
  double getAmount(){return amount;}
 }
 static class Attribute {
  Map<UUID,AttributeModifier> values=new HashMap<>();int added;
  AttributeModifier getModifier(UUID id){return values.get(id);}
  void addTransientModifier(AttributeModifier mod){if(values.putIfAbsent(mod.id,mod)!=null)throw new AssertionError("Duplicate modifier");added++;}
  void removeModifier(UUID id){values.remove(id);}
 }
 static class ServerPlayer {boolean sword;Attribute damage=new Attribute(),speed=new Attribute();Attribute getAttribute(int attribute){return attribute==0?damage:speed;} }
 static class SinDevilTrigger {static boolean hasSword(ServerPlayer player){return player.sword;} }
'''+method+'''
 static void check(boolean condition){if(!condition)throw new AssertionError();}
 public static void main(String[] args){
  check(SinDevilTriggerRules.damageBonus(false)==.5 && SinDevilTriggerRules.damageBonus(true)==1);
  check(SinDevilTriggerRules.speedBonus(false)==.25 && SinDevilTriggerRules.speedBonus(true)==.35);
  for(double velocity:new double[]{.1,(double).42F,.62,1,2}) {
   double boosted=SinDevilTriggerRules.jumpVelocity(velocity);
   check(Math.abs(SinDevilTriggerRules.apex(boosted)/SinDevilTriggerRules.apex(velocity)-1.1)<1e-10);
  }
  check(SinDevilTriggerRules.jumpVelocity(0)==0 && SinDevilTriggerRules.jumpVelocity(-1)==-1);
  var player=new ServerPlayer();attributes(player,false);check(player.damage.values.isEmpty());
  attributes(player,true);check(player.damage.getModifier(DAMAGE_ID).amount==.5);
  player.sword=true;attributes(player,true);
  check(player.damage.getModifier(DAMAGE_ID).amount==1 && player.speed.getModifier(SPEED_ID).amount==.35);
  int added=player.damage.added;for(int tick=0;tick<100;tick++)attributes(player,true);
  check(player.damage.added==added && player.damage.values.size()==1);
  player.sword=false;attributes(player,true);check(player.damage.getModifier(DAMAGE_ID).amount==.5 && player.speed.getModifier(SPEED_ID).amount==.25);
  player.sword=true;attributes(player,false);check(player.damage.values.isEmpty() && player.speed.values.isEmpty());
  System.out.println("PASS: production Sin modifier updates, unchanged normal DT, dynamic inventory upgrade/downgrade, no stacking, exit cleanup and exact +10% vanilla airborne jump apex.");
 }
}'''
with tempfile.TemporaryDirectory() as directory:
 p=Path(directory)/'SinFixture.java';p.write_text(fixture)
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',directory,str(p),str(j/'deviltrigger/SinDevilTriggerRules.java'),str(j/'deviltrigger/DevilTriggerMeter.java')],check=True)
 subprocess.run(['java','-cp',directory,'SinFixture'],check=True)
print('PASS: two native Napoleon item/preset/skin bindings, DSD Rebellion preset and server/client Million Stabs eligibility. Forge/native gameplay and new GameTest remain unverified.')
