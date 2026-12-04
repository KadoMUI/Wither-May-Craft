from pathlib import Path
import tempfile,subprocess,json
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port'
with tempfile.TemporaryDirectory() as temp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,str(j/'vergil/YamatoRepertoire.java'),str(j/'vergil/DsdJudgementCutRules.java'),str(r/'scripts/TestDsdJudgementCutRules.java')],check=True)
 subprocess.run(['java','-cp',temp,'TestDsdJudgementCutRules'],check=True)
server=(j/'vergil/DsdJudgementCutMode.java').read_text();client=(j/'vergil/DsdJudgementCutClient.java').read_text()
for token in ['PLAY_TO_SERVER','WMCContentPort.DEVIL_SWORD_DANTE.get()','isSpectator()','isPassenger()','isUsingItem()','isEpicFightMode()','canBasicAttack()','patch.isHoldingAny()','LAST_START.getOrDefault(p,-1)==p.tickCount','DsdDemonMode.releaseInput(p)','ForceEdgeAngelMode.releaseInput(p)','DsdJudgementCutRules.fresh','DsdJudgementCutRules.MAX_CHARGE_TICKS','YamatoNativeAnimations.resolve(move)','move.convert()','EFNSounds.JUDGEMENTCUT.get()','PlayerChangedDimensionEvent','PlayerLoggedOutEvent','ServerStoppedEvent']:assert token in server,token
for forbidden in ['DMC5_V_JC','judgement_cut_end','JudgementCutEnd','setSkill(','setStack(','removeEffect(']:assert forbidden not in server,forbidden
assert 'YamatoRepertoire.get(s.move)' in server and 'new JudgementCut' not in server
for token in ['GLFW.GLFW_MOUSE_BUTTON_RIGHT','RegisterKeyMappingsEvent','event.register(CUT)','GLFW.GLFW_KEY_LEFT_CONTROL','mc.screen!=null','mc.isWindowActive()','InputConstants.Type.MOUSE','send(0)','send(1)','send(2)','send(3)','LoggingOut','WMCContentPort.DEVIL_SWORD_DANTE.get()']:assert token in client,token
for name in ['DsdDemonClient','ForceEdgeAngelClient']:
 assert '!DsdJudgementCutClient.interceptAttack()' in (j/f'vergil/{name}.java').read_text()
assert 'DsdJudgementCutClient.interceptAttack()' in (j/'mixin/RebellionAttackInputMixin.java').read_text()
assert 'DsdJudgementCutMode.register()' in (j/'WMCContentPort.java').read_text()
assert json.loads((r/'src/main/resources/data/wmc/capabilities/weapons/devil_sword_dante.json').read_text())['type']=='wmc:rebellion'
lang=json.loads((r/'src/main/resources/assets/wmc/lang/en_us.json').read_text())
assert 'key.wmc.dsd_judgement_cut' in lang and 'item.wmc.dsd_judgement_cut_hint' in lang
print('PASS: DSD-only server-owned charge/release, native playback/effects, configurable CTRL + right-click chord, style priority, lifecycle cleanup and unchanged Rebellion capability; no ultimate or skill replacement.')
print('Full Forge compilation and runtime input/damage/effect verification remain outstanding.')

assert "||!InputConstants.isKeyDown(mc.getWindow().getWindow(),GLFW.GLFW_KEY_LEFT_CONTROL)" in client
assert "InputConstants.Type.MOUSE,GLFW.GLFW_MOUSE_BUTTON_RIGHT" in client
assert "GLFW.GLFW_KEY_J" not in client
heart=(j/"epicfight/client/HeartpiercerClient.java").read_text()
assert "GLFW.GLFW_MOUSE_BUTTON_LEFT" in heart and "HeartpiercerNetwork.Activate()" in heart
