// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.stats.StatsQuestMessageTypes;

class evk {
    static final /* synthetic */ int[] fDs;

    static {
        fDs = new int[StatsQuestMessageTypes.values().length];
        try {
            evk.fDs[StatsQuestMessageTypes.StoreActiveQuest.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            evk.fDs[StatsQuestMessageTypes.SetActiveCurrentSubQuest.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            evk.fDs[StatsQuestMessageTypes.UpdateQuestState.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

