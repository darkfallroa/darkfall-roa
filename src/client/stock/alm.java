// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;

class alm {
    static final /* synthetic */ int[] etf;

    static {
        etf = new int[SFClanConquestOperationsResult.values().length];
        try {
            alm.etf[SFClanConquestOperationsResult.NO_RESULT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.GENERIC_ERROR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.CLAN_NOT_AT_WAR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.MEMBER_RANK_NOT_SUFFICIENT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alm.etf[SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

