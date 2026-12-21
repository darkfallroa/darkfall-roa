// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class puu {
    static final /* synthetic */ int[] cbov;
    static final /* synthetic */ int[] cbow;

    static {
        cbow = new int[SFMinimapMarker$MarkerTypes.values().length];
        try {
            puu.cbow[SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbow[SFMinimapMarker$MarkerTypes.QUEST_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbow[SFMinimapMarker$MarkerTypes.PORTALS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbow[SFMinimapMarker$MarkerTypes.FREE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbow[SFMinimapMarker$MarkerTypes.VENDOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cbov = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            puu.cbov[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

