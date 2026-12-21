// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

class prp {
    static final /* synthetic */ int[] cbeh;
    static final /* synthetic */ int[] cbei;

    static {
        cbei = new int[SFMinimapMarker$MarkerTypes.values().length];
        try {
            prp.cbei[SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbei[SFMinimapMarker$MarkerTypes.QUEST_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbei[SFMinimapMarker$MarkerTypes.PORTALS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbei[SFMinimapMarker$MarkerTypes.FREE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbei[SFMinimapMarker$MarkerTypes.VENDOR.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cbeh = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            prp.cbeh[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

