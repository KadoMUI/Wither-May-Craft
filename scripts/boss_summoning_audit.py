"""Reverse only the summoning pass's marked additions for prior source audits."""
import re,json
BOSSES=('vergil','dante','nero','lady','trish')
def previous_bytes(rel,data):
 if rel=='src/main/java/com/voidjam/wmc/port/WMCContentPort.java':data=re.sub(r'    // BEGIN BOSS SUMMONING ITEMS\n.*?    // END BOSS SUMMONING ITEMS\n','',data.decode(),flags=re.S).encode()
 elif rel=='src/main/java/com/voidjam/wmc/port/boss/BossProvocation.java':data=re.sub(r' // BEGIN EXPLICIT BOSS CHALLENGE\n.*? // END EXPLICIT BOSS CHALLENGE\n','',data.decode(),flags=re.S).encode()
 elif rel=='src/main/resources/assets/wmc/lang/en_us.json':
  obj=json.loads(data)
  for boss in BOSSES:
   for suffix in ('spawn_egg','challenge','challenge.desc'):obj.pop(f'item.wmc.{boss}_{suffix}',None)
  for message in ('peaceful','no_space','failed'):obj.pop('message.wmc.challenge.'+message,None)
  data=(json.dumps(obj,indent=2,ensure_ascii=False)+'\n').encode()
 return data
