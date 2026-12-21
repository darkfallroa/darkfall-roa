// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$FightFilters
extends Enum {
    public static final /* enum */ Filters$FightFilters Kills = new Filters$FightFilters("Kills", 0);
    public static final /* enum */ Filters$FightFilters Deaths = new Filters$FightFilters("Deaths", 1);
    private static final Filters$FightFilters[] abcf;
    private static final /* synthetic */ Filters$FightFilters[] abcg;

    public static Filters$FightFilters[] values() {
        return (Filters$FightFilters[])abcg.clone();
    }

    public static Filters$FightFilters valueOf(String string) {
        return Enum.valueOf(Filters$FightFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$FightFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcf.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$FightFilters.getValueCount();
    }

    public static final Filters$FightFilters getValueByOrdinal(int n) {
        if (Filters$FightFilters.isValidOrdinal(n)) {
            return abcf[n];
        }
        return Kills;
    }

    private static /* synthetic */ Filters$FightFilters[] kjn() {
        return new Filters$FightFilters[]{Kills, Deaths};
    }

    static {
        abcg = Filters$FightFilters.kjn();
        abcf = (Filters$FightFilters[])Filters$FightFilters.class.getEnumConstants();
    }
}

