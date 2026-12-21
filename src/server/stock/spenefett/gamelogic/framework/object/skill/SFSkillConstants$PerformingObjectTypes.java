// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$PerformingObjectTypes {
    PERFORMING_OBJECT_GET_UNSTUCK,
    PERFORMING_OBJECT_MOVEMENT_CHECKING,
    PERFORMING_OBJECT_MOVEMENT_XPGAIN,
    PERFORMING_OBJECT_PROGRESSBAR,
    PERFORMING_OBJECT_RESTING,
    PERFORMING_OBJECT_TELEPORTATION,
    PERFORMING_OBJECT_XPGAIN_AFTER_COMPLETION,
    PERFORMING_OBJECT_XPGAIN_TIMED;


    public static SFSkillConstants$PerformingObjectTypes getPerformingObjectType(String string) {
        if (string == null) {
            dkh.c(5, "PerformingObjectTypes", "getPerformingObjectType() PerformingObjectName is null.");
            return null;
        }
        SFSkillConstants$PerformingObjectTypes[] sFSkillConstants$PerformingObjectTypesArray = SFSkillConstants$PerformingObjectTypes.values();
        int n2 = sFSkillConstants$PerformingObjectTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$PerformingObjectTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$PerformingObjectTypesArray[i2];
        }
        dkh.c(5, "PerformingObjectTypes", "getPerformingObjectType() PerformingObjectName '" + string + "' is invalid.");
        return null;
    }
}

