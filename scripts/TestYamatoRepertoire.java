import com.voidjam.wmc.port.vergil.YamatoRepertoire;
import java.util.*;

public final class TestYamatoRepertoire {
    private static void require(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }
    public static void main(String[] args) {
        var neutral = YamatoRepertoire.choices("Yamato_root", "key1", 1, true);
        require(neutral.stream().anyMatch(m -> m.id().equals("v5")), "Neutral basic entry");
        require(neutral.stream().noneMatch(m -> m.phase() > 1), "No early style unlock");
        require(YamatoRepertoire.choices("v6", "key1", 1, true).stream().anyMatch(m -> m.id().equals("v8")), "Extended Neutral branch reachable");
        require(YamatoRepertoire.choices("v11", "key1", 2, true).stream().anyMatch(m -> m.id().equals("v12")), "Demon second hit");
        require(YamatoRepertoire.choices("v12", "key1", 2, true).stream().anyMatch(m -> m.id().equals("v13")), "Demon third hit");
        require(YamatoRepertoire.choices("Yamato_root", "key1", 3, false).stream().anyMatch(m -> m.id().equals("v17")), "Angel aerial entry");
        for (int phase = 1; phase <= 4; ++phase) {
            for (String key : List.of("key1", "key3", "key1_3")) {
                for (boolean grounded : List.of(true, false)) {
                    for (var move : YamatoRepertoire.choices("Yamato_root", key, phase, grounded))
                        require(move.canStart(phase, grounded), "Phase and ground restriction");
                }
            }
        }
        for (int ticks : new int[] {0, 7}) require(YamatoRepertoire.cutRelease(ticks).equals("quick_cut"), "Quick charge boundary");
        for (int ticks : new int[] {8, 13}) require(YamatoRepertoire.cutRelease(ticks).equals("perfect_cut"), "Perfect charge boundary");
        for (int ticks : new int[] {14, 210}) require(YamatoRepertoire.cutRelease(ticks).equals("charged_cut"), "Charged cut boundary");
        require(!YamatoRepertoire.crossed(.2F, .3F, .2F), "Do not fire events twice");
        require(YamatoRepertoire.crossed(-1, 0, 0), "Time zero events run");
        require(YamatoRepertoire.crossed(.1F, .3F, .15F), "Skipped frame still runs crossed event");
        require(!YamatoRepertoire.crossed(.4F, .2F, .3F), "Rewind is not forward event crossing");
        Set<String> visited = new HashSet<>(); Deque<String> pending = new ArrayDeque<>(); pending.add("Yamato_root");
        while (!pending.isEmpty()) {
            String id = pending.remove(); if (!visited.add(id)) continue;
            for (boolean ground : List.of(true, false)) {
                for (String key : List.of("key1", "key3", "key1_3"))
                    YamatoRepertoire.choices(id, key, 4, ground).forEach(m -> pending.add(m.id()));
                var move = YamatoRepertoire.MOVES.get(id);
                if (move != null) for (var event : move.events()) {
                    if (!event.target().isEmpty()) YamatoRepertoire.group(event.target(), 4, ground).forEach(m -> pending.add(m.id()));
                }
            }
        }
        require(visited.stream().filter(YamatoRepertoire.MOVES::containsKey).count() == 35, "Every native combo-node variant is graph reachable");
        require(YamatoRepertoire.get("v8").damage() == .85F, "Extended third-hit damage");
        require(YamatoRepertoire.get("v28").damage() == 1.3F, "Rapid Demon variant retains distinct damage");
        require(YamatoRepertoire.get("v23").convert() == -.15F, "Rapid conversion offset");
        require(YamatoRepertoire.MOVES.size() == 53, "35 graph variants plus 18 releases, specials, mob variants, dodges and Phantom Ascent");
        System.out.println("PASS: 35 native combo variants graph reachable; phase and ground gates; exact damage/offset samples; event crossing; 53 entries.");
    }
}
