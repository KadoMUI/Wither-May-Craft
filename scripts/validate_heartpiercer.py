"""Audit supplied Heartpiercer construction/keyframes and additive Rebellion wiring."""
from pathlib import Path
import json,hashlib,re
r=Path(__file__).resolve().parents[1];ref=r/'legacy-reference/heartpiercer-pass';java=r/'src/main/java/com/voidjam/wmc/port';res=r/'src/main/resources'
for item in json.loads((ref/'original-manifest.json').read_text()):
 assert hashlib.sha256((r/item['archived']).read_bytes()).hexdigest()==item['sha256'],item
original=json.loads((ref/'original/assets/reimportrob/animmodels/animations/biped/asanginxst_heartpiercer.json').read_text())
serveroriginal=json.loads((ref/'original/data/reimportrob/animmodels/animations/biped/asanginxst_heartpiercer.json').read_text());assert original==serveroriginal
runtime=json.loads((res/'assets/wmc/animmodels/animations/heartpiercer/biped/asanginxst_heartpiercer.json').read_text())
assert runtime=={k:v for k,v in original.items() if k!='constructor'}
sidecar='assets/wmc/animmodels/animations/heartpiercer/biped/data/asanginxst_heartpiercer.json'
assert (res/sidecar).read_bytes()==(ref/'original/assets/reimportrob/animmodels/animations/biped/data/asanginxst_heartpiercer.json').read_bytes()
s=(java/'epicfight/heartpiercer/HeartpiercerAnimations.java').read_text();command=original['constructor']['invocation_command']
transition=re.match(r'\(([\d.]+)#F',command).group(1);assert f'new MillionStabsAnimation({transition}f,' in s
phases=re.findall(r'\(([^()]+MAIN_HAND[^()]+)\)',command)
actual=re.findall(r'new AttackAnimation.Phase\(([^\n]+)\)',s);assert len(phases)==len(actual)==3
for old,new in zip(phases,actual):
 expected=re.findall(r'([\d.]+)#F',old);current=re.findall(r'(?<![\w.])([\d.]+)f',new)
 assert current==expected,(expected,current)
 assert 'InteractionHand.MAIN_HAND,Armatures.BIPED.get().toolR,null' in new
assert 'addProperty' not in s and 'LegacyPlainAttackAnimation' not in s
contract=json.loads((ref/'preserved-rebellion.json').read_text())
presets=(java/'epicfight/LegacyWeaponPresets.java').read_text().split(' REBELLION = item -> {')[1].split('return builder;')[0]
assert hashlib.sha256(presets.encode()).hexdigest()==contract['preset_sha256']
for item in contract['files']:assert hashlib.sha256((r/item['source']).read_bytes()).hexdigest()==item['sha256'],item
assert 'HeartpiercerAnimations.register(builder)' in (java/'epicfight/LegacyLivingAnimations.java').read_text()
assert 'HeartpiercerNetwork.register()' in (java/'WMCContentPort.java').read_text()
network=(java/'epicfight/heartpiercer/HeartpiercerNetwork.java').read_text()
for check in ['NetworkDirection.PLAY_TO_SERVER','context.getSender()','context.enqueueWork','!WMCContentPort.supportsMillionStabs(player.getMainHandItem().getItem())','!player.isAlive()','player.isSpectator()','player.isUsingItem()','!player.onGround()','!patch.isEpicFightMode()','!patch.getEntityState().canUseSkill()','patch.getEntityState().inaction()','patch.isHoldingAny()','STARTED_TICK','patch.playAnimationSynchronized(HeartpiercerAnimations.HEARTPIERCER,0.0f)']:assert check in network,check
assert not re.search(r'setSkill|setStamina|setStack|consumeStamina|hurt\(',network)
client=(java/'epicfight/client/HeartpiercerClient.java').read_text()
assert 'GLFW.GLFW_KEY_H' not in client and 'RegisterKeyMappingsEvent' not in client
assert 'mc.options.keyUp' in client and 'options.keyAttack.getKey()' in client
assert 'event.getAction()!=GLFW.GLFW_PRESS' in client and 'mc.screen!=null' in client
approved_wom={res/f'data/wmc/capabilities/weapons/{id}.json' for id in ['kalina_ann','kalina_ann_ii']} | {res/f'assets/wmc/item_skins/{id}.json' for id in ['kalina_ann','kalina_ann_ii']}
for p in res.rglob('*.json'):
 if p in approved_wom: continue
 assert not re.search(r'"(?:reimportrob|dmc_reborn|devil_may_cry_weapons_reborn|cdmoveset|wom|epicacg):',p.read_text()),p
notice=(res/'assets/wmc/licenses/heartpiercer.txt').read_text();assert 'RobertOn' in notice and 'CC-BY-SA-4.0' in notice
assert 'cdmoveset' not in (res/'META-INF/mods.toml').read_text()
print('PASS: exact donor keyframe data, three full phase timing tuples, transition/class/hand/joint/null-collider contract and byte-identical trail sidecar; original Rebellion preset/Soul Snatch/attributes/skin unchanged; registered four-sword server activation, forward-tap/mash input and attribution; no donor addon namespaces/dependencies introduced.')
print('Full Forge/EF compilation, client movement/trails, actual hits and multiplayer remain unverified.')
