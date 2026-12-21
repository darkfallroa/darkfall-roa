// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public enum SFClanConquestOperationsResult {
    NO_RESULT,
    OPERATION_SUCCESSFULL,
    GENERIC_ERROR,
    MEMBER_RANK_NOT_SUFFICIENT,
    PLAYER_NOT_CLANMEMBER,
    CLAN_NOT_AT_WAR,
    CONQUEST_CHALLENGE_ALREADY_RUNNING,
    CONQUEST_CHALLENGE_ALREADY_BEING_INITIATED,
    OTHER_CLAN_ALREADY_IN_CHALLENGE,
    NEUTRAL_CITY_ALREADY_TAKEN_OVER,
    NO_CITIES_AND_NOT_ENOUGH_GOLD_IN_CLANVAULT,
    OTHER_CLAN_HAS_RECENTLY_BEEN_IN_A_CHALLENGE;

    public static final SFClanConquestOperationsResult[] Values;

    public boolean isSuccessFull() {
        return this == OPERATION_SUCCESSFULL;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanConquestOperationsResult.getValueCount();
    }

    public static final SFClanConquestOperationsResult getValueByOrdinal(int n2) {
        if (!SFClanConquestOperationsResult.isValidOrdinal(n2)) {
            return NO_RESULT;
        }
        return Values[n2];
    }

    static {
        Values = (SFClanConquestOperationsResult[])SFClanConquestOperationsResult.class.getEnumConstants();
    }
}

