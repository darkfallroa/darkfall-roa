// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public final class SFConstraintConstants$LockConfigTypes
extends Enum {
    public static final /* enum */ SFConstraintConstants$LockConfigTypes DO_NOT_LOCK_ITEMS = new SFConstraintConstants$LockConfigTypes("DO_NOT_LOCK_ITEMS", 0);
    public static final /* enum */ SFConstraintConstants$LockConfigTypes LOCK_ITEMS = new SFConstraintConstants$LockConfigTypes("LOCK_ITEMS", 1);
    public static final /* enum */ SFConstraintConstants$LockConfigTypes LOCK_ITEMS_FOR_CONSUME = new SFConstraintConstants$LockConfigTypes("LOCK_ITEMS_FOR_CONSUME", 2);
    private static final /* synthetic */ SFConstraintConstants$LockConfigTypes[] hcq;

    public static SFConstraintConstants$LockConfigTypes[] values() {
        return (SFConstraintConstants$LockConfigTypes[])hcq.clone();
    }

    public static SFConstraintConstants$LockConfigTypes valueOf(String string) {
        return Enum.valueOf(SFConstraintConstants$LockConfigTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFConstraintConstants$LockConfigTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFConstraintConstants$LockConfigTypes getLockConfigType(String string) {
        if (string == null) {
            nhv.aav(5, "LockConfigTypes", "getLockConfigType() LockConfigName is null.");
            return null;
        }
        SFConstraintConstants$LockConfigTypes[] sFConstraintConstants$LockConfigTypesArray = SFConstraintConstants$LockConfigTypes.values();
        int n = sFConstraintConstants$LockConfigTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFConstraintConstants$LockConfigTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$LockConfigTypesArray[i];
        }
        nhv.aav(5, "LockConfigTypes", "getLockConfigType() LockConfigName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFConstraintConstants$LockConfigTypes[] cey() {
        return new SFConstraintConstants$LockConfigTypes[]{DO_NOT_LOCK_ITEMS, LOCK_ITEMS, LOCK_ITEMS_FOR_CONSUME};
    }

    static {
        hcq = SFConstraintConstants$LockConfigTypes.cey();
    }
}

