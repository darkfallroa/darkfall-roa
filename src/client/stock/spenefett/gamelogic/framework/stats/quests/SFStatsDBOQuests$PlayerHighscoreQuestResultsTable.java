// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.quests;

public final class SFStatsDBOQuests$PlayerHighscoreQuestResultsTable
extends Enum {
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable GameID = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("GameID", 0);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable WorldID = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("WorldID", 1);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable CharacterID = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("CharacterID", 2);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable QuestID = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("QuestID", 3);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable QuestEndState = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("QuestEndState", 4);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable BestScore = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("BestScore", 5);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable TotalScore = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("TotalScore", 6);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable Counter = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("Counter", 7);
    public static final /* enum */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable TimeStamp = new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable("TimeStamp", 8);
    private static final /* synthetic */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable[] aauo;

    public static SFStatsDBOQuests$PlayerHighscoreQuestResultsTable[] values() {
        return (SFStatsDBOQuests$PlayerHighscoreQuestResultsTable[])aauo.clone();
    }

    public static SFStatsDBOQuests$PlayerHighscoreQuestResultsTable valueOf(String string) {
        return Enum.valueOf(SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBOQuests$PlayerHighscoreQuestResultsTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBOQuests$PlayerHighscoreQuestResultsTable[] khr() {
        return new SFStatsDBOQuests$PlayerHighscoreQuestResultsTable[]{GameID, WorldID, CharacterID, QuestID, QuestEndState, BestScore, TotalScore, Counter, TimeStamp};
    }

    static {
        aauo = SFStatsDBOQuests$PlayerHighscoreQuestResultsTable.khr();
    }
}

