// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;

class alo {
    static final /* synthetic */ int[] eub;

    static {
        eub = new int[SFClanConquestOperationsResult.values().length];
        try {
            alo.eub[SFClanConquestOperationsResult.NO_RESULT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GENERIC_ERROR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_NOT_AT_WAR.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CONQUEST_CHALLENGE_ALREADY_RUNNING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.OTHER_CLAN_ALREADY_IN_CHALLENGE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER_GLYPH.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.MEMBER_RANK_NOT_SUFFICIENT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_TOO_SMALL_TO_START_A_CHALLENGE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_IMMUNE.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_CHALLENGE_RACE_UNKNOWN.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_LOCKED_BY_SIEGE.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GATEWAY_GLYPH_NOT_CONTROLLED.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.TOO_SOON_TO_START_ANOTHER_CHALLENGE.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_ALREADY_OWNS_CITY.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_ALREADY_CONTROLS_GLYPH.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_OWNED_BY_ALLIED_CLAN.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.ATTACKER_CLAN_IS_PROTECTED.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_BATTLE_ALREADY_RUNNING.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_GLYPH_PROTECTED.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_WINDOW_CLOSED.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_NOT_ENOUGH_PLAYERS.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RUNE_DECLARE_NO_ANSWER.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.NOT_ENOUGH_GOLD_IN_CLANVAULT.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.MAX_ATTACKERS_PER_CITY_REACHED.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CANNOT_JOIN_CHALLENGE_AT_THIS_TIME.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.MAX_CITY_DEFENCE_CHALLENGES_REACHED.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.CLAN_IS_INVULNERABLE.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.GLYPH_CHALLENGE_STARTED_SUCCESSFULLY.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            alo.eub[SFClanConquestOperationsResult.RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

