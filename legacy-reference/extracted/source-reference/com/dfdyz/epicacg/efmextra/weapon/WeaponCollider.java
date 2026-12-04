/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  yesman.epicfight.api.collider.Collider
 *  yesman.epicfight.api.collider.MultiOBBCollider
 *  yesman.epicfight.api.collider.OBBCollider
 */
package com.dfdyz.epicacg.efmextra.weapon;

import yesman.epicfight.api.collider.Collider;
import yesman.epicfight.api.collider.MultiOBBCollider;
import yesman.epicfight.api.collider.OBBCollider;

public class WeaponCollider {
    public static final Collider SAO_SWORD = new MultiOBBCollider(6, 0.6, 1.0, 1.4, 0.0, 0.0, -0.8);
    public static final Collider SAO_SWORD_HUGE_L = new MultiOBBCollider(3, 1.0, 1.0, 1.8, 0.7, 0.0, -0.2);
    public static final Collider SAO_SWORD_HUGE_R = new MultiOBBCollider(6, 1.0, 1.0, 1.8, -0.7, 0.0, -0.2);
    public static final Collider SAO_SWORD_DASH = new MultiOBBCollider(3, 1.56, 1.1, 1.8, 0.0, 0.8, -0.732);
    public static final Collider SAO_RAPIER_DASH = new MultiOBBCollider(8, 1.56, 1.1, 2.5, 0.0, 0.7, -1.2);
    public static final Collider SAO_RAPIER_SCAN = new MultiOBBCollider(2, 2.5, 1.65, 10.0, 0.0, 0.9, -8.5);
    public static final Collider GenShin_Bow_scan = new MultiOBBCollider(2, 6.0, 4.0, 10.0, 0.0, 1.0, -10.5);
    public static final Collider GenShin_Bow_FallAttack = new MultiOBBCollider(2, 3.0, 1.0, 3.0, 0.0, 0.3, 0.0);
    public static final Collider SAO_SWORD_DUAL_AUTO10 = new MultiOBBCollider(3, 1.1, 1.1, 1.8, 0.0, 0.8, -0.732);
    public static final Collider SAO_RAPIER_DASH_SHORT = new MultiOBBCollider(3, 0.6, 0.8, 1.4, 0.0, 0.9, -0.98);
    public static final Collider SAO_SWORD_AIR = new MultiOBBCollider(6, 1.75, 1.2, 1.8, 0.0, 1.6, -0.7);
    public static final Collider SR_BBb_Normal = new MultiOBBCollider(3, 0.6, 1.0, 1.4, 0.0, 0.0, -0.8);
    public static final Collider DMC_JC = new OBBCollider(9.0, 3.5, 9.0, 0.0, 3.0, 0.0);
}

