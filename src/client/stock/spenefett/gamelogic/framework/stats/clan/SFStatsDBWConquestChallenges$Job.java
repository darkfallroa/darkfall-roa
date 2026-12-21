// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

final class SFStatsDBWConquestChallenges$Job
extends Enum {
    public static final /* enum */ SFStatsDBWConquestChallenges$Job RetrieveChallenges = new SFStatsDBWConquestChallenges$Job("RetrieveChallenges", 0);
    public static final /* enum */ SFStatsDBWConquestChallenges$Job RetrieveAttackers = new SFStatsDBWConquestChallenges$Job("RetrieveAttackers", 1);
    public static final /* enum */ SFStatsDBWConquestChallenges$Job RetrieveBindStoneDamagers = new SFStatsDBWConquestChallenges$Job("RetrieveBindStoneDamagers", 2);
    private static final /* synthetic */ SFStatsDBWConquestChallenges$Job[] aatj;

    public static SFStatsDBWConquestChallenges$Job[] values() {
        return (SFStatsDBWConquestChallenges$Job[])aatj.clone();
    }

    public static SFStatsDBWConquestChallenges$Job valueOf(String string) {
        return Enum.valueOf(SFStatsDBWConquestChallenges$Job.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBWConquestChallenges$Job() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBWConquestChallenges$Job[] kgx() {
        return new SFStatsDBWConquestChallenges$Job[]{RetrieveChallenges, RetrieveAttackers, RetrieveBindStoneDamagers};
    }

    static {
        aatj = SFStatsDBWConquestChallenges$Job.kgx();
    }
}

