// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate;

public enum SFWebGateMessages$MessageTypes {
    MESSAGE_ACCESS_DEGRATION_UNAVAILABLE,
    MESSAGE_ACCESS_DENIED,
    MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS,
    MESSAGE_TEMPORARY_BAN,
    MESSAGE_ACTION_FAILED,
    MESSAGE_SYSTEM_ERROR_MESSAGE,
    MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC,
    MESSAGE_MAX_CHARACTERS_REACHED,
    MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES,
    MESSAGE_NOTE_UPDATED,
    MESSAGE_NOTE_DELETED,
    MESSAGE_NOTE_ADDED,
    MESSAGE_NO_RESULT,
    MESSAGE_INVALID_ACCESS_LEVEL,
    MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER,
    MESSAGE_INVALID_INPUT_VALUES,
    MESSAGE_INVALID_OPERATION,
    MESSAGE_MISSING_INVALID_ATTRIBUTES,
    MESSAGE_OPERATION_SUCCESSFULL,
    MESSAGE_OPERATION_UNSUCCESSFULL,
    MESSAGE_REQUESTS_CANCELED,
    MESSAGE_UNKNOWN_ERROR,
    MESSAGE_UNKNOWN_REQUEST,
    MESSAGE_TIME_STILL_FROZEN,
    MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS,
    MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS,
    MESSAGE_NO_MORE_EXTERNAL_ALLOWED,
    MESSAGE_CHANGES_SAVED,
    MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN,
    MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE,
    MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT,
    MESSAGE_ALREADY_CREATING,
    MESSAGE_ALREADY_MEMBER,
    MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN,
    MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF,
    MESSAGE_CLAN_ACCEPT_APPLICATIONS,
    MESSAGE_CLAN_CREATED,
    MESSAGE_CLAN_CREATION_FAILED,
    MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS,
    MESSAGE_CLAN_DOES_NOT_EXIST,
    MESSAGE_CLAN_LOCKED_FOR_CONQUEST,
    MESSAGE_CLAN_NAME_ALREADY_SELECTED,
    MESSAGE_CLAN_NAME_EMPTY,
    MESSAGE_CLAN_NAME_INVALID,
    MESSAGE_CLAN_CONFIG_UPDATE_FAILED,
    MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST,
    MESSAGE_CLAN_SET_AS_ALLY,
    MESSAGE_CLAN_SET_AS_ENEMY,
    MESSAGE_CLAN_SET_AS_FRIEND,
    MESSAGE_CLAN_SET_AS_NEUTRAL,
    MESSAGE_CLAN_SET_AS_WEARY,
    MESSAGE_CLAN_TARGET_SAME,
    MESSAGE_DEMOTION_OPERATION_SUCCESSFULL,
    MESSAGE_NEW_RANK_IS_THE_SAME,
    MESSAGE_NO_PEACE_OFFER_FROM,
    MESSAGE_NO_PEACE_OFFER_TO,
    MESSAGE_CAN_NOT_START_ANOTHER_WAR,
    MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR,
    MESSAGE_WAR_ALREADY_REQUESTED,
    MESSAGE_WAR_TIMER_STARTED,
    MESSAGE_ANOTHER_WAR_IS_INITIATING,
    MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN,
    MESSAGE_NOT_CORRECT_PREVIOUS_STATE,
    MESSAGE_OPERATION_NEEDS_HIGHER_RANK,
    MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL,
    MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST,
    MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST,
    MESSAGE_TARGET_PLAYER_CLAN_MEMBER,
    MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN,
    MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL,
    MESSAGE_PEACE_OFFER_ACCEPTED,
    MESSAGE_PEACE_OFFER_CANCELED,
    MESSAGE_PEACE_OFFER_REJECTED,
    MESSAGE_PEACE_OFFER_SENT,
    MESSAGE_PLAYER_ALREADY_BANNED,
    MESSAGE_SOURCE_PLAYER_IN_KOS_LIST,
    MESSAGE_TARGET_PLAYER_IN_KOS_LIST,
    MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST,
    MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN,
    MESSAGE_PLAYER_ALREADY_HAS_CLAN,
    MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY,
    MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL,
    MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME,
    MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD,
    MESSAGE_PLAYER_ALREADY_MEMBER,
    MESSAGE_PLAYER_ALREADY_IN_KOS_LIST,
    MESSAGE_PLAYER_NOT_IN_KOS_LIST,
    MESSAGE_KOS_LIST_IS_FULL,
    MESSAGE_ERROR_IN_PROCESSING,
    MESSAGE_PLAYER_APPLICATION_ACCEPTED,
    MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED,
    MESSAGE_PLAYER_APPLICATION_REJECTED,
    MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF,
    MESSAGE_PLAYER_DOES_NOT_EXIST,
    MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST,
    MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST,
    MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST,
    MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST,
    MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST,
    MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST,
    MESSAGE_ALREADY_FRIENDS,
    MESSAGE_TARGET_PLAYER_IS_BANNED,
    MESSAGE_SOURCE_PLAYER_IS_BANNED,
    MESSAGE_PLAYER_IS_NOT_BANNED,
    MESSAGE_TARGET_PLAYER_UNBANNED,
    MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN,
    MESSAGE_MAYOR_EXIST,
    MESSAGE_NO_MAYOR_EXIST,
    MESSAGE_MAYOR_ADDED,
    MESSAGE_MAYOR_REMOVED,
    MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY,
    MESSAGE_PLAYER_RANK_ALREADY_CHANGED,
    MESSAGE_PROMOTION_OPERATION_SUCCESSFULL,
    MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER,
    MESSAGE_POLITIC_STATE_ALREADY_SET,
    MESSAGE_GUARD_POLICY_STATE_ALREADY_SET,
    MESSAGE_BANK_POLICY_STATE_ALREADY_SET,
    TARGET_PLAYER_NOT_CLANMEMBER,
    MESSAGE_TARGET_PLAYER_ALREADY_MEMBER,
    MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER,
    MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN,
    MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST,
    MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST,
    MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER,
    MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER,
    MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST,
    MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST,
    MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST,
    MESSAGE_SOURCE_PLAYER_REJECT_REQUEST,
    MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER,
    MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST,
    MESSAGE_QUEST_CANCELED,
    MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST,
    MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST,
    MESSAGE_CLAN_DOES_NOT_OWN_CITY,
    MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE,
    MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE,
    MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE,
    MESSAGE_DO_NOT_OWN_THE_HOUSE,
    MESSAGE_TARGET_PLAYER_NOT_A_TENANT,
    MESSAGE_TENANT_KICKED_SUCCESS,
    MESSAGE_SOURCE_PLAYER_NOT_A_TENANT,
    MESSAGE_TENANT_REMOVED_SUCCESS,
    MESSAGE_ALREADY_BEING_REMOVED,
    MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT,
    MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT,
    MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED,
    MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS,
    MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST,
    MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE,
    MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON,
    MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT,
    MESSAGE_NOOB_CAN_NOT_CREATE_CLAN,
    MESSAGE_TAG_FORTRESSES,
    MESSAGE_TAG_WARS,
    MESSAGE_TAG_CHALLENGES_GOLD_SPENT,
    MESSAGE_TAG_CHALLENGES_GOLD_EARNED,
    MESSAGE_TAG_STATIONS,
    MESSAGE_TAG_VILLAGES,
    MESSAGE_TAG_PLAYERS_CONTRIBUTED,
    MESSAGE_TAG_PLAYERS_WITHDRAWN,
    MESSAGE_MEDITATION_SYSTEM_DISABLED,
    MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY,
    MESSAGE_MEDITATION_SKILL_IS_NOT_VALID,
    MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL,
    MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL,
    MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL,
    MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS,
    MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET,
    MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET,
    MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID,
    MESSAGE_MEDITATION_NOT_ENOUGH_GOLD,
    MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE,
    MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS,
    MESSAGE_MEDITATION_SKILL_ALREADY_SET,
    MESSAGE_MEDITATION_SUCCESSFULL,
    MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL,
    MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER;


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
        switch (sFWebGateMessages$MessageTypes) {
            case MESSAGE_ACCESS_DEGRATION_UNAVAILABLE: {
                return "Acces Degration Unaivalable.";
            }
            case MESSAGE_ACCESS_DENIED: {
                return "You don't have the sufficient priviliges to perform this operation.";
            }
            case MESSAGE_ACCOUNT_DOES_NOT_MATCH_TO_ANY_CHARACTERS: {
                return "Invalid username or password(#3)";
            }
            case MESSAGE_TEMPORARY_BAN: {
                return "Temporary ban(#3)";
            }
            case MESSAGE_ACTION_FAILED: {
                return "Action Failed.";
            }
            case MESSAGE_CHANGES_SAVED: {
                return "Your changes have been saved.";
            }
            case MESSAGE_SOURCE_PLAYER_ALREADY_APPLIED_TO_CLAN: {
                return "You have applied for membership in this clan.";
            }
            case MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_FROM_YOUR_RACE: {
                return "Clan " + stringArray[0] + " does not accept applications from players of your race.";
            }
            case MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS_WITH_YOUR_ALIGNMENT: {
                return "Your alignment does not satisfy Clan's " + stringArray[0] + " requirements.";
            }
            case MESSAGE_ALREADY_CREATING: {
                return "You are already in the process of creating a Clan.";
            }
            case MESSAGE_ALREADY_MEMBER: {
                return "You are already a member of this Clan.";
            }
            case MESSAGE_APPLIED_SUCCESSFULLY_TO_CLAN: {
                return "Your application has been sent to the Clan " + stringArray[0] + ".";
            }
            case MESSAGE_CAN_NOT_TAKE_THIS_ACTION_ON_YOURSELF: {
                return "You can not perfrom this operation on yourself.";
            }
            case MESSAGE_CLAN_ACCEPT_APPLICATIONS: {
                return "Clan " + stringArray[0] + " Currently accepting applications.";
            }
            case MESSAGE_CLAN_CREATED: {
                return stringArray[0] + " has now been created.You are the Supreme General of this Clan.";
            }
            case MESSAGE_CLAN_CREATION_FAILED: {
                return stringArray[0] + "'s creation Failed.Please contact someone about this error";
            }
            case MESSAGE_CLAN_DOES_NOT_ACCEPT_APPLICATIONS: {
                return "The Clan" + stringArray[0] + " does not currently accept any applications.";
            }
            case MESSAGE_CLAN_DOES_NOT_EXIST: {
                return "The Clan does not exist.";
            }
            case MESSAGE_CLAN_NAME_ALREADY_SELECTED: {
                return "A Clan with this name already exist.";
            }
            case MESSAGE_CLAN_NAME_EMPTY: {
                return "The Clan name can not be empty.";
            }
            case MESSAGE_CLAN_NAME_INVALID: {
                return "The Clan name is invalid.";
            }
            case MESSAGE_CLAN_CONFIG_UPDATE_FAILED: {
                return "Clan configuration update failed.";
            }
            case MESSAGE_CLAN_NAME_IS_NOT_ALPHANUMERIC: {
                return "You can only use alphanumeric characters for a Clan name.";
            }
            case MESSAGE_CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST: {
                return "You can not demote yourself before you promote another player as a Supreme General.";
            }
            case MESSAGE_TRIAL_ACCOUNT_CANNOT_CREATE_CLAN: {
                return "You cannot create a Clan with a trial account.";
            }
            case MESSAGE_CLAN_SET_AS_ALLY: {
                return stringArray[0] + " is our new Ally.";
            }
            case MESSAGE_CLAN_SET_AS_ENEMY: {
                return stringArray[0] + " is our new Enemy.";
            }
            case MESSAGE_CLAN_SET_AS_FRIEND: {
                return stringArray[0] + " is now considered Friendly to us.";
            }
            case MESSAGE_CLAN_SET_AS_NEUTRAL: {
                return stringArray[0] + " is now considered Neutral to us.";
            }
            case MESSAGE_CLAN_SET_AS_WEARY: {
                return stringArray[0] + " is now considered Wary to us.";
            }
            case MESSAGE_PEACE_OFFER_ACCEPTED: {
                return "We accepted peace offer from " + stringArray[0] + ".";
            }
            case MESSAGE_PEACE_OFFER_CANCELED: {
                return "We canceled our peace offer to " + stringArray[0] + ".";
            }
            case MESSAGE_PEACE_OFFER_REJECTED: {
                return "We rejected  peace offer from " + stringArray[0] + ".";
            }
            case MESSAGE_PEACE_OFFER_SENT: {
                return "We have sent a peace offer to " + stringArray[0] + ".";
            }
            case MESSAGE_NO_PEACE_OFFER_FROM: {
                return "There is no peace offer from " + stringArray[0] + ".";
            }
            case MESSAGE_NO_PEACE_OFFER_TO: {
                return "We have not sent a peace offer to " + stringArray[0] + ".";
            }
            case MESSAGE_CAN_NOT_START_ANOTHER_WAR: {
                return "We can not start a war with clan " + stringArray[0] + " until current war timer ends.";
            }
            case MESSAGE_NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                return "Your clan does not have enough gold in clan bank in order to declare a war against clan " + stringArray[0] + ".";
            }
            case MESSAGE_WAR_ALREADY_REQUESTED: {
                return "Your clan has already requested a war against clan " + stringArray[0] + ". You have to wait until the timer ends.";
            }
            case MESSAGE_WAR_TIMER_STARTED: {
                return "You successfully initiated a war against clan " + stringArray[0] + ". Now you have to wait until the timer ends.";
            }
            case MESSAGE_ANOTHER_WAR_IS_INITIATING: {
                return "You can not initiate a war against clan " + stringArray[0] + ". There is already a pending war request.";
            }
            case MESSAGE_PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: {
                return "Clan " + stringArray[0] + " has already initiated a war against us.";
            }
            case MESSAGE_CLAN_LOCKED_FOR_CONQUEST: {
                return "The Clan " + stringArray[0] + " is locked for conquest.";
            }
            case MESSAGE_POLITIC_STATE_ALREADY_SET: {
                return "Politic affiliation is already set for " + stringArray[0] + ".";
            }
            case MESSAGE_NOT_CORRECT_PREVIOUS_STATE: {
                return "Previous politic affiliation with " + stringArray[0] + " is not correct.";
            }
            case MESSAGE_TIME_STILL_FROZEN: {
                return "Can not take any politic actions on " + stringArray[0] + ".You have to wait.";
            }
            case MESSAGE_CLAN_TARGET_SAME: {
                return "You can not perform this action on your Clan.";
            }
            case MESSAGE_NO_MORE_IP_LOGIN_ATTEMPTS: {
                return "IP " + stringArray[0] + " Has Been Banned.State Will Reset In A Few Minutes.";
            }
            case MESSAGE_NO_MORE_ACCOUNT_LOGIN_ATTEMPTS: {
                return "Account " + stringArray[0] + " Has Been Banned.State Will Reset In A Few Minutes.";
            }
            case MESSAGE_NO_MORE_EXTERNAL_ALLOWED: {
                return "Player Has Created Already 5 ExternalConnections.";
            }
            case MESSAGE_DEMOTION_OPERATION_SUCCESSFULL: {
                return stringArray[0] + " Demoted.";
            }
            case MESSAGE_INVALID_ACCESS_LEVEL: {
                return "You don't have the sufficient rank to perform this operation.";
            }
            case MESSAGE_INVALID_ACCESS_LEVEL_TO_PERFORM_ACTION_ON_PLAYER: {
                return "You don't have the sufficient rank to perform this operation on player " + stringArray[0] + ".";
            }
            case MESSAGE_INVALID_INPUT_VALUES: {
                return "System Error.Invalid Input Values.";
            }
            case MESSAGE_INVALID_OPERATION: {
                return "Invalid operation.";
            }
            case MESSAGE_MISSING_INVALID_ATTRIBUTES: {
                return "Missing Or Invalid Required Attributes.";
            }
            case MESSAGE_NEW_RANK_IS_THE_SAME: {
                return "New rank is the same as the old one.";
            }
            case MESSAGE_NO_RESULT: {
                return "No result.";
            }
            case MESSAGE_OPERATION_NEEDS_HIGHER_RANK: {
                return "You don't have the sufficient rank to perform this operation.";
            }
            case MESSAGE_CHANGE_GUARD_POLICY_SUCCESSFULL: {
                return "The Guard policy has been changed.";
            }
            case MESSAGE_GUARD_POLICY_STATE_ALREADY_SET: {
                return "The Guard policy has been already set to this state.";
            }
            case MESSAGE_TARGET_PLAYER_ADDED_IN_KOS_LIST: {
                return "Player has been added in Clan's KOS List.";
            }
            case MESSAGE_TARGET_PLAYER_REMOVED_FROM_KOS_LIST: {
                return "Player has been removed from Clan's KOS List.";
            }
            case MESSAGE_TARGET_PLAYER_CLAN_MEMBER: {
                return "Player is a Clan member.";
            }
            case MESSAGE_CLAN_DOES_NOT_OWN_CITY: {
                return "Operation Failed Because Your Clan Does Not Own The City Of " + stringArray[0] + " Anymore.";
            }
            case MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_BINDSTONE: {
                return "You kicked " + stringArray[0] + " From  City Of " + stringArray[1] + "'s BindStone.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_BINDED_HERE: {
                return stringArray[0] + " Is Not Binded In City Of " + stringArray[1] + "'s BindStone.";
            }
            case MESSAGE_OPERATION_SUCCESSFULL: {
                return "Operation Successful.";
            }
            case MESSAGE_OPERATION_UNSUCCESSFULL: {
                return "Operation Unsuccessful.";
            }
            case MESSAGE_REQUESTS_CANCELED: {
                return "All requests canceled.";
            }
            case MESSAGE_PLAYER_ALREADY_BANNED: {
                return stringArray[0] + " is already banned.";
            }
            case MESSAGE_SOURCE_PLAYER_IN_KOS_LIST: {
                return "You are in the Clan's KOS list.";
            }
            case MESSAGE_TARGET_PLAYER_IN_KOS_LIST: {
                return stringArray[0] + " is in our KOS list.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_IN_KOS_LIST: {
                return stringArray[0] + " is not in our KOS list.";
            }
            case MESSAGE_SOURCE_PLAYER_ALREADY_HAS_CLAN: {
                return "You are already a member of a Clan.";
            }
            case MESSAGE_PLAYER_ALREADY_HAS_CLAN: {
                return stringArray[0] + " is already a member of a Clan.";
            }
            case MESSAGE_CAN_CREATE_ONE_CLAN_PER_DAY: {
                return "You can only create one Clan per day.";
            }
            case MESSAGE_CLAN_CAN_BE_CREATED_ONLY_FROM_INTERNAL: {
                return "You can create a Clan only using the ingame browser.";
            }
            case MESSAGE_PLAYER_NOT_LOGGED_IN_THE_GAME: {
                return "You are not logged in the game.";
            }
            case MESSAGE_PLAYER_DOES_NOT_HAVE_ENOUGH_GOLD: {
                return "You don't have enough Gold.You need 2000 Pieces Of Gold to create a Clan.";
            }
            case MESSAGE_PLAYER_ALREADY_MEMBER: {
                return "You are already a member of this Clan.";
            }
            case MESSAGE_PLAYER_ALREADY_IN_KOS_LIST: {
                return "Player is already in KOS list.";
            }
            case MESSAGE_PLAYER_NOT_IN_KOS_LIST: {
                return "Player is not in KOS list.";
            }
            case MESSAGE_KOS_LIST_IS_FULL: {
                return "Clan's KOS list is full.";
            }
            case MESSAGE_ERROR_IN_PROCESSING: {
                return "Error in processing.";
            }
            case MESSAGE_PLAYER_APPLICATION_ACCEPTED: {
                return stringArray[0] + " Application Accepted.";
            }
            case MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED: {
                return stringArray[0] + " Application Already Handled.";
            }
            case MESSAGE_PLAYER_APPLICATION_REJECTED: {
                return stringArray[0] + " Application Rejected.";
            }
            case MESSAGE_PLAYER_CAN_NOT_PERFORM_ACTION_ONSELF: {
                return "You can not perform this action on yourself.";
            }
            case MESSAGE_PLAYER_DOES_NOT_EXIST: {
                return "This player does not exist.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_IN_IGNORED_LIST: {
                return "Target player is not in your ignore list.";
            }
            case MESSAGE_TARGET_PLAYER_REMOVED_FROM_IGNORE_LIST: {
                return "Target player removed from your ignore list.";
            }
            case MESSAGE_TARGET_PLAYER_ALREADY_IN_IGNORED_LIST: {
                return stringArray[0] + " is already in your ignore list.";
            }
            case MESSAGE_TARGET_PLAYER_ADDED_IN_IGNORE_LIST: {
                return stringArray[0] + " has successfully been added to your ignore list.";
            }
            case MESSAGE_SOURCE_PLAYER_IN_IGNORE_LIST: {
                return "You are in " + stringArray[0] + "'s ignore list.";
            }
            case MESSAGE_TARGET_PLAYER_IN_IGNORE_LIST: {
                return "You have " + stringArray[0] + " in your ignore list.";
            }
            case MESSAGE_ALREADY_FRIENDS: {
                return "You are already friends with player " + stringArray[0];
            }
            case MESSAGE_TARGET_PLAYER_IS_BANNED: {
                return stringArray[0] + " is banned from the Clan.";
            }
            case MESSAGE_SOURCE_PLAYER_IS_BANNED: {
                return "You have been banned from this Clan.";
            }
            case MESSAGE_PLAYER_IS_NOT_BANNED: {
                return stringArray[0] + " player is not banned.";
            }
            case MESSAGE_TARGET_PLAYER_UNBANNED: {
                return stringArray[0] + " is no longer banned from the Clan.";
            }
            case MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN: {
                return "You are not a member of this Clan.";
            }
            case MESSAGE_MAYOR_EXIST: {
                return "There is already a mayor for our city of " + stringArray[0] + ".";
            }
            case MESSAGE_NO_MAYOR_EXIST: {
                return "There is not a mayor for our city of " + stringArray[0] + ".";
            }
            case MESSAGE_MAYOR_ADDED: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " has been appointed as the new Mayor of our city of " + string;
            }
            case MESSAGE_MAYOR_REMOVED: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " has been relieved from his duties as mayor of " + string;
            }
            case MESSAGE_PLAYER_IS_NOT_MAYOR_IN_CITY: {
                String string = "Default";
                if (stringArray.length == 2 && stringArray[1] != null) {
                    string = stringArray[1];
                }
                return stringArray[0] + " is not a mayor in our city of " + string + ".";
            }
            case MESSAGE_PLAYER_RANK_ALREADY_CHANGED: {
                return "Player's rank already changed.";
            }
            case MESSAGE_PROMOTION_OPERATION_SUCCESSFULL: {
                return stringArray[0] + " Promoted.";
            }
            case MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER: {
                return "You are not a member of this Clan.";
            }
            case MESSAGE_SYSTEM_ERROR_MESSAGE: {
                return "System Error Message.";
            }
            case MESSAGE_TARGET_PLAYER_ALREADY_MEMBER: {
                return "Player is already a member of a Clan.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER: {
                return "This player is not a member of the Clan.";
            }
            case MESSAGE_TARGET_PLAYER_WAS_KICKED_FROM_CLAN: {
                return stringArray[0] + " has been kicked from our clan.";
            }
            case MESSAGE_UNKNOWN_ERROR: {
                return "Your request could not be processed.Please contact someone.";
            }
            case MESSAGE_UNKNOWN_REQUEST: {
                return "Unknown Request.";
            }
            case MESSAGE_SOURCE_PLAYER_SENT_FRIEND_REQUEST: {
                return "You have sent a Friend request to  player " + stringArray[0] + ".";
            }
            case MESSAGE_SOURCE_PLAYER_REMOVE_PLAYER_FROM_FRIENDS_LIST: {
                return "You have removed the player " + stringArray[0] + " from your Friends list.";
            }
            case MESSAGE_NO_FRIEND_REQUEST_FROM_THIS_PLAYER: {
                return "There is no Friend request from " + stringArray[0] + ".";
            }
            case MESSAGE_NO_FRIEND_REQUEST_TO_THIS_PLAYER: {
                return "There is no Friend request to " + stringArray[0] + ".";
            }
            case MESSAGE_FRIEND_SOURCE_ALREADY_PENDING_REQUEST: {
                return "There is already a pending friend request to player " + stringArray[0] + ".";
            }
            case MESSAGE_FRIEND_TARGET_ALREADY_PENDING_REQUEST: {
                return "There is a pending friend request from player " + stringArray[0] + ".";
            }
            case MESSAGE_SOURCE_PLAYER_REJECT_REQUEST: {
                return "You have rejected the Friend request from " + stringArray[0] + ".";
            }
            case MESSAGE_SOURCE_PLAYER_DELETE_REQUEST_TO_OTHER_PLAYER: {
                return "You have withdrawn a friend request to " + stringArray[0] + ".";
            }
            case MESSAGE_SOURCE_PLAYER_ACCEPTED_REQUEST: {
                return stringArray[0] + " has been added to your Friends list.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_IN_FRIEND_LIST: {
                return stringArray[0] + " is not in your Friends list.";
            }
            case MESSAGE_QUEST_CANCELED: {
                return stringArray[0] + " Quest Cancelled.";
            }
            case MESSAGE_MAX_CHARACTERS_REACHED: {
                return "You have submitted more than the maximum number of allowed characters.";
            }
            case MESSAGE_CAN_NOT_CREATE_MORE_THAN_NOTES: {
                return "You can not have more than 40 notes in your journal.";
            }
            case MESSAGE_NOTE_UPDATED: {
                return "Your note has been updated.";
            }
            case MESSAGE_NOTE_DELETED: {
                return "Your note has been deleted.";
            }
            case MESSAGE_NOTE_ADDED: {
                return "Your note has been added.";
            }
            case MESSAGE_QUEST_IS_NOT_IN_ACTIVE_OR_COMPLETED_LIST: {
                return "You don't have this quest '" + stringArray[0] + "' in your active or completed quest list.";
            }
            case MESSAGE_QUEST_IS_NOT_IN_ACTIVE_LIST: {
                return "You don't have this quest '" + stringArray[0] + "' in your active quest list.";
            }
            case MESSAGE_DO_NOT_OWN_OR_LINE_IN_A_HOUSE: {
                return "You don't own or live in a house.";
            }
            case MESSAGE_DO_NOT_OWN_THE_HOUSE: {
                return "You don't own the house.";
            }
            case MESSAGE_TARGET_PLAYER_NOT_A_TENANT: {
                return "Player is not a tenant in your house.";
            }
            case MESSAGE_TENANT_KICKED_SUCCESS: {
                return "Player was kicked from your house.";
            }
            case MESSAGE_SOURCE_PLAYER_NOT_A_TENANT: {
                return "You don't live in this house.";
            }
            case MESSAGE_TENANT_REMOVED_SUCCESS: {
                return "You have left from this house.";
            }
            case MESSAGE_ALREADY_BEING_REMOVED: {
                return "You don't live in this house.";
            }
            case MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT: {
                return "The achievement has been changed successfully.";
            }
            case MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT: {
                return "The achievement has been disabled successfully.";
            }
            case MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT: {
                return "Achievement change failed.";
            }
            case MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED: {
                return "Achievement deactivation failed.";
            }
            case MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS: {
                return "You cannot activate this achievement title because you are missing the previous ones.";
            }
            case MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST: {
                return "Achievement activation failed. You have not gained this achievement yet.";
            }
            case MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE: {
                return "You can not change your active achievement before the wait timer ends.";
            }
            case MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON: {
                return "Achievement change failed.";
            }
            case MESSAGE_NOOB_CAN_NOT_CREATE_CLAN: {
                return "You can't create a clan since you have newbie protection.";
            }
            case MESSAGE_TAG_FORTRESSES: {
                return "fortress earnings.";
            }
            case MESSAGE_TAG_WARS: {
                return "war declaration expenses.";
            }
            case MESSAGE_TAG_CHALLENGES_GOLD_SPENT: {
                return "gold spent for challenge wagers.";
            }
            case MESSAGE_TAG_CHALLENGES_GOLD_EARNED: {
                return "gold earned from challenge wagers.";
            }
            case MESSAGE_TAG_STATIONS: {
                return "crafting station earnings.";
            }
            case MESSAGE_TAG_VILLAGES: {
                return "village earnings.";
            }
            case MESSAGE_TAG_PLAYERS_CONTRIBUTED: {
                return "players deposits to the Clanvault.";
            }
            case MESSAGE_TAG_PLAYERS_WITHDRAWN: {
                return "players withdrawals from the Clanvault.";
            }
            case MESSAGE_MEDITATION_SYSTEM_DISABLED: {
                return "Meditation system is disabled.";
            }
            case MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY: {
                return "Meditation system is not ready.";
            }
            case MESSAGE_MEDITATION_SKILL_IS_NOT_VALID: {
                return "Selected skill is not a valid skill.";
            }
            case MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL: {
                return "Selected skill is not a meditation skill.";
            }
            case MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL: {
                return "You don't have the selected skill.";
            }
            case MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL: {
                return "Selected skill has reached maximum level.";
            }
            case MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS: {
                return "You don't have enough meditation points to train the selected skill.";
            }
            case MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET: {
                return "You have already set the meditation state.";
            }
            case MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET: {
                return "You have already activated auto meditation.";
            }
            case MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID: {
                return "Selected amount of meditation points is invalid.";
            }
            case MESSAGE_MEDITATION_NOT_ENOUGH_GOLD: {
                return "You do not have enough gold in your bank to buy this amount of meditation points.";
            }
            case MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE: {
                return "Access in your bank failed, you must be in game and alive in order to buy meditation points.";
            }
            case MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS: {
                return "Your account is a trial account and you can not use the meditation system.";
            }
            case MESSAGE_MEDITATION_SKILL_ALREADY_SET: {
                return "Your have already set this skill for meditation.";
            }
            case MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL: {
                return "You can not remove selected skill because is not currently meditating.";
            }
            case MESSAGE_MEDITATION_SUCCESSFULL: {
                return "Your changes have been saved.";
            }
            case MESSAGE_BANK_POLICY_STATE_ALREADY_SET: {
                return "Clan bank policy has been already set to this state.";
            }
            case MESSAGE_CHANGE_BANK_POLICY_SUCCESSFULL: {
                return "The bank policy for all your clan cities has been changed.";
            }
            case MESSAGE_CANNOT_PROMOTE_TRIAL_MEMBER: {
                return "You cannot promote a trial account member.";
            }
        }
        return "NO MESSAGE";
    }
}

