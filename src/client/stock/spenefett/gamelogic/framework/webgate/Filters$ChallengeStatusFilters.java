// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class Filters$ChallengeStatusFilters
extends Enum {
    public static final /* enum */ Filters$ChallengeStatusFilters Active = new Filters$ChallengeStatusFilters("Active", 0);
    public static final /* enum */ Filters$ChallengeStatusFilters Won = new Filters$ChallengeStatusFilters("Won", 1);
    public static final /* enum */ Filters$ChallengeStatusFilters Lost = new Filters$ChallengeStatusFilters("Lost", 2);
    public static final /* enum */ Filters$ChallengeStatusFilters TimeOut = new Filters$ChallengeStatusFilters("TimeOut", 3);
    public static final /* enum */ Filters$ChallengeStatusFilters PeaceTreaty = new Filters$ChallengeStatusFilters("PeaceTreaty", 4);
    public static final /* enum */ Filters$ChallengeStatusFilters All = new Filters$ChallengeStatusFilters("All", 5);
    private static final Filters$ChallengeStatusFilters[] abbw;
    private static final /* synthetic */ Filters$ChallengeStatusFilters[] abbx;

    public static Filters$ChallengeStatusFilters[] values() {
        return (Filters$ChallengeStatusFilters[])abbx.clone();
    }

    public static Filters$ChallengeStatusFilters valueOf(String string) {
        return Enum.valueOf(Filters$ChallengeStatusFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$ChallengeStatusFilters() {
        void var2_-1;
        void var1_-1;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "Active";
            }
            case 1: {
                return "Won";
            }
            case 2: {
                return "Lost";
            }
            case 3: {
                return "Timed Out";
            }
            case 4: {
                return "Peace Treaty";
            }
            case 5: {
                return "All";
            }
        }
        return "All";
    }

    public static final int getValueCount() {
        return abbw.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Filters$ChallengeStatusFilters.getValueCount();
    }

    public static final Filters$ChallengeStatusFilters getValueByOrdinal(int n) {
        if (Filters$ChallengeStatusFilters.isValidOrdinal(n)) {
            return abbw[n];
        }
        return Active;
    }

    private static /* synthetic */ Filters$ChallengeStatusFilters[] kji() {
        return new Filters$ChallengeStatusFilters[]{Active, Won, Lost, TimeOut, PeaceTreaty, All};
    }

    static {
        abbx = Filters$ChallengeStatusFilters.kji();
        abbw = (Filters$ChallengeStatusFilters[])Filters$ChallengeStatusFilters.class.getEnumConstants();
    }
}

