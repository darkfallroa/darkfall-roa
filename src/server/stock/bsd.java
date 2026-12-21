// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;

class bsd {
    static final /* synthetic */ int[] awJ;

    static {
        awJ = new int[QuestMarkerTypes.values().length];
        try {
            bsd.awJ[QuestMarkerTypes.RewardMarkerType.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestTalkMarkerType.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestDeliveryMarkerType.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestKillMarkerType.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestUseSkillMarkerType.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestGatherMarkerType.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bsd.awJ[QuestMarkerTypes.QuestSearchMarkerType.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

