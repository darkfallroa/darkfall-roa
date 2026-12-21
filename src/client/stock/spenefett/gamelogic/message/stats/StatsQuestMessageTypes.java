// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.stats;

public final class StatsQuestMessageTypes
extends Enum {
    public static final /* enum */ StatsQuestMessageTypes StoreActiveQuest = new StatsQuestMessageTypes("StoreActiveQuest", 0);
    public static final /* enum */ StatsQuestMessageTypes UpdateQuestState = new StatsQuestMessageTypes("UpdateQuestState", 1);
    public static final /* enum */ StatsQuestMessageTypes SetActiveCurrentSubQuest = new StatsQuestMessageTypes("SetActiveCurrentSubQuest", 2);
    private static final /* synthetic */ StatsQuestMessageTypes[] ajwq;

    public static StatsQuestMessageTypes[] values() {
        return (StatsQuestMessageTypes[])ajwq.clone();
    }

    public static StatsQuestMessageTypes valueOf(String string) {
        return Enum.valueOf(StatsQuestMessageTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private StatsQuestMessageTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ StatsQuestMessageTypes[] lol() {
        return new StatsQuestMessageTypes[]{StoreActiveQuest, UpdateQuestState, SetActiveCurrentSubQuest};
    }

    static {
        ajwq = StatsQuestMessageTypes.lol();
    }
}

