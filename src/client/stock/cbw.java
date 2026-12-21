// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;

class cbw {
    static final /* synthetic */ int[] oeq;
    static final /* synthetic */ int[] oer;

    static {
        oer = new int[SFQuestAcceptVerifyResults.values().length];
        try {
            cbw.oer[SFQuestAcceptVerifyResults.MAX_ACTIVE_QUESTS_REACHED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.QUEST_ALREADY_ACTIVE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_QUESTS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENTS.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oer[SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        oeq = new int[SFQuestDefinition$QuestTypes.values().length];
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.TALK_QUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cbw.oeq[SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

