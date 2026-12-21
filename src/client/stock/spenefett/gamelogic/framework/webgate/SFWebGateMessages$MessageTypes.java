// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public final class SFWebGateMessages$MessageTypes
extends Enum {
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACCESS_DENIED = new SFWebGateMessages$MessageTypes("MESSAGE_ACCESS_DENIED", 0);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS = new SFWebGateMessages$MessageTypes("MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS", 1);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TEMPORARY_BAN = new SFWebGateMessages$MessageTypes("MESSAGE_TEMPORARY_BAN", 2);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACTION_FAILED = new SFWebGateMessages$MessageTypes("MESSAGE_ACTION_FAILED", 3);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SYSTEM_ERROR_MESSAGE = new SFWebGateMessages$MessageTypes("MESSAGE_SYSTEM_ERROR_MESSAGE", 4);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC", 5);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MAX_CHARACTERS_REACHED = new SFWebGateMessages$MessageTypes("MESSAGE_MAX_CHARACTERS_REACHED", 6);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES = new SFWebGateMessages$MessageTypes("MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES", 7);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOTE_UPDATED = new SFWebGateMessages$MessageTypes("MESSAGE_NOTE_UPDATED", 8);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOTE_DELETED = new SFWebGateMessages$MessageTypes("MESSAGE_NOTE_DELETED", 9);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOTE_ADDED = new SFWebGateMessages$MessageTypes("MESSAGE_NOTE_ADDED", 10);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_RESULT = new SFWebGateMessages$MessageTypes("MESSAGE_NO_RESULT", 11);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_INVALID_ACCESS_LEVEL = new SFWebGateMessages$MessageTypes("MESSAGE_INVALID_ACCESS_LEVEL", 12);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER = new SFWebGateMessages$MessageTypes("MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER", 13);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_INVALID_INPUT_VALUES = new SFWebGateMessages$MessageTypes("MESSAGE_INVALID_INPUT_VALUES", 14);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_INVALID_OPERATION = new SFWebGateMessages$MessageTypes("MESSAGE_INVALID_OPERATION", 15);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MISSING_INVALID_ATTRIBUTES = new SFWebGateMessages$MessageTypes("MESSAGE_MISSING_INVALID_ATTRIBUTES", 16);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_OPERATION_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_OPERATION_SUCCESSFULL", 17);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_OPERATION_UNSUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_OPERATION_UNSUCCESSFULL", 18);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH = new SFWebGateMessages$MessageTypes("MESSAGE_LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH", 19);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_REQUESTS_CANCELED = new SFWebGateMessages$MessageTypes("MESSAGE_REQUESTS_CANCELED", 20);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_UNKNOWN_ERROR = new SFWebGateMessages$MessageTypes("MESSAGE_UNKNOWN_ERROR", 21);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_UNKNOWN_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_UNKNOWN_REQUEST", 22);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TIME_STILL_FROZEN = new SFWebGateMessages$MessageTypes("MESSAGE_TIME_STILL_FROZEN", 23);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS = new SFWebGateMessages$MessageTypes("MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS", 24);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS = new SFWebGateMessages$MessageTypes("MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS", 25);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_MORE_EXTERNAL_ALLOWED = new SFWebGateMessages$MessageTypes("MESSAGE_NO_MORE_EXTERNAL_ALLOWED", 26);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CHANGES_SAVED = new SFWebGateMessages$MessageTypes("MESSAGE_CHANGES_SAVED", 27);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN", 28);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE", 29);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT", 30);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ALREADY_CREATING = new SFWebGateMessages$MessageTypes("MESSAGE_ALREADY_CREATING", 31);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ALREADY_MEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_ALREADY_MEMBER", 32);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN", 33);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF = new SFWebGateMessages$MessageTypes("MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF", 34);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_ACCEPT_APPLICATIONS = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_ACCEPT_APPLICATIONS", 35);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_CREATED = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_CREATED", 36);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_CREATION_FAILED = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_CREATION_FAILED", 37);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS", 38);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_DOES_NOT_EXIST = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_DOES_NOT_EXIST", 39);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_LOCKED_FOR_CONQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_LOCKED_FOR_CONQUEST", 40);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_NAME_ALREADY_SELECTED = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_NAME_ALREADY_SELECTED", 41);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_NAME_EMPTY = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_NAME_EMPTY", 42);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_NAME_INVALID = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_NAME_INVALID", 43);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_CONFIG_UPDATE_FAILED = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_CONFIG_UPDATE_FAILED", 44);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST", 45);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_SET_AS_ALLY = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_SET_AS_ALLY", 46);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_SET_AS_ENEMY = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_SET_AS_ENEMY", 47);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_SET_AS_FRIEND = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_SET_AS_FRIEND", 48);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_SET_AS_NEUTRAL = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_SET_AS_NEUTRAL", 49);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_SET_AS_WEARY = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_SET_AS_WEARY", 50);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_TARGET_SAME = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_TARGET_SAME", 51);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_DEMOTION_OPERATION_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_DEMOTION_OPERATION_SUCCESSFULL", 52);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NEW_RANK_IS_THE_SAME = new SFWebGateMessages$MessageTypes("MESSAGE_NEW_RANK_IS_THE_SAME", 53);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_PEACE_OFFER_FROM = new SFWebGateMessages$MessageTypes("MESSAGE_NO_PEACE_OFFER_FROM", 54);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_PEACE_OFFER_TO = new SFWebGateMessages$MessageTypes("MESSAGE_NO_PEACE_OFFER_TO", 55);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CAN_NOT_START_ANOTHER_WAR = new SFWebGateMessages$MessageTypes("MESSAGE_CAN_NOT_START_ANOTHER_WAR", 56);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR = new SFWebGateMessages$MessageTypes("MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR", 57);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_WAR_ALREADY_REQUESTED = new SFWebGateMessages$MessageTypes("MESSAGE_WAR_ALREADY_REQUESTED", 58);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_WAR_TIMER_STARTED = new SFWebGateMessages$MessageTypes("MESSAGE_WAR_TIMER_STARTED", 59);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ANOTHER_WAR_IS_INITIATING = new SFWebGateMessages$MessageTypes("MESSAGE_ANOTHER_WAR_IS_INITIATING", 60);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN", 61);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOT_CORRECT_PREVIOUS_STATE = new SFWebGateMessages$MessageTypes("MESSAGE_NOT_CORRECT_PREVIOUS_STATE", 62);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_OPERATION_NEEDS_HIGHER_RANK = new SFWebGateMessages$MessageTypes("MESSAGE_OPERATION_NEEDS_HIGHER_RANK", 63);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL", 64);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST", 65);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST", 66);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_CLAN_MEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_CLAN_MEMBER", 67);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN", 68);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL", 69);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PEACE_OFFER_ACCEPTED = new SFWebGateMessages$MessageTypes("MESSAGE_PEACE_OFFER_ACCEPTED", 70);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PEACE_OFFER_CANCELED = new SFWebGateMessages$MessageTypes("MESSAGE_PEACE_OFFER_CANCELED", 71);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PEACE_OFFER_REJECTED = new SFWebGateMessages$MessageTypes("MESSAGE_PEACE_OFFER_REJECTED", 72);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PEACE_OFFER_SENT = new SFWebGateMessages$MessageTypes("MESSAGE_PEACE_OFFER_SENT", 73);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_ALREADY_BANNED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_ALREADY_BANNED", 74);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_IN_KOS_LIST", 75);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_IN_KOS_LIST", 76);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST", 77);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN", 78);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_ALREADY_HAS_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_ALREADY_HAS_CLAN", 79);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY = new SFWebGateMessages$MessageTypes("MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY", 80);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL", 81);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME", 82);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD", 83);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_ALREADY_MEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_ALREADY_MEMBER", 84);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_ALREADY_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_ALREADY_IN_KOS_LIST", 85);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_NOT_IN_KOS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_NOT_IN_KOS_LIST", 86);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_KOS_LIST_IS_FULL = new SFWebGateMessages$MessageTypes("MESSAGE_KOS_LIST_IS_FULL", 87);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ERROR_IN_PROCESSING = new SFWebGateMessages$MessageTypes("MESSAGE_ERROR_IN_PROCESSING", 88);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_APPLICATION_ACCEPTED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_APPLICATION_ACCEPTED", 89);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED", 90);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_APPLICATION_REJECTED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_APPLICATION_REJECTED", 91);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF", 92);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_DOES_NOT_EXIST = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_DOES_NOT_EXIST", 93);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST", 94);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST", 95);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST", 96);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST", 97);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST", 98);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST", 99);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ALREADY_FRIENDS = new SFWebGateMessages$MessageTypes("MESSAGE_ALREADY_FRIENDS", 100);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_IS_BANNED = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_IS_BANNED", 101);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_IS_BANNED = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_IS_BANNED", 102);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_IS_NOT_BANNED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_IS_NOT_BANNED", 103);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_UNBANNED = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_UNBANNED", 104);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN", 105);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MAYOR_EXIST = new SFWebGateMessages$MessageTypes("MESSAGE_MAYOR_EXIST", 106);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_MAYOR_EXIST = new SFWebGateMessages$MessageTypes("MESSAGE_NO_MAYOR_EXIST", 107);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MAYOR_ADDED = new SFWebGateMessages$MessageTypes("MESSAGE_MAYOR_ADDED", 108);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MAYOR_REMOVED = new SFWebGateMessages$MessageTypes("MESSAGE_MAYOR_REMOVED", 109);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY", 110);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PLAYER_RANK_ALREADY_CHANGED = new SFWebGateMessages$MessageTypes("MESSAGE_PLAYER_RANK_ALREADY_CHANGED", 111);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_PROMOTION_OPERATION_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_PROMOTION_OPERATION_SUCCESSFULL", 112);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER", 113);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_POLITIC_STATE_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_POLITIC_STATE_ALREADY_SET", 114);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_GUARD_POLICY_STATE_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_GUARD_POLICY_STATE_ALREADY_SET", 115);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_BANK_POLICY_STATE_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_BANK_POLICY_STATE_ALREADY_SET", 116);
    public static final /* enum */ SFWebGateMessages$MessageTypes TARGET_PLAYER_NOT_CLANMEMBER = new SFWebGateMessages$MessageTypes("TARGET_PLAYER_NOT_CLANMEMBER", 117);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_ALREADY_MEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_ALREADY_MEMBER", 118);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER", 119);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN", 120);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST", 121);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST", 122);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER = new SFWebGateMessages$MessageTypes("MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER", 123);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER = new SFWebGateMessages$MessageTypes("MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER", 124);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST", 125);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST", 126);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST", 127);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_REJECT_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_REJECT_REQUEST", 128);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER", 129);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST", 130);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_QUEST_CANCELED = new SFWebGateMessages$MessageTypes("MESSAGE_QUEST_CANCELED", 131);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST", 132);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST", 133);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CLAN_DOES_NOT_OWN_CITY = new SFWebGateMessages$MessageTypes("MESSAGE_CLAN_DOES_NOT_OWN_CITY", 134);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE", 135);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE", 136);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE = new SFWebGateMessages$MessageTypes("MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE", 137);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_DO_NOT_OWN_THE_HOUSE = new SFWebGateMessages$MessageTypes("MESSAGE_DO_NOT_OWN_THE_HOUSE", 138);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TARGET_PLAYER_NOT_A_TENANT = new SFWebGateMessages$MessageTypes("MESSAGE_TARGET_PLAYER_NOT_A_TENANT", 139);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TENANT_KICKED_SUCCESS = new SFWebGateMessages$MessageTypes("MESSAGE_TENANT_KICKED_SUCCESS", 140);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NO_TENANTS = new SFWebGateMessages$MessageTypes("MESSAGE_NO_TENANTS", 141);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SOURCE_PLAYER_NOT_A_TENANT = new SFWebGateMessages$MessageTypes("MESSAGE_SOURCE_PLAYER_NOT_A_TENANT", 142);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TENANT_REMOVED_SUCCESS = new SFWebGateMessages$MessageTypes("MESSAGE_TENANT_REMOVED_SUCCESS", 143);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ALREADY_BEING_REMOVED = new SFWebGateMessages$MessageTypes("MESSAGE_ALREADY_BEING_REMOVED", 144);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT = new SFWebGateMessages$MessageTypes("MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT", 145);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT = new SFWebGateMessages$MessageTypes("MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT", 146);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED = new SFWebGateMessages$MessageTypes("MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED", 147);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS = new SFWebGateMessages$MessageTypes("MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS", 148);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST = new SFWebGateMessages$MessageTypes("MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST", 149);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE = new SFWebGateMessages$MessageTypes("MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE", 150);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON = new SFWebGateMessages$MessageTypes("MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON", 151);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT = new SFWebGateMessages$MessageTypes("MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT", 152);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_NOOB_CAN_NOT_CREATE_CLAN = new SFWebGateMessages$MessageTypes("MESSAGE_NOOB_CAN_NOT_CREATE_CLAN", 153);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_FORTRESSES = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_FORTRESSES", 154);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_WARS = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_WARS", 155);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_CHALLENGES_GOLD_SPENT = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_CHALLENGES_GOLD_SPENT", 156);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_CHALLENGES_GOLD_EARNED = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_CHALLENGES_GOLD_EARNED", 157);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_STATIONS = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_STATIONS", 158);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_VILLAGES = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_VILLAGES", 159);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_PLAYERS_CONTRIBUTED = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_PLAYERS_CONTRIBUTED", 160);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_TAG_PLAYERS_WITHDRAWN = new SFWebGateMessages$MessageTypes("MESSAGE_TAG_PLAYERS_WITHDRAWN", 161);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SYSTEM_DISABLED = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SYSTEM_DISABLED", 162);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY", 163);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SKILL_IS_NOT_VALID = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SKILL_IS_NOT_VALID", 164);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL", 165);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL", 166);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL", 167);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS", 168);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET", 169);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET", 170);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID", 171);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_NOT_ENOUGH_GOLD = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_NOT_ENOUGH_GOLD", 172);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE", 173);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS", 174);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SKILL_ALREADY_SET = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SKILL_ALREADY_SET", 175);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_SUCCESSFULL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_SUCCESSFULL", 176);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL", 177);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_MEDITATION_POINTS_CAPPED_FOR_TRIAL = new SFWebGateMessages$MessageTypes("MESSAGE_MEDITATION_POINTS_CAPPED_FOR_TRIAL", 178);
    public static final /* enum */ SFWebGateMessages$MessageTypes MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER = new SFWebGateMessages$MessageTypes("MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER", 179);
    private static final /* synthetic */ SFWebGateMessages$MessageTypes[] abki;

    public static SFWebGateMessages$MessageTypes[] values() {
        return (SFWebGateMessages$MessageTypes[])abki.clone();
    }

    public static SFWebGateMessages$MessageTypes valueOf(String string) {
        return Enum.valueOf(SFWebGateMessages$MessageTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateMessages$MessageTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static String getMessage(SFWebGateMessages$MessageTypes sFWebGateMessages$MessageTypes, String ... stringArray) {
        if (stringArray == null) {
            stringArray = new String[]{"Default"};
        }
        if (stringArray.length == 0) {
            stringArray = new String[]{"Default"};
        }
        if (stringArray[0] == null) {
            stringArray = new String[]{"Default"};
        }
        switch (sFWebGateMessages$MessageTypes.ordinal()) {
            case 0: {
                return "You do not have the sufficient access to perform this operation.";
            }
            case 1: {
                return "Invalid username or password.(#3)";
            }
            case 2: {
                return "You have been temporarily banned, please check the email you have registered to this account for further details.(#3)";
            }
            case 3: {
                return "The previous action has failed, please try again or consult customer support.";
            }
            case 27: {
                return "Your changes have been saved.";
            }
            case 28: {
                return "You have already applied for membership with this clan.";
            }
            case 29: {
                return "Clan " + stringArray[0] + " does not accept applications from player characters of your race.";
            }
            case 30: {
                return "Your current alignment does not satisfy Clan's " + stringArray[0] + " requirements.";
            }
            case 31: {
                return "You are already engaged in the process of creating a Clan.";
            }
            case 32: {
                return "You are already a member of this Clan.";
            }
            case 33: {
                return "Your application has been sent to the Clan " + stringArray[0] + ".";
            }
            case 34: {
                return "You cannot perform this action on yourself.";
            }
            case 35: {
                return "Clan " + stringArray[0] + " is currently accepting applications.";
            }
            case 36: {
                return stringArray[0] + " has now been created.You are the Supreme General of this Clan.";
            }
            case 37: {
                return stringArray[0] + "'s creation Failed.Please contact someone about this error";
            }
            case 38: {
                return "The Clan" + stringArray[0] + " does not currently accept any applications.";
            }
            case 39: {
                return "This Clan does not exist.";
            }
            case 41: {
                return "A Clan with this name already exist.";
            }
            case 42: {
                return "Please select a clan name.";
            }
            case 43: {
                return "The Clan name you have chosen is invalid, please try again using only the appropriate characters.";
            }
            case 44: {
                return "Clan configuration update failed, please try again or contact customer support.";
            }
            case 5: {
                return "You may only use alphanumeric characters for a Clan name.";
            }
            case 45: {
                return "You can not demote yourself before you promote another player as a Supreme General.";
            }
            case 68: {
                return "You cannot create a Clan with a trial account.";
            }
            case 46: {
                return stringArray[0] + " is our new Ally.";
            }
            case 47: {
                return stringArray[0] + " is now our Enemy.";
            }
            case 48: {
                return stringArray[0] + " is now considered Friendly to us.";
            }
            case 49: {
                return stringArray[0] + " is now considered Neutral to us.";
            }
            case 50: {
                return stringArray[0] + " is now considered Wary to us.";
            }
            case 70: {
                return "We accepted an offer of peace from " + stringArray[0] + ".";
            }
            case 71: {
                return "We canceled our peace offer with " + stringArray[0] + ".";
            }
            case 72: {
                return "We rejected\u00a0 an offer of peace from " + stringArray[0] + ".";
            }
            case 73: {
                return "We have sent an offer of peace to " + stringArray[0] + ".";
            }
            case 54: {
                return "There is no offer of peace from " + stringArray[0] + ".";
            }
            case 55: {
                return "We have not sent an offer of peace to " + stringArray[0] + ".";
            }
            case 56: {
                return "We can not start a war with clan " + stringArray[0] + " until the current war timer ends.";
            }
            case 57: {
                return "Your clan does not have enough gold in the clan bank in order to declare a war against clan " + stringArray[0] + ".";
            }
            case 58: {
                return "Your clan has already declared a war against clan " + stringArray[0] + ". You must wait until the timer ends.";
            }
            case 59: {
                return "You successfully initiated a war against clan " + stringArray[0] + ". You must now wait until the timer ends. Battle well!";
            }
            case 60: {
                return "You can not initiate a war against clan " + stringArray[0] + ". There is already a war request pending.";
            }
            case 61: {
                return "Clan " + stringArray[0] + " has already initiated a war against us.";
            }
            case 40: {
                return "The Clan " + stringArray[0] + " is locked for conquest.";
            }
            case 114: {
                return "Political affiliation is already set for " + stringArray[0] + ".";
            }
            case 62: {
                return "The previous political affiliation with " + stringArray[0] + " is not correct.";
            }
            case 23: {
                return "You cannot take any political actions on " + stringArray[0] + ".You will need to wait.";
            }
            case 51: {
                return "You cannot perform this action on your Clan.";
            }
            case 24: {
                return "IP " + stringArray[0] + " Has Been Banned.State Will Reset In A Few Minutes.";
            }
            case 25: {
                return "Account " + stringArray[0] + " Has Been Banned.State Will Reset In A Few Minutes.";
            }
            case 26: {
                return "Player Has Created Already 5 ExternalConnections.";
            }
            case 52: {
                return stringArray[0] + " has been demoted.";
            }
            case 12: {
                return "You don't have the sufficient rank needed to perform this action.";
            }
            case 13: {
                return "You don't have the sufficient rank to perform this operation on player " + stringArray[0] + ".";
            }
            case 14: {
                return "System Error.Invalid Input Values.";
            }
            case 15: {
                return "Invalid action.";
            }
            case 16: {
                return "Missing Or Invalid Required Attributes. Please check and try again.";
            }
            case 53: {
                return "The new rank is the same as the old one.";
            }
            case 11: {
                return "No result.";
            }
            case 63: {
                return "You don't have the sufficient rank needed to perform this action.";
            }
            case 64: {
                return "The Guard policy has been changed.";
            }
            case 115: {
                return "The Guard policy has been already set to this state.";
            }
            case 65: {
                return "Player has been added in Clan's KOS List.";
            }
            case 66: {
                return "Player has been removed from Clan's KOS List.";
            }
            case 67: {
                return "Player is a Clan member.";
            }
            case 134: {
                return "The action failed because your clan does not control the city of " + stringArray[0] + " Anymore.";
            }
            case 19: {
                return "Operation failed because of different lawfulness or race alliances.";
            }
            case 135: {
                return "You have kicked " + stringArray[0] + " from the city of " + stringArray[1] + "'s BindStone.";
            }
            case 136: {
                return stringArray[0] + " Is not bound to the city of " + stringArray[1] + "'s BindStone.";
            }
            case 17: {
                return "Operation Successful.";
            }
            case 18: {
                return "Operation Unsuccessful.";
            }
            case 20: {
                return "All requests have been canceled.";
            }
            case 74: {
                return stringArray[0] + " is already banned.";
            }
            case 75: {
                return "You are in the Clan's KOS list.";
            }
            case 76: {
                return stringArray[0] + " is in our KOS list.";
            }
            case 77: {
                return stringArray[0] + " is not in our KOS list.";
            }
            case 78: {
                return "You are already a member of a Clan, please leave your clan if you wish to continue.";
            }
            case 79: {
                return stringArray[0] + " is already a member of a Clan.";
            }
            case 80: {
                return "You may only create one Clan per day.";
            }
            case 81: {
                return "You can only create a Clan using the in-game browser.";
            }
            case 82: {
                return "You are not logged into the game.";
            }
            case 83: {
                return "You don't have enough Gold.You need 2000 pieces of gold in order to create a Clan.";
            }
            case 84: {
                return "You are already a member of this Clan.";
            }
            case 85: {
                return "Player is already in KOS list.";
            }
            case 86: {
                return "Player is not in KOS list.";
            }
            case 87: {
                return "Clan's KOS list is full.";
            }
            case 88: {
                return "Error in processing.";
            }
            case 89: {
                return stringArray[0] + " Application Accepted.";
            }
            case 90: {
                return stringArray[0] + " Application Already Handled.";
            }
            case 91: {
                return stringArray[0] + " Application Rejected.";
            }
            case 92: {
                return "You cannot perform this action on yourself.";
            }
            case 93: {
                return "This player does not exist.";
            }
            case 95: {
                return "The target player is not in your ignore list.";
            }
            case 94: {
                return "The target player has been removed from your ignore list.";
            }
            case 96: {
                return stringArray[0] + " is already in your ignore list.";
            }
            case 97: {
                return stringArray[0] + " has successfully been added to your ignore list.";
            }
            case 98: {
                return "You are in " + stringArray[0] + "'s ignore list.";
            }
            case 99: {
                return "You have " + stringArray[0] + " in your ignore list.";
            }
            case 100: {
                return "You are already friends with player " + stringArray[0];
            }
            case 101: {
                return stringArray[0] + " is banned from the Clan.";
            }
            case 102: {
                return "You have been banned from this Clan.";
            }
            case 103: {
                return stringArray[0] + " player is not banned.";
            }
            case 104: {
                return stringArray[0] + " is no longer banned from the Clan.";
            }
            case 105: {
                return "You are not a member of this Clan.";
            }
            case 106: {
                return "There is already a mayor in our city of " + stringArray[0] + ".";
            }
            case 107: {
                return "There is no mayor in our city of " + stringArray[0] + ".";
            }
            case 108: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " has been appointed as the new Mayor of our city of " + string;
            }
            case 109: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " has been relieved from his duties as mayor of " + string;
            }
            case 110: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " is not a mayor in our city of " + string + ".";
            }
            case 111: {
                return "Player's rank has already been changed.";
            }
            case 112: {
                return stringArray[0] + " has been promoted.";
            }
            case 113: {
                return "You are not a member of this Clan.";
            }
            case 4: {
                return "System Error Message.";
            }
            case 118: {
                return "Player is already a member of a Clan.";
            }
            case 119: {
                return "This player is not a member of the Clan.";
            }
            case 120: {
                return stringArray[0] + " has been kicked from our clan.";
            }
            case 21: {
                return "Your request could not be processed. Please contact customer support.";
            }
            case 22: {
                return "Unknown Request.";
            }
            case 121: {
                return "You have sent a Friend request to  player " + stringArray[0] + ".";
            }
            case 122: {
                return "You have removed the player " + stringArray[0] + " from your Friends list.";
            }
            case 123: {
                return "There is no Friend request from " + stringArray[0] + ".";
            }
            case 124: {
                return "There is no Friend request to " + stringArray[0] + ".";
            }
            case 125: {
                return "There is already a pending friend request to player " + stringArray[0] + ".";
            }
            case 126: {
                return "There is a pending friend request from player " + stringArray[0] + ".";
            }
            case 128: {
                return "You have rejected the Friend request from " + stringArray[0] + ".";
            }
            case 129: {
                return "You have withdrawn a friend request to " + stringArray[0] + ".";
            }
            case 130: {
                return stringArray[0] + " has been added to your Friends list.";
            }
            case 127: {
                return stringArray[0] + " is not in your Friends list.";
            }
            case 131: {
                return stringArray[0] + " Quest Cancelled.";
            }
            case 6: {
                return "You have submitted more than the maximum number of allowed characters.";
            }
            case 7: {
                return "You cannot have more than 40 notes in your journal.";
            }
            case 8: {
                return "Your note has been updated.";
            }
            case 9: {
                return "Your note has been deleted.";
            }
            case 10: {
                return "Your note has been added.";
            }
            case 132: {
                return "You don't have this quest '" + stringArray[0] + "' in your active or completed quest list.";
            }
            case 133: {
                return "You don't have this quest '" + stringArray[0] + "' in your active quest list.";
            }
            case 137: {
                return "You don't own or live in a house.";
            }
            case 138: {
                return "You don't own the house.";
            }
            case 139: {
                return "This player is not a tenant in your house.";
            }
            case 140: {
                return "This player has been kicked out of your house.";
            }
            case 141: {
                return "There are no tenants.";
            }
            case 142: {
                return "You have moved out of this house.";
            }
            case 143: {
                return "You have left from this house.";
            }
            case 144: {
                return "You don't live in this house.";
            }
            case 145: {
                return "The achievement has been changed successfully.";
            }
            case 146: {
                return "The achievement has been disabled successfully.";
            }
            case 152: {
                return "Achievement change failed.";
            }
            case 147: {
                return "Achievement deactivation failed.";
            }
            case 148: {
                return "You cannot activate this achievement title because you are missing the previous ones.";
            }
            case 149: {
                return "Achievement activation failed. You have not gained this achievement yet.";
            }
            case 150: {
                return "You cannot change your active achievement before the timer ends.";
            }
            case 151: {
                return "Achievement change failed.";
            }
            case 153: {
                return "You cannot create a clan while Newbie Protection is active.";
            }
            case 154: {
                return "fortress earnings.";
            }
            case 155: {
                return "war declaration expenses.";
            }
            case 156: {
                return "gold spent for challenge wagers.";
            }
            case 157: {
                return "gold earned from challenge wagers.";
            }
            case 158: {
                return "crafting station earnings.";
            }
            case 159: {
                return "village earnings.";
            }
            case 160: {
                return "players deposits to the Clanvault.";
            }
            case 161: {
                return "players withdrawals from the Clanvault.";
            }
            case 162: {
                return "Meditation system is disabled.";
            }
            case 163: {
                return "Meditation system is not ready.";
            }
            case 164: {
                return "Selected skill is not a valid skill.";
            }
            case 165: {
                return "Selected skill is not a meditation skill.";
            }
            case 166: {
                return "You don't have the selected skill.";
            }
            case 167: {
                return "Selected skill has reached maximum level.";
            }
            case 168: {
                return "You don't have enough meditation points to train the selected skill.";
            }
            case 169: {
                return "You have already set the meditation state.";
            }
            case 170: {
                return "You have already activated auto meditation.";
            }
            case 171: {
                return "Selected amount of meditation points is invalid.";
            }
            case 172: {
                return "You do not have enough gold in your bank to buy this amount of meditation points.";
            }
            case 173: {
                return "Access in your bank failed, you must be in game and alive in order to buy meditation points.";
            }
            case 174: {
                return "Your account is a trial account and you can not use the meditation system.";
            }
            case 175: {
                return "Your have already set this skill for meditation.";
            }
            case 177: {
                return "You cannot remove the selected skill because it is not currently being meditated.";
            }
            case 176: {
                return "Your changes have been saved.";
            }
            case 116: {
                return "Clan bank policy has been already set to this state.";
            }
            case 69: {
                return "The bank policy for all your clan cities has been changed.";
            }
            case 179: {
                return "You cannot promote a trial account member.";
            }
            case 178: {
                return "You cannot exceed 100000points on a non-premium account";
            }
        }
        return "NO MESSAGE";
    }

    private static /* synthetic */ SFWebGateMessages$MessageTypes[] kjy() {
        return new SFWebGateMessages$MessageTypes[]{MESSAGE_ACCESS_DENIED, MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS, MESSAGE_TEMPORARY_BAN, MESSAGE_ACTION_FAILED, MESSAGE_SYSTEM_ERROR_MESSAGE, MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC, MESSAGE_MAX_CHARACTERS_REACHED, MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES, MESSAGE_NOTE_UPDATED, MESSAGE_NOTE_DELETED, MESSAGE_NOTE_ADDED, MESSAGE_NO_RESULT, MESSAGE_INVALID_ACCESS_LEVEL, MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER, MESSAGE_INVALID_INPUT_VALUES, MESSAGE_INVALID_OPERATION, MESSAGE_MISSING_INVALID_ATTRIBUTES, MESSAGE_OPERATION_SUCCESSFULL, MESSAGE_OPERATION_UNSUCCESSFULL, MESSAGE_LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH, MESSAGE_REQUESTS_CANCELED, MESSAGE_UNKNOWN_ERROR, MESSAGE_UNKNOWN_REQUEST, MESSAGE_TIME_STILL_FROZEN, MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS, MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS, MESSAGE_NO_MORE_EXTERNAL_ALLOWED, MESSAGE_CHANGES_SAVED, MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN, MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE, MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT, MESSAGE_ALREADY_CREATING, MESSAGE_ALREADY_MEMBER, MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN, MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF, MESSAGE_CLAN_ACCEPT_APPLICATIONS, MESSAGE_CLAN_CREATED, MESSAGE_CLAN_CREATION_FAILED, MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS, MESSAGE_CLAN_DOES_NOT_EXIST, MESSAGE_CLAN_LOCKED_FOR_CONQUEST, MESSAGE_CLAN_NAME_ALREADY_SELECTED, MESSAGE_CLAN_NAME_EMPTY, MESSAGE_CLAN_NAME_INVALID, MESSAGE_CLAN_CONFIG_UPDATE_FAILED, MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST, MESSAGE_CLAN_SET_AS_ALLY, MESSAGE_CLAN_SET_AS_ENEMY, MESSAGE_CLAN_SET_AS_FRIEND, MESSAGE_CLAN_SET_AS_NEUTRAL, MESSAGE_CLAN_SET_AS_WEARY, MESSAGE_CLAN_TARGET_SAME, MESSAGE_DEMOTION_OPERATION_SUCCESSFULL, MESSAGE_NEW_RANK_IS_THE_SAME, MESSAGE_NO_PEACE_OFFER_FROM, MESSAGE_NO_PEACE_OFFER_TO, MESSAGE_CAN_NOT_START_ANOTHER_WAR, MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR, MESSAGE_WAR_ALREADY_REQUESTED, MESSAGE_WAR_TIMER_STARTED, MESSAGE_ANOTHER_WAR_IS_INITIATING, MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN, MESSAGE_NOT_CORRECT_PREVIOUS_STATE, MESSAGE_OPERATION_NEEDS_HIGHER_RANK, MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL, MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST, MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST, MESSAGE_TARGET_PLAYER_CLAN_MEMBER, MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN, MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL, MESSAGE_PEACE_OFFER_ACCEPTED, MESSAGE_PEACE_OFFER_CANCELED, MESSAGE_PEACE_OFFER_REJECTED, MESSAGE_PEACE_OFFER_SENT, MESSAGE_PLAYER_ALREADY_BANNED, MESSAGE_SOURCE_PLAYER_IN_KOS_LIST, MESSAGE_TARGET_PLAYER_IN_KOS_LIST, MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST, MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN, MESSAGE_PLAYER_ALREADY_HAS_CLAN, MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY, MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL, MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME, MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD, MESSAGE_PLAYER_ALREADY_MEMBER, MESSAGE_PLAYER_ALREADY_IN_KOS_LIST, MESSAGE_PLAYER_NOT_IN_KOS_LIST, MESSAGE_KOS_LIST_IS_FULL, MESSAGE_ERROR_IN_PROCESSING, MESSAGE_PLAYER_APPLICATION_ACCEPTED, MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED, MESSAGE_PLAYER_APPLICATION_REJECTED, MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF, MESSAGE_PLAYER_DOES_NOT_EXIST, MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST, MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST, MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST, MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST, MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST, MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST, MESSAGE_ALREADY_FRIENDS, MESSAGE_TARGET_PLAYER_IS_BANNED, MESSAGE_SOURCE_PLAYER_IS_BANNED, MESSAGE_PLAYER_IS_NOT_BANNED, MESSAGE_TARGET_PLAYER_UNBANNED, MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, MESSAGE_MAYOR_EXIST, MESSAGE_NO_MAYOR_EXIST, MESSAGE_MAYOR_ADDED, MESSAGE_MAYOR_REMOVED, MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY, MESSAGE_PLAYER_RANK_ALREADY_CHANGED, MESSAGE_PROMOTION_OPERATION_SUCCESSFULL, MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, MESSAGE_POLITIC_STATE_ALREADY_SET, MESSAGE_GUARD_POLICY_STATE_ALREADY_SET, MESSAGE_BANK_POLICY_STATE_ALREADY_SET, TARGET_PLAYER_NOT_CLANMEMBER, MESSAGE_TARGET_PLAYER_ALREADY_MEMBER, MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN, MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST, MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST, MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER, MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER, MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST, MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST, MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST, MESSAGE_SOURCE_PLAYER_REJECT_REQUEST, MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER, MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST, MESSAGE_QUEST_CANCELED, MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST, MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST, MESSAGE_CLAN_DOES_NOT_OWN_CITY, MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE, MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE, MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE, MESSAGE_DO_NOT_OWN_THE_HOUSE, MESSAGE_TARGET_PLAYER_NOT_A_TENANT, MESSAGE_TENANT_KICKED_SUCCESS, MESSAGE_NO_TENANTS, MESSAGE_SOURCE_PLAYER_NOT_A_TENANT, MESSAGE_TENANT_REMOVED_SUCCESS, MESSAGE_ALREADY_BEING_REMOVED, MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT, MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT, MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED, MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS, MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST, MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE, MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON, MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT, MESSAGE_NOOB_CAN_NOT_CREATE_CLAN, MESSAGE_TAG_FORTRESSES, MESSAGE_TAG_WARS, MESSAGE_TAG_CHALLENGES_GOLD_SPENT, MESSAGE_TAG_CHALLENGES_GOLD_EARNED, MESSAGE_TAG_STATIONS, MESSAGE_TAG_VILLAGES, MESSAGE_TAG_PLAYERS_CONTRIBUTED, MESSAGE_TAG_PLAYERS_WITHDRAWN, MESSAGE_MEDITATION_SYSTEM_DISABLED, MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY, MESSAGE_MEDITATION_SKILL_IS_NOT_VALID, MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL, MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL, MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL, MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS, MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET, MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET, MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID, MESSAGE_MEDITATION_NOT_ENOUGH_GOLD, MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE, MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS, MESSAGE_MEDITATION_SKILL_ALREADY_SET, MESSAGE_MEDITATION_SUCCESSFULL, MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL, MESSAGE_MEDITATION_POINTS_CAPPED_FOR_TRIAL, MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER};
    }

    static {
        abki = SFWebGateMessages$MessageTypes.kjy();
    }
}

