// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$CityHamletStatusFilters {
    TakenOver,
    Lost,
    All;

    private static final Filters$CityHamletStatusFilters[] kzh;

    public static final int getValueCount() {
        return kzh.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$CityHamletStatusFilters.getValueCount();
    }

    public static final Filters$CityHamletStatusFilters getValueByOrdinal(int n2) {
        if (Filters$CityHamletStatusFilters.isValidOrdinal(n2)) {
            return kzh[n2];
        }
        return All;
    }

    public static final Filters$CityHamletStatusFilters getOppositeValueByOrdinal(int n2) {
        if (n2 >= 0 && n2 < Filters$CityHamletStatusFilters.getValueCount()) {
            Filters$CityHamletStatusFilters filters$CityHamletStatusFilters = kzh[n2];
            if (filters$CityHamletStatusFilters == Lost) {
                return TakenOver;
            }
            return Lost;
        }
        return All;
    }

    public String getName() {
        switch (this) {
            case TakenOver: {
                return "Taken Over";
            }
            case Lost: {
                return "Lost";
            }
            case All: {
                return "All";
            }
        }
        return "";
    }

    static {
        kzh = (Filters$CityHamletStatusFilters[])Filters$CityHamletStatusFilters.class.getEnumConstants();
    }
}

