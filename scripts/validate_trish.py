from pathlib import Path
import subprocess,tempfile,hashlib,json,struct,zipfile,re
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port';t=j/'trish'
with tempfile.TemporaryDirectory() as tmp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',tmp,str(t/'TrishCombatState.java'),str(r/'scripts/TestTrishCombatState.java')],check=True)
 subprocess.run(['java','-cp',tmp,'TestTrishCombatState'],check=True)
entity=(t/'TrishEntity.java').read_text();patch=(t/'TrishPatch.java').read_text();moves=(t/'TrishMoves.java').read_text();renderer=(t/'client/TrishClient.java').read_text()
for token in ['.add(Attributes.MAX_HEALTH,700)','WMCContentPort.SPARDA.get()','WMCContentPort.IVORY.get()','WMCContentPort.EBONY.get()','WOMItems.ANTITHEUS.get()','ProvokedPlayerGoal(this)','BossProvocation.hit(this,source,amount)','TrishCombo','setDropChance(EquipmentSlot.MAINHAND,0)']:assert token in entity,token
for token in ['ENDERSTEP_FORWARD','ENDERSTEP_BACKWARD','ENDERSTEP_LEFT','ENDERSTEP_RIGHT','BIPED_PHANTOM_ASCENT_FORWARD','LONGSWORD_GUARD_ACTIVE_HIT1','LONGSWORD_GUARD_HIT','AttackResult.blocked(0)','BossProvocation.hit(original,source,amount)','original.combat().attackFinished(same','TrishMoves.ground()','ENDERBLASTER_TWOHAND_SHOOT_2','ENDERBLASTER_TWOHAND_SHOOT_3','ENDERBLASTER_TWOHAND_PISTOLERO','ENDERBLASTER_TWOHAND_AIRSHOOT']:assert token in patch,token
assert 'PlayerPatch' not in patch and 'removeEffect' not in patch
assert 'Meshes.getOrCreate' in renderer and 'entity/trish' in renderer and 'ModelLayers.PLAYER_SLIM),true' in renderer and 'mesh.jacket.setHidden(false)' in renderer
ref=json.loads((r/'legacy-reference/trish-pass/provenance.json').read_text());assert ref['wom_sha256']=='9dc14661ab2604dfc68c233b928519ed111aa0eda26d2b45627a2a858cff4e4c'
skin=(r/'src/main/resources/assets/wmc/textures/entities/trish.png').read_bytes();assert hashlib.sha256(skin).hexdigest()==ref['skin_sha256'] and struct.unpack('>II',skin[16:24])==(64,64)
for field in ref['native_scythe_slots']:assert 'WOMAnimations.'+field in moves;assert 'WOMAnimations.'+field in (r/'legacy-reference/trish-pass/WOMWeaponCapabilityPresets.txt').read_text()
# Validate complete native DSS ground order despite the inserted scythe segments.
ground=re.search(r'ground\(\)\{return java.util.List.of\((.*?)\);\}',moves,re.S).group(1);sparda=[v.strip() for v in ground.split(',') if 'WOMAnimations' not in v]
preset=(j/'epicfight/LegacyWeaponPresets.java').read_text().split(' SPARDA =',1)[1];native=re.search(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.TWO_HAND, new AnimationAccessor\[\]\{(.*?)\}',preset).group(1).split(', ');assert sparda==native[:-2];assert all(v in moves for v in native[-2:])
mixin=(j/'mixin/TrishAntitheusSoundMixin.java').read_text();assert 'if(!(patch instanceof TrishPatch))return' in mixin and 'WHOOSH_BIG.get()' in mixin and 'cancellable=true' in mixin
for method in ref['sound_callback_adapters']:assert method in mixin and method in (r/'legacy-reference/trish-pass/WOMAnimations.bytecode.txt').read_text()
boot=(j/'WMCContentPort.java').read_text()
for token in ['TrishEntities.ENTITIES.register(bus)','TrishEntities::attributes','TrishEntities::patches','TrishClient::vanilla','TrishClient::patched']:assert token in boot,token
# Compare all prior production gameplay/resources to delivered Lady checkpoint.
allowed={'build.gradle','src/main/resources/META-INF/mods.toml','README.md','CURRENT_SOURCE_README.txt','scripts/validate_resources.py','scripts/validate_redqueen.py','scripts/validate_nero.py','scripts/validate_lady_neutrality.py','scripts/validate_force_edge_angel.py'}
with zipfile.ZipFile(r.parents[2]/'OCC-0.13.20-Lady-Neutral-Bosses-Source.zip') as z:
 for name in z.namelist():
  from boss_summoning_audit import previous_bytes
  rel=name.removeprefix('wmc-port/');current=previous_bytes(rel,(r/rel).read_bytes())
  if rel in allowed:continue
  if rel=='src/main/java/com/voidjam/wmc/port/WMCContentPort.java':current=re.sub(r'        // BEGIN TRISH REGISTRATION\n.*?        // END TRISH REGISTRATION\n','',current.decode(),flags=re.S).encode()
  elif rel=='src/main/resources/wmc.mixins.json':current=current.replace(b', "TrishAntitheusSoundMixin"',b'')
  elif rel=='src/main/resources/assets/wmc/lang/en_us.json':a=json.loads(current);b=json.loads(z.read(name));assert a.pop('entity.wmc.trish')=='Trish' and a==b;continue
  assert current==z.read(name),rel
print('PASS: Trish 700 HP/exact slim skin, full normal DSS ground/dash/air plus six native Antitheus slots, native guns/EF skills, NPC-only sound callback guard, neutral provocation and all earlier production bytes retained.')
print('Full Forge/API compilation, GameTests and in-game validation remain unverified.')
