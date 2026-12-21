// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class dyk {
    public static final /* synthetic */ int[] aanv;
    public static final /* synthetic */ int[] aanw;

    static {
        aanw = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanw[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aanv = new int[SFMinimapMarker$MarkerTypes.values().length];
        try {
            dyk.aanv[SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanv[SFMinimapMarker$MarkerTypes.QUEST_ITEMS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanv[SFMinimapMarker$MarkerTypes.PORTALS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dyk.aanv[SFMinimapMarker$MarkerTypes.FREE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

