// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFQuestConstants$QuestMarkerTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public class hht {
    public static final /* synthetic */ int[] hYH;
    public static final /* synthetic */ int[] oH;

    static {
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            hht.oH[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.oH[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        hYH = new int[SFQuestConstants$QuestMarkerTypes.values().length];
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.None.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.RewardMarkerType.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestTalkMarkerType.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestDeliveryMarkerType.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestKillMarkerType.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestUseSkillMarkerType.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestGatherMarkerType.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hht.hYH[SFQuestConstants$QuestMarkerTypes.QuestSearchMarkerType.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

