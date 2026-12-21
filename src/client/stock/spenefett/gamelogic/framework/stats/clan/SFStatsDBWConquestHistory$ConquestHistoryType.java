// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

public final class SFStatsDBWConquestHistory$ConquestHistoryType
extends Enum {
    public static final /* enum */ SFStatsDBWConquestHistory$ConquestHistoryType City = new SFStatsDBWConquestHistory$ConquestHistoryType("City", 0);
    public static final /* enum */ SFStatsDBWConquestHistory$ConquestHistoryType Clan = new SFStatsDBWConquestHistory$ConquestHistoryType("Clan", 1);
    private static final /* synthetic */ SFStatsDBWConquestHistory$ConquestHistoryType[] aato;

    public static SFStatsDBWConquestHistory$ConquestHistoryType[] values() {
        return (SFStatsDBWConquestHistory$ConquestHistoryType[])aato.clone();
    }

    public static SFStatsDBWConquestHistory$ConquestHistoryType valueOf(String string) {
        return Enum.valueOf(SFStatsDBWConquestHistory$ConquestHistoryType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBWConquestHistory$ConquestHistoryType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBWConquestHistory$ConquestHistoryType[] kha() {
        return new SFStatsDBWConquestHistory$ConquestHistoryType[]{City, Clan};
    }

    static {
        aato = SFStatsDBWConquestHistory$ConquestHistoryType.kha();
    }
}

