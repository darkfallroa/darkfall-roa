// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class aqx {
    static final /* synthetic */ int[] fzq;

    static {
        fzq = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            aqx.fzq[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aqx.fzq[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aqx.fzq[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aqx.fzq[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

