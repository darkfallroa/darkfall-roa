// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$TargetInfoTypes {
    TARGETINFO_DISC,
    TARGETINFO_DYNAMIC,
    TARGETINFO_LINE,
    TARGETINFO_MISSILE,
    TARGETINFO_MOUNT,
    TARGETINFO_SPHERE,
    TARGETINFO_TARGETING_CONSTRAINT,
    TARGETINFO_WHIRLWIND;


    public static SFSkillConstants$TargetInfoTypes getTargetInfoType(String string) {
        if (string == null) {
            dkh.c(5, "TargetInfoTypes", "getTargetInfoType() TargetInfoName is null.");
            return null;
        }
        SFSkillConstants$TargetInfoTypes[] sFSkillConstants$TargetInfoTypesArray = SFSkillConstants$TargetInfoTypes.values();
        int n2 = sFSkillConstants$TargetInfoTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$TargetInfoTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$TargetInfoTypesArray[i2];
        }
        dkh.c(5, "TargetInfoTypes", "getTargetInfoType() TargetInfoName '" + string + "' is invalid.");
        return null;
    }
}

