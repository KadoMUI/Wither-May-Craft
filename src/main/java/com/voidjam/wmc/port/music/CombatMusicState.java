package com.voidjam.wmc.port.music;

import java.util.function.IntUnaryOperator;

/** One random selection per combat encounter, retained through priority overrides. */
public final class CombatMusicState {
    private static final String[] GENERAL = {
        "taste_the_blood_evolved", "taste_the_blood", "subhuman", "crimson_cloud"
    };
    private String selected;
    public String update(boolean combat, boolean vergil, boolean devilTrigger, IntUnaryOperator random) {
        return update(combat, vergil, false, devilTrigger, random);
    }
    public String update(boolean combat, boolean vergil, boolean dante, boolean devilTrigger, IntUnaryOperator random) {
        return update(combat, vergil, dante, false, false, false, devilTrigger, random);
    }
    public String update(boolean combat, boolean vergil, boolean dante, boolean trish,
            boolean lady, boolean nero, boolean devilTrigger, IntUnaryOperator random) {
        if (!combat) selected = null;
        else if (selected == null) selected = GENERAL[random.applyAsInt(GENERAL.length)];
        if (devilTrigger) return "devil_trigger";
        if (vergil && combat) return "bury_the_light";
        if (dante && combat) return "subhuman";
        if (trish && combat) return "crimson_cloud";
        if (lady && combat) return "taste_the_blood";
        if (nero && combat) return "devil_trigger";
        return selected;
    }
    public void reset() { selected = null; }
}
