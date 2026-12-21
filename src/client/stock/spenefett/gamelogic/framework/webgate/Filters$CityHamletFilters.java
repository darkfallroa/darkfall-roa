// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$CityHamletFilters
extends Enum {
    public static final /* enum */ Filters$CityHamletFilters All = new Filters$CityHamletFilters("All", 0);
    public static final /* enum */ Filters$CityHamletFilters City = new Filters$CityHamletFilters("City", 1);
    public static final /* enum */ Filters$CityHamletFilters Hamlet = new Filters$CityHamletFilters("Hamlet", 2);
    private static final Filters$CityHamletFilters[] abca;
    private static final /* synthetic */ Filters$CityHamletFilters[] abcb;

    public static Filters$CityHamletFilters[] values() {
        return (Filters$CityHamletFilters[])abcb.clone();
    }

    public static Filters$CityHamletFilters valueOf(String string) {
        return Enum.valueOf(Filters$CityHamletFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$CityHamletFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abca.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$CityHamletFilters.getValueCount();
    }

    public static final Filters$CityHamletFilters getValueByOrdinal(int n) {
        if (Filters$CityHamletFilters.isValidOrdinal(n)) {
            return abca[n];
        }
        return All;
    }

    private static /* synthetic */ Filters$CityHamletFilters[] kjl() {
        return new Filters$CityHamletFilters[]{All, City, Hamlet};
    }

    static {
        abcb = Filters$CityHamletFilters.kjl();
        abca = (Filters$CityHamletFilters[])Filters$CityHamletFilters.class.getEnumConstants();
    }
}

