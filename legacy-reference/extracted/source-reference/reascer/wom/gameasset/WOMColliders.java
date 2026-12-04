/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  yesman.epicfight.api.collider.Collider
 *  yesman.epicfight.api.collider.MultiOBBCollider
 *  yesman.epicfight.api.collider.OBBCollider
 */
package reascer.wom.gameasset;

import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.collider.OBBCollider;

public class WOMColliders {
    public static final Collider NONE = new MultiOBBCollider(1, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    public static final Collider STAFF = new MultiOBBCollider(4, 0.5, 0.5, 1.9, 0.0, 0.0, 0.0);
    public static final Collider STAFF_EXTENTION = new MultiOBBCollider(4, 0.5, 0.5, 2.5, 0.0, 0.0, 0.0);
    public static final Collider STAFF_CHARYBDIS = new MultiOBBCollider(4, 0.6, 0.6, 2.3, 0.0, 0.0, 0.0);
    public static final Collider GREATSWORD = new MultiOBBCollider(3, 0.2, 0.8, 1.0, 0.0, 0.0, -1.2);
    public static final Collider AGONY = new MultiOBBCollider(5, 0.45, 0.45, 1.4, 0.0, 0.0, -1.0);
    public static final Collider AGONY_AIRSLASH = new MultiOBBCollider(4, 0.55, 0.55, 1.6, 0.0, 0.0, -0.8);
    public static final Collider AGONY_PLUNGE = new OBBCollider(5.0, 2.0, 5.0, 0.0, 0.0, 0.0);
    public static final Collider PLUNDER_PERDITION = new OBBCollider(8.0, 4.0, 8.0, 0.0, 0.0, 0.0);
    public static final Collider RUINE = new MultiOBBCollider(5, 0.4, 0.4, 1.45, 0.0, 0.0, -1.05);
    public static final Collider RUINE_COMET = new MultiOBBCollider(4, 0.6, 0.6, 1.35, 0.0, 0.0, -0.95);
    public static final Collider RUINE_REDEMPTION = new OBBCollider(1.5, 1.5, 1.5, 0.0, 0.0, 0.0);
    public static final Collider SHOULDER_BUMP = new OBBCollider(0.8, 0.8, 1.6, 0.0, 1.2, -0.6);
    public static final Collider TORMENT = new MultiOBBCollider(3, (double)0.4f, (double)0.6f, (double)1.4f, 0.0, (double)-0.2f, (double)-0.6f);
    public static final Collider TORMENT_AIRSLAM = new OBBCollider((double)1.4f, (double)0.8f, (double)1.4f, 0.0, (double)0.8f, (double)-1.6f);
    public static final Collider TORMENT_BERSERK_AIRSLAM = new OBBCollider((double)2.1f, (double)2.1f, (double)2.1f, 0.0, (double)2.1f, (double)-2.1f);
    public static final Collider TORMENT_BERSERK_DASHSLAM = new OBBCollider((double)1.8f, (double)1.6f, (double)1.8f, 0.0, (double)1.6f, (double)-1.8f);
    public static final Collider KATANA_SHEATHED_AUTO = new OBBCollider(2.0, 1.0, 2.0, 0.0, 1.0, -1.0);
    public static final Collider KATANA_SHEATHED_DASH = new OBBCollider((double)1.6f, (double)0.7f, 2.5, 0.0, 1.0, -0.5);
    public static final Collider KATANA = new MultiOBBCollider(5, 0.2, 0.3, 1.0, 0.0, 0.0, -1.0);
    public static final Collider FATAL_DRAW = new OBBCollider(1.75, 0.7, 1.35, 0.0, 1.0, -1.0);
    public static final Collider FATAL_DRAW_DASH = new OBBCollider(1.0, 1.0, 2.75, 0.0, 1.2, -0.2);
    public static final Collider PUNCH = new MultiOBBCollider(4, 0.4, 0.6, 0.4, 0.0, 0.0, 0.0);
    public static final Collider ENDER_BLASTER_CROSS = new MultiOBBCollider(4, 0.4, 0.4, 0.4, 0.0, 0.0, 0.6);
    public static final Collider KICK = new MultiOBBCollider(4, 0.4, 0.4, 0.4, 0.0, 0.6, 0.0);
    public static final Collider KICK_HUGE = new MultiOBBCollider(4, 0.8, 0.8, 0.8, 0.0, 0.9, 0.0);
    public static final Collider ENDER_DASH = new OBBCollider(1.5, 1.5, 1.5, 0.0, 1.0, -1.0);
    public static final Collider ENDER_TISHNAW = new MultiOBBCollider(4, 1.5, 1.5, 1.5, 0.0, 1.0, 0.0);
    public static final Collider KNEE = new MultiOBBCollider(4, 0.8, 0.8, 0.8, 0.0, 0.6, 0.0);
    public static final Collider ENDER_LASER = new MultiOBBCollider(4, 0.3, 20.0, 0.3, 0.0, -20.2, 0.0);
    public static final Collider ENDER_SHOOT = new MultiOBBCollider(4, 0.3, 3.0, 0.3, 0.0, -3.1, 0.0);
    public static final Collider ENDER_BULLET_DASH = new MultiOBBCollider(4, 1.2, 5.0, 1.2, 0.0, -5.1, 0.0);
    public static final Collider ENDER_BULLET_BACKANDFORTH = new MultiOBBCollider(4, 2.5, 10.0, 2.5, 0.0, 1.0, 0.0);
    public static final Collider ENDER_BULLET_ALl_DIRECTION = new MultiOBBCollider(4, 2.5, 10.0, 10.0, 0.0, 1.0, 0.0);
    public static final Collider ENDER_BULLET_WIDE = new OBBCollider(7.5, 1.5, 5.0, 0.0, 0.75, -5.0);
    public static final Collider ENDER_PISTOLERO = new OBBCollider(2.5, 2.0, 2.5, 0.0, -1.5, 0.0);
    public static final Collider ANTITHEUS = new MultiOBBCollider(3, (double)0.4f, (double)1.2f, 1.0, 0.0, (double)-0.2f, (double)-1.7f);
    public static final Collider ANTITHEUS_AGRESSION = new MultiOBBCollider(3, (double)1.2f, (double)1.6f, (double)1.4f, 0.0, (double)-0.6f, -2.0);
    public static final Collider ANTITHEUS_AGRESSION_REAP = new OBBCollider((double)1.2f, (double)1.6f, (double)1.6f, 0.0, (double)0.8f, (double)-3.4f);
    public static final Collider ANTITHEUS_GUILLOTINE = new OBBCollider(3.5, 1.5, 3.5, 0.0, 0.0, 0.0);
    public static final Collider ANTITHEUS_ASCENDED_PUNCHES = new OBBCollider(1.0, 1.0, (double)1.8f, 0.0, 1.0, (double)-1.15f);
    public static final Collider ANTITHEUS_ASCENDED_BLINK = new OBBCollider(3.5, 1.5, 3.5, 0.0, 0.75, 0.0);
    public static final Collider ANTITHEUS_ASCENDED_DEATHFALL = new OBBCollider(5.0, 3.0, 5.0, 0.0, 0.0, 0.0);
    public static final Collider ANTITHEUS_SHOOT = new MultiOBBCollider(4, 0.5, 1.5, 0.5, 0.0, -1.5, 0.0);
    public static final Collider HERSCHER = new MultiOBBCollider(5, 0.2, 0.3, 0.8, 0.0, 0.0, -0.8);
    public static final Collider HERSCHER_THRUST = new OBBCollider((double)0.6f, (double)0.6f, (double)1.3f, 0.0, (double)0.8f, (double)-1.1f);
    public static final Collider HERSCHER_CHARGE_1 = new MultiOBBCollider(6, 0.2, 0.4, 1.2, 0.0, 0.0, -1.2);
    public static final Collider HERSCHER_CHARGE_2 = new MultiOBBCollider(8, 0.2, 0.6, 1.6, 0.0, 0.0, -1.6);
    public static final Collider HERSCHER_CHARGE_3 = new MultiOBBCollider(10, 0.2, 0.8, 2.0, 0.0, 0.0, -2.0);
    public static final Collider GESETZ = new MultiOBBCollider(5, 0.4, 0.6, 1.0, 0.0, 0.0, 0.4);
    public static final Collider GESETZ_KRUMMEN = new MultiOBBCollider(5, 0.4, 0.6, 1.6, 0.0, 0.0, 0.0);
    public static final Collider GESETZ_INSET_LARGE = new MultiOBBCollider(5, 0.9, 0.6, 1.0, 0.3, 0.0, 0.4);
    public static final Collider MOONLESS = new MultiOBBCollider(4, 0.2, 1.5, 0.4, 0.0, 1.0, 0.2);
    public static final Collider MOONLESS_BYPASS = new MultiOBBCollider(4, 0.2, 1.8, 0.7, 0.0, 1.0, 0.3);
    public static final Collider LUNAR_ECHO = new OBBCollider(6.0, 6.0, 6.0, 0.0, 0.0, -6.0);
    public static final Collider BODY_CLOSE = new OBBCollider(1.5, 1.5, 1.5, 0.0, 0.0, 0.0);
    public static final Collider SOLAR = new MultiOBBCollider(4, (double)0.4f, (double)0.6f, (double)1.8f, 0.0, 0.0, -1.0);
    public static final Collider SOLAR_HORNO = new OBBCollider(3.5, 1.0, 3.5, 0.0, 0.0, 0.0);
    public static final Collider SOLAR_POLVORA = new OBBCollider(1.0, 1.0, (double)2.9f, 0.0, 1.0, (double)-2.35f);
    public static final Collider SOLAR_CHISPEAR = new MultiOBBCollider(4, (double)0.8f, (double)1.2f, 2.0, 0.0, 0.0, (double)-1.2f);
}

