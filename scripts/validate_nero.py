from pathlib import Path
import subprocess,tempfile,json,hashlib,re,struct,zipfile
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port';n=j/'nero'
with tempfile.TemporaryDirectory() as tmp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',tmp,str(n/'NeroCombatState.java'),str(n/'DevilBringerRules.java'),str(r/'scripts/TestNeroCombatState.java')],check=True)
 subprocess.run(['java','-cp',tmp,'TestNeroCombatState'],check=True)
entity=(n/'NeroEntity.java').read_text();patch=(n/'NeroPatch.java').read_text();grab=(n/'DevilBringer.java').read_text();render=(n/'client/NeroClient.java').read_text();moves=(n/'NeroMoves.java').read_text()
assert '.add(Attributes.MAX_HEALTH,700)' in entity
for t in ['WMCContentPort.RED_QUEEN.get()','WMCContentPort.BLUE_ROSE.get()','setDropChance(EquipmentSlot.MAINHAND,0)','boss.removeAllPlayers()','NeroStamina','setPersistenceRequired()']:assert t in entity,t
for t in ['BIPED_STEP_FORWARD','BIPED_STEP_BACKWARD','BIPED_STEP_LEFT','BIPED_STEP_RIGHT','BIPED_PHANTOM_ASCENT_FORWARD','LONGSWORD_GUARD_ACTIVE_HIT1','LONGSWORD_GUARD_HIT','Animations.LONGSWORD_GUARD','AttackResult.blocked(0)','ENDERBLASTER_ONEHAND_SHOOT','ENDERBLASTER_ONEHAND_SHOOT_1','ENDERBLASTER_ONEHAND_AIRSHOOT','RedQueenSolarSpecial.BRASERO','setAttakTargetSync','bringer.cancel()']:assert t in patch,t
assert 'PlayerPatch' not in patch and 'removeEffect' not in patch+grab
for t in ['getBoundTransformFor','getPose(1F)','toolR','new Vector3f(.05F,.95F,1F)','ClipContext.Block.COLLIDER','center(victim).distanceToSqr(aimed)','DevilBringerPull.apply(victim,motion)','owner.getTarget()!=victim','isCreative()','isPassenger()','isRemoved()']:assert t in grab,t
assert 'Meshes.getOrCreate' in render and '"entity/nero"' in render and 'textures/entities/nero_dmc4.png' in render and 'ModelLayers.PLAYER' in render and 'mesh.jacket.setHidden(false)' in render and 'mesh.rightSleeve.setHidden(false)' in render
skin=(r/'src/main/resources/assets/wmc/textures/entities/nero.png').read_bytes();ref=json.loads((r/'legacy-reference/nero-pass/provenance.json').read_text());assert hashlib.sha256(skin).hexdigest()==ref['skin_sha256'];assert skin[:8]==b'\x89PNG\r\n\x1a\n' and struct.unpack('>II',skin[16:24])==(64,64)
source=(j/'epicfight/LegacyWeaponPresets.java').read_text().split(' REDQUEEN =',1)[1];native=re.search(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.TWO_HAND, new AnimationAccessor\[\]\{(.*?)\}',source).group(1).split(', ')
actual=re.search(r'ground\(\)\{return java.util.List.of\((.*?)\);\}',moves,re.S).group(1);assert [x.strip() for x in actual.split(',')]==native[:-2]
assert 'return '+native[-2]+';' in moves and 'return '+native[-1]+';' in moves
boot=(j/'WMCContentPort.java').read_text()
for token in ['NeroEntities.ENTITIES.register(bus)','NeroEntities::attributes','NeroEntities::patches','NeroClient::vanilla','NeroClient::patched']:assert token in boot,token
# Whole-update byte preservation is checked against the latest checkpoint by validate_boss_gun_archive.py.
print('PASS: 700 HP, original skin provenance and custom model routing, complete Red Queen ordered repertoire, native Blue Rose/EF clips, server-owned right-hand cyan reach/pull, player motion synchronization, no effect removal.')
print('Forge symbol compilation, GameTests, rendering, combat and multiplayer remain unverified.')
