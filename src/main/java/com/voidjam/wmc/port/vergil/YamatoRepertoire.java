package com.voidjam.wmc.port.vergil;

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
        moves.put("Judgement_Cut", new Move("Judgement_Cut", "YAMATO_JUDEMENCUT_ALL", 1, 0, 1F, 0F, List.of()));
        moves.put("Flare_Rise", new Move("Flare_Rise", "YAMATO_FLARECUT_RISING", 1, 0, 0.9F, 0F, List.of(new Event("summonHeavyRainLite", 0.15F, 0F, ""))));
        moves.put("Flare_Rise_Rapid", new Move("Flare_Rise_Rapid", "YAMATO_FLARECUT_RISING", 1, 1, 0.9F, -0.05F, List.of(new Event("timeConsumeStamina", 0.2F, 2.0F, ""))));
        moves.put("Volcano_hold", new Move("Volcano_hold", "YAMATO_VOLCANOL_CHARGE", 1, 0, 2.5F, 0F, List.of(new Event("summonBlastSwordMid", 0.1F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.45F, 0F, "Judgement_Cut"))));
        moves.put("Volcano_hold_Rapid", new Move("Volcano_hold_Rapid", "YAMATO_VOLCANOL_CHARGE", 1, 0, 1.5F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.45F, 0F, "Judgement_Cut"))));
        moves.put("Orbit_Ex", new Move("Orbit_Ex", "YAMATO_ORBIT_2", 1, -1, 1.0F, 0F, List.of(new Event("summonHeavyRainLite", 0.1F, 0F, ""))));
        moves.put("v2", new Move("v2", "YAMATO_AERIALRAVE_AUTO1", 1, -1, 0.65F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.5F, 0F, "Judgement_Cut"))));
        moves.put("v3", new Move("v3", "YAMATO_AERIALRAVE_AUTO2", 1, 0, 0.8F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.5F, 0F, "Judgement_Cut"))));
        moves.put("v4", new Move("v4", "YAMATO_AERIALRAVE_AUTO3", 1, 0, 1.0F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, -3.0F, ""), new Event("summonBlastSwordMid", 0.15F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Judgement_Cut"))));
        moves.put("v5", new Move("v5", "YAMATO_NORMAL_AUTO1", 1, 1, 0.5F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.6F, 0F, "Judgement_Cut"))));
        moves.put("v6", new Move("v6", "YAMATO_NORMAL_AUTO2", 1, 1, 0.5F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.6F, 0F, "Judgement_Cut"))));
        moves.put("v7", new Move("v7", "YAMATO_NORMAL_AUTO3", 1, 1, 1.2F, 0F, List.of(new Event("summonBlastSwordMid", 0.05F, 0F, ""), new Event("timeConsumeStamina", 0.2F, -3.0F, ""), new Event("TimeSimulationComboNodeEvent", 0.6F, 0F, "Judgement_Cut"))));
        moves.put("v8", new Move("v8", "YAMATO_EXTEND_AUTO3", 1, 1, 0.85F, 0F, List.of(new Event("summonHeavyRainLite", 0.15F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Judgement_Cut"))));
        moves.put("v9", new Move("v9", "YAMATO_EXTEND_AUTO4", 1, 1, 1.0F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.85F, 0F, "Judgement_Cut"))));
        moves.put("v10", new Move("v10", "YAMATO_EXTEND_AUTO5", 1, 1, 1.5F, 0F, List.of(new Event("summonBlastSwordMid", 0.15F, 0F, ""), new Event("timeConsumeStamina", 0.2F, -3.0F, ""), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Judgement_Cut"))));
        moves.put("v11", new Move("v11", "YAMATO_DIVORCE_AUTO1", 2, 1, 2.0F, 0F, List.of(new Event("summonBlastSwordLite", 0.2F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Judgement_Cut"))));
        moves.put("v12", new Move("v12", "YAMATO_DIVORCE_AUTO2", 2, 1, 2.5F, 0F, List.of(new Event("summonHeavyRainLite", 0.15F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"))));
        moves.put("v13", new Move("v13", "YAMATO_DIVORCE_AUTO3", 2, 1, 3.0F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, -3.0F, ""), new Event("summonDamoclesSword", 0.15F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"))));
        moves.put("v14", new Move("v14", "YAMATO_VOLCANOL", 2, 0, 1.5F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, 3.0F, ""), new Event("summonHeavyRainLite", 0.15F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Volcano_hold"))));
        moves.put("v15", new Move("v15", "YAMATO_HELMBREAKER", 1, -1, 0.8F, 0F, List.of(new Event("summonHeavyRainLite", 0.1F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.5F, 0F, "Judgement_Cut"))));
        moves.put("v16", new Move("v16", "YAMATO_KILLERBEE", 2, -1, 1.2F, 0F, List.of(new Event("summonBlastSwordLite", 0.05F, 0F, ""))));
        moves.put("v17", new Move("v17", "YAMATO_ORBIT_1", 3, -1, 0.7F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, 2.0F, ""), new Event("TimeSimulationComboNodeEvent", 0.55F, 0F, "Orbit_Ex"))));
        moves.put("v18", new Move("v18", "YAMATO_DRIVE", 2, -1, 1.0F, 0F, List.of(new Event("summonHeavyRainLite", 0.1F, 0F, ""))));
        moves.put("v19", new Move("v19", "YAMATO_STOMP", 2, 0, 1.0F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, -2.0F, ""), new Event("TimeSimulationComboNodeEvent", 0.6F, 0F, "Judgement_Cut"))));
        moves.put("v20", new Move("v20", "YAMATO_AIRFLUSH", 3, -1, 0.3F, 0F, List.of()));
        moves.put("v21", new Move("v21", "YAMATO_FLARECUT", 3, 1, 0.8F, 0F, List.of(new Event("summonHeavyRainLite", 0.25F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.23F, 0F, "Flare_Rise"), new Event("TimeSimulationComboNodeEvent", 1.1F, 0F, "Judgement_Cut"))));
        moves.put("v22", new Move("v22", "YAMATO_FLARECUT", 1, 1, 0.9F, 0F, List.of(new Event("TimeSimulationComboNodeEvent", 0.29F, 0F, "Flare_Rise"), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"))));
        moves.put("v23", new Move("v23", "YAMATO_FLARECUT", 1, 1, 0.9F, -0.15F, List.of(new Event("summonHeavyRainLite", 0.35F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.29F, 0F, "Flare_Rise"), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"))));
        moves.put("v24", new Move("v24", "YAMATO_VOLCANOL", 1, 0, 1.0F, 0F, List.of(new Event("timeConsumeStamina", 0.2F, 3.0F, ""), new Event("TimeSimulationComboNodeEvent", 1.0F, 0F, "Judgement_Cut"), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Volcano_hold_Rapid"))));
        moves.put("v25", new Move("v25", "YAMATO_UPPERSLASH", 1, 1, 1F, 0F, List.of(new Event("summonBlastSwordLite", 0.1F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.35F, 0F, "Judgement_Cut"))));
        moves.put("v26", new Move("v26", "YAMATO_UPPERSLASH_HOLD", 1, 1, 1F, 0F, List.of(new Event("summonBlastSwordLite", 0.1F, 0F, ""))));
        moves.put("v27", new Move("v27", "YAMATO_UPPERSLASH", 1, 0, 1F, 0F, List.of()));
        moves.put("v28", new Move("v28", "YAMATO_DIVORCE_AUTO1", 2, 0, 1.3F, 0F, List.of(new Event("summonBlastSwordLite", 0.2F, 0F, ""), new Event("TimeSimulationComboNodeEvent", 0.7F, 0F, "Judgement_Cut"))));
        moves.put("v29", new Move("v29", "YAMATO_REPAIDSLASH", 3, 0, 1F, 0F, List.of(new Event("applyEffectAtTime", 0.0F, 30.0F, ""), new Event("summonHeavyRainLite", 0.15F, 0F, ""), new Event("TimePeriodSimulationComboNodeEvent", 0.2F, 0.6F, "RepaidSlashCombo"), new Event("TimeSimulationComboNodeEvent", 1.1F, 0F, "Judgement_Cut"))));
        moves.put("v30", new Move("v30", "YAMATO_REPAIDSLASH", 3, 0, 1F, -0.15F, List.of(new Event("timeConsumeStamina", 0.2F, 2.0F, ""), new Event("applyEffectAtTime", 0.0F, 30.0F, ""), new Event("TimePeriodSimulationComboNodeEvent", 0.2F, 0.6F, "RepaidSlashCombo_Re"), new Event("TimeSimulationComboNodeEvent", 1.1F, 0F, "Judgement_Cut"))));
        moves.put("quick_cut", new Move("quick_cut", "YAMATO_JUDEMENCUT", 1, 0, 1F, 0.05F, List.of()));
        moves.put("perfect_cut", new Move("perfect_cut", "YAMATO_JUDEMENCUT_JUST", 1, 0, 1F, 0.05F, List.of()));
        moves.put("charged_cut", new Move("charged_cut", "YAMATO_JUDEMENCUT_CHARGE", 1, 0, 1F, 0.05F, List.of()));
        moves.put("volcano_full", new Move("volcano_full", "YAMATO_VOLCANOL_ALL", 2, 1, 1F, 0F, List.of()));
        moves.put("flare_rapid", new Move("flare_rapid", "YAMATO_FLARECUT_REPAID", 3, 1, 1F, 0F, List.of()));
        moves.put("killerbee_hit", new Move("killerbee_hit", "YAMATO_KILLERBEE_HIT", 1, 0, 1F, 0F, List.of()));
        moves.put("mob_cut", new Move("mob_cut", "YAMATO_JUDEMENCUT_JUST_MOB", 1, 0, 1F, 0F, List.of()));
        moves.put("mob_rapid", new Move("mob_rapid", "YAMATO_REPAIDSLASH_MOB", 3, 1, 1F, 0F, List.of()));
        moves.put("mob_drive", new Move("mob_drive", "YAMATO_DRIVE_MOB", 2, -1, 1F, 0F, List.of()));
        moves.put("judgement_cut_end", new Move("judgement_cut_end", "DMC5_V_JC", 1, 1, 1F, 0.1F, List.of()));
        moves.put("step_f", new Move("step_f", "YAMATO_STEP_F", 1, 0, 1F, 0F, List.of()));
        moves.put("step_b", new Move("step_b", "YAMATO_STEP_B", 1, 0, 1F, 0F, List.of()));
        moves.put("step_l", new Move("step_l", "YAMATO_STEP_L", 1, 0, 1F, 0F, List.of()));
        moves.put("step_r", new Move("step_r", "YAMATO_STEP_R", 1, 0, 1F, 0F, List.of()));
        moves.put("step_d", new Move("step_d", "YAMATO_STEP_D", 1, 0, 1F, 0F, List.of()));
        moves.put("step_u", new Move("step_u", "YAMATO_STEP_U", 1, 0, 1F, 0F, List.of()));
        moves.put("phantom_forward", new Move("phantom_forward", "BIPED_PHANTOM_ASCENT_FORWARD", 1, -1, 1F, 0F, List.of()));
        moves.put("phantom_backward", new Move("phantom_backward", "BIPED_PHANTOM_ASCENT_BACKWARD", 1, -1, 1F, 0F, List.of()));
        MOVES = Collections.unmodifiableMap(moves);
        Map<String, List<String>> groups = new HashMap<>();
        groups.put("Yamato_root", List.of());
        groups.put("RepaidSlashCombo", List.of("Judgement_Cut", "v22", "Flare_Rise_Rapid", "v24", "v27", "v28"));
        groups.put("RepaidSlashCombo_Re", List.of("Judgement_Cut", "v23", "Flare_Rise_Rapid", "v24", "v27", "v28"));
        groups.put("v31", List.of("v2", "v17", "v16", "v11", "v29", "v5", "Judgement_Cut"));
        groups.put("v32", List.of("v30", "v11", "v5", "Judgement_Cut"));
        groups.put("v33", List.of("v17", "v16", "v11", "v29", "v6"));
        groups.put("v34", List.of("v3", "v17", "v16", "v11", "v29"));
        groups.put("v35", List.of("v17", "v16", "v11", "v29", "v7", "v8"));
        groups.put("v36", List.of("v4", "v17", "v16", "v11", "v29"));
        groups.put("v37", List.of("v17", "v16", "v12", "v5", "v29"));
        groups.put("v38", List.of("v17", "v16", "v13", "v5", "v29"));
        groups.put("v39", List.of("v29", "v17", "v16", "v11", "v9"));
        groups.put("v40", List.of("v29", "v17", "v16", "v11", "v10"));
        groups.put("v41", List.of("v21", "v25", "v26", "v18", "v20", "v15", "v14"));
        groups.put("v42", List.of("v21", "v25", "v26", "v18", "v19", "v20", "v15", "v14"));
        GROUPS = Map.copyOf(groups);
        Map<String, Map<String, String>> links = new HashMap<>();
        links.put("Yamato_root", Map.of("key1", "v31", "key3", "v41", "key1_3", "v41"));
        links.put("v2", Map.of("key1", "v34", "key3", "v41", "key1_3", "v41"));
        links.put("v3", Map.of("key1", "v36", "key3", "v41", "key1_3", "v41"));
        links.put("v4", Map.of("key1", "v31", "key3", "v41", "key1_3", "v15"));
        links.put("v17", Map.of("key1", "v31", "key3", "v41", "key1_3", "v41"));
        links.put("Orbit_Ex", Map.of("key1", "v31", "key3", "v41", "key1_3", "v41"));
        links.put("v16", Map.of("key1", "v31", "key3", "v41", "key1_3", "v41"));
        links.put("v11", Map.of("key1", "v37", "key3", "v41", "key1_3", "v41"));
        links.put("v28", Map.of("key1", "v37", "key3", "v41", "key1_3", "v41"));
        links.put("v12", Map.of("key1", "v38", "key3", "v41", "key1_3", "v41"));
        links.put("v13", Map.of("key1", "v31", "key3", "v41"));
        links.put("v18", Map.of("key1", "v31", "key3", "v42"));
        links.put("v19", Map.of("key1", "v39", "key3", "v41"));
        links.put("v15", Map.of("key1", "v39", "key3", "v41"));
        links.put("v20", Map.of("key1", "v33", "key3", "v41"));
        links.put("v29", Map.of("key1", "v32", "key3", "v41"));
        links.put("v30", Map.of("key1", "v32", "key3", "v41"));
        links.put("v21", Map.of("key1", "v31", "key3", "v41"));
        links.put("v22", Map.of("key1", "v31", "key3", "v41"));
        links.put("v23", Map.of("key1", "v31", "key3", "v41"));
        links.put("Flare_Rise_Rapid", Map.of("key1", "v31", "key3", "v41"));
        links.put("Flare_Rise", Map.of("key1", "v31", "key3", "v41"));
        links.put("v25", Map.of("key1", "v31", "key3", "v41"));
        links.put("v27", Map.of("key1", "v31", "key3", "v41"));
        links.put("v26", Map.of("key1", "v31", "key3", "v41"));
        links.put("Judgement_Cut", Map.of("key1", "v31", "key3", "v41"));
        links.put("v14", Map.of("key1", "v39", "key3", "v41"));
        links.put("Volcano_hold", Map.of("key1", "v39", "key3", "v41"));
        links.put("v24", Map.of("key1", "v39", "key3", "v41"));
        links.put("Volcano_hold_Rapid", Map.of("key1", "v39", "key3", "v41"));
        links.put("v5", Map.of("key1", "v33", "key3", "v41"));
        links.put("v7", Map.of("key1_3", "v41", "key1", "v31", "key3", "v41"));
        links.put("v6", Map.of("key1", "v35", "key3", "v41"));
        links.put("v8", Map.of("key1", "v39", "key3", "v41", "key1_3", "v41"));
        links.put("v9", Map.of("key1", "v40", "key3", "v41", "key1_3", "v41"));
        links.put("v10", Map.of("key1", "v31", "key3", "v41", "key1_3", "v41"));
        LINKS = Map.copyOf(links);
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
