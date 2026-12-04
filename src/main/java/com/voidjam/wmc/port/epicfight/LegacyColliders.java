package com.voidjam.wmc.port.epicfight;

import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.collider.OBBCollider;

/** Numeric definitions from Weapons of Miracles 18.1.7.38, without rescaling. */
public final class LegacyColliders {
    private LegacyColliders() {}
    public static final Collider AGONY_AIRSLASH = new MultiOBBCollider(4, 0.55, 0.55, 1.6, 0.0, 0.0, -0.8);
    public static final Collider PLUNDER_PERDITION = new OBBCollider(8.0, 4.0, 8.0, 0.0, 0.0, 0.0);
    public static final Collider RUINE = new MultiOBBCollider(5, 0.4, 0.4, 1.45, 0.0, 0.0, -1.05);
    public static final Collider RUINE_COMET = new MultiOBBCollider(4, 0.6, 0.6, 1.35, 0.0, 0.0, -0.95);
    public static final Collider RUINE_REDEMPTION = new OBBCollider(1.5, 1.5, 1.5, 0.0, 0.0, 0.0);
    public static final Collider SHOULDER_BUMP = new OBBCollider(0.8, 0.8, 1.6, 0.0, 1.2, -0.6);
    public static final Collider TORMENT_BERSERK_AIRSLAM = new OBBCollider((double)2.1f, (double)2.1f, (double)2.1f, 0.0, (double)2.1f, (double)-2.1f);
    public static final Collider TORMENT_BERSERK_DASHSLAM = new OBBCollider((double)1.8f, (double)1.6f, (double)1.8f, 0.0, (double)1.6f, (double)-1.8f);
    public static final Collider PUNCH = new MultiOBBCollider(4, 0.4, 0.6, 0.4, 0.0, 0.0, 0.0);
    public static final Collider ENDER_DASH = new OBBCollider(1.5, 1.5, 1.5, 0.0, 1.0, -1.0);
    public static final Collider ENDER_LASER = new MultiOBBCollider(4, 0.3, 20.0, 0.3, 0.0, -20.2, 0.0);
    public static final Collider ENDER_SHOOT = new MultiOBBCollider(4, 0.3, 3.0, 0.3, 0.0, -3.1, 0.0);
    public static final Collider ENDER_BULLET_WIDE = new OBBCollider(7.5, 1.5, 5.0, 0.0, 0.75, -5.0);
    public static final Collider ENDER_PISTOLERO = new OBBCollider(2.5, 2.0, 2.5, 0.0, -1.5, 0.0);
    public static final Collider SOLAR_HORNO = new OBBCollider(3.5, 1.0, 3.5, 0.0, 0.0, 0.0);
    public static final Collider SOLAR_CHISPEAR = new MultiOBBCollider(4, (double)0.8f, (double)1.2f, 2.0, 0.0, 0.0, (double)-1.2f);
}
