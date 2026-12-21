// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$GankReviveFilters {
    ToMe,
    FromMe;

    private static final Filters$GankReviveFilters[] kGK;

    public static final int getValueCount() {
        return kGK.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$GankReviveFilters.getValueCount();
    }

    public static final Filters$GankReviveFilters getValueByOrdinal(int n2) {
        if (Filters$GankReviveFilters.isValidOrdinal(n2)) {
            return kGK[n2];
        }
        return ToMe;
    }

    public String getName() {
        switch (this) {
            case FromMe: {
                return "By Me";
            }
            case ToMe: {
                return "To Me";
            }
        }
        return "";
    }

    static {
        kGK = (Filters$GankReviveFilters[])Filters$GankReviveFilters.class.getEnumConstants();
    }
}

