from pathlib import Path
import subprocess,tempfile,hashlib,json,zipfile,struct,re
from neutral_audit import restore_previous
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port';lady=j/'lady'
with tempfile.TemporaryDirectory() as tmp:
 subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',tmp,str(lady/'LadyCombatState.java'),str(r/'scripts/TestLadyCombatState.java')],check=True)
 subprocess.run(['java','-cp',tmp,'TestLadyCombatState'],check=True)
with zipfile.ZipFile(r.parents[2]/'OCC-0.13.20-Lady-Neutral-Bosses-Source.zip') as z:
 for boss in ['vergil','dante','nero','lady']:
  for kind in ['Entity','Patch']:
   rel=f'src/main/java/com/voidjam/wmc/port/{boss}/{boss.title()}{kind}.java';old=z.read('wmc-port/'+rel).decode();now=(r/rel).read_text();assert now==old,rel
for boss in ['vergil','dante','nero','lady']:
 e=(j/boss/(boss.title()+'Entity.java')).read_text();p=(j/boss/(boss.title()+'Patch.java')).read_text()
 assert 'ProvokedPlayerGoal(this)' in e and 'NearestAttackableTargetGoal' not in e and 'HurtByTargetGoal' not in e
 assert e.index('BossProvocation.hit(this,source,amount)')<re.search(r'super.hurt\(source,\s*amount\)',e).start()
 assert p.index('BossProvocation.hit(original,source,amount)')<re.search(r'super.tryHurt\(source,\s*amount\)',p).start()
state=(lady/'LadyPatch.java').read_text();assert 'PlayerPatch' not in state and 'removeEffect' not in state
for token in ['BIPED_ROLL_FORWARD','BIPED_ROLL_BACKWARD','BIPED_STEP_FORWARD','LONGSWORD_GUARD_ACTIVE_HIT1','AttackResult.blocked(0)','LadyMoves.ground()','LadyMoves.dash()','LadyMoves.air()']:assert token in state,token
entity=(lady/'LadyEntity.java').read_text();assert '.add(Attributes.MAX_HEALTH,700)' in entity and 'WMCContentPort.KALINA_ANN.get()' in entity
ref=json.loads((r/'legacy-reference/lady-pass/provenance.json').read_text());skin=(r/'src/main/resources/assets/wmc/textures/entities/lady.png').read_bytes();assert hashlib.sha256(skin).hexdigest()==ref['skin_sha256'] and struct.unpack('>II',skin[16:24])==(64,64)
moves=(lady/'LadyMoves.java').read_text();assert all('AnimsNapoleon.'+name in moves for name in ref['native_base_slots']);native=(r/'legacy-reference/sin-napoleon-pass/WOMWeaponCapabilityPresets.txt').read_text();assert all('AnimsNapoleon.'+name in native for name in ref['native_base_slots'])
provocation=(j/'boss/BossProvocation.java').read_text()
for token in ['getPersistentData()','projectile.getOwner() instanceof Player','players.contains(player.getUUID())','!player.isCreative()','!player.isSpectator()','players.remove(player.getUUID())','mob.setTarget(nearest)']:assert token in provocation,token
print('PASS: Lady native six-slot Napoleon base repertoire, exact skin, 700 HP, Guard/Parry/Step/Roll; all four bosses player-specific provocation; every previous boss combat byte preserved against the 0.13.20 checkpoint.')
print('Forge/API compilation and GameTests remain unverified.')
