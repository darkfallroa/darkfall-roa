// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForParty$CommandTypes;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;

class dbi {
    static final /* synthetic */ int[] emg;
    static final /* synthetic */ int[] emh;

    static {
        emh = new int[SFPartyQuestOfferResults.values().length];
        try {
            dbi.emh[SFPartyQuestOfferResults.PARTY_IS_NOT_CREATED_YET.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emh[SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emh[SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emh[SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        emg = new int[SFChatProxyForParty$CommandTypes.values().length];
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTYCREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.INVITE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTY_INVITE_PLAYER_BY_PSOGUID.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTYLEAVE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.WAYPOINTREMOVE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.WAYPOINT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTYOFFERALL.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTYOFFER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dbi.emg[SFChatProxyForParty$CommandTypes.PARTY_TOGGLE_DISPLAY.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

