from pathlib import Path
import subprocess,tempfile,json,hashlib
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port'
with tempfile.TemporaryDirectory() as temp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,str(j/'dante/DantePhaseRules.java'),str(j/'dante/DanteCombatState.java'),str(j/'vergil/YamatoRepertoire.java'),str(j/'vergil/DanteDemonRepertoire.java'),str(r/'scripts/TestDanteCombatState.java')],check=True)
 subprocess.run(['java','-cp',temp,'TestDanteCombatState'],check=True)
entity=(j/'dante/DanteEntity.java').read_text();patch=(j/'dante/DantePatch.java').read_text();renderer=(j/'dante/client/DanteClient.java').read_text()
assert '.add(Attributes.MAX_HEALTH,500)' in entity and '.add(Attributes.MAX_HEALTH, 500)' in (j/'vergil/VergilEntity.java').read_text()
for weapon in ['WMCContentPort.REBELLION.get()','WMCContentPort.IVORY.get()','WMCContentPort.EBONY.get()','WMCContentPort.DEVIL_SWORD_DANTE.get()','EFNItem.NF_CLAW.get()']:assert weapon in entity
assert 'DantePhaseRules.transform' in entity and 'setHealth(getMaxHealth())' in entity
assert 'removeEffect' not in patch and 'damageSources().magic' not in patch
for animation in ['ENDERSTEP_FORWARD','ENDERSTEP_BACKWARD','ENDERSTEP_LEFT','ENDERSTEP_RIGHT','BIPED_PHANTOM_ASCENT_FORWARD','LONGSWORD_GUARD_ACTIVE_HIT1','HEARTPIERCER','ENDERBLASTER_TWOHAND_SHOOT_2','ENDERBLASTER_TWOHAND_SHOOT_3','ENDERBLASTER_TWOHAND_PISTOLERO','ENDERBLASTER_TWOHAND_AIRSHOOT']:assert animation in patch
assert 'PlayerPatch' not in patch and 'ServerPlayer' not in patch
assert 'Meshes.getOrCreate' in renderer and 'entity/dante_dt' in renderer and 'entity/dante_sdt' in renderer and 'mesh.jacket.setHidden(false)' in renderer and 'ModelLayers.PLAYER' in renderer
ref=json.loads((r/'legacy-reference/dante-pass/provenance.json').read_text())
assert hashlib.sha256((r/'src/main/resources/assets/wmc/textures/entities/dante.png').read_bytes()).hexdigest()==ref['skin_sha256']
assert 'LivingEntityPatch.class' in (j/'epicfight/client/HeartpiercerClient.java').read_text()
assert 'dante.canLoopStabs()' in (j/'epicfight/heartpiercer/MillionStabsAnimation.java').read_text()
assert hashlib.sha256((r/'src/main/resources/assets/wmc/textures/entities/dante_devil_trigger.png').read_bytes()).hexdigest()==ref['dt_skin_sha256']
assert 'entity.phase()==2?DT_TEXTURE:TEXTURE' in renderer
assert 'MULTIPLY_TOTAL' in entity and 'speed.removeModifier(DT_SPEED)' in entity
boost=(j/'dante/DanteDamageBoost.java').read_text();assert 'LivingHurtEvent' in boost and 'getSource().getEntity() instanceof DanteEntity' in boost
assert 'damageMultiplier' in boost and 'removeEffect' not in boost
network=(j/'music/CombatMusicNetwork.java').read_text();assert 'VERSION = "3"' in network and 'packet.dante()' in network
assert 'encounter.dante = dante' in (j/'music/CombatMusicCombat.java').read_text()
for native in ['NF_CLAW_AUTO1','NF_CLAW_AUTO2','NF_CLAW_AUTO3','NF_CLAW_DASH','NF_CLAW_AIRSLASH','NF_CLAW_BEASTROAR','NF_CLAW_IDLE','NF_CLAW_WALK','NF_CLAW_RUN']:assert 'EFNClawAnimations_N.'+native in patch
assert 'original.holdingSword()&&current' in patch and 'attackStarted(original.weapon())' in patch
assert 'Animations.EMPTY_ANIMATION' in patch and 'DantePhaseRules.attackEnded' in patch
assert 'SPChangeLivingMotion' in patch and 'motions.entrySet()' in patch
assert 'EFNMobEffectRegistry.CLAW' not in patch,'Keep phase-two stats: no player-only roar stat buff'
assert 'boss.phase()>=2' in boost
print('PASS: boss HP/equipment, native animations, safe NPC dispatch, skin bytes/overlays, shared observer seek and Resistance preservation.')
print('Forge symbol resolution and in-game combat/rendering remain unverified.')

assert hashlib.sha256((r/'src/main/resources/assets/wmc/textures/entities/dante_sin_devil_trigger.png').read_bytes()).hexdigest()==ref['sdt_skin_sha256']
assert 'entity.phase()==4?SDT_TEXTURE:' in renderer
assert 'if(phase()==4)weapon=DanteCombatState.Weapon.DSD' in entity
assert 'phase()==4||' in entity and 'Sin Devil Trigger' in entity
bridge=(j/'vergil/DanteDemonStyle.java').read_text()
assert 'YamatoNativeAnimations.resolve(YamatoRepertoire.get(id))' in bridge
assert 'getModifiedBaseDamage' in patch and 'DanteDemonStyle.damage(demonMove)' in patch
assert 'DanteDemonRepertoire.continuation' in patch and 'DanteDemonRepertoire.hitFollowUp' in patch
print('PASS: SDT exact skin, exclusive DSD, all Demon attack choices/eligibility and native charge/contact branches.')
