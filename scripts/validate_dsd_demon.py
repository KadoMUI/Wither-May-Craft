from pathlib import Path
import subprocess,tempfile,json
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port'
with tempfile.TemporaryDirectory() as temp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,str(j/'vergil/YamatoRepertoire.java'),str(j/'vergil/DsdDemonRules.java'),str(r/'scripts/TestDsdDemonRules.java')],check=True)
 subprocess.run(['java','-cp',temp,'TestDsdDemonRules'],check=True)
client=(j/'vergil/DsdDemonClient.java').read_text();server=(j/'vergil/DsdDemonMode.java').read_text();mixin=(j/'mixin/DsdDemonDamageMixin.java').read_text()
for t in ['EFNKeyMappings.DEMON','InvincibleKeyMappings.KEY3','GLFW.glfwGetMouseButton','InputConstants.Type.MOUSE','GLFW.GLFW_KEY_LEFT_CONTROL','mc.screen!=null','mc.isWindowActive()','isEpicFightMode','event.setSwingHand(false)','event.isUseItem()']:assert t in client,t
for t in ['PLAY_TO_SERVER','isSpectator()','isPassenger()','isUsingItem()','canBasicAttack()','p.tickCount+11','s.lastAttack==p.tickCount','DsdDemonRules.fresh','isLinkAnimation()','DEAL_DAMAGE_EVENT_HURT','DsdDemonRules.bounce','YamatoNativeAnimations.resolve(m)','m.convert()','m.damage()','e.kind().equals("timeConsumeStamina")']:assert t in server,t
assert 'EFNAirborneCondition().predicate(patch)' in server and 'EFNOnGroundCondition().predicate(patch)' in server
assert 'event.getDamageSource().getAnimation()' in server and 'setSkill(' not in server and 'removeEffect' not in server
assert 'getModifiedBaseDamage' in mixin and 'at=@At("RETURN")' in mixin and 'require=1' in mixin
assert 'DsdDemonDamageMixin' in json.loads((r/'src/main/resources/wmc.mixins.json').read_text())['mixins']
assert 'DsdDemonClient.interceptAttack()' in (j/'mixin/RebellionAttackInputMixin.java').read_text()
assert 'DsdDemonMode.register()' in (j/'WMCContentPort.java').read_text()
assert json.loads((r/'src/main/resources/data/wmc/capabilities/weapons/devil_sword_dante.json').read_text())['type']=='wmc:rebellion'
assert 'SoulSnatchSkill' in (j/'epicfight/LegacyWeaponPresets.java').read_text()
print('PASS: DSD/Sparda held input, configurable mouse/keyboard mapping, server authority, original preset/innate and Million Stabs retained; native animation/damage paths audited.')
print('Forge symbol compilation, GameTests and in-game input/combat remain unverified.')

assert "WMCContentPort.SPARDA.get()" in client and "WMCContentPort.SPARDA.get()" in server
assert "!ForceEdgeAngelClient.interceptAttack()" in client and "ForceEdgeAngelMode.releaseInput(p)" in server
assert "s.weapon!=p.getMainHandItem().getItem()" in server
