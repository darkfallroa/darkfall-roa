// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.quests;

public final class SFStatsDBOQuests$PlayerActiveQuestsTable
extends Enum {
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable GameID = new SFStatsDBOQuests$PlayerActiveQuestsTable("GameID", 0);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable WorldID = new SFStatsDBOQuests$PlayerActiveQuestsTable("WorldID", 1);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable CharacterID = new SFStatsDBOQuests$PlayerActiveQuestsTable("CharacterID", 2);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable QuestID = new SFStatsDBOQuests$PlayerActiveQuestsTable("QuestID", 3);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable CurrentSubQuest = new SFStatsDBOQuests$PlayerActiveQuestsTable("CurrentSubQuest", 4);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable VendorGiverName = new SFStatsDBOQuests$PlayerActiveQuestsTable("VendorGiverName", 5);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable ComplexQuestStartText = new SFStatsDBOQuests$PlayerActiveQuestsTable("ComplexQuestStartText", 6);
    public static final /* enum */ SFStatsDBOQuests$PlayerActiveQuestsTable ScheduledForRemoval = new SFStatsDBOQuests$PlayerActiveQuestsTable("ScheduledForRemoval", 7);
    private static final /* synthetic */ SFStatsDBOQuests$PlayerActiveQuestsTable[] aaun;

    public static SFStatsDBOQuests$PlayerActiveQuestsTable[] values() {
        return (SFStatsDBOQuests$PlayerActiveQuestsTable[])aaun.clone();
    }

    public static SFStatsDBOQuests$PlayerActiveQuestsTable valueOf(String string) {
        return Enum.valueOf(SFStatsDBOQuests$PlayerActiveQuestsTable.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStatsDBOQuests$PlayerActiveQuestsTable() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStatsDBOQuests$PlayerActiveQuestsTable[] khq() {
        return new SFStatsDBOQuests$PlayerActiveQuestsTable[]{GameID, WorldID, CharacterID, QuestID, CurrentSubQuest, VendorGiverName, ComplexQuestStartText, ScheduledForRemoval};
    }

    static {
        aaun = SFStatsDBOQuests$PlayerActiveQuestsTable.khq();
    }
}

