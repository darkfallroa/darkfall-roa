// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.utils;

import spenefett.gamelogic.framework.object.interaction.quest.utils.SFQuestConstants;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public final class SFQuestConstants$QuestMarkerTypes
extends Enum {
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes None;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes RewardMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestTalkMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestDeliveryMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestKillMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestUseSkillMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestGatherMarkerType;
    public static final /* enum */ SFQuestConstants$QuestMarkerTypes QuestSearchMarkerType;
    public static SFQuestConstants$QuestMarkerTypes[] Values;
    private static final /* synthetic */ SFQuestConstants$QuestMarkerTypes[] obp;
    static final /* synthetic */ boolean obq;

    public static SFQuestConstants$QuestMarkerTypes[] values() {
        return (SFQuestConstants$QuestMarkerTypes[])obp.clone();
    }

    public static SFQuestConstants$QuestMarkerTypes valueOf(String string) {
        return Enum.valueOf(SFQuestConstants$QuestMarkerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFQuestConstants$QuestMarkerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFQuestConstants$QuestMarkerTypes.getValueCount();
    }

    public static final SFQuestConstants$QuestMarkerTypes getValueByOrdinal(int n) {
        if (n < 0 || n >= SFQuestConstants$QuestMarkerTypes.getValueCount()) {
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

    public static SFQuestConstants$QuestMarkerTypes getTargetVendorMarkerTypeFromQuestType(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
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
        if (!obq) {
            throw new AssertionError((Object)("QuestType :" + String.valueOf((Object)sFQuestDefinition$QuestTypes)));
        }
        return RewardMarkerType;
    }

    private static /* synthetic */ SFQuestConstants$QuestMarkerTypes[] fiv() {
        return new SFQuestConstants$QuestMarkerTypes[]{None, RewardMarkerType, QuestTalkMarkerType, QuestDeliveryMarkerType, QuestKillMarkerType, QuestUseSkillMarkerType, QuestGatherMarkerType, QuestSearchMarkerType};
    }

    static {
        obq = !SFQuestConstants.class.desiredAssertionStatus();
        None = new SFQuestConstants$QuestMarkerTypes("None", 0);
        RewardMarkerType = new SFQuestConstants$QuestMarkerTypes("RewardMarkerType", 1);
        QuestTalkMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestTalkMarkerType", 2);
        QuestDeliveryMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestDeliveryMarkerType", 3);
        QuestKillMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestKillMarkerType", 4);
        QuestUseSkillMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestUseSkillMarkerType", 5);
        QuestGatherMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestGatherMarkerType", 6);
        QuestSearchMarkerType = new SFQuestConstants$QuestMarkerTypes("QuestSearchMarkerType", 7);
        obp = SFQuestConstants$QuestMarkerTypes.fiv();
        Values = (SFQuestConstants$QuestMarkerTypes[])SFQuestConstants$QuestMarkerTypes.class.getEnumConstants();
    }
}

