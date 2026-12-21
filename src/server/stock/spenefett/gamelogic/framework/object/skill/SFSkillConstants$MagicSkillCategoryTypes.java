// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFSkillConstants$MagicSkillCategoryTypes {
    CATEGORY_UNDEFINED,
    CATEGORY_AREA_OF_EFFECT,
    CATEGORY_AREA_OF_EFFECT_ITSELF,
    CATEGORY_FRONT_MULTIHIT,
    CATEGORY_FRONT_SINGLEHIT,
    CATEGORY_MISSILE_AREA_OF_EFFECT,
    CATEGORY_MISSILE_SINGLEHIT,
    CATEGORY_SELF,
    CATEGORY_SPECIAL;

    public static List Values;

    public static SFSkillConstants$MagicSkillCategoryTypes getCategoryType(String string) {
        if (string == null) {
            dkh.c(5, "MagicSkillCategoryTypes", "getCategoryType() CategoryName is null.");
            return null;
        }
        int n2 = Values.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!((SFSkillConstants$MagicSkillCategoryTypes)((Object)Values.get(i2))).name().equalsIgnoreCase(string)) continue;
            return (SFSkillConstants$MagicSkillCategoryTypes)((Object)Values.get(i2));
        }
        dkh.c(5, "MagicSkillCategoryTypes", "getCategoryType() CategoryName '" + string + "' is invalid.");
        return null;
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFSkillConstants$MagicSkillCategoryTypes.class.getEnumConstants()));
    }
}

