/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  yesman.epicfight.skill.SkillCategory
 */
package com.dfdyz.epicacg.efmextra.skills;

import yesman.epicfight.skill.SkillCategory;

public enum EpicACGSkillCategories implements SkillCategory
{
    SAO_SINGLE_SWORD(true, true, true),
    GEN_SHIN_IMPACT_BOW(true, true, true),
    MutiSpecialAttack(true, true, false);

    boolean shouldSaved;
    boolean shouldSyncronized;
    boolean learnable;
    int id;

    private EpicACGSkillCategories(boolean shouldSave, boolean shouldSyncronized, boolean learnable) {
        this.shouldSaved = shouldSave;
        this.shouldSyncronized = shouldSyncronized;
        this.learnable = learnable;
        this.id = ENUM_MANAGER.assign((Object)this);
    }

    public boolean shouldSave() {
        return this.shouldSaved;
    }

    public boolean shouldSynchronize() {
        return this.shouldSyncronized;
    }

    public boolean learnable() {
        return this.learnable;
    }

    public int universalOrdinal() {
        return this.id;
    }
}

