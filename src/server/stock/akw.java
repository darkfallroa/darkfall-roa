// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.webgate.Filters$QuestFilters;

class akw {
    static final /* synthetic */ int[] aFc;
    static final /* synthetic */ int[] oH;

    static {
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            akw.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            akw.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            akw.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            akw.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aFc = new int[Filters$QuestFilters.values().length];
        try {
            akw.aFc[Filters$QuestFilters.Active.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            akw.aFc[Filters$QuestFilters.Solved.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

