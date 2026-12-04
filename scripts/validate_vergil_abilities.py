"""Source contracts for NPC abilities, separate from unrun Forge GameTests."""
from pathlib import Path
import json
r=Path(__file__).resolve().parents[1]
j=r/'src/main/java/com/voidjam/wmc/port/vergil'
patch=(j/'VergilPatch.java').read_text(); entity=(j/'VergilEntity.java').read_text()
state=(j/'VergilAbilityState.java').read_text(); resolver=(j/'YamatoNativeAnimations.java').read_text()
ref=r/'legacy-reference/vergil-pass'
params=json.loads((ref/'nightfall/yamato_passive-parameters.json').read_text())
assert params['parrycooldown']==20 and params['needenchantment'] is False
snapshot=json.loads((ref/'mobility-parry/epicfight-source-snapshot.json').read_text())
phantom=next(x for x in snapshot if x['name']=='phantom_ascent.json')
assert json.loads(phantom['content'])=={'extra_jumps':1,'jump_power':.6}
assert phantom['sha']=='da105cae14c9676a8fa736f4590609515240ee84'
for name in ['BIPED_PHANTOM_ASCENT_FORWARD','BIPED_PHANTOM_ASCENT_BACKWARD']:
    assert 'Animations.'+name in resolver
for text in ['tryHurt(DamageSource source, float amount)', 'AttackResult.missed(0)',
    'DamageTypeTags.BYPASSES_INVULNERABILITY', 'DamageTypeTags.IS_FIRE',
    'EFNSounds.PARRY.get()', '30, 1, false, false, false',
    'ParticleTypes.END_ROD', 'ParticleTypes.WAX_OFF', 'i < 12',
    'EFNSkills.YAMATO_DODGE.getConsumption()', 'getEntityState().canUseSkill()',
    'original.setDeltaMovement(velocity.x, 0, velocity.z)',
    'requestPhantomAscent(false)', 'patch.pendingGroundJump = 4',
    'prepareMobility(pendingEchoMove)', 'defenseDecisionCooldown = 12']:
    assert text in patch,text
assert '.42' not in patch and 'new DodgeAnimation' not in patch
assert 'removeEffect(MobEffects.DAMAGE_RESISTANCE)' not in patch
assert 'attacker.removeEffect(EFNMobEffectRegistry.SIN_STUN_IMMUNITY.get())' in patch
assert 'attacker.removeEffect(EpicFightMobEffects.STUN_IMMUNITY.get())' in patch
for text in ['jumpCount >= 2','stepJumpCount = 0','return Step.D','return Step.F',
    'damage < 2.5F','animationLevel >= 3','!(facingDot > 0)','parryCooldown = 20',
    'ordinaryWindow || (actionAnimation && !dodgeAnimation)']:
    assert text in state,text
for text in ['.6D + getJumpBoostPower()', 'abilities.groundJump()', 'abilities.protectFall(amount)',
    'patch.tryParry(source, amount)', 'abilities.restore(', 'abilities.tick(onGround() && getDeltaMovement().y <= 0)']:
    assert text in entity,text
for name in ['OCCVergilJumpCount','OCCVergilStepJumpCount','OCCVergilParryCooldown','OCCVergilProtectNextFall']:
    assert entity.count('"'+name+'"')==2,name
reset=patch.split('public void resetCombat()')[1]
assert 'abilities().restore' not in reset and 'abilities().groundJump' not in reset
print('PASS: native mobility accessors and parameter provenance; Step routing/cost/window; bounded independent jump state; both parry damage entries, native protection/VFX; persistence and clone movement wiring.')
print('Source contracts only: pinned Epic Fight ABI and Forge gameplay remain unverified.')
