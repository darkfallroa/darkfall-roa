// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;

class ggc {
    static final /* synthetic */ int[] emh;
    static final /* synthetic */ int[] Ky;
    static final /* synthetic */ int[] clV;

    static {
        clV = new int[SFQuestAcceptVerifyResults.values().length];
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENTS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.QUEST_ALREADY_ACTIVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.QUEST_ALREADY_SOLVED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.MAX_ACTIVE_QUESTS_REACHED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_QUESTS.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.clV[SFQuestAcceptVerifyResults.QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        Ky = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            ggc.Ky[SFConfirmationDialogConstants$ButtonTypes.ACCEPT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.Ky[SFConfirmationDialogConstants$ButtonTypes.DECLINE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        emh = new int[SFPartyQuestOfferResults.values().length];
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_ACCEPTED_QUEST_OFFER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_LOGGED_IN.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOU_ARE_IN_PLAYER_IGNORED_LIST.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOU_CAN_NOT_OFFER_QUEST_TO_SELF.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.PARTY_IS_NOT_CREATED_YET.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.YOU_HAVE_ALREADY_A_PENDING_OFFER.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggc.emh[SFPartyQuestOfferResults.TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

