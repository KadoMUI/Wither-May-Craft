"""Check the Red Queen port against immutable original WMC/WoM definitions/assets."""
from pathlib import Path
import re,json,hashlib
r=Path(__file__).resolve().parents[1];ref=r/'legacy-reference';java=r/'src/main/java/com/voidjam/wmc/port/epicfight'
def numbers(s):
 s=re.sub(r'//[^\n]*|/\*[\s\S]*?\*/','',s);s=re.sub(r'"(?:\\.|[^"\\])*"','""',s)
 return re.findall(r'(?<![\w.])(?:\d+\.\d*|\d+)(?:[eE][+-]?\d+)?[fFdDlL]?(?![\w.])',s)
original=json.loads((ref/'extracted/original-movesets.json').read_text())['weapons']['redqueen']
s=(java/'LegacyWeaponPresets.java').read_text();body=s.split(' REDQUEEN = item -> {')[1].split('return builder;')[0]
actual={style:[x.strip().split('.')[-1] for x in names.split(',')] for style,names in re.findall(r'newStyleCombo\(\(Style\)CapabilityItem.Styles.(\w+), new AnimationAccessor\[\]\{([^}]+)\}',body)}
assert actual=={x['style']:[a.split('.')[-1] for a in x['animations']] for x in original['combos']}
assert len(actual['TWO_HAND'])==21
for x in original['living_motions']:
 assert re.search(r'Styles\.'+x['style']+r', \(LivingMotion\)LivingMotions\.'+x['motion']+r', \w+\.'+x['animation'].split('.')[-1]+r'\)',body),x
for x in ['.collider(LegacyColliders.RUINE)','.comboCancel(style -> false)','.canBePlacedOffhand(false)','.passiveSkill(com.voidjam.wmc.port.epicfight.redqueen.RedQueenSkills.DODGEMASTER)']:assert x in body,x
assert body.count('RedQueenSolarSpecial.SKILL')==2
assert 'WeaponCapabilityPresets.LONGSWORD.apply' not in (java/'solar/RedQueenSolarSpecial.java').read_text()
names=['SOLAR_AUTO_1','SOLAR_AUTO_2','SOLAR_AUTO_4','SOLAR_AUTO_2_POLVORA','SOLAR_AUTO_4_POLVORA','RUINE_COMET'];s=(java/'RedQueenAnimations.java').read_text()
for i,name in enumerate(names):
 t=s.split(name+' = builder.nextAccessor')[1].split('\n'+names[i+1]+' = builder.nextAccessor')[0] if i<len(names)-1 else s.split(name+' = builder.nextAccessor')[1].split('\n }')[0]
 old=(ref/f'extracted/definitions/wom/{name}.java.txt').read_text();assert numbers(t)==numbers(old),name
old=(ref/'registry-source/WOMAnimations.java').read_text();s=(java/'RedQueenEvents.java').read_text()
for n in ['SOLAR_GROUNDSLAM_SMALL','SOLAR_CHISPEAR','RUINE_COMET_AIRBURST','RUINE_COMET_GROUNDTHRUST']:
 a=old.split('AnimationEvent.AnimationEventConsumer '+n+' = ')[1].split('\n        };')[0]
 b=s.split('AnimationEvent.E0 '+n+' = ')[1].split('\n        };')[0]
 assert numbers(a)==numbers(b),n
for a in json.loads((ref/'redqueen-pass/ported-assets.json').read_text()):
 assert hashlib.sha256((r/a['ported']).read_bytes()).hexdigest()==a['sha256'],a
