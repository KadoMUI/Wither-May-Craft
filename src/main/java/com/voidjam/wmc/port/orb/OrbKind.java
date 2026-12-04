package com.voidjam.wmc.port.orb;

import java.util.Locale;

public enum OrbKind {
    RED, GREEN, WHITE, BLUE, PURPLE, GOLD;

    public String id() { return name().toLowerCase(Locale.ROOT) + "_orb"; }
}
