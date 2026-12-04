"""Compile the real sustain window and audit native input/animation integration."""
from pathlib import Path
import subprocess,tempfile,json
r=Path(__file__).resolve().parents[1]
j=r/'src/main/java/com/voidjam/wmc/port'
with tempfile.TemporaryDirectory() as temp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,
  str(j/'epicfight/heartpiercer/MillionStabsWindow.java'),str(r/'scripts/TestMillionStabsWindow.java')],check=True)
 subprocess.run(['java','-cp',temp,'TestMillionStabsWindow'],check=True)
client=(j/'epicfight/client/HeartpiercerClient.java').read_text()
for token in ['InputEvent.MouseButton.Pre','mc.options.keyUp','options.keyAttack.getKey()', 'HeartpiercerNetwork.Mash()',
 'event.getAction()!=GLFW.GLFW_PRESS','event.setCanceled(true)','event.setSwingHand(false)',
 'HeartpiercerNetwork.Release()','ClientPlayerNetworkEvent.LoggingOut','!mc.isWindowActive()',
 'mc.screen!=null','patch.isEpicFightMode()']:
 assert token in client,token
assert 'GLFW_KEY_H' not in client and 'RegisterKeyMappingsEvent' not in client
animation=(j/'epicfight/heartpiercer/MillionStabsAnimation.java').read_text()
for token in ['extends AttackAnimation','super.tick(patch)','ELAPSED_TIME_MODIFIER',
 'Pair.of(previous,0.66f)','!self.isLinkAnimation()','HeartpiercerNetwork.afterAttackTick(player)']:
 assert token in animation,token
network=(j/'epicfight/heartpiercer/HeartpiercerNetwork.java').read_text()
for token in ['animation.setElapsedTime(0.38f)','TRACKING_ENTITY_AND_SELF','NetworkDirection.PLAY_TO_CLIENT',
 'window.expired(player.tickCount)','TickEvent.Phase.START','Animations.BIPED_IDLE',
 'clearWindow(player)','PlayerChangedDimensionEvent','PlayerRespawnEvent','PlayerLoggedOutEvent']:
 assert token in network,token
assert 'hurt(' not in network and 'setStamina' not in network
dt=(j/'client/DevilTriggerClient.java').read_text()
assert 'new KeyMapping("key.wmc.devil_trigger"' in dt and 'GLFW.GLFW_KEY_V' in dt
assert 'event.register(TOGGLE)' in dt and 'while (TOGGLE.consumeClick())' in dt
assert 'isKeyDown' not in dt,'DT activation must respect configured KeyMapping, not raw V'
lang=json.loads((r/'src/main/resources/assets/wmc/lang/en_us.json').read_text())
assert 'key.wmc.devil_trigger' in lang and 'key.wmc.heartpiercer' not in lang
print('PASS: native middle-phase sustain, tracking synchronization, interruption/cap cleanup, physical press input and configurable DT KeyMapping wiring.')
print('Compiled window tests and source audits; full Forge/EF input, hits and observer rendering remain unverified.')

entry=(j/'WMCContentPort.java').read_text()
assert 'public static boolean supportsMillionStabs(Item item)' in entry
for weapon in ['REBELLION','DEVIL_SWORD_DANTE','FORCE_EDGE','SPARDA']:
 assert f'item == {weapon}.get()' in entry
assert client.count('WMCContentPort.supportsMillionStabs(')==2
assert network.count('WMCContentPort.supportsMillionStabs(')==2
print('PASS: all four swords share physical input, tooltip and authoritative activation/sustain eligibility.')