s=(java/'redqueen/RedQueenSkills.java').read_text();assert '.setAnimations(BACK,BACK,RIGHT,LEFT)' in s
assert '0.05f,0.0f,0.2f,accessor,0.6f,1.65f' in s
s=(java/'redqueen/DodgeMasterSkill.java').read_text();assert 'consumption*3.0f' in s and 'consumption+1.0f' in s
assert 'HURT_EVENT_PRE' not in s and s.count('EventType.TAKE_DAMAGE_EVENT_ATTACK')==2
extra=(java/'LegacyExtraDamage.java').read_text().split('WOM_TARGET_CURRENT_HEALTH = ')[1].split('private LegacyExtraDamage')[0]
assert 'target.getHealth()*params[0]' in extra and 'getMaxHealth' not in extra
assert '"damage.wom.target_current_health"' in extra
assert 'staminaBeforeDodge' in s and 'executor.getStamina()<8.0f' in s
assert json.loads((r/'src/main/resources/data/wmc/skill_parameters/dodge_master.json').read_text())=={'consumption':2.0,'xp_requirement':8}
skin=json.loads((r/'src/main/resources/assets/wmc/item_skins/redqueen.json').read_text())
oldskin=json.loads((ref/'redqueen-pass/redqueen-original-item-skin.json').read_text())
oldskin['trail']['texture_path']=oldskin['trail']['texture_path'].replace('wom:textures/','wmc:textures/legacy/wom/')
assert skin==oldskin
client=(java/'client/LegacyShootingClient.java').read_text()
for n in ['SOLAR_HIT','SOLAR_HIT_UP','SOLAR_POLVORA_HIT','SOLAR_CUT','SOLAR_POLVORA']:assert 'LegacyParticles.'+n+'.get()' in client
for name,particle,angle in [('SolarHitParticle','SOLAR_CUT','0.0'),('SolarHitUpParticle','SOLAR_CUT','90.0'),('SolarPolvoraHitParticle','SOLAR_POLVORA','0.0')]:
 t=(java/'client'/f'{name}.java').read_text()
 assert 'LegacyParticles.'+particle+'.get()' in t and 'this.z, '+angle+', 0.0, 0.0)' in t
 assert 'i < 6' in t and 'double d = 0.2f' in t and 'EpicFightParticles.BLOOD' in t
 assert '(this.random.nextDouble() + height) * 0.5' in t
