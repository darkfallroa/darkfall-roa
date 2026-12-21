// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

import spenefett.gamelogic.framework.webgate.Filters$ChallengeTypeFilters;

public final class Filters$ChallengeStatusFilters_Newest
extends Enum {
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest All = new Filters$ChallengeStatusFilters_Newest("All", 0);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest Active = new Filters$ChallengeStatusFilters_Newest("Active", 1);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest WonCity = new Filters$ChallengeStatusFilters_Newest("WonCity", 2);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest Won = new Filters$ChallengeStatusFilters_Newest("Won", 3);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest Lost = new Filters$ChallengeStatusFilters_Newest("Lost", 4);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest Drew = new Filters$ChallengeStatusFilters_Newest("Drew", 5);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest PeaceTreaty = new Filters$ChallengeStatusFilters_Newest("PeaceTreaty", 6);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest ClanDisbanded = new Filters$ChallengeStatusFilters_Newest("ClanDisbanded", 7);
    public static final /* enum */ Filters$ChallengeStatusFilters_Newest Aborted = new Filters$ChallengeStatusFilters_Newest("Aborted", 8);
    private static final /* synthetic */ Filters$ChallengeStatusFilters_Newest[] abby;

    public static Filters$ChallengeStatusFilters_Newest[] values() {
        return (Filters$ChallengeStatusFilters_Newest[])abby.clone();
    }

    public static Filters$ChallengeStatusFilters_Newest valueOf(String string) {
        return Enum.valueOf(Filters$ChallengeStatusFilters_Newest.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Filters$ChallengeStatusFilters_Newest() {
        void var2_-1;
        void var1_-1;
    }

    public boolean showWith(Filters$ChallengeTypeFilters filters$ChallengeTypeFilters) {
        switch (this.ordinal()) {
            case 0: 
            case 1: 
            case 3: 
            case 4: 
            case 5: 
            case 7: 
            case 8: {
                return true;
            }
            case 2: 
            case 6: {
                switch (filters$ChallengeTypeFilters.ordinal()) {
                    case 0: 
                    case 1: {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public String getName() {
        switch (this.ordinal()) {
            case 1: {
                return "Active Challenges";
            }
            case 3: {
                return "Won Challenges";
            }
            case 2: {
                return "Won City Challenges";
            }
            case 4: {
                return "Lost Challenges";
            }
            case 5: {
                return "Drawn Challenges";
            }
            case 6: {
                return "Peace Treaties Negotiated";
            }
            case 7: {
                return "Clan Disbandings";
            }
            case 8: {
                return "Aborted Challenges";
            }
        }
        return "All Status Challenges";
    }

    public static boolean isValidOrdinal(int n) {
        return n > 0 && n < ((Filters$ChallengeStatusFilters_Newest[])Filters$ChallengeStatusFilters_Newest.class.getEnumConstants()).length;
    }

    public static Filters$ChallengeStatusFilters_Newest getValueByOrdinal(int n) {
        return Filters$ChallengeStatusFilters_Newest.isValidOrdinal(n) ? ((Filters$ChallengeStatusFilters_Newest[])Filters$ChallengeStatusFilters_Newest.class.getEnumConstants())[n] : All;
    }

    private static /* synthetic */ Filters$ChallengeStatusFilters_Newest[] kjj() {
        return new Filters$ChallengeStatusFilters_Newest[]{All, Active, WonCity, Won, Lost, Drew, PeaceTreaty, ClanDisbanded, Aborted};
    }

    static {
        abby = Filters$ChallengeStatusFilters_Newest.kjj();
    }
}

