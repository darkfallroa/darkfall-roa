// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

public enum SFQuestDefinition$QuestTypes {
    COMPLEX_QUEST,
    CREATE_OBJECT_QUEST,
    DELIVERY_QUEST,
    GATHER_QUEST,
    KILL_QUEST,
    TALK_QUEST,
    USE_OBJECT_ON_OBJECT_QUEST,
    USE_SKILL_ON_OBJECT_QUEST;

    public static SFQuestDefinition$QuestTypes[] Values;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFQuestDefinition$QuestTypes.getValueCount();
    }

    public static final SFQuestDefinition$QuestTypes getValueByOrdinal(int n2) {
        return Values[n2];
    }

    static {
        Values = (SFQuestDefinition$QuestTypes[])SFQuestDefinition$QuestTypes.class.getEnumConstants();
    }
}

