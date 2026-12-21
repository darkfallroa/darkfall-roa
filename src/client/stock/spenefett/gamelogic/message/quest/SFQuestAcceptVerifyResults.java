// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.quest;

public final class SFQuestAcceptVerifyResults
extends Enum {
    public static final /* enum */ SFQuestAcceptVerifyResults SUCCESSFULL = new SFQuestAcceptVerifyResults("SUCCESSFULL", 0);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENTS = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENTS", 1);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS", 2);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS", 3);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT", 4);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE", 5);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS = new SFQuestAcceptVerifyResults("PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS", 6);
    public static final /* enum */ SFQuestAcceptVerifyResults QUEST_ALREADY_ACTIVE = new SFQuestAcceptVerifyResults("QUEST_ALREADY_ACTIVE", 7);
    public static final /* enum */ SFQuestAcceptVerifyResults QUEST_ALREADY_SOLVED = new SFQuestAcceptVerifyResults("QUEST_ALREADY_SOLVED", 8);
    public static final /* enum */ SFQuestAcceptVerifyResults QUEST_NEEDS_MORE_SOLVED_QUESTS = new SFQuestAcceptVerifyResults("QUEST_NEEDS_MORE_SOLVED_QUESTS", 9);
    public static final /* enum */ SFQuestAcceptVerifyResults QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS = new SFQuestAcceptVerifyResults("QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS", 10);
    public static final /* enum */ SFQuestAcceptVerifyResults MAX_ACTIVE_QUESTS_REACHED = new SFQuestAcceptVerifyResults("MAX_ACTIVE_QUESTS_REACHED", 11);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_ALREAD_GETTING_A_QUEST = new SFQuestAcceptVerifyResults("PLAYER_ALREAD_GETTING_A_QUEST", 12);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE = new SFQuestAcceptVerifyResults("PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE", 13);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE = new SFQuestAcceptVerifyResults("PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE", 14);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_HAS_ALREADY_A_TRAINING_QUEST = new SFQuestAcceptVerifyResults("PLAYER_HAS_ALREADY_A_TRAINING_QUEST", 15);
    public static final /* enum */ SFQuestAcceptVerifyResults PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE = new SFQuestAcceptVerifyResults("PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE", 16);
    public static final /* enum */ SFQuestAcceptVerifyResults QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE = new SFQuestAcceptVerifyResults("QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE", 17);
    public static SFQuestAcceptVerifyResults[] Values;
    private static final /* synthetic */ SFQuestAcceptVerifyResults[] ajhe;

    public static SFQuestAcceptVerifyResults[] values() {
        return (SFQuestAcceptVerifyResults[])ajhe.clone();
    }

    public static SFQuestAcceptVerifyResults valueOf(String string) {
        return Enum.valueOf(SFQuestAcceptVerifyResults.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFQuestAcceptVerifyResults() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFQuestAcceptVerifyResults.getValueCount();
    }

    public static final SFQuestAcceptVerifyResults getValueByOrdinal(int n) {
        if (SFQuestAcceptVerifyResults.isValidOrdinal(n)) {
            return Values[n];
        }
        assert (false);
        return SUCCESSFULL;
    }

    private static /* synthetic */ SFQuestAcceptVerifyResults[] ljs() {
        return new SFQuestAcceptVerifyResults[]{SUCCESSFULL, PLAYER_DOES_NOT_MEET_REQUIREMENTS, PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS, PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS, PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT, PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE, PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS, QUEST_ALREADY_ACTIVE, QUEST_ALREADY_SOLVED, QUEST_NEEDS_MORE_SOLVED_QUESTS, QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS, MAX_ACTIVE_QUESTS_REACHED, PLAYER_ALREAD_GETTING_A_QUEST, PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE, PLAYER_HAS_ALREADY_A_TRAINING_QUEST, PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE, QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE};
    }

    static {
        ajhe = SFQuestAcceptVerifyResults.ljs();
        Values = (SFQuestAcceptVerifyResults[])SFQuestAcceptVerifyResults.class.getEnumConstants();
    }
}

