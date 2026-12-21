// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.quests;

public final class SFStatsDBOQuests$PlayerQuestResults
extends Enum {
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults GameID = new SFStatsDBOQuests$PlayerQuestResults("GameID", 0);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults WorldID = new SFStatsDBOQuests$PlayerQuestResults("WorldID", 1);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults CharacterID = new SFStatsDBOQuests$PlayerQuestResults("CharacterID", 2);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults QuestID = new SFStatsDBOQuests$PlayerQuestResults("QuestID", 3);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults LastSolvedSubQuest = new SFStatsDBOQuests$PlayerQuestResults("LastSolvedSubQuest", 4);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults QuestEndState = new SFStatsDBOQuests$PlayerQuestResults("QuestEndState", 5);
    public static final /* enum */ SFStatsDBOQuests$PlayerQuestResults TimeStamp = new SFStatsDBOQuests$PlayerQuestResults("TimeStamp", 6);
    private static final /* synthetic */ SFStatsDBOQuests$PlayerQuestResults[] aaup;

    public static SFStatsDBOQuests$PlayerQuestResults[] values() {
        return (SFStatsDBOQuests$PlayerQuestResults[])aaup.clone();
    }

    public static SFStatsDBOQuests$PlayerQuestResults valueOf(String string) {
        return Enum.valueOf(SFStatsDBOQuests$PlayerQuestResults.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBOQuests$PlayerQuestResults() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBOQuests$PlayerQuestResults[] khs() {
        return new SFStatsDBOQuests$PlayerQuestResults[]{GameID, WorldID, CharacterID, QuestID, LastSolvedSubQuest, QuestEndState, TimeStamp};
    }

    static {
        aaup = SFStatsDBOQuests$PlayerQuestResults.khs();
    }
}

