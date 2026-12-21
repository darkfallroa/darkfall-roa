// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanOperationsResult
extends Enum {
    public static final /* enum */ SFClanOperationsResult NO_RESULT = new SFClanOperationsResult("NO_RESULT", 0);
    public static final /* enum */ SFClanOperationsResult OPERATION_SUCCESSFULL = new SFClanOperationsResult("OPERATION_SUCCESSFULL", 1);
    public static final /* enum */ SFClanOperationsResult PROMOTION_OPERATION_SUCCESSFULL = new SFClanOperationsResult("PROMOTION_OPERATION_SUCCESSFULL", 2);
    public static final /* enum */ SFClanOperationsResult DEMOTION_OPERATION_SUCCESSFULL = new SFClanOperationsResult("DEMOTION_OPERATION_SUCCESSFULL", 3);
    public static final /* enum */ SFClanOperationsResult OPERATION_UNSUCCESSFULL = new SFClanOperationsResult("OPERATION_UNSUCCESSFULL", 4);
    public static final /* enum */ SFClanOperationsResult TARGET_PLAYER_NOT_CLANMEMBER = new SFClanOperationsResult("TARGET_PLAYER_NOT_CLANMEMBER", 5);
    public static final /* enum */ SFClanOperationsResult TARGET_PLAYER_ALREADY_MEMBER = new SFClanOperationsResult("TARGET_PLAYER_ALREADY_MEMBER", 6);
    public static final /* enum */ SFClanOperationsResult PLAYER_ALREADY_BANNED = new SFClanOperationsResult("PLAYER_ALREADY_BANNED", 7);
    public static final /* enum */ SFClanOperationsResult SOURCE_PLAYER_IN_KILL_ON_SIGHT_LIST = new SFClanOperationsResult("SOURCE_PLAYER_IN_KILL_ON_SIGHT_LIST", 8);
    public static final /* enum */ SFClanOperationsResult TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST = new SFClanOperationsResult("TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST", 9);
    public static final /* enum */ SFClanOperationsResult PLAYER_IS_NOT_BANNED = new SFClanOperationsResult("PLAYER_IS_NOT_BANNED", 10);
    public static final /* enum */ SFClanOperationsResult PLAYER_UNBANNED = new SFClanOperationsResult("PLAYER_UNBANNED", 11);
    public static final /* enum */ SFClanOperationsResult PLAYER_APPLICATION_ALREADY_HANDLED = new SFClanOperationsResult("PLAYER_APPLICATION_ALREADY_HANDLED", 12);
    public static final /* enum */ SFClanOperationsResult PLAYER_APPLICATION_ACCEPTED = new SFClanOperationsResult("PLAYER_APPLICATION_ACCEPTED", 13);
    public static final /* enum */ SFClanOperationsResult PLAYER_APPLICATION_REJECTED = new SFClanOperationsResult("PLAYER_APPLICATION_REJECTED", 14);
    public static final /* enum */ SFClanOperationsResult TARGET_PLAYER_BANNED = new SFClanOperationsResult("TARGET_PLAYER_BANNED", 15);
    public static final /* enum */ SFClanOperationsResult SOURCE_PLAYER_BANNED = new SFClanOperationsResult("SOURCE_PLAYER_BANNED", 16);
    public static final /* enum */ SFClanOperationsResult PLAYER_ALREADY_HAS_CLAN = new SFClanOperationsResult("PLAYER_ALREADY_HAS_CLAN", 17);
    public static final /* enum */ SFClanOperationsResult REQUESTING_PLAYER_NOT_CLANMEMBER = new SFClanOperationsResult("REQUESTING_PLAYER_NOT_CLANMEMBER", 18);
    public static final /* enum */ SFClanOperationsResult ACCESS_DEGRATION_UNAVAILABLE = new SFClanOperationsResult("ACCESS_DEGRATION_UNAVAILABLE", 19);
    public static final /* enum */ SFClanOperationsResult INVALID_ACCESS_LEVEL = new SFClanOperationsResult("INVALID_ACCESS_LEVEL", 20);
    public static final /* enum */ SFClanOperationsResult INVALID_OPERATION = new SFClanOperationsResult("INVALID_OPERATION", 21);
    public static final /* enum */ SFClanOperationsResult TIME_STILL_FROZEN = new SFClanOperationsResult("TIME_STILL_FROZEN", 22);
    public static final /* enum */ SFClanOperationsResult CAN_NOT_START_ANOTHER_WAR = new SFClanOperationsResult("CAN_NOT_START_ANOTHER_WAR", 23);
    public static final /* enum */ SFClanOperationsResult NOT_CORRECT_PREVIOUS_STATE = new SFClanOperationsResult("NOT_CORRECT_PREVIOUS_STATE", 24);
    public static final /* enum */ SFClanOperationsResult STATE_ALREADY_SET = new SFClanOperationsResult("STATE_ALREADY_SET", 25);
    public static final /* enum */ SFClanOperationsResult CLAN_LOCKED_FOR_CONQUEST = new SFClanOperationsResult("CLAN_LOCKED_FOR_CONQUEST", 26);
    public static final /* enum */ SFClanOperationsResult CLAN_SET_AS_ALLY = new SFClanOperationsResult("CLAN_SET_AS_ALLY", 27);
    public static final /* enum */ SFClanOperationsResult CLAN_SET_AS_ENEMY = new SFClanOperationsResult("CLAN_SET_AS_ENEMY", 28);
    public static final /* enum */ SFClanOperationsResult CLAN_SET_AS_NEUTRAL = new SFClanOperationsResult("CLAN_SET_AS_NEUTRAL", 29);
    public static final /* enum */ SFClanOperationsResult CLAN_SET_AS_FRIEND = new SFClanOperationsResult("CLAN_SET_AS_FRIEND", 30);
    public static final /* enum */ SFClanOperationsResult CLAN_SET_AS_WEARY = new SFClanOperationsResult("CLAN_SET_AS_WEARY", 31);
    public static final /* enum */ SFClanOperationsResult PEACE_OFFER_SENT = new SFClanOperationsResult("PEACE_OFFER_SENT", 32);
    public static final /* enum */ SFClanOperationsResult PEACE_OFFER_CANCELED = new SFClanOperationsResult("PEACE_OFFER_CANCELED", 33);
    public static final /* enum */ SFClanOperationsResult PEACE_OFFER_REJECTED = new SFClanOperationsResult("PEACE_OFFER_REJECTED", 34);
    public static final /* enum */ SFClanOperationsResult PEACE_OFFER_ACCEPTED = new SFClanOperationsResult("PEACE_OFFER_ACCEPTED", 35);
    public static final /* enum */ SFClanOperationsResult NO_PEACE_OFFER_FROM = new SFClanOperationsResult("NO_PEACE_OFFER_FROM", 36);
    public static final /* enum */ SFClanOperationsResult NO_PEACE_OFFER_TO = new SFClanOperationsResult("NO_PEACE_OFFER_TO", 37);
    public static final /* enum */ SFClanOperationsResult LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH = new SFClanOperationsResult("LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH", 38);
    public static final /* enum */ SFClanOperationsResult PLAYER_RANK_ALREADY_CHANGED = new SFClanOperationsResult("PLAYER_RANK_ALREADY_CHANGED", 39);
    public static final /* enum */ SFClanOperationsResult OPERATION_NEEDS_HIGHER_RANK = new SFClanOperationsResult("OPERATION_NEEDS_HIGHER_RANK", 40);
    public static final /* enum */ SFClanOperationsResult NEW_RANK_IS_THE_SAME = new SFClanOperationsResult("NEW_RANK_IS_THE_SAME", 41);
    public static final /* enum */ SFClanOperationsResult CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST = new SFClanOperationsResult("CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST", 42);
    public static final /* enum */ SFClanOperationsResult NOT_ENOUGH_GOLD_TO_START_A_WAR = new SFClanOperationsResult("NOT_ENOUGH_GOLD_TO_START_A_WAR", 43);
    public static final /* enum */ SFClanOperationsResult WAR_ALREADY_REQUESTED = new SFClanOperationsResult("WAR_ALREADY_REQUESTED", 44);
    public static final /* enum */ SFClanOperationsResult ANOTHER_WAR_ALREADY_REQUESTED = new SFClanOperationsResult("ANOTHER_WAR_ALREADY_REQUESTED", 45);
    public static final /* enum */ SFClanOperationsResult WAR_TIMER_STARTED = new SFClanOperationsResult("WAR_TIMER_STARTED", 46);
    public static final /* enum */ SFClanOperationsResult PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN = new SFClanOperationsResult("PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN", 47);
    public static final /* enum */ SFClanOperationsResult TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED = new SFClanOperationsResult("TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED", 48);
    public static final /* enum */ SFClanOperationsResult CANNOT_CHANGE_ROLE_YOU_DO_NOT_HOLD = new SFClanOperationsResult("CANNOT_CHANGE_ROLE_YOU_DO_NOT_HOLD", 49);
    public static final /* enum */ SFClanOperationsResult DIRECTOR_ROLE_REQUIRES_SUPREME_GENERAL = new SFClanOperationsResult("DIRECTOR_ROLE_REQUIRES_SUPREME_GENERAL", 50);
    public static final /* enum */ SFClanOperationsResult TARGET_PLAYER_ON_TUTORIAL_ISLAND = new SFClanOperationsResult("TARGET_PLAYER_ON_TUTORIAL_ISLAND", 51);
    public static SFClanOperationsResult[] Values;
    private static final /* synthetic */ SFClanOperationsResult[] lka;

    public static SFClanOperationsResult[] values() {
        return (SFClanOperationsResult[])lka.clone();
    }

    public static SFClanOperationsResult valueOf(String string) {
        return Enum.valueOf(SFClanOperationsResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanOperationsResult() {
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
        return n >= 0 && n < SFClanOperationsResult.getValueCount();
    }

    public static final SFClanOperationsResult getValueByOrdinal(int n) {
        if (SFClanOperationsResult.isValidOrdinal(n)) {
            return Values[n];
        }
        assert (false) : "Invalid Ordinal [" + n + "].Check Code";
        return NO_RESULT;
    }

    private static /* synthetic */ SFClanOperationsResult[] egz() {
        return new SFClanOperationsResult[]{NO_RESULT, OPERATION_SUCCESSFULL, PROMOTION_OPERATION_SUCCESSFULL, DEMOTION_OPERATION_SUCCESSFULL, OPERATION_UNSUCCESSFULL, TARGET_PLAYER_NOT_CLANMEMBER, TARGET_PLAYER_ALREADY_MEMBER, PLAYER_ALREADY_BANNED, SOURCE_PLAYER_IN_KILL_ON_SIGHT_LIST, TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST, PLAYER_IS_NOT_BANNED, PLAYER_UNBANNED, PLAYER_APPLICATION_ALREADY_HANDLED, PLAYER_APPLICATION_ACCEPTED, PLAYER_APPLICATION_REJECTED, TARGET_PLAYER_BANNED, SOURCE_PLAYER_BANNED, PLAYER_ALREADY_HAS_CLAN, REQUESTING_PLAYER_NOT_CLANMEMBER, ACCESS_DEGRATION_UNAVAILABLE, INVALID_ACCESS_LEVEL, INVALID_OPERATION, TIME_STILL_FROZEN, CAN_NOT_START_ANOTHER_WAR, NOT_CORRECT_PREVIOUS_STATE, STATE_ALREADY_SET, CLAN_LOCKED_FOR_CONQUEST, CLAN_SET_AS_ALLY, CLAN_SET_AS_ENEMY, CLAN_SET_AS_NEUTRAL, CLAN_SET_AS_FRIEND, CLAN_SET_AS_WEARY, PEACE_OFFER_SENT, PEACE_OFFER_CANCELED, PEACE_OFFER_REJECTED, PEACE_OFFER_ACCEPTED, NO_PEACE_OFFER_FROM, NO_PEACE_OFFER_TO, LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH, PLAYER_RANK_ALREADY_CHANGED, OPERATION_NEEDS_HIGHER_RANK, NEW_RANK_IS_THE_SAME, CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST, NOT_ENOUGH_GOLD_TO_START_A_WAR, WAR_ALREADY_REQUESTED, ANOTHER_WAR_ALREADY_REQUESTED, WAR_TIMER_STARTED, PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN, TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED, CANNOT_CHANGE_ROLE_YOU_DO_NOT_HOLD, DIRECTOR_ROLE_REQUIRES_SUPREME_GENERAL, TARGET_PLAYER_ON_TUTORIAL_ISLAND};
    }

    static {
        lka = SFClanOperationsResult.egz();
        Values = (SFClanOperationsResult[])SFClanOperationsResult.class.getEnumConstants();
    }
}

