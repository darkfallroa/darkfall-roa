// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public class aha {
    public static final /* synthetic */ int[] awJ;
    public static final /* synthetic */ int[] oH;

    static {
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            aha.oH[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.oH[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        awJ = new int[QuestMarkerTypes.values().length];
        try {
            aha.awJ[QuestMarkerTypes.None.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.RewardMarkerType.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestTalkMarkerType.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestDeliveryMarkerType.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestKillMarkerType.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestUseSkillMarkerType.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestGatherMarkerType.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aha.awJ[QuestMarkerTypes.QuestSearchMarkerType.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

