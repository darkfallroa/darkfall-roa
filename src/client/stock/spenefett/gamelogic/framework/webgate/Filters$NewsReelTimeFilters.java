// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$NewsReelTimeFilters
extends Enum {
    public static final /* enum */ Filters$NewsReelTimeFilters ONE_DAY = new Filters$NewsReelTimeFilters("ONE_DAY", 0);
    public static final /* enum */ Filters$NewsReelTimeFilters THREE_DAYS = new Filters$NewsReelTimeFilters("THREE_DAYS", 1);
    public static final /* enum */ Filters$NewsReelTimeFilters MAXIMUM_DAYS = new Filters$NewsReelTimeFilters("MAXIMUM_DAYS", 2);
    private static final Filters$NewsReelTimeFilters[] abcl;
    private static final /* synthetic */ Filters$NewsReelTimeFilters[] abcm;

    public static Filters$NewsReelTimeFilters[] values() {
        return (Filters$NewsReelTimeFilters[])abcm.clone();
    }

    public static Filters$NewsReelTimeFilters valueOf(String string) {
        return Enum.valueOf(Filters$NewsReelTimeFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$NewsReelTimeFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcl.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$NewsReelTimeFilters.getValueCount();
    }

    public static final Filters$NewsReelTimeFilters getValueByOrdinal(int n) {
        if (Filters$NewsReelTimeFilters.isValidOrdinal(n)) {
            return abcl[n];
        }
        return ONE_DAY;
    }

    public boolean isDefault() {
        return this == ONE_DAY;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "24 hours";
            }
            case 1: {
                return "3 days";
            }
            case 2: {
                return "7 days";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$NewsReelTimeFilters[] kjq() {
        return new Filters$NewsReelTimeFilters[]{ONE_DAY, THREE_DAYS, MAXIMUM_DAYS};
    }

    static {
        abcm = Filters$NewsReelTimeFilters.kjq();
        abcl = (Filters$NewsReelTimeFilters[])Filters$NewsReelTimeFilters.class.getEnumConstants();
    }
}

