// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$TimeFilters {
    Day,
    Week,
    Month,
    AllTime;

    private static final Filters$TimeFilters[] jJV;

    public static final int getValueCount() {
        return jJV.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$TimeFilters.getValueCount();
    }

    public static final Filters$TimeFilters getValueByOrdinal(int n2) {
        if (Filters$TimeFilters.isValidOrdinal(n2)) {
            return jJV[n2];
        }
        return Day;
    }

    public String getName() {
        switch (this) {
            case AllTime: {
                return "All Time";
            }
            case Day: {
                return "Day";
            }
            case Month: {
                return "Month";
            }
            case Week: {
                return "Week";
            }
        }
        return "";
    }

    public String getNameForHighscore() {
        switch (this) {
            case AllTime: {
                return "Last 3 Months";
            }
            case Day: {
                return "Day";
            }
            case Month: {
                return "Month";
            }
            case Week: {
                return "Week";
            }
        }
        return "";
    }

    public String getNameForControlPointsHighscore() {
        switch (this) {
            case AllTime: {
                return "All Time";
            }
            case Day: {
                return "Day";
            }
            case Month: {
                return "Month";
            }
            case Week: {
                return "Week";
            }
        }
        return "";
    }

    static {
        jJV = (Filters$TimeFilters[])Filters$TimeFilters.class.getEnumConstants();
    }
}

