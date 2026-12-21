// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource.dynamicloot;

import spenefett.util.SFVector3;

public final class SFDynamicLootConstraint
extends Enum {
    public static final /* enum */ SFDynamicLootConstraint NONE = new SFDynamicLootConstraint("NONE", 0);
    public static final /* enum */ SFDynamicLootConstraint SEA = new SFDynamicLootConstraint("SEA", 1);
    public static final /* enum */ SFDynamicLootConstraint OCEAN_FLOOR = new SFDynamicLootConstraint("OCEAN_FLOOR", 2);
    public static final /* enum */ SFDynamicLootConstraint CUSTOM = new SFDynamicLootConstraint("CUSTOM", 3);
    private static final float vmc = 10.0f;
    public static final SFDynamicLootConstraint[] Values;
    private static final /* synthetic */ SFDynamicLootConstraint[] vmd;

    public static SFDynamicLootConstraint[] values() {
        return (SFDynamicLootConstraint[])vmd.clone();
    }

    public static SFDynamicLootConstraint valueOf(String string) {
        return Enum.valueOf(SFDynamicLootConstraint.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDynamicLootConstraint() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFDynamicLootConstraint.getValueCount();
    }

    public static final SFDynamicLootConstraint getValueByOrdinal(int n) {
        if (n < 0 || n >= SFDynamicLootConstraint.getValueCount()) {
            return CUSTOM;
        }
        return Values[n];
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
            return CUSTOM;
        }
    }

    public boolean isConstraintSatisfied(float f, SFVector3 sFVector3, int n, float f2, float f3) {
        boolean bl = true;
        switch (this.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                bl = nhd.aay(sFVector3.y, 214.0f, 10.0f);
                break;
            }
            case 2: {
                break;
            }
            default: {
                int n2 = (int)Math.toDegrees(f);
                boolean bl2 = bl = sFVector3.y >= f2 && sFVector3.y <= f3 && nhd.aay(n2, 0.0f, n);
                if (bl) break;
                return false;
            }
        }
        return bl;
    }

    private static /* synthetic */ SFDynamicLootConstraint[] ihk() {
        return new SFDynamicLootConstraint[]{NONE, SEA, OCEAN_FLOOR, CUSTOM};
    }

    static {
        vmd = SFDynamicLootConstraint.ihk();
        Values = (SFDynamicLootConstraint[])SFDynamicLootConstraint.class.getEnumConstants();
    }
}

