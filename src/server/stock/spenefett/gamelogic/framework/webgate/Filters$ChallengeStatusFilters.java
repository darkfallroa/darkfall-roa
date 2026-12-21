// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum Filters$ChallengeStatusFilters {
    Active,
    Won,
    Lost,
    TimeOut,
    PeaceTreaty,
    All;

    private static final Filters$ChallengeStatusFilters[] aYK;

    public String getName() {
        switch (this) {
            case Active: {
                return "Active";
            }
            case Won: {
                return "Won";
            }
            case Lost: {
                return "Lost";
            }
            case TimeOut: {
                return "Timed Out";
            }
            case PeaceTreaty: {
                return "Peace Treaty";
            }
            case All: {
                return "All";
            }
        }
        return "All";
    }

    public static final int getValueCount() {
        return aYK.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < Filters$ChallengeStatusFilters.getValueCount();
    }

    public static final Filters$ChallengeStatusFilters getValueByOrdinal(int n2) {
        if (Filters$ChallengeStatusFilters.isValidOrdinal(n2)) {
            return aYK[n2];
        }
        return Active;
    }

    static {
        aYK = (Filters$ChallengeStatusFilters[])Filters$ChallengeStatusFilters.class.getEnumConstants();
    }
}

