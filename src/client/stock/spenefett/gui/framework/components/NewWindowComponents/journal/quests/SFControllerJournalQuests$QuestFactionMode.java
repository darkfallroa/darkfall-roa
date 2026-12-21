// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents.journal.quests;

public final class SFControllerJournalQuests$QuestFactionMode
extends Enum {
    public static final /* enum */ SFControllerJournalQuests$QuestFactionMode ACTIVE_QUESTS = new SFControllerJournalQuests$QuestFactionMode("ACTIVE_QUESTS", 0);
    public static final /* enum */ SFControllerJournalQuests$QuestFactionMode SOLVED_QUESTS = new SFControllerJournalQuests$QuestFactionMode("SOLVED_QUESTS", 1);
    private static final /* synthetic */ SFControllerJournalQuests$QuestFactionMode[] ayqp;

    public static SFControllerJournalQuests$QuestFactionMode[] values() {
        return (SFControllerJournalQuests$QuestFactionMode[])ayqp.clone();
    }

    public static SFControllerJournalQuests$QuestFactionMode valueOf(String string) {
        return Enum.valueOf(SFControllerJournalQuests$QuestFactionMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFControllerJournalQuests$QuestFactionMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFControllerJournalQuests$QuestFactionMode[] pgq() {
        return new SFControllerJournalQuests$QuestFactionMode[]{ACTIVE_QUESTS, SOLVED_QUESTS};
    }

    static {
        ayqp = SFControllerJournalQuests$QuestFactionMode.pgq();
    }
}

