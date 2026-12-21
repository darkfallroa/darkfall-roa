// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

public enum SFSkillConstants$SynchronizedObjectTypes {
    SYNCHRONIZED_ANIMATION_DYNAMIC,
    SYNCHRONIZED_ANIMATION_SIMPLE,
    SYNCHRONIZED_SPECIALEFFECT,
    SYNCHRONIZED_STATECHANGE;


    public static SFSkillConstants$SynchronizedObjectTypes getSynchronizedObjectType(String string) {
        if (string == null) {
            dkh.c(5, "SynchronizedObjectTypes", "getSynchronizedObjectType() SynchronizedObjectName is null.");
            return null;
        }
        SFSkillConstants$SynchronizedObjectTypes[] sFSkillConstants$SynchronizedObjectTypesArray = SFSkillConstants$SynchronizedObjectTypes.values();
        int n2 = sFSkillConstants$SynchronizedObjectTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFSkillConstants$SynchronizedObjectTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFSkillConstants$SynchronizedObjectTypesArray[i2];
        }
        dkh.c(5, "SynchronizedObjectTypes", "getSynchronizedObjectType() SynchronizedObjectName '" + string + "' is invalid.");
        return null;
    }
}

