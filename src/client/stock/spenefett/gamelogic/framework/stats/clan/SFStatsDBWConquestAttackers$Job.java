// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

final class SFStatsDBWConquestAttackers$Job
extends Enum {
    public static final /* enum */ SFStatsDBWConquestAttackers$Job RetrieveAttackers = new SFStatsDBWConquestAttackers$Job("RetrieveAttackers", 0);
    public static final /* enum */ SFStatsDBWConquestAttackers$Job RetrieveSiegeStones = new SFStatsDBWConquestAttackers$Job("RetrieveSiegeStones", 1);
    private static final /* synthetic */ SFStatsDBWConquestAttackers$Job[] aatg;

    public static SFStatsDBWConquestAttackers$Job[] values() {
        return (SFStatsDBWConquestAttackers$Job[])aatg.clone();
    }

    public static SFStatsDBWConquestAttackers$Job valueOf(String string) {
        return Enum.valueOf(SFStatsDBWConquestAttackers$Job.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBWConquestAttackers$Job() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBWConquestAttackers$Job[] kgu() {
        return new SFStatsDBWConquestAttackers$Job[]{RetrieveAttackers, RetrieveSiegeStones};
    }

    static {
        aatg = SFStatsDBWConquestAttackers$Job.kgu();
    }
}

