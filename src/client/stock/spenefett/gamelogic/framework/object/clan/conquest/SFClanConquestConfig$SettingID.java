// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$DataType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationRule;

public final class SFClanConquestConfig$SettingID
extends Enum {
    public static final /* enum */ SFClanConquestConfig$SettingID PHASE_ONE_LENGTH = new SFClanConquestConfig$SettingID("PHASE_ONE_LENGTH", 0, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID PHASE_TWO_LENGTH = new SFClanConquestConfig$SettingID("PHASE_TWO_LENGTH", 1, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_PLACEMENT_TIME = new SFClanConquestConfig$SettingID("SIEGE_STONE_PLACEMENT_TIME", 2, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKER_VULNERABILITY_OFFSET_TIME = new SFClanConquestConfig$SettingID("ATTACKER_VULNERABILITY_OFFSET_TIME", 3, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID NEUTRAL_CITY_TAKE_OVER_WAIT_TIME = new SFClanConquestConfig$SettingID("NEUTRAL_CITY_TAKE_OVER_WAIT_TIME", 4, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CHALLENGE_START_WAIT_TIME_ATTACKER = new SFClanConquestConfig$SettingID("CHALLENGE_START_WAIT_TIME_ATTACKER", 5, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CHALLENGE_START_WAIT_TIME_DEFENDER = new SFClanConquestConfig$SettingID("CHALLENGE_START_WAIT_TIME_DEFENDER", 6, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CITY_GRACE_PERIOD_SUCCESSFUL_ATTACK = new SFClanConquestConfig$SettingID("CITY_GRACE_PERIOD_SUCCESSFUL_ATTACK", 7, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CITY_GRACE_PERIOD_SUCCESSFUL_DEFENCE = new SFClanConquestConfig$SettingID("CITY_GRACE_PERIOD_SUCCESSFUL_DEFENCE", 8, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CITY_GRACE_PERIOD_QUICK_DEFENCE = new SFClanConquestConfig$SettingID("CITY_GRACE_PERIOD_QUICK_DEFENCE", 9, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID DAMAGE_EVENT_SUMMARY_RENEW_FREQUENCY = new SFClanConquestConfig$SettingID("DAMAGE_EVENT_SUMMARY_RENEW_FREQUENCY", 10, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CLAN_SIZE_LIMIT_GRACE_PERIOD = new SFClanConquestConfig$SettingID("CLAN_SIZE_LIMIT_GRACE_PERIOD", 11, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SHARD_ACTIVATION_WAIT_TIME = new SFClanConquestConfig$SettingID("SHARD_ACTIVATION_WAIT_TIME", 12, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKER_UPDATE_FREQUENCY = new SFClanConquestConfig$SettingID("ATTACKER_UPDATE_FREQUENCY", 13, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_CHALLENGE_WINDOW_TIME = new SFClanConquestConfig$SettingID("GLYPH_CHALLENGE_WINDOW_TIME", 14, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_CANCEL_CHANNEL_TIME = new SFClanConquestConfig$SettingID("GLYPH_CANCEL_CHANNEL_TIME", 15, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_IMMUNITY_TIME = new SFClanConquestConfig$SettingID("GLYPH_IMMUNITY_TIME", 16, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_TERRITORY_SHIELD_TIME = new SFClanConquestConfig$SettingID("GLYPH_TERRITORY_SHIELD_TIME", 17, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_HARVEST_CYCLE_TIME = new SFClanConquestConfig$SettingID("GLYPH_HARVEST_CYCLE_TIME", 18, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_HARVEST_READY_TIME = new SFClanConquestConfig$SettingID("GLYPH_HARVEST_READY_TIME", 19, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID TERRITORY_MAINTENANCE_TICK_TIME = new SFClanConquestConfig$SettingID("TERRITORY_MAINTENANCE_TICK_TIME", 20, SFClanConquestConfig$DataType.TIMER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_ATTACKER_CHALLENGES_PER_CLAN = new SFClanConquestConfig$SettingID("MAXIMUM_ATTACKER_CHALLENGES_PER_CLAN", 21, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_HARVEST_MP_PER_DAY = new SFClanConquestConfig$SettingID("GLYPH_HARVEST_MP_PER_DAY", 22, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_HARVEST_FP_PER_DAY = new SFClanConquestConfig$SettingID("GLYPH_HARVEST_FP_PER_DAY", 23, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_DEFENDER_CHALLENGES_PER_CLAN = new SFClanConquestConfig$SettingID("MAXIMUM_DEFENDER_CHALLENGES_PER_CLAN", 24, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_CITIES_TO_DEFEND_AT_ONCE = new SFClanConquestConfig$SettingID("MAXIMUM_CITIES_TO_DEFEND_AT_ONCE", 25, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_ATTACKERS_PER_CHALLENGED_CITY = new SFClanConquestConfig$SettingID("MAXIMUM_ATTACKERS_PER_CHALLENGED_CITY", 26, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE_ZERO_IS_UNLIMITED);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_HAMLETS = new SFClanConquestConfig$SettingID("MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_HAMLETS", 27, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_CITIES = new SFClanConquestConfig$SettingID("MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_CITIES", 28, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_SIZE_OF_CLAN_FOR_SETTLING = new SFClanConquestConfig$SettingID("MINIMUM_SIZE_OF_CLAN_FOR_SETTLING", 29, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CLAN_SIZE_LIMIT_INCLUDES_TRIAL_ACCOUNT_MEMBERS = new SFClanConquestConfig$SettingID("CLAN_SIZE_LIMIT_INCLUDES_TRIAL_ACCOUNT_MEMBERS", 30, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID GLYPH_HARVEST_ENABLED = new SFClanConquestConfig$SettingID("GLYPH_HARVEST_ENABLED", 31, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID DEFENDERS_CAN_INITIATE_ATTACK_CHALLENGES = new SFClanConquestConfig$SettingID("DEFENDERS_CAN_INITIATE_ATTACK_CHALLENGES", 32, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKERS_CITIES_CAN_BE_COUNTER_CHALLENGED = new SFClanConquestConfig$SettingID("ATTACKERS_CITIES_CAN_BE_COUNTER_CHALLENGED", 33, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKERS_CAN_JOIN_CHALLENGES_AFTER_PHASE_ONE = new SFClanConquestConfig$SettingID("ATTACKERS_CAN_JOIN_CHALLENGES_AFTER_PHASE_ONE", 34, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CITY_POWER_LEVEL_MULTIPLIER_FOR_WAGERS = new SFClanConquestConfig$SettingID("CITY_POWER_LEVEL_MULTIPLIER_FOR_WAGERS", 35, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_ASSET_HOLDERS = new SFClanConquestConfig$SettingID("MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_ASSET_HOLDERS", 36, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_NON_ASSET_HOLDERS = new SFClanConquestConfig$SettingID("MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_NON_ASSET_HOLDERS", 37, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_ASSET_HOLDERS = new SFClanConquestConfig$SettingID("MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_ASSET_HOLDERS", 38, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_NON_ASSET_HOLDERS = new SFClanConquestConfig$SettingID("MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_NON_ASSET_HOLDERS", 39, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_INCREASE_MULTIPLIER_PER_ATTACKER = new SFClanConquestConfig$SettingID("WAGER_INCREASE_MULTIPLIER_PER_ATTACKER", 40, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_INCREASE_MULTIPLIER_PER_ACTIVE_ATTACK_CHALLENGE = new SFClanConquestConfig$SettingID("WAGER_INCREASE_MULTIPLIER_PER_ACTIVE_ATTACK_CHALLENGE", 41, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_INCREASE_MULTIPLIER_PER_HOUR_PASSED_IN_CHALLENGE = new SFClanConquestConfig$SettingID("WAGER_INCREASE_MULTIPLIER_PER_HOUR_PASSED_IN_CHALLENGE", 42, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM = new SFClanConquestConfig$SettingID("WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM", 43, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PERCENTAGE_FOR_DEFENDER_COUNTER_CHALLENGES = new SFClanConquestConfig$SettingID("WAGER_PERCENTAGE_FOR_DEFENDER_COUNTER_CHALLENGES", 44, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PERCENTAGE_FOR_DEFENDER_ON_TIME_OUT_WIN = new SFClanConquestConfig$SettingID("WAGER_PERCENTAGE_FOR_DEFENDER_ON_TIME_OUT_WIN", 45, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PERCENTAGE_PAID_WHEN_SIEGE_STONES_ARE_DESTROYED = new SFClanConquestConfig$SettingID("WAGER_PERCENTAGE_PAID_WHEN_SIEGE_STONES_ARE_DESTROYED", 46, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ASSET_HOLDERS_MUST_PAY_WAGERS = new SFClanConquestConfig$SettingID("ASSET_HOLDERS_MUST_PAY_WAGERS", 47, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_DIVISION = new SFClanConquestConfig$SettingID("WAGER_DIVISION", 48, SFClanConquestConfig$DataType.ENUMERATION, SFClanConquestConfig$ValidationRule.ENUMERATION_CONSTANT);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE = new SFClanConquestConfig$SettingID("WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE", 49, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.COMBINATIONAL_PERCENTAGE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE = new SFClanConquestConfig$SettingID("WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE", 50, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.COMBINATIONAL_PERCENTAGE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE = new SFClanConquestConfig$SettingID("WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE", 51, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.COMBINATIONAL_PERCENTAGE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PERCENTAGE_LOST_TO_SYSTEM = new SFClanConquestConfig$SettingID("WAGER_PERCENTAGE_LOST_TO_SYSTEM", 52, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID WAGER_PERCENTAGE_FOR_SIEGE_STONE_DESTRUCTION_LOST_FOR_OTHERS = new SFClanConquestConfig$SettingID("WAGER_PERCENTAGE_FOR_SIEGE_STONE_DESTRUCTION_LOST_FOR_OTHERS", 53, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MINIMUM_SIEGE_STONES_REQUIRED = new SFClanConquestConfig$SettingID("MINIMUM_SIEGE_STONES_REQUIRED", 54, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.MIN_MAX_RELATION);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS = new SFClanConquestConfig$SettingID("MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS", 55, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.MAX_MIN_RELATION);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES = new SFClanConquestConfig$SettingID("MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES", 56, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.MAX_MIN_RELATION);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY = new SFClanConquestConfig$SettingID("SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY", 57, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.MIN_MAX_RELATION);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY = new SFClanConquestConfig$SettingID("SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY", 58, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.MAX_MIN_RELATION);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_SIEGE_STONES = new SFClanConquestConfig$SettingID("SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_SIEGE_STONES", 59, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_HOLDING = new SFClanConquestConfig$SettingID("SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_HOLDING", 60, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_HAMLETS = new SFClanConquestConfig$SettingID("SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_HAMLETS", 61, SFClanConquestConfig$DataType.STRING, SFClanConquestConfig$ValidationRule.RESOURCE_LIST);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_CITIES = new SFClanConquestConfig$SettingID("SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_CITIES", 62, SFClanConquestConfig$DataType.STRING, SFClanConquestConfig$ValidationRule.RESOURCE_LIST);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS = new SFClanConquestConfig$SettingID("SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS", 63, SFClanConquestConfig$DataType.INTEGER_ARRAY, SFClanConquestConfig$ValidationRule.RESOURCE_LIST);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES = new SFClanConquestConfig$SettingID("SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES", 64, SFClanConquestConfig$DataType.INTEGER_ARRAY, SFClanConquestConfig$ValidationRule.RESOURCE_LIST);
    public static final /* enum */ SFClanConquestConfig$SettingID MONITOR_DAMAGE_DONE_TO_SIEGE_STONES = new SFClanConquestConfig$SettingID("MONITOR_DAMAGE_DONE_TO_SIEGE_STONES", 65, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID PERCENTAGE_OF_DEFENDER_WALLS_THAT_MUST_BE_DESTROYED = new SFClanConquestConfig$SettingID("PERCENTAGE_OF_DEFENDER_WALLS_THAT_MUST_BE_DESTROYED", 66, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.PERCENTAGE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID MAXIMUM_NUMBER_OF_WALLS_THAT_MUST_BE_DESTROYED = new SFClanConquestConfig$SettingID("MAXIMUM_NUMBER_OF_WALLS_THAT_MUST_BE_DESTROYED", 67, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID CHALLENGE_TIME_OUT_IS_A_WIN_FOR_DEFENDERS = new SFClanConquestConfig$SettingID("CHALLENGE_TIME_OUT_IS_A_WIN_FOR_DEFENDERS", 68, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKER_CITIES_CAN_BE_TAKEN_BY_ALL_CLANS = new SFClanConquestConfig$SettingID("ATTACKER_CITIES_CAN_BE_TAKEN_BY_ALL_CLANS", 69, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKER_CITIES_THAT_ARE_TAKEN_BY_PLAYERS_BECOME_NEUTRAL = new SFClanConquestConfig$SettingID("ATTACKER_CITIES_THAT_ARE_TAKEN_BY_PLAYERS_BECOME_NEUTRAL", 70, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ALL_ATTACKERS_REMOVED_IN_PHASE_ONE_ENDS_THE_CHALLENGE = new SFClanConquestConfig$SettingID("ALL_ATTACKERS_REMOVED_IN_PHASE_ONE_ENDS_THE_CHALLENGE", 71, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE = new SFClanConquestConfig$SettingID("ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE", 72, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO = new SFClanConquestConfig$SettingID("ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO", 73, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE = new SFClanConquestConfig$SettingID("DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE", 74, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO = new SFClanConquestConfig$SettingID("DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO", 75, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKERS_CITIES_BECOME_VULNERABLE = new SFClanConquestConfig$SettingID("ATTACKERS_CITIES_BECOME_VULNERABLE", 76, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE = new SFClanConquestConfig$SettingID("SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE", 77, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID SIEGE_STONES_VULNERABLE_ONLY_IN_PHASE_ONE = new SFClanConquestConfig$SettingID("SIEGE_STONES_VULNERABLE_ONLY_IN_PHASE_ONE", 78, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID ATTACKER_LOSS_CONDITION = new SFClanConquestConfig$SettingID("ATTACKER_LOSS_CONDITION", 79, SFClanConquestConfig$DataType.ENUMERATION, SFClanConquestConfig$ValidationRule.ENUMERATION_CONSTANT);
    public static final /* enum */ SFClanConquestConfig$SettingID DAMAGE_EVENT_SUMMARY_RENEW_THRESHOLD = new SFClanConquestConfig$SettingID("DAMAGE_EVENT_SUMMARY_RENEW_THRESHOLD", 80, SFClanConquestConfig$DataType.FLOAT, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID POINTS_PER_BIND_STONE_HP_ATTACKERS = new SFClanConquestConfig$SettingID("POINTS_PER_BIND_STONE_HP_ATTACKERS", 81, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID POINTS_PER_BIND_STONE_HP_DEFENDERS = new SFClanConquestConfig$SettingID("POINTS_PER_BIND_STONE_HP_DEFENDERS", 82, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.NON_ZERO_POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID POINTS_BONUS_FOR_CRITICAL_HIT_ATTACKERS = new SFClanConquestConfig$SettingID("POINTS_BONUS_FOR_CRITICAL_HIT_ATTACKERS", 83, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID POINTS_BONUS_FOR_CRITICAL_HIT_DEFENDERS = new SFClanConquestConfig$SettingID("POINTS_BONUS_FOR_CRITICAL_HIT_DEFENDERS", 84, SFClanConquestConfig$DataType.INTEGER, SFClanConquestConfig$ValidationRule.POSITIVE_VALUE);
    public static final /* enum */ SFClanConquestConfig$SettingID LOG_VERBOSE_OUTPUT_IN_DEBUG = new SFClanConquestConfig$SettingID("LOG_VERBOSE_OUTPUT_IN_DEBUG", 85, SFClanConquestConfig$DataType.BOOLEAN, SFClanConquestConfig$ValidationRule.ANY_VALUE);
    private SFClanConquestConfig$DataType lto = null;
    private SFClanConquestConfig$ValidationRule ltp = null;
    private static final /* synthetic */ SFClanConquestConfig$SettingID[] ltq;

    public static SFClanConquestConfig$SettingID[] values() {
        return (SFClanConquestConfig$SettingID[])ltq.clone();
    }

    public static SFClanConquestConfig$SettingID valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$SettingID.class, string);
    }

    public String getTagName() {
        return this.name().toLowerCase();
    }

    public SFClanConquestConfig$DataType getDataType() {
        return this.lto;
    }

    public SFClanConquestConfig$ValidationRule getValidationRule() {
        return this.ltp;
    }

    /*
     * WARNING - void declaration
     */
    private SFClanConquestConfig$SettingID() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.lto = var3_1;
        this.ltp = var4_2;
    }

    public static SFClanConquestConfig$SettingID getSettingByName(String string) {
        if (string == null || string.isEmpty()) {
            return null;
        }
        for (SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID : SFClanConquestConfig$SettingID.values()) {
            if (sFClanConquestConfig$SettingID.getTagName().compareTo(string) != 0) continue;
            return sFClanConquestConfig$SettingID;
        }
        return null;
    }

    private static /* synthetic */ SFClanConquestConfig$SettingID[] eod() {
        return new SFClanConquestConfig$SettingID[]{PHASE_ONE_LENGTH, PHASE_TWO_LENGTH, SIEGE_STONE_PLACEMENT_TIME, ATTACKER_VULNERABILITY_OFFSET_TIME, NEUTRAL_CITY_TAKE_OVER_WAIT_TIME, CHALLENGE_START_WAIT_TIME_ATTACKER, CHALLENGE_START_WAIT_TIME_DEFENDER, CITY_GRACE_PERIOD_SUCCESSFUL_ATTACK, CITY_GRACE_PERIOD_SUCCESSFUL_DEFENCE, CITY_GRACE_PERIOD_QUICK_DEFENCE, DAMAGE_EVENT_SUMMARY_RENEW_FREQUENCY, CLAN_SIZE_LIMIT_GRACE_PERIOD, SHARD_ACTIVATION_WAIT_TIME, ATTACKER_UPDATE_FREQUENCY, GLYPH_CHALLENGE_WINDOW_TIME, GLYPH_CANCEL_CHANNEL_TIME, GLYPH_IMMUNITY_TIME, GLYPH_TERRITORY_SHIELD_TIME, GLYPH_HARVEST_CYCLE_TIME, GLYPH_HARVEST_READY_TIME, TERRITORY_MAINTENANCE_TICK_TIME, MAXIMUM_ATTACKER_CHALLENGES_PER_CLAN, GLYPH_HARVEST_MP_PER_DAY, GLYPH_HARVEST_FP_PER_DAY, MAXIMUM_DEFENDER_CHALLENGES_PER_CLAN, MAXIMUM_CITIES_TO_DEFEND_AT_ONCE, MAXIMUM_ATTACKERS_PER_CHALLENGED_CITY, MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_HAMLETS, MINIMUM_SIZE_OF_ATTACKER_CLAN_FOR_CITIES, MINIMUM_SIZE_OF_CLAN_FOR_SETTLING, CLAN_SIZE_LIMIT_INCLUDES_TRIAL_ACCOUNT_MEMBERS, GLYPH_HARVEST_ENABLED, DEFENDERS_CAN_INITIATE_ATTACK_CHALLENGES, ATTACKERS_CITIES_CAN_BE_COUNTER_CHALLENGED, ATTACKERS_CAN_JOIN_CHALLENGES_AFTER_PHASE_ONE, CITY_POWER_LEVEL_MULTIPLIER_FOR_WAGERS, MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_ASSET_HOLDERS, MINIMUM_WAGER_FOR_CHALLENGING_A_HAMLET_NON_ASSET_HOLDERS, MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_ASSET_HOLDERS, MINIMUM_WAGER_FOR_CHALLENGING_A_CITY_NON_ASSET_HOLDERS, WAGER_INCREASE_MULTIPLIER_PER_ATTACKER, WAGER_INCREASE_MULTIPLIER_PER_ACTIVE_ATTACK_CHALLENGE, WAGER_INCREASE_MULTIPLIER_PER_HOUR_PASSED_IN_CHALLENGE, WAGER_PENALTY_PERCENTAGE_LOST_TO_SYSTEM, WAGER_PERCENTAGE_FOR_DEFENDER_COUNTER_CHALLENGES, WAGER_PERCENTAGE_FOR_DEFENDER_ON_TIME_OUT_WIN, WAGER_PERCENTAGE_PAID_WHEN_SIEGE_STONES_ARE_DESTROYED, ASSET_HOLDERS_MUST_PAY_WAGERS, WAGER_DIVISION, WAGER_DIVISION_BIG_GEORGE_SPLIT_WINNERS_PERCENTAGE, WAGER_DIVISION_BIG_GEORGE_SPLIT_ALL_ATTACKERS_PERCENTAGE, WAGER_DIVISION_BIG_GEORGE_SPLIT_DAMAGERS_PERCENTAGE, WAGER_PERCENTAGE_LOST_TO_SYSTEM, WAGER_PERCENTAGE_FOR_SIEGE_STONE_DESTRUCTION_LOST_FOR_OTHERS, MINIMUM_SIEGE_STONES_REQUIRED, MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_HAMLETS, MAXIMUM_SIEGE_STONES_ALLOWED_AROUND_CITIES, SIEGE_STONE_MINIMUM_DISTANCE_FROM_CITY, SIEGE_STONE_MAXIMUM_DISTANCE_FROM_CITY, SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_SIEGE_STONES, SIEGE_STONE_MINIMUM_DISTANCE_FROM_OTHER_HOLDING, SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_HAMLETS, SIEGE_STONE_ITEM_RESOURCE_NAMES_ALLOWED_AROUND_CITIES, SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_HAMLETS, SIEGE_STONE_ITEM_RESOURCE_TYPES_ALLOWED_AROUND_CITIES, MONITOR_DAMAGE_DONE_TO_SIEGE_STONES, PERCENTAGE_OF_DEFENDER_WALLS_THAT_MUST_BE_DESTROYED, MAXIMUM_NUMBER_OF_WALLS_THAT_MUST_BE_DESTROYED, CHALLENGE_TIME_OUT_IS_A_WIN_FOR_DEFENDERS, ATTACKER_CITIES_CAN_BE_TAKEN_BY_ALL_CLANS, ATTACKER_CITIES_THAT_ARE_TAKEN_BY_PLAYERS_BECOME_NEUTRAL, ALL_ATTACKERS_REMOVED_IN_PHASE_ONE_ENDS_THE_CHALLENGE, ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE, ATTACKERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO, DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_ONE, DEFENDERS_ARE_ALLOWED_TO_BUILD_IN_PHASE_TWO, ATTACKERS_CITIES_BECOME_VULNERABLE, SIEGE_STONES_CAN_BE_PLACED_AFTER_PHASE_ONE, SIEGE_STONES_VULNERABLE_ONLY_IN_PHASE_ONE, ATTACKER_LOSS_CONDITION, DAMAGE_EVENT_SUMMARY_RENEW_THRESHOLD, POINTS_PER_BIND_STONE_HP_ATTACKERS, POINTS_PER_BIND_STONE_HP_DEFENDERS, POINTS_BONUS_FOR_CRITICAL_HIT_ATTACKERS, POINTS_BONUS_FOR_CRITICAL_HIT_DEFENDERS, LOG_VERBOSE_OUTPUT_IN_DEBUG};
    }

    static {
        ltq = SFClanConquestConfig$SettingID.eod();
    }
}

