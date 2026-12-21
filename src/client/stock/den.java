// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;

public class den {
    public static final /* synthetic */ int[] viy;

    static {
        viy = new int[QuestMarkerTypes.values().length];
        try {
            den.viy[QuestMarkerTypes.RewardMarkerType.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestTalkMarkerType.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestDeliveryMarkerType.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestKillMarkerType.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestUseSkillMarkerType.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestGatherMarkerType.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            den.viy[QuestMarkerTypes.QuestSearchMarkerType.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

