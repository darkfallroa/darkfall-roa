// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.party;

public enum SFPartyQuestOfferResults {
    TARGET_PLAYER_ACCEPTED_QUEST_OFFER,
    TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER,
    TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER,
    YOU_DO_NOT_HAVE_ACTIVE_QUESTS,
    YOU_ARE_NOT_A_MEMBER_IN_A_PARTY,
    YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS,
    YOU_CAN_NOT_OFFER_QUEST_TO_SELF,
    PARTY_IS_NOT_CREATED_YET,
    YOU_HAVE_ALREADY_A_PENDING_OFFER,
    INVALID_QUEST_NAME,
    ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY,
    YOU_ARE_IN_PLAYER_IGNORED_LIST,
    TARGET_PLAYER_IS_NOT_LOGGED_IN,
    TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY,
    TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE,
    TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED,
    TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS,
    TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE,
    TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE,
    TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS,
    TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS,
    TARGET_PLAYER_DOES_NOT_MEET_REQS,
    PLAYER_ALREAD_GETTING_A_QUEST,
    TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST,
    TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE,
    TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE;

    private static SFPartyQuestOfferResults[] dSj;

    public static final int getValueCount() {
        return dSj.length;
    }

    public static final SFPartyQuestOfferResults getValueByOrdinal(int n2) {
        return dSj[n2];
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFPartyQuestOfferResults.getValueCount();
    }

    static {
        dSj = (SFPartyQuestOfferResults[])SFPartyQuestOfferResults.class.getEnumConstants();
    }
}

