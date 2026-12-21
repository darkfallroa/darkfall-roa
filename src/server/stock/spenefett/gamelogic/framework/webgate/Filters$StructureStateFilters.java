// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$StructureStateFilters {
    Destroyed,
    Disabled,
    All;

    private static final Filters$StructureStateFilters[] jTL;

    public static final int getValueCount() {
        return jTL.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$StructureStateFilters.getValueCount();
    }

    public static final Filters$StructureStateFilters getValueByOrdinal(int n2) {
        if (Filters$StructureStateFilters.isValidOrdinal(n2)) {
            return jTL[n2];
        }
        return All;
    }

    static {
        jTL = (Filters$StructureStateFilters[])Filters$StructureStateFilters.class.getEnumConstants();
    }
}

