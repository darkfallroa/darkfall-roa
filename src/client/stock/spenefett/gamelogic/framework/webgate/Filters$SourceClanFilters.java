// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$SourceClanFilters
extends Enum {
    public static final /* enum */ Filters$SourceClanFilters OurStanding = new Filters$SourceClanFilters("OurStanding", 0);
    public static final /* enum */ Filters$SourceClanFilters TheirStanding = new Filters$SourceClanFilters("TheirStanding", 1);
    private static final Filters$SourceClanFilters[] abcr;
    private static final /* synthetic */ Filters$SourceClanFilters[] abcs;

    public static Filters$SourceClanFilters[] values() {
        return (Filters$SourceClanFilters[])abcs.clone();
    }

    public static Filters$SourceClanFilters valueOf(String string) {
        return Enum.valueOf(Filters$SourceClanFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$SourceClanFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcr.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$SourceClanFilters.getValueCount();
    }

    public static final Filters$SourceClanFilters getValueByOrdinal(int n) {
        if (Filters$SourceClanFilters.isValidOrdinal(n)) {
            return abcr[n];
        }
        return OurStanding;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "Our Standing";
            }
            case 1: {
                return "Their Standing";
            }
        }
        return "None";
    }

    private static /* synthetic */ Filters$SourceClanFilters[] kjt() {
        return new Filters$SourceClanFilters[]{OurStanding, TheirStanding};
    }

    static {
        abcs = Filters$SourceClanFilters.kjt();
        abcr = (Filters$SourceClanFilters[])Filters$SourceClanFilters.class.getEnumConstants();
    }
}

