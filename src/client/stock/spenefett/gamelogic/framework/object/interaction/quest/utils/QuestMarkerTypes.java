// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.utils;

import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public final class QuestMarkerTypes
extends Enum {
    public static final /* enum */ QuestMarkerTypes None = new QuestMarkerTypes("None", 0);
    public static final /* enum */ QuestMarkerTypes RewardMarkerType = new QuestMarkerTypes("RewardMarkerType", 1);
    public static final /* enum */ QuestMarkerTypes QuestTalkMarkerType = new QuestMarkerTypes("QuestTalkMarkerType", 2);
    public static final /* enum */ QuestMarkerTypes QuestDeliveryMarkerType = new QuestMarkerTypes("QuestDeliveryMarkerType", 3);
    public static final /* enum */ QuestMarkerTypes QuestKillMarkerType = new QuestMarkerTypes("QuestKillMarkerType", 4);
    public static final /* enum */ QuestMarkerTypes QuestUseSkillMarkerType = new QuestMarkerTypes("QuestUseSkillMarkerType", 5);
    public static final /* enum */ QuestMarkerTypes QuestGatherMarkerType = new QuestMarkerTypes("QuestGatherMarkerType", 6);
    public static final /* enum */ QuestMarkerTypes QuestSearchMarkerType = new QuestMarkerTypes("QuestSearchMarkerType", 7);
    public static QuestMarkerTypes[] Values;
    private static final /* synthetic */ QuestMarkerTypes[] obl;

    public static QuestMarkerTypes[] values() {
        return (QuestMarkerTypes[])obl.clone();
    }

    public static QuestMarkerTypes valueOf(String string) {
        return Enum.valueOf(QuestMarkerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private QuestMarkerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < QuestMarkerTypes.getValueCount();
    }

    public static final QuestMarkerTypes getValueByOrdinal(int n) {
        if (n < 0 || n >= QuestMarkerTypes.getValueCount()) {
            return null;
        }
        return Values[n];
    }

    public String getName() {
        switch (this.ordinal()) {
            case 0: {
                return "None";
            }
            case 1: {
                return "Target Reward";
            }
            case 2: {
                return "Target Talk";
            }
            case 3: {
                return "Target Delivery";
            }
            case 4: {
                return "Target Kill";
            }
            case 5: {
                return "Target Use Skill";
            }
            case 6: {
                return "Target Gather";
            }
            case 7: {
                return "Target Search";
            }
        }
        return "Unkown";
    }

    public static int getOrdinalByName(String string) {
        for (int i = 0; i < Values.length; ++i) {
            if (!Values[i].getName().equals(string)) continue;
            return Values[i].ordinal();
        }
        return -1;
    }

    public static QuestMarkerTypes getTargetVendorMarkerTypeFromQuestType(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        switch (sFQuestDefinition$QuestTypes) {
            case DELIVERY_QUEST: {
                return QuestDeliveryMarkerType;
            }
            case TALK_QUEST: {
                return QuestTalkMarkerType;
            }
            case GATHER_QUEST: 
            case USE_SKILL_ON_OBJECT_QUEST: 
            case KILL_QUEST: 
            case CREATE_OBJECT_QUEST: {
                return RewardMarkerType;
            }
        }
        assert (false) : "QuestType :" + String.valueOf((Object)sFQuestDefinition$QuestTypes);
        return RewardMarkerType;
    }

    private static /* synthetic */ QuestMarkerTypes[] fiu() {
        return new QuestMarkerTypes[]{None, RewardMarkerType, QuestTalkMarkerType, QuestDeliveryMarkerType, QuestKillMarkerType, QuestUseSkillMarkerType, QuestGatherMarkerType, QuestSearchMarkerType};
    }

    static {
        obl = QuestMarkerTypes.fiu();
        Values = (QuestMarkerTypes[])QuestMarkerTypes.class.getEnumConstants();
    }
}

