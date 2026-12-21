// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$CityHamletStatusFilters
extends Enum {
    public static final /* enum */ Filters$CityHamletStatusFilters TakenOver = new Filters$CityHamletStatusFilters("TakenOver", 0);
    public static final /* enum */ Filters$CityHamletStatusFilters Lost = new Filters$CityHamletStatusFilters("Lost", 1);
    public static final /* enum */ Filters$CityHamletStatusFilters All = new Filters$CityHamletStatusFilters("All", 2);
    private static final Filters$CityHamletStatusFilters[] abcc;
    private static final /* synthetic */ Filters$CityHamletStatusFilters[] abce;

    public static Filters$CityHamletStatusFilters[] values() {
        return (Filters$CityHamletStatusFilters[])abce.clone();
    }

    public static Filters$CityHamletStatusFilters valueOf(String string) {
        return Enum.valueOf(Filters$CityHamletStatusFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$CityHamletStatusFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcc.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$CityHamletStatusFilters.getValueCount();
    }

    public static final Filters$CityHamletStatusFilters getValueByOrdinal(int n) {
        if (Filters$CityHamletStatusFilters.isValidOrdinal(n)) {
            return abcc[n];
        }
        return All;
    }

    public static final Filters$CityHamletStatusFilters getOppositeValueByOrdinal(int n) {
        if (n >= 0 && n < Filters$CityHamletStatusFilters.getValueCount()) {
            Filters$CityHamletStatusFilters filters$CityHamletStatusFilters = abcc[n];
            if (filters$CityHamletStatusFilters == Lost) {
                return TakenOver;
            }
            return Lost;
        }
        return All;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "Taken Over";
            }
            case 1: {
                return "Lost";
            }
            case 2: {
                return "All";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$CityHamletStatusFilters[] kjm() {
        return new Filters$CityHamletStatusFilters[]{TakenOver, Lost, All};
    }

    static {
        abce = Filters$CityHamletStatusFilters.kjm();
        abcc = (Filters$CityHamletStatusFilters[])Filters$CityHamletStatusFilters.class.getEnumConstants();
    }
}

