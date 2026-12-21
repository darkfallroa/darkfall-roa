// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class iy {
    static final /* synthetic */ int[] oH;
    static final /* synthetic */ int[] oI;

    static {
        oI = new int[SFMinimapMarker$MarkerTypes.values().length];
        try {
            iy.oI[SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oI[SFMinimapMarker$MarkerTypes.QUEST_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oI[SFMinimapMarker$MarkerTypes.PORTALS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oI[SFMinimapMarker$MarkerTypes.FREE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oI[SFMinimapMarker$MarkerTypes.VENDOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            iy.oH[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oH[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iy.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

