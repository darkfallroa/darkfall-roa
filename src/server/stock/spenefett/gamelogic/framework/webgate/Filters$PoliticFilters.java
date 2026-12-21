// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$PoliticFilters {
    ENEMY,
    WARY,
    NEUTRAL,
    FRIEND,
    ALLIED,
    PEACE_TREATIES;

    private static final Filters$PoliticFilters[] iyN;

    public static final int getValueCount() {
        return iyN.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$PoliticFilters.getValueCount();
    }

    public static final Filters$PoliticFilters getValueByOrdinal(int n2) {
        if (Filters$PoliticFilters.isValidOrdinal(n2)) {
            return iyN[n2];
        }
        return ENEMY;
    }

    public String getName() {
        switch (this) {
            case ALLIED: {
                return "Allies";
            }
            case ENEMY: {
                return "Enemy";
            }
            case FRIEND: {
                return "Friend";
            }
            case NEUTRAL: {
                return "Neutral";
            }
            case PEACE_TREATIES: {
                return "Peace Treaty";
            }
            case WARY: {
                return "Wary";
            }
        }
        return "Error";
    }

    static {
        iyN = (Filters$PoliticFilters[])Filters$PoliticFilters.class.getEnumConstants();
    }
}

