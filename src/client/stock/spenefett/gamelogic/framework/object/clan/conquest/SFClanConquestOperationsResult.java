// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public final class SFClanConquestOperationsResult
extends Enum {
    public static final /* enum */ SFClanConquestOperationsResult NO_RESULT = new SFClanConquestOperationsResult("NO_RESULT", 0);
    public static final /* enum */ SFClanConquestOperationsResult OPERATION_SUCCESSFULL = new SFClanConquestOperationsResult("OPERATION_SUCCESSFULL", 1);
    public static final /* enum */ SFClanConquestOperationsResult GENERIC_ERROR = new SFClanConquestOperationsResult("GENERIC_ERROR", 2);
    public static final /* enum */ SFClanConquestOperationsResult MEMBER_RANK_NOT_SUFFICIENT = new SFClanConquestOperationsResult("MEMBER_RANK_NOT_SUFFICIENT", 3);
    public static final /* enum */ SFClanConquestOperationsResult PLAYER_NOT_CLANMEMBER = new SFClanConquestOperationsResult("PLAYER_NOT_CLANMEMBER", 4);
    public static final /* enum */ SFClanConquestOperationsResult PLAYER_NOT_CLANMEMBER_GLYPH = new SFClanConquestOperationsResult("PLAYER_NOT_CLANMEMBER_GLYPH", 5);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_NOT_AT_WAR = new SFClanConquestOperationsResult("CLAN_NOT_AT_WAR", 6);
    public static final /* enum */ SFClanConquestOperationsResult CONQUEST_CHALLENGE_ALREADY_RUNNING = new SFClanConquestOperationsResult("CONQUEST_CHALLENGE_ALREADY_RUNNING", 7);
    public static final /* enum */ SFClanConquestOperationsResult CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED = new SFClanConquestOperationsResult("CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED", 8);
    public static final /* enum */ SFClanConquestOperationsResult OTHER_CLAN_ALREADY_IN_CHALLENGE = new SFClanConquestOperationsResult("OTHER_CLAN_ALREADY_IN_CHALLENGE", 9);
    public static final /* enum */ SFClanConquestOperationsResult NEUTRAL_CITY_ALREADY_TAKEN_OVER = new SFClanConquestOperationsResult("NEUTRAL_CITY_ALREADY_TAKEN_OVER", 10);
    public static final /* enum */ SFClanConquestOperationsResult NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT = new SFClanConquestOperationsResult("NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT", 11);
    public static final /* enum */ SFClanConquestOperationsResult OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE = new SFClanConquestOperationsResult("OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE", 12);
    public static final /* enum */ SFClanConquestOperationsResult MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED = new SFClanConquestOperationsResult("MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED", 13);
    public static final /* enum */ SFClanConquestOperationsResult MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED = new SFClanConquestOperationsResult("MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED", 14);
    public static final /* enum */ SFClanConquestOperationsResult MAX_ATTACKERS_PER_CITY_REACHED = new SFClanConquestOperationsResult("MAX_ATTACKERS_PER_CITY_REACHED", 15);
    public static final /* enum */ SFClanConquestOperationsResult MAX_CITY_DEFENCE_CHALLENGES_REACHED = new SFClanConquestOperationsResult("MAX_CITY_DEFENCE_CHALLENGES_REACHED", 16);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_TOO_SMALL_TO_START_A_CHALLENGE = new SFClanConquestOperationsResult("CLAN_TOO_SMALL_TO_START_A_CHALLENGE", 17);
    public static final /* enum */ SFClanConquestOperationsResult CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES = new SFClanConquestOperationsResult("CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES", 18);
    public static final /* enum */ SFClanConquestOperationsResult NOT_ENOUGH_GOLD_IN_CLANVAULT = new SFClanConquestOperationsResult("NOT_ENOUGH_GOLD_IN_CLANVAULT", 19);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_ALREADY_OWNS_CITY = new SFClanConquestOperationsResult("CLAN_ALREADY_OWNS_CITY", 20);
    public static final /* enum */ SFClanConquestOperationsResult DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY = new SFClanConquestOperationsResult("DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY", 21);
    public static final /* enum */ SFClanConquestOperationsResult CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN = new SFClanConquestOperationsResult("CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN", 22);
    public static final /* enum */ SFClanConquestOperationsResult ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS = new SFClanConquestOperationsResult("ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS", 23);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE = new SFClanConquestOperationsResult("CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE", 24);
    public static final /* enum */ SFClanConquestOperationsResult CANNOT_JOIN_CHALLENGE_AT_THIS_TIME = new SFClanConquestOperationsResult("CANNOT_JOIN_CHALLENGE_AT_THIS_TIME", 25);
    public static final /* enum */ SFClanConquestOperationsResult TOO_SOON_TO_START_ANOTHER_CHALLENGE = new SFClanConquestOperationsResult("TOO_SOON_TO_START_ANOTHER_CHALLENGE", 26);
    public static final /* enum */ SFClanConquestOperationsResult ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED = new SFClanConquestOperationsResult("ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED", 27);
    public static final /* enum */ SFClanConquestOperationsResult CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW = new SFClanConquestOperationsResult("CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW", 28);
    public static final /* enum */ SFClanConquestOperationsResult CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION = new SFClanConquestOperationsResult("CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION", 29);
    public static final /* enum */ SFClanConquestOperationsResult CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME = new SFClanConquestOperationsResult("CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME", 30);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN = new SFClanConquestOperationsResult("GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN", 31);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_IS_INVULNERABLE = new SFClanConquestOperationsResult("CLAN_IS_INVULNERABLE", 32);
    public static final /* enum */ SFClanConquestOperationsResult CLAN_ALREADY_CONTROLS_GLYPH = new SFClanConquestOperationsResult("CLAN_ALREADY_CONTROLS_GLYPH", 33);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_CHALLENGE_STARTED_SUCCESSFULLY = new SFClanConquestOperationsResult("GLYPH_CHALLENGE_STARTED_SUCCESSFULLY", 34);
    public static final /* enum */ SFClanConquestOperationsResult RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS = new SFClanConquestOperationsResult("RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS", 35);
    public static final /* enum */ SFClanConquestOperationsResult RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS = new SFClanConquestOperationsResult("RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS", 36);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_IMMUNE = new SFClanConquestOperationsResult("GLYPH_IMMUNE", 37);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_CHALLENGE_RACE_UNKNOWN = new SFClanConquestOperationsResult("GLYPH_CHALLENGE_RACE_UNKNOWN", 38);
    public static final /* enum */ SFClanConquestOperationsResult GATEWAY_GLYPH_NOT_CONTROLLED = new SFClanConquestOperationsResult("GATEWAY_GLYPH_NOT_CONTROLLED", 39);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_LOCKED_BY_SIEGE = new SFClanConquestOperationsResult("GLYPH_LOCKED_BY_SIEGE", 40);
    public static final /* enum */ SFClanConquestOperationsResult RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH = new SFClanConquestOperationsResult("RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH", 41);
    public static final /* enum */ SFClanConquestOperationsResult GLYPH_OWNED_BY_ALLIED_CLAN = new SFClanConquestOperationsResult("GLYPH_OWNED_BY_ALLIED_CLAN", 42);
    public static final /* enum */ SFClanConquestOperationsResult ATTACKER_CLAN_IS_PROTECTED = new SFClanConquestOperationsResult("ATTACKER_CLAN_IS_PROTECTED", 43);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_BATTLE_ALREADY_RUNNING = new SFClanConquestOperationsResult("RUNE_BATTLE_ALREADY_RUNNING", 44);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_GLYPH_PROTECTED = new SFClanConquestOperationsResult("RUNE_GLYPH_PROTECTED", 45);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_WINDOW_CLOSED = new SFClanConquestOperationsResult("RUNE_WINDOW_CLOSED", 46);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_NOT_ENOUGH_PLAYERS = new SFClanConquestOperationsResult("RUNE_NOT_ENOUGH_PLAYERS", 47);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_GLYPH_UNAVAILABLE = new SFClanConquestOperationsResult("RUNE_GLYPH_UNAVAILABLE", 48);
    public static final /* enum */ SFClanConquestOperationsResult RUNE_DECLARE_NO_ANSWER = new SFClanConquestOperationsResult("RUNE_DECLARE_NO_ANSWER", 49);
    public static final SFClanConquestOperationsResult[] Values;
    private static final /* synthetic */ SFClanConquestOperationsResult[] lxo;

    public static SFClanConquestOperationsResult[] values() {
        return (SFClanConquestOperationsResult[])lxo.clone();
    }

    public static SFClanConquestOperationsResult valueOf(String string) {
        return Enum.valueOf(SFClanConquestOperationsResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestOperationsResult() {
        void var2_-1;
        void var1_-1;
    }

    public boolean isSuccessFull() {
        return this == OPERATION_SUCCESSFULL;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanConquestOperationsResult.getValueCount();
    }

    public static final SFClanConquestOperationsResult getValueByOrdinal(int n) {
        if (!SFClanConquestOperationsResult.isValidOrdinal(n)) {
            return NO_RESULT;
        }
        return Values[n];
    }

    private static /* synthetic */ SFClanConquestOperationsResult[] eqg() {
        return new SFClanConquestOperationsResult[]{NO_RESULT, OPERATION_SUCCESSFULL, GENERIC_ERROR, MEMBER_RANK_NOT_SUFFICIENT, PLAYER_NOT_CLANMEMBER, PLAYER_NOT_CLANMEMBER_GLYPH, CLAN_NOT_AT_WAR, CONQUEST_CHALLENGE_ALREADY_RUNNING, CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED, OTHER_CLAN_ALREADY_IN_CHALLENGE, NEUTRAL_CITY_ALREADY_TAKEN_OVER, NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT, OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE, MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED, MAX_ACTIVE_DEFENDER_CHALLENGES_REACHED, MAX_ATTACKERS_PER_CITY_REACHED, MAX_CITY_DEFENCE_CHALLENGES_REACHED, CLAN_TOO_SMALL_TO_START_A_CHALLENGE, CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES, NOT_ENOUGH_GOLD_IN_CLANVAULT, CLAN_ALREADY_OWNS_CITY, DEFENDER_DOES_NOT_OWN_CHALLENGED_CITY, CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN, ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS, CLAN_IS_ATTACKER_FOR_ANOTHER_CHALLENGE, CANNOT_JOIN_CHALLENGE_AT_THIS_TIME, TOO_SOON_TO_START_ANOTHER_CHALLENGE, ATTACKERS_CANNOT_REJOIN_AFTER_BEING_REMOVED, CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW, CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION, CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME, GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN, CLAN_IS_INVULNERABLE, CLAN_ALREADY_CONTROLS_GLYPH, GLYPH_CHALLENGE_STARTED_SUCCESSFULLY, RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS, RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS, GLYPH_IMMUNE, GLYPH_CHALLENGE_RACE_UNKNOWN, GATEWAY_GLYPH_NOT_CONTROLLED, GLYPH_LOCKED_BY_SIEGE, RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH, GLYPH_OWNED_BY_ALLIED_CLAN, ATTACKER_CLAN_IS_PROTECTED, RUNE_BATTLE_ALREADY_RUNNING, RUNE_GLYPH_PROTECTED, RUNE_WINDOW_CLOSED, RUNE_NOT_ENOUGH_PLAYERS, RUNE_GLYPH_UNAVAILABLE, RUNE_DECLARE_NO_ANSWER};
    }

    static {
        lxo = SFClanConquestOperationsResult.eqg();
        Values = (SFClanConquestOperationsResult[])SFClanConquestOperationsResult.class.getEnumConstants();
    }
}

