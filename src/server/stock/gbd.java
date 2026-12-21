// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;

public class gbd {
    public static final /* synthetic */ int[] hcC;

    static {
        hcC = new int[SFWebGateMessages$MessageTypes.values().length];
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DEGRATION_UNAVAILABLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TEMPORARY_BAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACTION_FAILED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CHANGES_SAVED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_CREATING.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_MEMBER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_ACCEPT_APPLICATIONS.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATED.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CREATION_FAILED.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_EXIST.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_ALREADY_SELECTED.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_EMPTY.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_INVALID.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CONFIG_UPDATE_FAILED.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ALLY.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_ENEMY.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_FRIEND.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_NEUTRAL.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_SET_AS_WEARY.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_ACCEPTED.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_CANCELED.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_REJECTED.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PEACE_OFFER_SENT.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_FROM.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_PEACE_OFFER_TO.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_START_ANOTHER_WAR.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_WAR_ALREADY_REQUESTED.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_WAR_TIMER_STARTED.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ANOTHER_WAR_IS_INITIATING.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_LOCKED_FOR_CONQUEST.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_POLITIC_STATE_ALREADY_SET.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOT_CORRECT_PREVIOUS_STATE.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TIME_STILL_FROZEN.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_TARGET_SAME.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_MORE_EXTERNAL_ALLOWED.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_DEMOTION_OPERATION_SUCCESSFULL.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_INVALID_INPUT_VALUES.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NEW_RANK_IS_THE_SAME.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL.ordinal()] = 60;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_GUARD_POLICY_STATE_ALREADY_SET.ordinal()] = 61;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST.ordinal()] = 62;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST.ordinal()] = 63;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_CLAN_MEMBER.ordinal()] = 64;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_DOES_NOT_OWN_CITY.ordinal()] = 65;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE.ordinal()] = 66;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE.ordinal()] = 67;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_SUCCESSFULL.ordinal()] = 68;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL.ordinal()] = 69;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_REQUESTS_CANCELED.ordinal()] = 70;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_BANNED.ordinal()] = 71;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_KOS_LIST.ordinal()] = 72;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_KOS_LIST.ordinal()] = 73;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST.ordinal()] = 74;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN.ordinal()] = 75;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_HAS_CLAN.ordinal()] = 76;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY.ordinal()] = 77;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL.ordinal()] = 78;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME.ordinal()] = 79;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD.ordinal()] = 80;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_MEMBER.ordinal()] = 81;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_IN_KOS_LIST.ordinal()] = 82;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_NOT_IN_KOS_LIST.ordinal()] = 83;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_KOS_LIST_IS_FULL.ordinal()] = 84;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING.ordinal()] = 85;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ACCEPTED.ordinal()] = 86;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED.ordinal()] = 87;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_REJECTED.ordinal()] = 88;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF.ordinal()] = 89;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_DOES_NOT_EXIST.ordinal()] = 90;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST.ordinal()] = 91;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST.ordinal()] = 92;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST.ordinal()] = 93;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST.ordinal()] = 94;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST.ordinal()] = 95;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST.ordinal()] = 96;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_FRIENDS.ordinal()] = 97;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED.ordinal()] = 98;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_BANNED.ordinal()] = 99;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_BANNED.ordinal()] = 100;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_UNBANNED.ordinal()] = 101;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN.ordinal()] = 102;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_EXIST.ordinal()] = 103;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_MAYOR_EXIST.ordinal()] = 104;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_ADDED.ordinal()] = 105;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MAYOR_REMOVED.ordinal()] = 106;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY.ordinal()] = 107;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_RANK_ALREADY_CHANGED.ordinal()] = 108;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_PROMOTION_OPERATION_SUCCESSFULL.ordinal()] = 109;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 110;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE.ordinal()] = 111;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_MEMBER.ordinal()] = 112;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER.ordinal()] = 113;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN.ordinal()] = 114;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR.ordinal()] = 115;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST.ordinal()] = 116;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST.ordinal()] = 117;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST.ordinal()] = 118;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER.ordinal()] = 119;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER.ordinal()] = 120;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST.ordinal()] = 121;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST.ordinal()] = 122;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_REJECT_REQUEST.ordinal()] = 123;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER.ordinal()] = 124;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST.ordinal()] = 125;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST.ordinal()] = 126;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_QUEST_CANCELED.ordinal()] = 127;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MAX_CHARACTERS_REACHED.ordinal()] = 128;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES.ordinal()] = 129;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOTE_UPDATED.ordinal()] = 130;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOTE_DELETED.ordinal()] = 131;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOTE_ADDED.ordinal()] = 132;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST.ordinal()] = 133;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST.ordinal()] = 134;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE.ordinal()] = 135;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_DO_NOT_OWN_THE_HOUSE.ordinal()] = 136;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_A_TENANT.ordinal()] = 137;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TENANT_KICKED_SUCCESS.ordinal()] = 138;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_NOT_A_TENANT.ordinal()] = 139;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TENANT_REMOVED_SUCCESS.ordinal()] = 140;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ALREADY_BEING_REMOVED.ordinal()] = 141;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT.ordinal()] = 142;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT.ordinal()] = 143;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT.ordinal()] = 144;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED.ordinal()] = 145;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS.ordinal()] = 146;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST.ordinal()] = 147;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE.ordinal()] = 148;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON.ordinal()] = 149;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_NOOB_CAN_NOT_CREATE_CLAN.ordinal()] = 150;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_FORTRESSES.ordinal()] = 151;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_WARS.ordinal()] = 152;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_SPENT.ordinal()] = 153;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_CHALLENGES_GOLD_EARNED.ordinal()] = 154;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_STATIONS.ordinal()] = 155;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_VILLAGES.ordinal()] = 156;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_CONTRIBUTED.ordinal()] = 157;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_TAG_PLAYERS_WITHDRAWN.ordinal()] = 158;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_DISABLED.ordinal()] = 159;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY.ordinal()] = 160;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_VALID.ordinal()] = 161;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL.ordinal()] = 162;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL.ordinal()] = 163;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL.ordinal()] = 164;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS.ordinal()] = 165;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET.ordinal()] = 166;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET.ordinal()] = 167;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID.ordinal()] = 168;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_GOLD.ordinal()] = 169;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE.ordinal()] = 170;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS.ordinal()] = 171;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_ALREADY_SET.ordinal()] = 172;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL.ordinal()] = 173;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SUCCESSFULL.ordinal()] = 174;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_BANK_POLICY_STATE_ALREADY_SET.ordinal()] = 175;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL.ordinal()] = 176;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gbd.hcC[SFWebGateMessages$MessageTypes.MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER.ordinal()] = 177;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

