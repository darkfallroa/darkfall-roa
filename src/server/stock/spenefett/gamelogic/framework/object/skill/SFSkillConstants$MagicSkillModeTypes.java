// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFSkillConstants$MagicSkillModeTypes {
    MODE_NONE,
    MODE_BUFF,
    MODE_DEBUFF,
    MODE_HEALING,
    MODE_OFFENSIVE;

    public static List Values;

    public static SFSkillConstants$MagicSkillModeTypes getModeType(String string) {
        if (string == null) {
            dkh.c(5, "MagicSkillModeTypes", "getModeType() ModeName is null.");
            return null;
        }
        int n2 = Values.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!((SFSkillConstants$MagicSkillModeTypes)((Object)Values.get(i2))).name().equalsIgnoreCase(string)) continue;
            return (SFSkillConstants$MagicSkillModeTypes)((Object)Values.get(i2));
        }
        dkh.c(5, "MagicSkillModeTypes", "getModeType() ModeName '" + string + "' is invalid.");
        return null;
    }

    public static SFSkillConstants$MagicSkillModeTypes getMagicSkillModeTypeFromSkillType(int n2) {
        big big2 = (big)arc.Cg().pi(n2);
        if (big2 == null) {
            dkh.c(5, "MagicSkillModeTypes", "getMagicSkillModeTypeFromSkillType() Invalid skilltype provided: " + n2);
            return MODE_NONE;
        }
        return big2.Ns();
    }

    static {
        Values = Collections.unmodifiableList(Arrays.asList(SFSkillConstants$MagicSkillModeTypes.class.getEnumConstants()));
    }
}

