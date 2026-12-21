// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.party;

public final class SFPartyQuestOfferResults
extends Enum {
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_ACCEPTED_QUEST_OFFER = new SFPartyQuestOfferResults("TARGET_PLAYER_ACCEPTED_QUEST_OFFER", 0);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER = new SFPartyQuestOfferResults("TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER", 1);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER = new SFPartyQuestOfferResults("TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER", 2);
    public static final /* enum */ SFPartyQuestOfferResults YOU_DO_NOT_HAVE_ACTIVE_QUESTS = new SFPartyQuestOfferResults("YOU_DO_NOT_HAVE_ACTIVE_QUESTS", 3);
    public static final /* enum */ SFPartyQuestOfferResults YOU_ARE_NOT_A_MEMBER_IN_A_PARTY = new SFPartyQuestOfferResults("YOU_ARE_NOT_A_MEMBER_IN_A_PARTY", 4);
    public static final /* enum */ SFPartyQuestOfferResults YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS = new SFPartyQuestOfferResults("YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS", 5);
    public static final /* enum */ SFPartyQuestOfferResults YOU_CAN_NOT_OFFER_QUEST_TO_SELF = new SFPartyQuestOfferResults("YOU_CAN_NOT_OFFER_QUEST_TO_SELF", 6);
    public static final /* enum */ SFPartyQuestOfferResults PARTY_IS_NOT_CREATED_YET = new SFPartyQuestOfferResults("PARTY_IS_NOT_CREATED_YET", 7);
    public static final /* enum */ SFPartyQuestOfferResults YOU_HAVE_ALREADY_A_PENDING_OFFER = new SFPartyQuestOfferResults("YOU_HAVE_ALREADY_A_PENDING_OFFER", 8);
    public static final /* enum */ SFPartyQuestOfferResults INVALID_QUEST_NAME = new SFPartyQuestOfferResults("INVALID_QUEST_NAME", 9);
    public static final /* enum */ SFPartyQuestOfferResults ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY = new SFPartyQuestOfferResults("ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY", 10);
    public static final /* enum */ SFPartyQuestOfferResults YOU_ARE_IN_PLAYER_IGNORED_LIST = new SFPartyQuestOfferResults("YOU_ARE_IN_PLAYER_IGNORED_LIST", 11);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_IS_NOT_LOGGED_IN = new SFPartyQuestOfferResults("TARGET_PLAYER_IS_NOT_LOGGED_IN", 12);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY = new SFPartyQuestOfferResults("TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY", 13);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE = new SFPartyQuestOfferResults("TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE", 14);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED = new SFPartyQuestOfferResults("TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED", 15);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS = new SFPartyQuestOfferResults("TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS", 16);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE = new SFPartyQuestOfferResults("TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE", 17);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE = new SFPartyQuestOfferResults("TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE", 18);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS = new SFPartyQuestOfferResults("TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS", 19);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS = new SFPartyQuestOfferResults("TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS", 20);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_DOES_NOT_MEET_REQS = new SFPartyQuestOfferResults("TARGET_PLAYER_DOES_NOT_MEET_REQS", 21);
    public static final /* enum */ SFPartyQuestOfferResults PLAYER_ALREAD_GETTING_A_QUEST = new SFPartyQuestOfferResults("PLAYER_ALREAD_GETTING_A_QUEST", 22);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST = new SFPartyQuestOfferResults("TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST", 23);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE = new SFPartyQuestOfferResults("TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE", 24);
    public static final /* enum */ SFPartyQuestOfferResults TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE = new SFPartyQuestOfferResults("TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE", 25);
    private static SFPartyQuestOfferResults[] ajch;
    private static final /* synthetic */ SFPartyQuestOfferResults[] ajci;

    public static SFPartyQuestOfferResults[] values() {
        return (SFPartyQuestOfferResults[])ajci.clone();
    }

    public static SFPartyQuestOfferResults valueOf(String string) {
        return Enum.valueOf(SFPartyQuestOfferResults.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPartyQuestOfferResults() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return ajch.length;
    }

    public static final SFPartyQuestOfferResults getValueByOrdinal(int n) {
        return ajch[n];
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFPartyQuestOfferResults.getValueCount();
    }

    private static /* synthetic */ SFPartyQuestOfferResults[] lin() {
        return new SFPartyQuestOfferResults[]{TARGET_PLAYER_ACCEPTED_QUEST_OFFER, TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER, TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER, YOU_DO_NOT_HAVE_ACTIVE_QUESTS, YOU_ARE_NOT_A_MEMBER_IN_A_PARTY, YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS, YOU_CAN_NOT_OFFER_QUEST_TO_SELF, PARTY_IS_NOT_CREATED_YET, YOU_HAVE_ALREADY_A_PENDING_OFFER, INVALID_QUEST_NAME, ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY, YOU_ARE_IN_PLAYER_IGNORED_LIST, TARGET_PLAYER_IS_NOT_LOGGED_IN, TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY, TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE, TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED, TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS, TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE, TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS, TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS, TARGET_PLAYER_DOES_NOT_MEET_REQS, PLAYER_ALREAD_GETTING_A_QUEST, TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST, TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE, TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE};
    }

    static {
        ajci = SFPartyQuestOfferResults.lin();
        ajch = (SFPartyQuestOfferResults[])SFPartyQuestOfferResults.class.getEnumConstants();
    }
}

