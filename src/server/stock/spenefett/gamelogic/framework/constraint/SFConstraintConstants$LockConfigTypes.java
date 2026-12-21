// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public enum SFConstraintConstants$LockConfigTypes {
    DO_NOT_LOCK_ITEMS,
    LOCK_ITEMS,
    LOCK_ITEMS_FOR_CONSUME;


    public static SFConstraintConstants$LockConfigTypes getLockConfigType(String string) {
        if (string == null) {
            dkh.c(5, "LockConfigTypes", "getLockConfigType() LockConfigName is null.");
            return null;
        }
        SFConstraintConstants$LockConfigTypes[] sFConstraintConstants$LockConfigTypesArray = SFConstraintConstants$LockConfigTypes.values();
        int n2 = sFConstraintConstants$LockConfigTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFConstraintConstants$LockConfigTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$LockConfigTypesArray[i2];
        }
        dkh.c(5, "LockConfigTypes", "getLockConfigType() LockConfigName '" + string + "' is invalid.");
        return null;
    }
}

