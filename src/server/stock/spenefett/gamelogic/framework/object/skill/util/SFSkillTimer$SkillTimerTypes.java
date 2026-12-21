// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

public enum SFSkillTimer$SkillTimerTypes {
    SKILLTIMER,
    SKILLTIMER_ATTACK,
    SKILLTIMER_MULTI_ATTACK,
    SKILLTIMER_RESTART_BLOCKING;


    public static SFSkillTimer$SkillTimerTypes getSkillTimerType(String string) {
        if (string == null) {
            dkh.c(5, "SkillTimerTypes", "getSkillTimerType() SkillTimerName is null.");
            return null;
        }
        SFSkillTimer$SkillTimerTypes[] sFSkillTimer$SkillTimerTypesArray = SFSkillTimer$SkillTimerTypes.values();
        for (int i2 = 0; i2 < sFSkillTimer$SkillTimerTypesArray.length; ++i2) {
            if (!sFSkillTimer$SkillTimerTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillTimer$SkillTimerTypesArray[i2];
        }
        dkh.c(5, "SkillTimerTypes", "getSkillTimerType() SkillTimerName '" + string + "' is invalid.");
        return null;
    }
}

