from pathlib import Path
import json,zipfile
from boss_summoning_audit import BOSSES,previous_bytes
r=Path(__file__).resolve().parents[1];j=r/'src/main/java/com/voidjam/wmc/port';res=r/'src/main/resources';boot=(j/'WMCContentPort.java').read_text();item=(j/'boss/BossChallengeItem.java').read_text();provocation=(j/'boss/BossProvocation.java').read_text();lang=json.loads((res/'assets/wmc/lang/en_us.json').read_text())
themes={'vergil':'amethyst_shard','dante':'blaze_rod','nero':'copper_ingot','lady':'gunpowder','trish':'lightning_rod'}
for boss in BOSSES:
 assert f'ITEMS.register("{boss}_spawn_egg", () -> new net.minecraftforge.common.ForgeSpawnEggItem(com.voidjam.wmc.port.{boss}.{boss.title()}Entities.{boss.upper()}' in boot
 assert f'ITEMS.register("{boss}_challenge", () -> new com.voidjam.wmc.port.boss.BossChallengeItem(com.voidjam.wmc.port.{boss}.{boss.title()}Entities.{boss.upper()}' in boot
 assert json.loads((res/f'assets/wmc/models/item/{boss}_spawn_egg.json').read_text())['parent']=='minecraft:item/template_spawn_egg'
 assert json.loads((res/f'assets/wmc/models/item/{boss}_challenge.json').read_text())['parent']=='minecraft:item/generated'
 for suffix in ['spawn_egg','challenge','challenge.desc']:assert f'item.wmc.{boss}_{suffix}' in lang
 recipe=json.loads((res/f'data/wmc/recipes/{boss}_challenge.json').read_text());assert recipe['type']=='minecraft:crafting_shaped' and recipe['result']=={'item':f'wmc:{boss}_challenge','count':1}
 assert recipe['pattern']==[' I ','PDE',' T '] and recipe['key']['T']=={'item':'minecraft:'+themes[boss]}
 assert {v['item'] for k,v in recipe['key'].items() if k!='T'}=={'minecraft:iron_ingot','minecraft:paper','minecraft:diamond','minecraft:ender_pearl'}
 adv=json.loads((res/f'data/wmc/advancements/recipes/misc/{boss}_challenge.json').read_text());assert adv['rewards']['recipes']==[f'wmc:{boss}_challenge'] and adv['criteria']['has_diamond']['conditions']['items'][0]['items']==['minecraft:diamond']
 assert boss.title()+'Entity boss' in item
for token in ['player==null','player.isSpectator()','player.mayUseItemAt','level.mayInteract','if(level.isClientSide)return','Difficulty.PEACEFUL','server.noCollision(box)','getWorldBorder().isWithinBounds(box)','getMinBuildHeight()','getMaxBuildHeight()','entityType.spawn(server,(ItemStack)null','MobSpawnType.TRIGGERED','server.getEntity(boss.getUUID())!=boss','equip(boss);BossProvocation.challenge(boss,player)','if(!player.getAbilities().instabuild)stack.shrink(1)']:assert token in item,token
assert item.index('server.noCollision(box)')<item.index('entityType.spawn(')<item.index('BossProvocation.challenge(')<item.index('stack.shrink(1)')
assert '.hurt(' not in item and '.setHealth(' not in item and 'EXPLICIT BOSS CHALLENGE' in provocation
# Exact audit of every earlier production/gameplay/resource byte after reversing only summoning additions.
allowed={'build.gradle','src/main/resources/META-INF/mods.toml','README.md','CURRENT_SOURCE_README.txt','scripts/validate_resources.py','scripts/validate_redqueen.py','scripts/validate_nero.py','scripts/validate_trish.py'}
with zipfile.ZipFile(r.parents[2]/'OCC-0.13.21-Trish-Boss-Source.zip') as z:
 for name in z.namelist():
  rel=name.removeprefix('wmc-port/')
  if rel in allowed:continue
  assert previous_bytes(rel,(r/rel).read_bytes())==z.read(name),rel
print('PASS: five supplier-bound Forge spawn eggs, five craftable Survival challenges/models/recipe-book unlocks, server-only full-HP challenge/consumption order, protected placement checks and all prior gameplay bytes retained.')
print('Forge symbol compilation, GameTests and in-game behavior remain unverified.')
