// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$CityHamletFilters {
    All,
    City,
    Hamlet;

    private static final Filters$CityHamletFilters[] aQb;

    public static final int getValueCount() {
        return aQb.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$CityHamletFilters.getValueCount();
    }

    public static final Filters$CityHamletFilters getValueByOrdinal(int n2) {
        if (Filters$CityHamletFilters.isValidOrdinal(n2)) {
            return aQb[n2];
        }
        return All;
    }

    static {
        aQb = (Filters$CityHamletFilters[])Filters$CityHamletFilters.class.getEnumConstants();
    }
}

