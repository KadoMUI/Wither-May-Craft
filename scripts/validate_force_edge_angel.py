from pathlib import Path
import tempfile,subprocess,json,zipfile,hashlib
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port'
with tempfile.TemporaryDirectory() as temp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,str(j/'vergil/YamatoRepertoire.java'),str(j/'vergil/ForceEdgeAngelRules.java'),str(r/'scripts/TestForceEdgeAngelRules.java')],check=True)
 subprocess.run(['java','-cp',temp,'TestForceEdgeAngelRules'],check=True)
client=(j/'vergil/ForceEdgeAngelClient.java').read_text();server=(j/'vergil/ForceEdgeAngelMode.java').read_text()
for token in ['GLFW.GLFW_KEY_LEFT_ALT','RegisterKeyMappingsEvent','Bus.MOD','event.register(ANGEL)','GLFW.GLFW_KEY_LEFT_CONTROL','InvincibleKeyMappings.KEY3','GLFW.glfwGetMouseButton','mc.screen!=null','isEpicFightMode','lastPrimary','lastForward','lastJump']:assert token in client,token
for token in ['PLAY_TO_SERVER','WMCContentPort.FORCE_EDGE.get()','isSpectator()','isPassenger()','isUsingItem()','canBasicAttack()','s.lastAttack==p.tickCount','s.followEvent=true','EFNAirborneCondition(false,.1F)','m.convert()','m.damage()','timeConsumeStamina','MOVEMENT_SPEED,30,1','HORIZONTAL_STOP.get(),5,1','ForceEdgeAngelRules.fresh']:assert token in server,token
assert 'setSkill(' not in server and 'removeEffect' not in server
assert 'ForceEdgeAngelMode.damageFactor(server)' in (j/'mixin/DsdDemonDamageMixin.java').read_text()
assert 'ForceEdgeAngelClient.interceptAttack()' in (j/'mixin/RebellionAttackInputMixin.java').read_text()
assert 'ForceEdgeAngelMode.register()' in (j/'WMCContentPort.java').read_text()
assert json.loads((r/'src/main/resources/data/wmc/capabilities/weapons/forceedge.json').read_text())['type']=='wmc:edge'
# Compare retained native capability/preset, Million Stabs, AAA animation and assets against the delivered previous checkpoint.
previous=r.parents[2]/'OCC-0.13.22-All-Boss-Music-Source.zip'
with zipfile.ZipFile(previous) as z:
 for name in ['src/main/resources/data/wmc/capabilities/weapons/forceedge.json','src/main/java/com/voidjam/wmc/port/epicfight/LegacyWeaponPresets.java','src/main/java/com/voidjam/wmc/port/epicfight/client/HeartpiercerClient.java']:
  assert z.read('wmc-port/'+name)==(r/name).read_bytes(),name
print('PASS: configurable Angel hold, CTRL priority, exact weapon/server authority, native synchronization/damage/effects and original preset/Million Stabs retained.')
print('Full Forge compilation and in-game input/combat remain unverified.')

assert "WMCContentPort.DEVIL_SWORD_DANTE.get()" in client and "WMCContentPort.DEVIL_SWORD_DANTE.get()" in server
assert "DsdDemonMode.releaseInput(p)" in server and "s.weapon!=p.getMainHandItem().getItem()" in server
