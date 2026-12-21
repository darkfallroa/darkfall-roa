// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$VisibilityTypes {
    VISIBILITY_PUBLIC,
    VISIBILITY_CLAN,
    VISIBILITY_PARTY,
    VISIBILITY_PRIVATE;


    public static SFSkillConstants$VisibilityTypes getVisibilityType(String string) {
        if (string == null) {
            dkh.c(5, "VisibilityTypes", "getVisibilityType() VisibilityName is null.");
            return null;
        }
        SFSkillConstants$VisibilityTypes[] sFSkillConstants$VisibilityTypesArray = SFSkillConstants$VisibilityTypes.values();
        int n2 = sFSkillConstants$VisibilityTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$VisibilityTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$VisibilityTypesArray[i2];
        }
        dkh.c(5, "VisibilityTypes", "getVisibilityType() VisibilityName '" + string + "' is invalid.");
        return null;
    }
}

