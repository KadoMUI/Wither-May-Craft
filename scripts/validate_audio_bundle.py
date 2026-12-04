"""Ensure registered sound files are included in source bundles, not external steps."""
from pathlib import Path
import hashlib,json,sys,zipfile
r=Path(__file__).resolve().parents[1];a=r/'src/main/resources/assets/wmc'
definitions=json.loads((a/'sounds.json').read_text());files=set()
for event,d in definitions.items():
 for entry in d['sounds']:
  if isinstance(entry,dict) and entry.get('type')=='event':continue
  name=entry['name'] if isinstance(entry,dict) else entry
  if name.startswith('wmc:'):
   p=a/'sounds'/(name.split(':',1)[1]+'.ogg')
   assert p.is_file(),f'Missing {event}: {p}'
   assert p.read_bytes()[:4]==b'OggS',p
   files.add(p)
assert len(files)==28 and len(list((a/'sounds/music').glob('*.ogg')))==6
# Dante's voice events are attached only to accepted defense outcomes.
dante=r/'src/main/java/com/voidjam/wmc/port/dante'
patch=(dante/'DantePatch.java').read_text()
dodge=patch[patch.index(' public boolean tryDodge('):patch.index(' public boolean tryParry(')]
parry=patch[patch.index(' public boolean tryParry('):patch.index(' private void play(')]
assert 'getEntityState().attackResult(source)!=AttackResult.ResultType.MISSED' in dodge
assert dodge.index('AttackResult.ResultType.MISSED') < dodge.index('DanteSounds.COME_AND_GET_ME')
assert 'if(!dodgeTaunted)' in dodge and 'dodgeTaunted=true' in dodge
assert 'play(animation);dodgeTaunted=false' in patch
assert parry.index('if(!original.combat().parry(') < parry.index('DanteSounds.ROYAL_GUARD')
assert 'tryDodge(source,amount)||tryParry(source,amount)' in patch
assert 'patch.tryDodge(source,amount)||patch.tryParry(source,amount)' in (dante/'DanteEntity.java').read_text()
for cue in ('royal_guard','come_and_get_me'):
 assert definitions['dante.voice.'+cue]['sounds']==['wmc:dante/'+cue]
 assert 'voice("'+cue+'")' in (dante/'DanteSounds.java').read_text()
build=(r/'build.gradle').read_text()
assert "tasks.register('verifyWmcSoundAssets')" in build
assert "tasks.named('processResources').configure { dependsOn 'verifyWmcSoundAssets' }" in build
assert 'Missing WMC audio assets:' in build
if len(sys.argv)>1:
 with zipfile.ZipFile(sys.argv[1]) as pack:
  assert pack.testzip() is None
  sounds=[n for n in pack.namelist() if n.startswith('wmc-port/src/main/resources/assets/wmc/sounds/') and n.endswith('.ogg')]
  assert len(sounds)==28
  for n in sounds:assert pack.read(n)==(r/n.removeprefix('wmc-port/')).read_bytes()
if len(sys.argv)>2:
 with zipfile.ZipFile(sys.argv[2]) as bundle:
  assert bundle.testzip() is None
  for p in files:
   name='wmc-port/'+str(p.relative_to(r))
   assert bundle.read(name)==p.read_bytes(),name
 print('PASS: final complete source ZIP contains every registered WMC sound file with exact bytes.')
print('PASS: all 28 registered Ogg files (including six music tracks) and pre-packaging build guard are present.')
