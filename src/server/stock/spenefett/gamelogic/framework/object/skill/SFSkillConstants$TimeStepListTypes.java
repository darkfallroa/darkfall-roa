// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$TimeStepListTypes {
    TIMESTEPLIST_MELEE,
    TIMESTEPLIST_RANGED,
    TIMESTEPLIST_SPELL;


    public static SFSkillConstants$TimeStepListTypes getTimeStepListType(String string) {
        if (string == null) {
            dkh.c(5, "TimeStepListTypes", "getTimeStepListType() TimeStepListName is null.");
            return null;
        }
        SFSkillConstants$TimeStepListTypes[] sFSkillConstants$TimeStepListTypesArray = SFSkillConstants$TimeStepListTypes.values();
        int n2 = sFSkillConstants$TimeStepListTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$TimeStepListTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TimeStepListTypesArray[i2];
        }
        dkh.c(5, "TimeStepListTypes", "getTimeStepListType() TimeStepListName '" + string + "' is invalid.");
        return null;
    }
}

