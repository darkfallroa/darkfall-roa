// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.constraint;

public final class SFConstraintConstants$CheckTypes
extends Enum {
    public static final /* enum */ SFConstraintConstants$CheckTypes CHECK_INITIAL = new SFConstraintConstants$CheckTypes("CHECK_INITIAL", 0);
    public static final /* enum */ SFConstraintConstants$CheckTypes CHECK_INITIAL_AND_PERFORMING = new SFConstraintConstants$CheckTypes("CHECK_INITIAL_AND_PERFORMING", 1);
    public static final /* enum */ SFConstraintConstants$CheckTypes CHECK_PERFORMING = new SFConstraintConstants$CheckTypes("CHECK_PERFORMING", 2);
    private static final /* synthetic */ SFConstraintConstants$CheckTypes[] hco;

    public static SFConstraintConstants$CheckTypes[] values() {
        return (SFConstraintConstants$CheckTypes[])hco.clone();
    }

    public static SFConstraintConstants$CheckTypes valueOf(String string) {
        return Enum.valueOf(SFConstraintConstants$CheckTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFConstraintConstants$CheckTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFConstraintConstants$CheckTypes getCheckType(String string) {
        if (string == null) {
            nhv.aav(5, "CheckTypes", "getCheckType() CheckName is null.");
            return null;
        }
        SFConstraintConstants$CheckTypes[] sFConstraintConstants$CheckTypesArray = SFConstraintConstants$CheckTypes.values();
        int n = sFConstraintConstants$CheckTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFConstraintConstants$CheckTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFConstraintConstants$CheckTypesArray[i];
        }
        nhv.aav(5, "CheckTypes", "getCheckType() CheckName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFConstraintConstants$CheckTypes[] cew() {
        return new SFConstraintConstants$CheckTypes[]{CHECK_INITIAL, CHECK_INITIAL_AND_PERFORMING, CHECK_PERFORMING};
    }

    static {
        hco = SFConstraintConstants$CheckTypes.cew();
    }
}

