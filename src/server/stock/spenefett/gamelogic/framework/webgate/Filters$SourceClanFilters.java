// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$SourceClanFilters {
    OurStanding,
    TheirStanding;

    private static final Filters$SourceClanFilters[] iHf;

    public static final int getValueCount() {
        return iHf.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$SourceClanFilters.getValueCount();
    }

    public static final Filters$SourceClanFilters getValueByOrdinal(int n2) {
        if (Filters$SourceClanFilters.isValidOrdinal(n2)) {
            return iHf[n2];
        }
        return OurStanding;
    }

    public String getName() {
        switch (this) {
            case OurStanding: {
                return "Our Standing";
            }
            case TheirStanding: {
                return "Their Standing";
            }
        }
        return "None";
    }

    static {
        iHf = (Filters$SourceClanFilters[])Filters$SourceClanFilters.class.getEnumConstants();
    }
}

