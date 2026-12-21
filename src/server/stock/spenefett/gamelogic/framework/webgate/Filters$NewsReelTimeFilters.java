// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$NewsReelTimeFilters {
    ONE_DAY,
    THREE_DAYS,
    MAXIMUM_DAYS;

    private static final Filters$NewsReelTimeFilters[] wZ;

    public static final int getValueCount() {
        return wZ.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$NewsReelTimeFilters.getValueCount();
    }

    public static final Filters$NewsReelTimeFilters getValueByOrdinal(int n2) {
        if (Filters$NewsReelTimeFilters.isValidOrdinal(n2)) {
            return wZ[n2];
        }
        return ONE_DAY;
    }

    public boolean isDefault() {
        return this == ONE_DAY;
    }

    public String getName() {
        switch (this) {
            case ONE_DAY: {
                return "24 hours";
            }
            case THREE_DAYS: {
                return "3 days";
            }
            case MAXIMUM_DAYS: {
                return "7 days";
            }
        }
        return "";
    }

    static {
        wZ = (Filters$NewsReelTimeFilters[])Filters$NewsReelTimeFilters.class.getEnumConstants();
    }
}

