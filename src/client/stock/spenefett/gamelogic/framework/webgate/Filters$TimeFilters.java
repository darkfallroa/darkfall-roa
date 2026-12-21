// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$TimeFilters
extends Enum {
    public static final /* enum */ Filters$TimeFilters Day = new Filters$TimeFilters("Day", 0);
    public static final /* enum */ Filters$TimeFilters Week = new Filters$TimeFilters("Week", 1);
    public static final /* enum */ Filters$TimeFilters Month = new Filters$TimeFilters("Month", 2);
    public static final /* enum */ Filters$TimeFilters AllTime = new Filters$TimeFilters("AllTime", 3);
    private static final Filters$TimeFilters[] abcv;
    private static final /* synthetic */ Filters$TimeFilters[] abcw;

    public static Filters$TimeFilters[] values() {
        return (Filters$TimeFilters[])abcw.clone();
    }

    public static Filters$TimeFilters valueOf(String string) {
        return Enum.valueOf(Filters$TimeFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$TimeFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcv.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$TimeFilters.getValueCount();
    }

    public static final Filters$TimeFilters getValueByOrdinal(int n) {
        if (Filters$TimeFilters.isValidOrdinal(n)) {
            return abcv[n];
        }
        return Day;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 3: {
                return "All Time";
            }
            case 0: {
                return "Day";
            }
            case 2: {
                return "Month";
            }
            case 1: {
                return "Week";
            }
        }
        return "";
    }

    public String getNameForHighscore() {
        switch (this.ordinal()) {
            case 3: {
                return "Last 3 Months";
            }
            case 0: {
                return "Day";
            }
            case 2: {
                return "Month";
            }
            case 1: {
                return "Week";
            }
        }
        return "";
    }

    public String getNameForControlPointsHighscore() {
        switch (this.ordinal()) {
            case 3: {
                return "All Time";
            }
            case 0: {
                return "Day";
            }
            case 2: {
                return "Month";
            }
            case 1: {
                return "Week";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$TimeFilters[] kjv() {
        return new Filters$TimeFilters[]{Day, Week, Month, AllTime};
    }

    static {
        abcw = Filters$TimeFilters.kjv();
        abcv = (Filters$TimeFilters[])Filters$TimeFilters.class.getEnumConstants();
    }
}

