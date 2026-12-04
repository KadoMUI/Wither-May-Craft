from pathlib import Path
import json
p=Path(__file__).resolve().parents[1];d=json.loads((p/'legacy-reference/vergil-pass/yamato-graph.json').read_text());out=p/'src/main/java/com/voidjam/wmc/port/vergil/YamatoRepertoire.java'
nodes=d['nodes'];J=json.dumps
s='''package com.voidjam.wmc.port.vergil;

import java.util.*;

/** Nightfall 3.4.2 BuildSkills bytecode transcription. Animation names are native
 * accessors; variants retain their own damage, conversion offsets and events.
 * Input conditions become NPC tactical decisions; the native player skill is not
 * attached to a fake player. See legacy-reference/vergil-pass/yamato-graph.json.
 */
public final class YamatoRepertoire {
    public record Event(String kind, float time, float value, String target) {}
    public record Move(String id, String animation, int phase, int ground,
                       float damage, float convert, List<Event> events) {
        public boolean unlocked(int currentPhase) { return currentPhase >= phase; }
        public boolean canStart(int currentPhase, boolean onGround) {
            return unlocked(currentPhase) && (ground == 0 || (ground == 1) == onGround);
        }
    }
    public static final Map<String, Move> MOVES;
    private static final Map<String, List<String>> GROUPS;
    private static final Map<String, Map<String, String>> LINKS;
    static {
        Map<String, Move> moves = new LinkedHashMap<>();
'''
for n in nodes:
 c=n['conditions'];phase=3 if 'EFNAngelKeyCondition' in c else 2 if 'EFNDemonKeyCondition' in c else 1
 if n['id']=='v15':phase=1 # both inverted style conditions in bytecode
 ground=1 if 'EFNOnGroundCondition' in c else -1 if 'EFNAirborneCondition' in c else 0
 es=[]
 for e in n['events']:
  v=e['values'];time=v[-1] if e['kind']=='applyEffectAtTime' else v[0];value=v[0] if e['kind']=='applyEffectAtTime' else v[1] if len(v)>1 else 0
  es.append('new Event(%s, %sF, %sF, %s)'%(J(e['kind']),time,value,J(e['node'] or '')))
 s+='        moves.put(%s, new Move(%s, %s, %d, %d, %sF, %sF, List.of(%s)));\n'%(J(n['id']),J(n['id']),J(n['animation']),phase,ground,n['damage'],n['convert'],', '.join(es))
for id,anim,phase,ground in [('quick_cut','YAMATO_JUDEMENCUT',1,0),('perfect_cut','YAMATO_JUDEMENCUT_JUST',1,0),('charged_cut','YAMATO_JUDEMENCUT_CHARGE',1,0),('volcano_full','YAMATO_VOLCANOL_ALL',2,1),('flare_rapid','YAMATO_FLARECUT_REPAID',3,1),('killerbee_hit','YAMATO_KILLERBEE_HIT',1,0),('mob_cut','YAMATO_JUDEMENCUT_JUST_MOB',1,0),('mob_rapid','YAMATO_REPAIDSLASH_MOB',3,1),('mob_drive','YAMATO_DRIVE_MOB',2,-1),('judgement_cut_end','DMC5_V_JC',1,1)]+[('step_'+x.lower(),'YAMATO_STEP_'+x,1,0) for x in ['F','B','L','R','D','U']]+[('phantom_forward','BIPED_PHANTOM_ASCENT_FORWARD',1,-1),('phantom_backward','BIPED_PHANTOM_ASCENT_BACKWARD',1,-1)]:
 s+='        moves.put(%s, new Move(%s, %s, %d, %d, 1F, %sF, List.of()));\n'%(J(id),J(id),J(anim),phase,ground, .05 if id in ['quick_cut','perfect_cut','charged_cut'] else .1 if id=='judgement_cut_end' else 0)
s+='        MOVES = Collections.unmodifiableMap(moves);\n        Map<String, List<String>> groups = new HashMap<>();\n'
for id,v in d['groups'].items():s+='        groups.put(%s, List.of(%s));\n'%(J(id),', '.join(map(J,v)))
s+='        GROUPS = Map.copyOf(groups);\n        Map<String, Map<String, String>> links = new HashMap<>();\n'
for id,v in d['links'].items():s+='        links.put(%s, Map.of(%s));\n'%(J(id),', '.join(J(k)+', '+J(vv) for k,vv in v.items()))
s+='''        LINKS = Map.copyOf(links);
    }
    public static List<Move> choices(String node, String key, int phase, boolean onGround) {
        String destination = LINKS.getOrDefault(node, Map.of()).get(key);
        return destination == null ? List.of() : group(destination, phase, onGround);
    }
    public static List<Move> group(String id, int phase, boolean onGround) {
        return GROUPS.getOrDefault(id, List.of(id)).stream().map(MOVES::get)
            .filter(Objects::nonNull).filter(m -> m.canStart(phase, onGround)).toList();
    }
    public static Move get(String id) { return Objects.requireNonNull(MOVES.get(id), id); }
    public static String cutRelease(int ticks) {
        return ticks <= 7 ? "quick_cut" : ticks <= 13 ? "perfect_cut" : "charged_cut";
    }
    public static boolean crossed(float before, float now, float time) {
        return before < time && now >= time;
    }
    private YamatoRepertoire() {}
}
'''
out.write_text(s)
# Explicit compile-time accessor binding: no reflection or substituted clips.
import re
anims=sorted(set(re.findall(r'new Move\("[^"]+", "([^"]+)"',s)))
a='''package com.voidjam.wmc.port.vergil;

import com.hm.efn.gameasset.animations.EFNYamatoAnimations;
import com.hm.efn.gameasset.animations.EFNDodgeAnimations;
import com.hm.efn.gameasset.EFNAnimations;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.animation.AnimationManager.AnimationAccessor;
import yesman.epicfight.api.animation.types.StaticAnimation;

final class YamatoNativeAnimations {
    static AnimationAccessor<? extends StaticAnimation> resolve(YamatoRepertoire.Move move) {
        return switch (move.animation()) {
'''
for anim in anims:
 cls='Animations' if anim.startswith('BIPED_PHANTOM_ASCENT_') else 'EFNDodgeAnimations' if anim.startswith('YAMATO_STEP_') else 'EFNAnimations' if anim=='DMC5_V_JC' else 'EFNYamatoAnimations'
 a+='            case "%s" -> %s.%s;\n'%(anim,cls,anim)
a+='''            default -> throw new IllegalArgumentException("Unknown Nightfall Yamato animation: " + move.animation());
        };
    }
    private YamatoNativeAnimations() {}
}
'''
(out.parent/'YamatoNativeAnimations.java').write_text(a)
print(len(nodes),'nodes;',len(anims),'native action accessors')
