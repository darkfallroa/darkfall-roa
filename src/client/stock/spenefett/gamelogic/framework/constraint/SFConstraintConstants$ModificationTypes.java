// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public final class SFConstraintConstants$ModificationTypes
extends Enum {
    public static final /* enum */ SFConstraintConstants$ModificationTypes DECREASE = new SFConstraintConstants$ModificationTypes("DECREASE", 0);
    public static final /* enum */ SFConstraintConstants$ModificationTypes INCREASE = new SFConstraintConstants$ModificationTypes("INCREASE", 1);
    public static final /* enum */ SFConstraintConstants$ModificationTypes WITHIN_RANGE = new SFConstraintConstants$ModificationTypes("WITHIN_RANGE", 2);
    private static final /* synthetic */ SFConstraintConstants$ModificationTypes[] hcr;

    public static SFConstraintConstants$ModificationTypes[] values() {
        return (SFConstraintConstants$ModificationTypes[])hcr.clone();
    }

    public static SFConstraintConstants$ModificationTypes valueOf(String string) {
        return Enum.valueOf(SFConstraintConstants$ModificationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFConstraintConstants$ModificationTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFConstraintConstants$ModificationTypes getModificationType(String string) {
        if (string == null) {
            nhv.aav(5, "ModificationTypes", "getModificationType() ModificationName is null.");
            return null;
        }
        SFConstraintConstants$ModificationTypes[] sFConstraintConstants$ModificationTypesArray = SFConstraintConstants$ModificationTypes.values();
        int n = sFConstraintConstants$ModificationTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFConstraintConstants$ModificationTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$ModificationTypesArray[i];
        }
        nhv.aav(5, "ModificationTypes", "getModificationType() ModificationName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFConstraintConstants$ModificationTypes[] cez() {
        return new SFConstraintConstants$ModificationTypes[]{DECREASE, INCREASE, WITHIN_RANGE};
    }

    static {
        hcr = SFConstraintConstants$ModificationTypes.cez();
    }
}

