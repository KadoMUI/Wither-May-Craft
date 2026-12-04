"""Check the AAA replacement contract and original bloom assets, not visual parity."""
from pathlib import Path
import hashlib,json,tomllib,struct
r=Path(__file__).resolve().parents[1];res=r/'src/main/resources';ref=r/'legacy-reference/forceedge-aaa'
for asset in json.loads((ref/'ported-assets.json').read_text()):
 data=(res/asset['target']).read_bytes()
 assert hashlib.sha256(data).hexdigest()==asset['target_sha256'],asset['target']
 if not asset['target'].endswith('.json'): assert asset['original_sha256']==asset['target_sha256']
old=json.loads((r/'legacy-reference/acg-extra/assets/occ/item_skins/forceedge.json').read_text())
new=json.loads((res/'assets/wmc/item_skins/forceedge.json').read_text())
for key in ['color','begin_pos','end_pos','lifetime','interpolations']:assert new['trail'][key]==old['trail'][key],key
assert new['trail']['particle_type']=='wmc:forceedge_aaa_trail'
assert new['trail']['texture_path']=='wmc:textures/trail/trail2.png'
assert not (res/'assets/wmc/item_skins/forceedgebossversion.json').exists(),'Unregistered boss item skin should remain reference-only'
data=(res/'assets/wmc/aaa/forceedge_ribbon.efkefc').read_bytes()
assert data[:4]==b'EFKE' and data[8:12]==b'BIN_'
length=struct.unpack_from('<I',data,12)[0];assert length==len(data)-16 and data[16:20]==b'SKFE'
assert struct.unpack_from('<I',data,20)[0]==1810
pkg=r/'src/main/java/com/voidjam/wmc/port/epicfight/client/forceedge'
s=(pkg/'ForceEdgeTrailParticle.java').read_text()
assert 'Mth.sqrt(Mth.clamp(Mth.clamp(from, 0, 1) * this.alpha * fading, 0, 1))' in s
assert 'getBezierInterpolatedPoints(startPosList, (int)1, (int)3, (int)this.trailInfo.interpolateCount())' in s
assert 'AnimationManager.byId(animationId)' in s and 'Double.doubleToRawLongBits(z)' in s
assert 'trailInfo().overwrite(result)' in s and 'getModifiedTrailInfo' in s
assert 'ParticleRenderType.NO_RENDER' in s
s=(pkg/'ForceEdgeAAARenderer.java').read_text()
assert 'effect.loadModel(data, data.length, 0)' in s and 'manager.draw()' in s
assert 'AFTER_PARTICLES' in s and 'manager.init(256, false)' in s
assert 'registerReloadListener' in s and 'LoggingOut' in s
# hs_err_pid10580: JOML Unsafe wrote address 0x10 from HeapFloatBuffer.
# Both native matrix uploads must choose AAA's float[] overload.
assert 'private static final float[] CAMERA_MATRIX = new float[16];' in s
assert 'private static final float[] PROJECTION_MATRIX = new float[16];' in s
assert 'manager.setCameraMatrix(new Matrix4f(event.getPoseStack().last().pose()).transpose().get(CAMERA_MATRIX));' in s
assert 'manager.setProjectionMatrix(new Matrix4f(RenderSystem.getProjectionMatrix()).transpose().get(PROJECTION_MATRIX));' in s
assert 'FloatBuffer' not in s.replace('heap FloatBuffer', '')
mods=tomllib.loads((res/'META-INF/mods.toml').read_text())
assert any(d['modId']=='aaa_particles' and d['mandatory'] and d['side']=='CLIENT' for d in mods['dependencies']['wmc'])
assert all(d['modId'] != 'epicacg' for d in mods['dependencies']['wmc'])
assert not list((r/'src/main/java').rglob('LegacyACG*.java'))
assert not any(p.is_file() for p in res.rglob('*battle_scythe*'))
for p in (r/'src/main').rglob('*'):
 if p.suffix in ['.java','.json','.toml']:assert 'epicacg:' not in p.read_text(),p
print('PASS: unchanged ACG texture/shader math, original trail settings/fade/curve contract, valid Effekseer container, modern payload, native/lifecycle wiring and no active ACG integration.')
print('Visual parity, overlapping surface alpha, per-pixel fog, shader packs and Fabulous still require in-game comparison.')
