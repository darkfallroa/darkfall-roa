// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public enum SFConstraintConstants$ModificationTypes {
    DECREASE,
    INCREASE,
    WITHIN_RANGE;


    public static SFConstraintConstants$ModificationTypes getModificationType(String string) {
        if (string == null) {
            dkh.c(5, "ModificationTypes", "getModificationType() ModificationName is null.");
            return null;
        }
        SFConstraintConstants$ModificationTypes[] sFConstraintConstants$ModificationTypesArray = SFConstraintConstants$ModificationTypes.values();
        int n2 = sFConstraintConstants$ModificationTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFConstraintConstants$ModificationTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$ModificationTypesArray[i2];
        }
        dkh.c(5, "ModificationTypes", "getModificationType() ModificationName '" + string + "' is invalid.");
        return null;
    }
}

