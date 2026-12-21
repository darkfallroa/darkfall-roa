// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$FightFilters {
    Kills,
    Deaths;

    private static final Filters$FightFilters[] kQH;

    public static final int getValueCount() {
        return kQH.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$FightFilters.getValueCount();
    }

    public static final Filters$FightFilters getValueByOrdinal(int n2) {
        if (Filters$FightFilters.isValidOrdinal(n2)) {
            return kQH[n2];
        }
        return Kills;
    }

    static {
        kQH = (Filters$FightFilters[])Filters$FightFilters.class.getEnumConstants();
    }
}

