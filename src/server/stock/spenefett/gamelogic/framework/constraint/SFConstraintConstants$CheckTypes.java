// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public enum SFConstraintConstants$CheckTypes {
    CHECK_INITIAL,
    CHECK_INITIAL_AND_PERFORMING,
    CHECK_PERFORMING;


    public static SFConstraintConstants$CheckTypes getCheckType(String string) {
        if (string == null) {
            dkh.c(5, "CheckTypes", "getCheckType() CheckName is null.");
            return null;
        }
        SFConstraintConstants$CheckTypes[] sFConstraintConstants$CheckTypesArray = SFConstraintConstants$CheckTypes.values();
        int n2 = sFConstraintConstants$CheckTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFConstraintConstants$CheckTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$CheckTypesArray[i2];
        }
        dkh.c(5, "CheckTypes", "getCheckType() CheckName '" + string + "' is invalid.");
        return null;
    }
}

