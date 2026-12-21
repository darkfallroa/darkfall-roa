// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$PoliticFilters
extends Enum {
    public static final /* enum */ Filters$PoliticFilters ENEMY = new Filters$PoliticFilters("ENEMY", 0);
    public static final /* enum */ Filters$PoliticFilters WARY = new Filters$PoliticFilters("WARY", 1);
    public static final /* enum */ Filters$PoliticFilters NEUTRAL = new Filters$PoliticFilters("NEUTRAL", 2);
    public static final /* enum */ Filters$PoliticFilters FRIEND = new Filters$PoliticFilters("FRIEND", 3);
    public static final /* enum */ Filters$PoliticFilters ALLIED = new Filters$PoliticFilters("ALLIED", 4);
    public static final /* enum */ Filters$PoliticFilters PEACE_TREATIES = new Filters$PoliticFilters("PEACE_TREATIES", 5);
    private static final Filters$PoliticFilters[] abcn;
    private static final /* synthetic */ Filters$PoliticFilters[] abco;

    public static Filters$PoliticFilters[] values() {
        return (Filters$PoliticFilters[])abco.clone();
    }

    public static Filters$PoliticFilters valueOf(String string) {
        return Enum.valueOf(Filters$PoliticFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$PoliticFilters() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return abcn.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$PoliticFilters.getValueCount();
    }

    public static final Filters$PoliticFilters getValueByOrdinal(int n) {
        if (Filters$PoliticFilters.isValidOrdinal(n)) {
            return abcn[n];
        }
        return ENEMY;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 4: {
                return "Allies";
            }
            case 0: {
                return "Enemy";
            }
            case 3: {
                return "Friend";
            }
            case 2: {
                return "Neutral";
            }
            case 5: {
                return "Peace Treaty";
            }
            case 1: {
                return "Wary";
            }
        }
        return "Error";
    }

    private static /* synthetic */ Filters$PoliticFilters[] kjr() {
        return new Filters$PoliticFilters[]{ENEMY, WARY, NEUTRAL, FRIEND, ALLIED, PEACE_TREATIES};
    }

    static {
        abco = Filters$PoliticFilters.kjr();
        abcn = (Filters$PoliticFilters[])Filters$PoliticFilters.class.getEnumConstants();
    }
}

