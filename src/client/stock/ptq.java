// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

class ptq {
    static final /* synthetic */ int[] cbmw;

    static {
        cbmw = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ptq.cbmw[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

