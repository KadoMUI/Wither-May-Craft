"""Run real priority policy tests and validate shipped audio and adapter wiring."""
import hashlib,json,pathlib,subprocess,tempfile
r=pathlib.Path(__file__).resolve().parents[1]
with tempfile.TemporaryDirectory() as temp:
    subprocess.run(['java','-m','jdk.compiler/com.sun.tools.javac.Main','-d',temp,
        str(r/'src/main/java/com/voidjam/wmc/port/music/CombatMusicState.java'),
        str(r/'scripts/TestCombatMusicState.java')],check=True)
    subprocess.run(['java','-cp',temp,'TestCombatMusicState'],check=True)
sounds=json.loads((r/'src/main/resources/assets/wmc/sounds.json').read_text())
inputs=json.loads((r/'legacy-reference/combat-music/inputs.json').read_text())
assert {x['name'] for x in inputs}=={'taste_the_blood_evolved.ogg','taste_the_blood.ogg','subhuman.ogg',
    'crimson_cloud.ogg','devil_trigger.ogg','bury_the_light.ogg'}
for item in inputs:
    path=r/'src/main/resources/assets/wmc/sounds/music'/item['name'];name=path.stem
    assert hashlib.sha256(path.read_bytes()).hexdigest()==item['output_sha256']
    if name not in {'crimson_cloud','devil_trigger'}:assert item['sha256']==item['output_sha256']
    if name=='devil_trigger':assert item['audio']['streams'][0]['codec_name']=='opus' and 'Replacement uploaded Devil Trigger.ogg' in item['conversion']
    assert sounds['music.'+name]=={'sounds':[{'name':'wmc:music/'+name,'stream':True}]}
    audio=json.loads(subprocess.check_output(['ffprobe','-v','error','-show_entries',
        'stream=codec_name,channels:format=duration','-of','json',str(path)],text=True))
    assert audio['streams'][0]['codec_name']=='vorbis' and audio['streams'][0]['channels']==2
    assert abs(float(audio['format']['duration'])-float(item['audio']['format']['duration']))<0.1
client=(r/'src/main/java/com/voidjam/wmc/port/client/CombatMusicClient.java').read_text()
for token in ['SoundSource.MUSIC','looping = true','relative = true','SoundInstance.Attenuation.NONE',
    'DevilTriggerClient.isActive(mc.player)','mc.getMusicManager().stopPlaying()',
    'event.setSound(null)','ClientPlayerNetworkEvent.LoggingOut','level != mc.level',
    'mc.getSoundManager().stop(sound)','mc.getSoundManager().isActive(sound)',
    'mc.isPaused()','packet.dimension()']:
    assert token in client,token
server=(r/'src/main/java/com/voidjam/wmc/port/music/CombatMusicCombat.java').read_text()
for token in ['LivingChangeTargetEvent','LivingAttackEvent','AttackEntityEvent',
    'mob instanceof Enemy','candidate.getTarget() == player','!boss.isEcho()',
    '!mob.isAlive()','mob.isRemoved()','mob.level() != player.level()',
    'player.distanceToSqr(mob) > RANGE_SQUARED','PlayerChangedDimensionEvent',
    'PlayerRespawnEvent','PlayerLoggedOutEvent','player.isSpectator()']:
    assert token in server,token
network=(r/'src/main/java/com/voidjam/wmc/port/music/CombatMusicNetwork.java').read_text()
assert 'PacketDistributor.PLAYER' in network and 'PLAY_TO_CLIENT' in network and 'PLAY_TO_SERVER' not in network
assert 'VERSION = "3"' in network
for boss in ['trish','lady','nero']:
    entity=boss.title()+'Entity'
    assert 'instanceof com.voidjam.wmc.port.'+boss+'.'+entity in server
    assert 'encounter.'+boss+' = '+boss in server
    assert 'packet.'+boss+'()' in network and 'packet.'+boss+'()' in client
    assert boss+' = false' in client
assert '!Objects.equals(current, desired)' in client
entry=(r/'src/main/java/com/voidjam/wmc/port/WMCContentPort.java').read_text()
assert 'CombatMusicSounds.SOUNDS.register(bus)' in entry and 'CombatMusicNetwork.register()' in entry
print('PASS: six streamed Vorbis assets, five unchanged originals, converted Crimson Cloud duration/channels, music registration and server/client lifecycle wiring.')
print('Policy tests are compiled production Java. Forge adapter compilation and audible gameplay verification remain outstanding.')
