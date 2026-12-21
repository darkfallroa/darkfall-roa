// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

public final class SFQuestDefinition$QuestTypes
extends Enum {
    public static final /* enum */ SFQuestDefinition$QuestTypes COMPLEX_QUEST = new SFQuestDefinition$QuestTypes("COMPLEX_QUEST", 0);
    public static final /* enum */ SFQuestDefinition$QuestTypes CREATE_OBJECT_QUEST = new SFQuestDefinition$QuestTypes("CREATE_OBJECT_QUEST", 1);
    public static final /* enum */ SFQuestDefinition$QuestTypes DELIVERY_QUEST = new SFQuestDefinition$QuestTypes("DELIVERY_QUEST", 2);
    public static final /* enum */ SFQuestDefinition$QuestTypes GATHER_QUEST = new SFQuestDefinition$QuestTypes("GATHER_QUEST", 3);
    public static final /* enum */ SFQuestDefinition$QuestTypes KILL_QUEST = new SFQuestDefinition$QuestTypes("KILL_QUEST", 4);
    public static final /* enum */ SFQuestDefinition$QuestTypes TALK_QUEST = new SFQuestDefinition$QuestTypes("TALK_QUEST", 5);
    public static final /* enum */ SFQuestDefinition$QuestTypes USE_OBJECT_ON_OBJECT_QUEST = new SFQuestDefinition$QuestTypes("USE_OBJECT_ON_OBJECT_QUEST", 6);
    public static final /* enum */ SFQuestDefinition$QuestTypes USE_SKILL_ON_OBJECT_QUEST = new SFQuestDefinition$QuestTypes("USE_SKILL_ON_OBJECT_QUEST", 7);
    public static SFQuestDefinition$QuestTypes[] Values;
    private static final /* synthetic */ SFQuestDefinition$QuestTypes[] aanp;

    public static SFQuestDefinition$QuestTypes[] values() {
        return (SFQuestDefinition$QuestTypes[])aanp.clone();
    }

    public static SFQuestDefinition$QuestTypes valueOf(String string) {
        return Enum.valueOf(SFQuestDefinition$QuestTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFQuestDefinition$QuestTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFQuestDefinition$QuestTypes.getValueCount();
    }

    public static final SFQuestDefinition$QuestTypes getValueByOrdinal(int n) {
        return Values[n];
    }

    private static /* synthetic */ SFQuestDefinition$QuestTypes[] kef() {
        return new SFQuestDefinition$QuestTypes[]{COMPLEX_QUEST, CREATE_OBJECT_QUEST, DELIVERY_QUEST, GATHER_QUEST, KILL_QUEST, TALK_QUEST, USE_OBJECT_ON_OBJECT_QUEST, USE_SKILL_ON_OBJECT_QUEST};
    }

    static {
        aanp = SFQuestDefinition$QuestTypes.kef();
        Values = (SFQuestDefinition$QuestTypes[])SFQuestDefinition$QuestTypes.class.getEnumConstants();
    }
}

