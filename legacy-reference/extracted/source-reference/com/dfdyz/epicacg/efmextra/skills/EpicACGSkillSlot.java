/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  yesman.epicfight.skill.SkillCategory
 *  yesman.epicfight.skill.SkillSlot
 */
package com.dfdyz.epicacg.efmextra.skills;

import com.dfdyz.epicacg.efmextra.skills.EpicACGSkillCategories;
import yesman.epicfight.skill.SkillCategory;
import yesman.epicfight.skill.SkillSlot;

public enum EpicACGSkillSlot implements SkillSlot
{
    SKILL_SELECTOR(EpicACGSkillCategories.MutiSpecialAttack),
    SAO_SINGLE_SWORD(EpicACGSkillCategories.SAO_SINGLE_SWORD);

    SkillCategory category;
    int id;

    private EpicACGSkillSlot(SkillCategory category) {
        this.category = category;
        this.id = SkillSlot.ENUM_MANAGER.assign((Object)this);
    }

    public SkillCategory category() {
        return this.category;
    }

    public int universalOrdinal() {
        return this.id;
    }
}

