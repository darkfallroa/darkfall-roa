// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class irx {
    static final /* synthetic */ int[] oH;
    static final /* synthetic */ int[] oI;

    static {
        oI = new int[SFMinimapMarker$MarkerTypes.values().length];
        try {
            irx.oI[SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oI[SFMinimapMarker$MarkerTypes.QUEST_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oI[SFMinimapMarker$MarkerTypes.PORTALS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oI[SFMinimapMarker$MarkerTypes.FREE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oI[SFMinimapMarker$MarkerTypes.VENDOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        oH = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            irx.oH[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oH[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oH[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oH[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oH[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            irx.oH[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

