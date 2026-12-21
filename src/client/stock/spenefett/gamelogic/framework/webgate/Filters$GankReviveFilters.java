// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$GankReviveFilters
extends Enum {
    public static final /* enum */ Filters$GankReviveFilters ToMe = new Filters$GankReviveFilters("ToMe", 0);
    public static final /* enum */ Filters$GankReviveFilters FromMe = new Filters$GankReviveFilters("FromMe", 1);
    private static final Filters$GankReviveFilters[] abch;
    private static final /* synthetic */ Filters$GankReviveFilters[] abci;

    public static Filters$GankReviveFilters[] values() {
        return (Filters$GankReviveFilters[])abci.clone();
    }

    public static Filters$GankReviveFilters valueOf(String string) {
        return Enum.valueOf(Filters$GankReviveFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$GankReviveFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abch.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$GankReviveFilters.getValueCount();
    }

    public static final Filters$GankReviveFilters getValueByOrdinal(int n) {
        if (Filters$GankReviveFilters.isValidOrdinal(n)) {
            return abch[n];
        }
        return ToMe;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 1: {
                return "By Me";
            }
            case 0: {
                return "To Me";
            }
        }
        return "";
    }

    private static /* synthetic */ Filters$GankReviveFilters[] kjo() {
        return new Filters$GankReviveFilters[]{ToMe, FromMe};
    }

    static {
        abci = Filters$GankReviveFilters.kjo();
        abch = (Filters$GankReviveFilters[])Filters$GankReviveFilters.class.getEnumConstants();
    }
}