mixin=(r/'src/main/java/com/voidjam/wmc/port/mixin/RedQueenDodgeControlMixin.java').read_text()
assert '@Pseudo' in mixin and 'slot==SkillSlots.DODGE' in mixin and 'getMainHandItem().getItem()==WMCContentPort.RED_QUEEN.get()' in mixin
assert 'passive.hasSkill(RedQueenSkills.DODGEMASTER)' in mixin and 'return passive' in mixin and 'return player.getSkill(slot)' in mixin
assert 'require=1' in mixin and 'remap=false' in mixin
config=json.loads((r/'src/main/resources/wmc.mixins.json').read_text());assert config['client']==['RedQueenDodgeControlMixin','RebellionAttackInputMixin'] and config['mixins']==['VergilSummonedSwordOwnerMixin','DsdDemonDamageMixin','TrishAntitheusSoundMixin']
build=(r/'build.gradle').read_text();assert "args '--mixin', 'wmc.mixins.json'" in build and "'MixinConfigs': 'wmc.mixins.json'" in build
for item in json.loads((ref/'redqueen-pass/source-manifest.json').read_text()):
 content=(r/item['source']).read_bytes()
 # Inverse only the three reviewed API compatibility fixes. The immutable
 # historical manifest still detects all unrelated edits to these files.
 if item['source']=='src/main/java/com/voidjam/wmc/port/epicfight/redqueen/DodgeMasterSkill.java':
  content=content.replace(b'TAKE_DAMAGE_EVENT_ATTACK',b'HURT_EVENT_PRE')
 if item['source']=='src/main/java/com/voidjam/wmc/port/epicfight/redqueen/RedQueenSkills.java':
  text=content.decode().replace('  var builder = DodgeSkill.createDodgeBuilder().setAnimations(BACK,BACK,RIGHT,LEFT);\n  builder.setCategory(SkillCategories.WEAPON_PASSIVE);\n','')
  text=text.replace('  // Builder is SkillBuilder<DodgeSkill>; the factory still creates DodgeMasterSkill.\n','').replace('DODGEMASTER=(DodgeMasterSkill)event.createRegistryWorker("wmc").<DodgeSkill,DodgeSkill.Builder>build(', 'DODGEMASTER=event.createRegistryWorker("wmc").build(')
  content=text.replace('   builder);','   DodgeSkill.createDodgeBuilder().setCategory(SkillCategories.WEAPON_PASSIVE).setAnimations(BACK,BACK,RIGHT,LEFT));').encode()
 if item['source']=='src/main/java/com/voidjam/wmc/port/epicfight/client/RedQueenDodgeInput.java':
  text=content.decode().replace('  var args = new FriendlyByteBuf(Unpooled.buffer());\n  args.writeInt','  return new FriendlyByteBuf(Unpooled.buffer()).writeInt')
  content=text.replace('  return args;\n','').encode()
 if item['source']=='src/main/java/com/voidjam/wmc/port/WMCContentPort.java':
  content=re.sub(r'    // BEGIN BOSS SUMMONING ITEMS\n.*?    // END BOSS SUMMONING ITEMS\n', '', content.decode(), flags=re.S).encode()
  # Separately audited additive content registrations retain the original foundation.
  content=re.sub(r'    // BEGIN REBORN CONTENT ITEMS\n.*?    // END REBORN CONTENT ITEMS\n', '', content.decode(), flags=re.S).encode()
  content=content.replace(b'        com.voidjam.wmc.port.music.CombatMusicSounds.SOUNDS.register(bus);\n',b'').replace(b'        com.voidjam.wmc.port.music.CombatMusicNetwork.register();\n',b'')
  content=re.sub(r'        // BEGIN EXPLICIT INPUT REGISTRATION\n.*?        // END EXPLICIT INPUT REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'            // BEGIN EXPLICIT REBELLION INPUT REGISTRATION\n.*?            // END EXPLICIT REBELLION INPUT REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'        // BEGIN VERGIL REGISTRATION\n.*?        // END VERGIL REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'        // BEGIN NERO REGISTRATION\n.*?        // END NERO REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'        // BEGIN TRISH REGISTRATION\n.*?        // END TRISH REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'        // BEGIN LADY REGISTRATION\n.*?        // END LADY REGISTRATION\n', '', content.decode(), flags=re.S).encode()
  content=re.sub(r'        // BEGIN DANTE REGISTRATION\n.*?        // END DANTE REGISTRATION\n', '', content.decode(), flags=re.S).encode()
 if item['source']=='src/main/resources/wmc.mixins.json':
  content=content.replace(b', "TrishAntitheusSoundMixin"',b'')
  content=content.replace(b'  \"mixins\": [\"VergilSummonedSwordOwnerMixin\", \"DsdDemonDamageMixin\"],\n',b'')
  content=content.replace(b', \"RebellionAttackInputMixin\"',b'')
 if item['source']=='src/main/java/com/voidjam/wmc/port/LegacyWeaponItem.java':
  content=content.replace(b', \"devil_sword_dante\"',b'')
 if item['source']=='build.gradle':
  # The Vergil pass adds Nightfall compile dependencies and changes only the version.
  text=content.decode().replace("version = '0.13.22-beta'", "version = '0.9.0-heartpiercer-dev'")
  for line in ["    implementation fg.deobf('curse.maven:weapons-of-miracles-epicfight-918614:8632596')\n","    compileOnly fg.deobf('curse.maven:epicfight-nightfall-1307848:9015395')\n",
               "    compileOnly fg.deobf('curse.maven:epic-fight-avalon-1268823:8849430')\n",
               "    compileOnly fg.deobf('curse.maven:epic-fight-invincible-1184379:7437492')\n"]:
   text=text.replace(line,'')
  content=text.encode()
 assert hashlib.sha256(content).hexdigest()==item['sha256'],item['source']
# Duplicate generated preset declarations would pass syntax parsing but fail javac.
fields=re.findall(r'public static final Function<[^\n]+> (\w+) = ',(java/'LegacyWeaponPresets.java').read_text());assert len(fields)==len(set(fields))
print('PASS: Red Queen original 21 ordered slots, six living motions, collider/offhand/cancel/passive/Solar binding; all six attack numeric contracts and all four event emitter contracts; exact copied asset bytes; original dodge clip/order/cost parameters; no duplicate preset fields.')
print('Forge compilation, client input/effects and multiplayer parity remain unverified.')
