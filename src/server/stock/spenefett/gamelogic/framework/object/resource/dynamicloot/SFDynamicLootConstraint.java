// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource.dynamicloot;

import spenefett.util.SFVector3;

public enum SFDynamicLootConstraint {
    NONE,
    SEA;

    private static final float dGp = 10.0f;
    public static final SFDynamicLootConstraint[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFDynamicLootConstraint.getValueCount();
    }

    public static final SFDynamicLootConstraint getValueByOrdinal(int n2) {
        if (n2 < 0 || n2 >= SFDynamicLootConstraint.getValueCount()) {
            return NONE;
        }
        return Values[n2];
    }

    public static final SFDynamicLootConstraint getDynamicLootConstraintFromString(String string) {
        if (string == null) {
            return null;
        }
        string.toUpperCase();
        try {
            return SFDynamicLootConstraint.valueOf(string);
        }
        catch (Exception exception) {
            return null;
        }
    }

    public boolean isConstraintSatisfied(SFVector3 sFVector3) {
        if (this == NONE) {
            return true;
        }
        if (this == SEA) {
            float f2 = sFVector3.y;
            return izc.s(sFVector3.y, 215.0f, 10.0f);
        }
        return true;
    }

    static {
        Values = (SFDynamicLootConstraint[])SFDynamicLootConstraint.class.getEnumConstants();
    }
}

