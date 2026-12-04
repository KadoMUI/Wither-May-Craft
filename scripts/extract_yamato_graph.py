from pathlib import Path
import re,json
p=Path(__file__).resolve().parents[1];s=(p/'legacy-reference/vergil-pass/nightfall/gameasset.combos.Yamato.txt').read_text().split('  private static')[0]
lines=s.splitlines();nodes={};groups={};links={}
def ref(line):
 m=re.search(r'aload(?:_(\d)|\s+(\d+))',line)
 if m:return 'v'+(m[1] or m[2])
 m=re.search(r'Field (\w+):Lcom/p1nero/invincible/api/skill/ComboNode;',line)
 return m[1] if m else None
def nums(part):
 result=[]
 for l in part:
  m=re.search(r'// (?:float|double|long) ([-\d.E]+)[fdl]?',l)
  if m:result.append(float(m[1]))
  else:
   m=re.search(r'[fdi]const_(\d)|(?:bipush|sipush)\s+(-?\d+)',l)
   if m:result.append(float(m[1] or m[2]))
 return result
for i,l in enumerate(lines):
 if 'createNode:' not in l:continue
 anim=re.search(r'EFNYamatoAnimations\.(YAMATO_\w+)',lines[i-1])[1]
 end=next(j for j in range(i+1,len(lines)) if re.search(r'astore|putstatic',lines[j]))
 store=lines[end];m=re.search(r'astore(?:_(\d)|\s+(\d+))',store);id='v'+(m[1] or m[2]) if m else re.search(r'Field (\w+):',store)[1]
 block=lines[i:end];node={'id':id,'animation':anim,'offset':int(re.search(r'(\d+):',lines[i-1])[1]),'conditions':sorted(set(re.findall(r'(?:condition/(?:input|state)/|conditions/)(\w+)\.', '\n'.join(block)))),'damage':1,'convert':0,'events':[]}
 for k,x in enumerate(block):
  if 'ValueModifier.multiplier' in x:node['damage']=nums(block[max(0,k-1):k])[0]
  if 'setConvertTime:' in x:node['convert']=nums(block[k-1:k])[0]
  if 'TimeEvents.' in x:
   name=re.search(r'TimeEvents.(\w+):',x)[1]; start=max(0,k-5)
   # arguments are contiguous constants/field loads directly preceding invoke
   args=[]
   j=k-1
   while j>=0 and not any(t in block[j] for t in ['invoke','new ','dup','add','checkcast']):
    args.insert(0,block[j]);j-=1
   values=nums(args);nref=next((ref(a) for a in args if ref(a)),None)
   node['events'].append({'kind':name,'values':values,'node':nref})
 nodes[id]=node
for i,l in enumerate(lines):
 if 'ComboNode.create:()' not in l:continue
 end=next(j for j in range(i+1,len(lines)) if re.search(r'astore|putstatic',lines[j]));store=lines[end]
 m=re.search(r'astore(?:_(\d)|\s+(\d+))',store);id='v'+(m[1] or m[2]) if m else re.search(r'Field (\w+):',store)[1]
 groups[id]=[ref(lines[j-1]) for j in range(i+1,end) if 'addConditionNode:' in lines[j]]
for i,l in enumerate(lines):
 m=re.search(r'ComboNode\.(key1_3|key1|key3):',l)
 if m:
  source=ref(lines[i-2]);target=ref(lines[i-1]);assert source and target
  links.setdefault(source,{})[m[1]]=target
out={'nightfall':'3.4.2','nodes':list(nodes.values()),'groups':groups,'links':links}
(p/'legacy-reference/vergil-pass/yamato-graph.json').write_text(json.dumps(out,indent=2)+'\n')
for n in nodes.values():print(n['id'],n['animation'],n['damage'],n['events'])
print('groups',groups);print('links',links)
