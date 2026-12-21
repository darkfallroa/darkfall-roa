// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;

public final class Filters$ChallengeTypeFilters
extends Enum {
    public static final /* enum */ Filters$ChallengeTypeFilters All = new Filters$ChallengeTypeFilters("All", 0);
    public static final /* enum */ Filters$ChallengeTypeFilters Attack = new Filters$ChallengeTypeFilters("Attack", 1);
    public static final /* enum */ Filters$ChallengeTypeFilters Defence = new Filters$ChallengeTypeFilters("Defence", 2);
    private static final /* synthetic */ Filters$ChallengeTypeFilters[] abbz;

    public static Filters$ChallengeTypeFilters[] values() {
        return (Filters$ChallengeTypeFilters[])abbz.clone();
    }

    public static Filters$ChallengeTypeFilters valueOf(String string) {
        return Enum.valueOf(Filters$ChallengeTypeFilters.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$ChallengeTypeFilters() {
        void var2_-1;
        void var1_-1;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 1: {
                return "Attack Challenges";
            }
            case 2: {
                return "Defence Challenges";
            }
        }
        return "All Challenges";
    }

    public Filters$ChallengeStatusFilters_Newest[] getStatusFilters() {
        int n = 0;
        for (Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest : (Filters$ChallengeStatusFilters_Newest[])Filters$ChallengeStatusFilters_Newest.class.getEnumConstants()) {
            if (!filters$ChallengeStatusFilters_Newest.showWith(this)) continue;
            ++n;
        }
        int n2 = 0;
        Filters$ChallengeStatusFilters_Newest[] filters$ChallengeStatusFilters_NewestArray = new Filters$ChallengeStatusFilters_Newest[n];
        for (Filters$ChallengeStatusFilters_Newest filters$ChallengeStatusFilters_Newest : (Filters$ChallengeStatusFilters_Newest[])Filters$ChallengeStatusFilters_Newest.class.getEnumConstants()) {
            filters$ChallengeStatusFilters_NewestArray[n2++] = filters$ChallengeStatusFilters_Newest;
        }
        return filters$ChallengeStatusFilters_NewestArray;
    }

    public static boolean isValidOrdinal(int n) {
        return n > 0 && n < ((Filters$ChallengeTypeFilters[])Filters$ChallengeTypeFilters.class.getEnumConstants()).length;
    }

    public static Filters$ChallengeTypeFilters getValueByOrdinal(int n) {
        return Filters$ChallengeTypeFilters.isValidOrdinal(n) ? ((Filters$ChallengeTypeFilters[])Filters$ChallengeTypeFilters.class.getEnumConstants())[n] : All;
    }

    private static /* synthetic */ Filters$ChallengeTypeFilters[] kjk() {
        return new Filters$ChallengeTypeFilters[]{All, Attack, Defence};
    }

    static {
        abbz = Filters$ChallengeTypeFilters.kjk();
    }
}

