// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.stats.StatsQuestMessageTypes;

class ead {
    static final /* synthetic */ int[] aaum;

    static {
        aaum = new int[StatsQuestMessageTypes.values().length];
        try {
            ead.aaum[StatsQuestMessageTypes.StoreActiveQuest.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ead.aaum[StatsQuestMessageTypes.SetActiveCurrentSubQuest.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ead.aaum[StatsQuestMessageTypes.UpdateQuestState.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

