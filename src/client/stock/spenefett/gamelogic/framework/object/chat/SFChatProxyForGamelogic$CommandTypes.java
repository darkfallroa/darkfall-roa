// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForGamelogic$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_COMMIT_SUICIDE = new SFChatProxyForGamelogic$CommandTypes("ACTION_COMMIT_SUICIDE", 0);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_CREATE_PICKUP_SPAWNER = new SFChatProxyForGamelogic$CommandTypes("ACTION_CREATE_PICKUP_SPAWNER", 1);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_DUMP_ENGINE_DATA = new SFChatProxyForGamelogic$CommandTypes("ACTION_DUMP_ENGINE_DATA", 2);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_DUMP_PLAYER_SESSION_MANAGER = new SFChatProxyForGamelogic$CommandTypes("ACTION_DUMP_PLAYER_SESSION_MANAGER", 3);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_GANK = new SFChatProxyForGamelogic$CommandTypes("ACTION_GANK", 4);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_KILL_EXTERNAL_OBJECT = new SFChatProxyForGamelogic$CommandTypes("ACTION_KILL_EXTERNAL_OBJECT", 5);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_PERFORM_EFFECT = new SFChatProxyForGamelogic$CommandTypes("ACTION_PERFORM_EFFECT", 6);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_PERFORM_INVULNERABILITY_EFFECT = new SFChatProxyForGamelogic$CommandTypes("ACTION_PERFORM_INVULNERABILITY_EFFECT", 7);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_PERFORM_SLASHING_DAMAGE = new SFChatProxyForGamelogic$CommandTypes("ACTION_PERFORM_SLASHING_DAMAGE", 8);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_PERFORM_SLASHING_EFFECT = new SFChatProxyForGamelogic$CommandTypes("ACTION_PERFORM_SLASHING_EFFECT", 9);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_REVIVE = new SFChatProxyForGamelogic$CommandTypes("ACTION_REVIVE", 10);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ACTION_SET_BINDPOSITION = new SFChatProxyForGamelogic$CommandTypes("ACTION_SET_BINDPOSITION", 11);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ADM_MAKE_GAME_MASTER = new SFChatProxyForGamelogic$CommandTypes("ADM_MAKE_GAME_MASTER", 12);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ADM_SET_PLAYER_ACCESS_LEVEL = new SFChatProxyForGamelogic$CommandTypes("ADM_SET_PLAYER_ACCESS_LEVEL", 13);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAM = new SFChatProxyForGamelogic$CommandTypes("CAM", 14);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_POSITION_RESTORE = new SFChatProxyForGamelogic$CommandTypes("CAMERA_POSITION_RESTORE", 15);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_POSITION_SAVE = new SFChatProxyForGamelogic$CommandTypes("CAMERA_POSITION_SAVE", 16);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_TOGGLE_UNARMED_VIEW = new SFChatProxyForGamelogic$CommandTypes("CAMERA_TOGGLE_UNARMED_VIEW", 17);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE", 18);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_SET_FAST = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_SET_FAST", 19);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_SET_MAX = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_SET_MAX", 20);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_SET_NORMAL = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_SET_NORMAL", 21);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_SET_SLOW = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_SET_SLOW", 22);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAMERA_SPEED_SET_UPDATE_DELTA = new SFChatProxyForGamelogic$CommandTypes("CAMERA_SPEED_SET_UPDATE_DELTA", 23);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AUTO_PARRY = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AUTO_PARRY", 24);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AI_THREAT_TABLE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AI_THREAT_TABLE", 25);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AI_GROUP_STRATEGY = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AI_GROUP_STRATEGY", 26);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AI_MOB_FEAR = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AI_MOB_FEAR", 27);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AI_ANTI_CIRCLE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AI_ANTI_CIRCLE", 28);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_AUTOSTACK_NEW_ITEMS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_AUTOSTACK_NEW_ITEMS", 29);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_DO_DECAPITATE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_DO_DECAPITATE", 30);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_DO_HEADBASH = new SFChatProxyForGamelogic$CommandTypes("CONFIG_DO_HEADBASH", 31);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE", 32);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_ANY_REGENERATION = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_ANY_REGENERATION", 33);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_GLOBAL_REGENERATION = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_GLOBAL_REGENERATION", 34);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_HEALTH_REGENERATION = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_HEALTH_REGENERATION", 35);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE", 36);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS", 37);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENTER_DEATH = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENTER_DEATH", 38);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_ENTER_GANKMODE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_ENTER_GANKMODE", 39);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_OVERRIDE_CHARGING_TIMERS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_OVERRIDE_CHARGING_TIMERS", 40);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_OVERRIDE_ENCHANTMENT_TIMER = new SFChatProxyForGamelogic$CommandTypes("CONFIG_OVERRIDE_ENCHANTMENT_TIMER", 41);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_OVERRIDE_RECALL_TIMERS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_OVERRIDE_RECALL_TIMERS", 42);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS", 43);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_OVERRIDE_TELEPORT_TIMERS = new SFChatProxyForGamelogic$CommandTypes("CONFIG_OVERRIDE_TELEPORT_TIMERS", 44);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION = new SFChatProxyForGamelogic$CommandTypes("CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION", 45);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE", 46);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE = new SFChatProxyForGamelogic$CommandTypes("CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE", 47);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING = new SFChatProxyForGamelogic$CommandTypes("CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING", 48);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_PRINT_VALUES = new SFChatProxyForGamelogic$CommandTypes("CONFIG_PRINT_VALUES", 49);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_TARGET_SELF = new SFChatProxyForGamelogic$CommandTypes("CONFIG_TARGET_SELF", 50);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_RESEARCH_CRAFTED = new SFChatProxyForGamelogic$CommandTypes("CONFIG_RESEARCH_CRAFTED", 51);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES = new SFChatProxyForGamelogic$CommandTypes("CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES", 52);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_USE_SHORT_CORPSE_TIMER = new SFChatProxyForGamelogic$CommandTypes("CONFIG_USE_SHORT_CORPSE_TIMER", 53);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_USE_SHORT_GANKMODE_TIMER = new SFChatProxyForGamelogic$CommandTypes("CONFIG_USE_SHORT_GANKMODE_TIMER", 54);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CONFIG_VISUALIZE_TARGET_HARVESTING = new SFChatProxyForGamelogic$CommandTypes("CONFIG_VISUALIZE_TARGET_HARVESTING", 55);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CHANGE_GLOBAL_LOOT_TIME_INTERVAL = new SFChatProxyForGamelogic$CommandTypes("CHANGE_GLOBAL_LOOT_TIME_INTERVAL", 56);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_ANNOUNCEMENT = new SFChatProxyForGamelogic$CommandTypes("GM_ANNOUNCEMENT", 57);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_BAN = new SFChatProxyForGamelogic$CommandTypes("GM_BAN", 58);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_UNBAN = new SFChatProxyForGamelogic$CommandTypes("GM_UNBAN", 59);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MUTE = new SFChatProxyForGamelogic$CommandTypes("GM_MUTE", 60);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_UNMUTE = new SFChatProxyForGamelogic$CommandTypes("GM_UNMUTE", 61);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_WARN = new SFChatProxyForGamelogic$CommandTypes("GM_WARN", 62);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_FORCE_RECALL_OF_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_FORCE_RECALL_OF_PLAYER", 63);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_GODMODE = new SFChatProxyForGamelogic$CommandTypes("GM_GODMODE", 64);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INVISIBILITY = new SFChatProxyForGamelogic$CommandTypes("GM_INVISIBILITY", 65);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_HIDE = new SFChatProxyForGamelogic$CommandTypes("GM_HIDE", 66);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_UNLOCK_RECIPE = new SFChatProxyForGamelogic$CommandTypes("GM_UNLOCK_RECIPE", 67);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_LOCK_RECIPE = new SFChatProxyForGamelogic$CommandTypes("GM_LOCK_RECIPE", 68);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_KICK = new SFChatProxyForGamelogic$CommandTypes("GM_KICK", 69);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_RECALL_OF_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_RECALL_OF_PLAYER", 70);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_RESET_CAMP_FLAG = new SFChatProxyForGamelogic$CommandTypes("GM_RESET_CAMP_FLAG", 71);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_AREA_MESSAGE = new SFChatProxyForGamelogic$CommandTypes("GM_AREA_MESSAGE", 72);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TELEPORT_TO_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_TELEPORT_TO_PLAYER", 73);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TELEPORT_TO_POSITION = new SFChatProxyForGamelogic$CommandTypes("GM_TELEPORT_TO_POSITION", 74);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TELEPORT_TO_TILE = new SFChatProxyForGamelogic$CommandTypes("GM_TELEPORT_TO_TILE", 75);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TELEPORT_TO_CITY = new SFChatProxyForGamelogic$CommandTypes("GM_TELEPORT_TO_CITY", 76);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TELEPORT_TO_COORD = new SFChatProxyForGamelogic$CommandTypes("GM_TELEPORT_TO_COORD", 77);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_QUICK_TELEPORT_TO_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_QUICK_TELEPORT_TO_PLAYER", 78);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_QUICK_TELEPORT_TO_POSITION = new SFChatProxyForGamelogic$CommandTypes("GM_QUICK_TELEPORT_TO_POSITION", 79);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_QUICK_TELEPORT_TO_TILE = new SFChatProxyForGamelogic$CommandTypes("GM_QUICK_TELEPORT_TO_TILE", 80);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_QUICK_TELEPORT_TO_CITY = new SFChatProxyForGamelogic$CommandTypes("GM_QUICK_TELEPORT_TO_CITY", 81);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_QUICK_TELEPORT_TO_COORD = new SFChatProxyForGamelogic$CommandTypes("GM_QUICK_TELEPORT_TO_COORD", 82);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MONITOR_ENABLE = new SFChatProxyForGamelogic$CommandTypes("GM_MONITOR_ENABLE", 83);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MONITOR_DISABLE = new SFChatProxyForGamelogic$CommandTypes("GM_MONITOR_DISABLE", 84);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MONITOR_LIST = new SFChatProxyForGamelogic$CommandTypes("GM_MONITOR_LIST", 85);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAYER_MONITOR = new SFChatProxyForGamelogic$CommandTypes("GM_PLAYER_MONITOR", 86);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_ENABLE_NEWBIE_PROTECTION = new SFChatProxyForGamelogic$CommandTypes("GM_ENABLE_NEWBIE_PROTECTION", 87);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_DISABLE_NEWBIE_PROTECTION = new SFChatProxyForGamelogic$CommandTypes("GM_DISABLE_NEWBIE_PROTECTION", 88);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SET_NEWBIE_PROTECTION = new SFChatProxyForGamelogic$CommandTypes("GM_SET_NEWBIE_PROTECTION", 89);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_LIST_PLAYERS = new SFChatProxyForGamelogic$CommandTypes("GM_LIST_PLAYERS", 90);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAYER_CHANGE_NAME = new SFChatProxyForGamelogic$CommandTypes("GM_PLAYER_CHANGE_NAME", 91);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAYER_ITEM_LIST = new SFChatProxyForGamelogic$CommandTypes("GM_PLAYER_ITEM_LIST", 92);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_POPUP_TELL = new SFChatProxyForGamelogic$CommandTypes("GM_POPUP_TELL", 93);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_ATTACH = new SFChatProxyForGamelogic$CommandTypes("GM_ATTACH", 94);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_DETACH = new SFChatProxyForGamelogic$CommandTypes("GM_DETACH", 95);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLEARITEMS = new SFChatProxyForGamelogic$CommandTypes("GM_CLEARITEMS", 96);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAY_MONSTER = new SFChatProxyForGamelogic$CommandTypes("GM_PLAY_MONSTER", 97);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAY_MONSTER_NO_MORE = new SFChatProxyForGamelogic$CommandTypes("GM_PLAY_MONSTER_NO_MORE", 98);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_JUMP = new SFChatProxyForGamelogic$CommandTypes("GM_JUMP", 99);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_NOTIFY_ENABLE = new SFChatProxyForGamelogic$CommandTypes("GM_NOTIFY_ENABLE", 100);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_NOTIFY_DISABLE = new SFChatProxyForGamelogic$CommandTypes("GM_NOTIFY_DISABLE", 101);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLAN_INFO = new SFChatProxyForGamelogic$CommandTypes("GM_CLAN_INFO", 102);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLAN_MEMBERS = new SFChatProxyForGamelogic$CommandTypes("GM_CLAN_MEMBERS", 103);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLAN_RELATIONS = new SFChatProxyForGamelogic$CommandTypes("GM_CLAN_RELATIONS", 104);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLAN_HOLDINGS = new SFChatProxyForGamelogic$CommandTypes("GM_CLAN_HOLDINGS", 105);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLANCITY_OWNER = new SFChatProxyForGamelogic$CommandTypes("GM_CLANCITY_OWNER", 106);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CHANGE_RACE_ALLIANCE_CITY_OWNER = new SFChatProxyForGamelogic$CommandTypes("GM_CHANGE_RACE_ALLIANCE_CITY_OWNER", 107);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLANCITY_HISTORY = new SFChatProxyForGamelogic$CommandTypes("GM_CLANCITY_HISTORY", 108);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLANCITY_BINDSTONE = new SFChatProxyForGamelogic$CommandTypes("GM_CLANCITY_BINDSTONE", 109);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PLAYER_BINDSTONE = new SFChatProxyForGamelogic$CommandTypes("GM_PLAYER_BINDSTONE", 110);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INVENTORY_QUERY_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_INVENTORY_QUERY_PLAYER", 111);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INVENTORY_LIST_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_INVENTORY_LIST_PLAYER", 112);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INVENTORY_QUERY_CLAN = new SFChatProxyForGamelogic$CommandTypes("GM_INVENTORY_QUERY_CLAN", 113);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INVENTORY_LIST_CLAN = new SFChatProxyForGamelogic$CommandTypes("GM_INVENTORY_LIST_CLAN", 114);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SEAFORTRESS_INFO = new SFChatProxyForGamelogic$CommandTypes("GM_SEAFORTRESS_INFO", 115);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_TRIAL_ACCOUNT = new SFChatProxyForGamelogic$CommandTypes("GM_TRIAL_ACCOUNT", 116);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SEAFORTRESS_TIME_ADJUST = new SFChatProxyForGamelogic$CommandTypes("GM_SEAFORTRESS_TIME_ADJUST", 117);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MAINTENANCE = new SFChatProxyForGamelogic$CommandTypes("GM_MAINTENANCE", 118);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_MAINTENANCE_PRINT = new SFChatProxyForGamelogic$CommandTypes("GM_MAINTENANCE_PRINT", 119);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_NODEVAULT = new SFChatProxyForGamelogic$CommandTypes("GM_NODEVAULT", 120);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CITYBUFF = new SFChatProxyForGamelogic$CommandTypes("GM_CITYBUFF", 121);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_CLANTASKS = new SFChatProxyForGamelogic$CommandTypes("GM_CLANTASKS", 122);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_CAMP = new SFChatProxyForGamelogic$CommandTypes("SET_CAMP", 123);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_PLAYER_NAME = new SFChatProxyForGamelogic$CommandTypes("SET_PLAYER_NAME", 124);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_CORPSE = new SFChatProxyForGamelogic$CommandTypes("SPAWN_CORPSE", 125);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_MONSTER = new SFChatProxyForGamelogic$CommandTypes("SPAWN_MONSTER", 126);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_MONSTERS = new SFChatProxyForGamelogic$CommandTypes("SPAWN_MONSTERS", 127);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_PACK = new SFChatProxyForGamelogic$CommandTypes("SPAWN_PACK", 128);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_RESOURCE = new SFChatProxyForGamelogic$CommandTypes("SPAWN_RESOURCE", 129);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_RESOURCE_MESH = new SFChatProxyForGamelogic$CommandTypes("SPAWN_RESOURCE_MESH", 130);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_WILDLIFE = new SFChatProxyForGamelogic$CommandTypes("SPAWN_WILDLIFE", 131);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_DUMP_ALL = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_DUMP_ALL", 132);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_SET_ENABLE_CREATION = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_SET_ENABLE_CREATION", 133);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL", 134);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_START = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_START", 135);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_START_MAIN = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_START_MAIN", 136);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX = new SFChatProxyForGamelogic$CommandTypes("SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX", 137);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes BINDSTONE_RECALL = new SFChatProxyForGamelogic$CommandTypes("BINDSTONE_RECALL", 138);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes CAPITAL_RECALL = new SFChatProxyForGamelogic$CommandTypes("CAPITAL_RECALL", 139);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes HOUSE_RECALL = new SFChatProxyForGamelogic$CommandTypes("HOUSE_RECALL", 140);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes STUCK = new SFChatProxyForGamelogic$CommandTypes("STUCK", 141);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SUMMON_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SUMMON_PLAYER", 142);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes PLAYER_ALIASES = new SFChatProxyForGamelogic$CommandTypes("PLAYER_ALIASES", 143);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes PVP_ATTRIBUTE_SET = new SFChatProxyForGamelogic$CommandTypes("PVP_ATTRIBUTE_SET", 144);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes TRANSACTION_TRIGGER_DEFAULT_FAILURE = new SFChatProxyForGamelogic$CommandTypes("TRANSACTION_TRIGGER_DEFAULT_FAILURE", 145);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes TRANSACTION_TRIGGER_FAILURE = new SFChatProxyForGamelogic$CommandTypes("TRANSACTION_TRIGGER_FAILURE", 146);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes XML_ATTRIBUTE_INFO_HARVESTER = new SFChatProxyForGamelogic$CommandTypes("XML_ATTRIBUTE_INFO_HARVESTER", 147);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes XML_RELOAD_MISSILE_INFO_LIST = new SFChatProxyForGamelogic$CommandTypes("XML_RELOAD_MISSILE_INFO_LIST", 148);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes XML_VERIFY_RESOURCE = new SFChatProxyForGamelogic$CommandTypes("XML_VERIFY_RESOURCE", 149);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ENV_TOGGLE_STATE = new SFChatProxyForGamelogic$CommandTypes("ENV_TOGGLE_STATE", 150);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ENV_SET_TIME = new SFChatProxyForGamelogic$CommandTypes("ENV_SET_TIME", 151);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ENV_SET_REALSEC_GAMETIMESEC = new SFChatProxyForGamelogic$CommandTypes("ENV_SET_REALSEC_GAMETIMESEC", 152);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_WORLD_EVENT_TRIGGER = new SFChatProxyForGamelogic$CommandTypes("GM_WORLD_EVENT_TRIGGER", 153);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_WORLD_EVENT_STATUS = new SFChatProxyForGamelogic$CommandTypes("GM_WORLD_EVENT_STATUS", 154);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes PLAYTIME_QUERY = new SFChatProxyForGamelogic$CommandTypes("PLAYTIME_QUERY", 155);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SAY = new SFChatProxyForGamelogic$CommandTypes("GM_SAY", 156);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SAY_PLAYER = new SFChatProxyForGamelogic$CommandTypes("GM_SAY_PLAYER", 157);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_VOICEMUTE = new SFChatProxyForGamelogic$CommandTypes("GM_VOICEMUTE", 158);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_VOICEUNMUTE = new SFChatProxyForGamelogic$CommandTypes("GM_VOICEUNMUTE", 159);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SPAWN_VENDOR = new SFChatProxyForGamelogic$CommandTypes("SPAWN_VENDOR", 160);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes ADD_GOLD = new SFChatProxyForGamelogic$CommandTypes("ADD_GOLD", 161);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_MASTERY = new SFChatProxyForGamelogic$CommandTypes("SET_MASTERY", 162);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_ESSENCE = new SFChatProxyForGamelogic$CommandTypes("SET_ESSENCE", 163);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_HEALTH = new SFChatProxyForGamelogic$CommandTypes("SET_HEALTH", 164);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_MANA = new SFChatProxyForGamelogic$CommandTypes("SET_MANA", 165);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_STAMINA = new SFChatProxyForGamelogic$CommandTypes("SET_STAMINA", 166);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes HEAL_FULL = new SFChatProxyForGamelogic$CommandTypes("HEAL_FULL", 167);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_CD = new SFChatProxyForGamelogic$CommandTypes("MASTERY_CD", 168);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_CAPSTONE = new SFChatProxyForGamelogic$CommandTypes("MASTERY_CAPSTONE", 169);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_AURA = new SFChatProxyForGamelogic$CommandTypes("MASTERY_AURA", 170);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_TAUNT = new SFChatProxyForGamelogic$CommandTypes("MASTERY_TAUNT", 171);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SUMMON_PET = new SFChatProxyForGamelogic$CommandTypes("SUMMON_PET", 172);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes DISMISS_PET = new SFChatProxyForGamelogic$CommandTypes("DISMISS_PET", 173);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_PERSIST_DROPS = new SFChatProxyForGamelogic$CommandTypes("GM_PERSIST_DROPS", 174);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_LIST_NEARBY = new SFChatProxyForGamelogic$CommandTypes("GM_LIST_NEARBY", 175);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes COMPANION = new SFChatProxyForGamelogic$CommandTypes("COMPANION", 176);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes COMPANION_DISMISS = new SFChatProxyForGamelogic$CommandTypes("COMPANION_DISMISS", 177);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_RAIN = new SFChatProxyForGamelogic$CommandTypes("MASTERY_RAIN", 178);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes COMPANION_ATTACK = new SFChatProxyForGamelogic$CommandTypes("COMPANION_ATTACK", 179);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_LEVEL = new SFChatProxyForGamelogic$CommandTypes("MASTERY_LEVEL", 180);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_ESSENCE = new SFChatProxyForGamelogic$CommandTypes("MASTERY_ESSENCE", 181);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes PVP_MARK = new SFChatProxyForGamelogic$CommandTypes("PVP_MARK", 182);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes DEBUFF_ME = new SFChatProxyForGamelogic$CommandTypes("DEBUFF_ME", 183);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_SWAP = new SFChatProxyForGamelogic$CommandTypes("MASTERY_SWAP", 184);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_GATE = new SFChatProxyForGamelogic$CommandTypes("MASTERY_GATE", 185);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes WHERE_AM_I = new SFChatProxyForGamelogic$CommandTypes("WHERE_AM_I", 186);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_FORGET = new SFChatProxyForGamelogic$CommandTypes("MASTERY_FORGET", 187);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_BOARD = new SFChatProxyForGamelogic$CommandTypes("SLAYER_BOARD", 188);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_TAKE = new SFChatProxyForGamelogic$CommandTypes("SLAYER_TAKE", 189);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_STATUS = new SFChatProxyForGamelogic$CommandTypes("SLAYER_STATUS", 190);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_ABANDON = new SFChatProxyForGamelogic$CommandTypes("SLAYER_ABANDON", 191);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_BUY = new SFChatProxyForGamelogic$CommandTypes("SLAYER_BUY", 192);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes TELEGRAPH_ME = new SFChatProxyForGamelogic$CommandTypes("TELEGRAPH_ME", 193);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_BUY_SLOT = new SFChatProxyForGamelogic$CommandTypes("SLAYER_BUY_SLOT", 194);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_DEV_POINTS = new SFChatProxyForGamelogic$CommandTypes("SLAYER_DEV_POINTS", 195);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_TALISMAN = new SFChatProxyForGamelogic$CommandTypes("SLAYER_TALISMAN", 196);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_GIVE_TALISMAN = new SFChatProxyForGamelogic$CommandTypes("SLAYER_GIVE_TALISMAN", 197);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes TELEGRAPH_TEST = new SFChatProxyForGamelogic$CommandTypes("TELEGRAPH_TEST", 198);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes TELEGRAPH_DIST = new SFChatProxyForGamelogic$CommandTypes("TELEGRAPH_DIST", 199);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_BUY_RECALL = new SFChatProxyForGamelogic$CommandTypes("SLAYER_BUY_RECALL", 200);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_TALISMAN_PURGE = new SFChatProxyForGamelogic$CommandTypes("SLAYER_TALISMAN_PURGE", 201);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_TURNIN = new SFChatProxyForGamelogic$CommandTypes("SLAYER_TURNIN", 202);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_COMPLETE = new SFChatProxyForGamelogic$CommandTypes("SLAYER_COMPLETE", 203);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_POINTS_GRANT = new SFChatProxyForGamelogic$CommandTypes("SLAYER_POINTS_GRANT", 204);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_POINTS_REMOVE = new SFChatProxyForGamelogic$CommandTypes("SLAYER_POINTS_REMOVE", 205);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_MASTERY_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SET_MASTERY_FOR_PLAYER", 206);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SET_ESSENCE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SET_ESSENCE_FOR_PLAYER", 207);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_FORGET_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("MASTERY_FORGET_FOR_PLAYER", 208);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_CD_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("MASTERY_CD_FOR_PLAYER", 209);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_POINTS_GRANT_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_POINTS_GRANT_FOR_PLAYER", 210);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_POINTS_REMOVE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_POINTS_REMOVE_FOR_PLAYER", 211);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_GIVE_TALISMAN_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_GIVE_TALISMAN_FOR_PLAYER", 212);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_COMPLETE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_COMPLETE_FOR_PLAYER", 213);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_TALISMAN_PURGE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_TALISMAN_PURGE_FOR_PLAYER", 214);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes NEWPLAYER_HELPER = new SFChatProxyForGamelogic$CommandTypes("NEWPLAYER_HELPER", 215);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes NEWPLAYER_LEAVE = new SFChatProxyForGamelogic$CommandTypes("NEWPLAYER_LEAVE", 216);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_NEWPLAYER_MUTE = new SFChatProxyForGamelogic$CommandTypes("GM_NEWPLAYER_MUTE", 217);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_NEWPLAYER_UNMUTE = new SFChatProxyForGamelogic$CommandTypes("GM_NEWPLAYER_UNMUTE", 218);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_XP_GRANT = new SFChatProxyForGamelogic$CommandTypes("SLAYER_XP_GRANT", 219);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_GUIDE_PATH = new SFChatProxyForGamelogic$CommandTypes("SLAYER_GUIDE_PATH", 220);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_GUIDE_LESSON = new SFChatProxyForGamelogic$CommandTypes("SLAYER_GUIDE_LESSON", 221);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_GUIDE_RESTART = new SFChatProxyForGamelogic$CommandTypes("SLAYER_GUIDE_RESTART", 222);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_XP_GRANT_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_XP_GRANT_FOR_PLAYER", 223);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_RANK = new SFChatProxyForGamelogic$CommandTypes("MASTERY_RANK", 224);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MOUNT_SKIN_EXAMPLES = new SFChatProxyForGamelogic$CommandTypes("MOUNT_SKIN_EXAMPLES", 225);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INSTANCES = new SFChatProxyForGamelogic$CommandTypes("GM_INSTANCES", 226);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INSTANCE_GOTO = new SFChatProxyForGamelogic$CommandTypes("GM_INSTANCE_GOTO", 227);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_INSTANCE_RETURN = new SFChatProxyForGamelogic$CommandTypes("GM_INSTANCE_RETURN", 228);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_SET_LEVEL = new SFChatProxyForGamelogic$CommandTypes("SLAYER_SET_LEVEL", 229);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_SET_LEVEL_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_SET_LEVEL_FOR_PLAYER", 230);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_XP_GRANT = new SFChatProxyForGamelogic$CommandTypes("MASTERY_XP_GRANT", 231);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_XP_GRANT_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("MASTERY_XP_GRANT_FOR_PLAYER", 232);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_XP_REMOVE = new SFChatProxyForGamelogic$CommandTypes("SLAYER_XP_REMOVE", 233);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes SLAYER_XP_REMOVE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("SLAYER_XP_REMOVE_FOR_PLAYER", 234);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_XP_REMOVE = new SFChatProxyForGamelogic$CommandTypes("MASTERY_XP_REMOVE", 235);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes MASTERY_XP_REMOVE_FOR_PLAYER = new SFChatProxyForGamelogic$CommandTypes("MASTERY_XP_REMOVE_FOR_PLAYER", 236);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes GM_SURVEY = new SFChatProxyForGamelogic$CommandTypes("GM_SURVEY", 237);
    public static final /* enum */ SFChatProxyForGamelogic$CommandTypes AUTO_EAT_TOGGLE = new SFChatProxyForGamelogic$CommandTypes("AUTO_EAT_TOGGLE", 238);
    private static final /* synthetic */ SFChatProxyForGamelogic$CommandTypes[] kdj;

    public static SFChatProxyForGamelogic$CommandTypes[] values() {
        return (SFChatProxyForGamelogic$CommandTypes[])kdj.clone();
    }

    public static SFChatProxyForGamelogic$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForGamelogic$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForGamelogic$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForGamelogic$CommandTypes[] dui() {
        return new SFChatProxyForGamelogic$CommandTypes[]{ACTION_COMMIT_SUICIDE, ACTION_CREATE_PICKUP_SPAWNER, ACTION_DUMP_ENGINE_DATA, ACTION_DUMP_PLAYER_SESSION_MANAGER, ACTION_GANK, ACTION_KILL_EXTERNAL_OBJECT, ACTION_PERFORM_EFFECT, ACTION_PERFORM_INVULNERABILITY_EFFECT, ACTION_PERFORM_SLASHING_DAMAGE, ACTION_PERFORM_SLASHING_EFFECT, ACTION_REVIVE, ACTION_SET_BINDPOSITION, ADM_MAKE_GAME_MASTER, ADM_SET_PLAYER_ACCESS_LEVEL, CAM, CAMERA_POSITION_RESTORE, CAMERA_POSITION_SAVE, CAMERA_TOGGLE_UNARMED_VIEW, CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE, CAMERA_SPEED_SET_FAST, CAMERA_SPEED_SET_MAX, CAMERA_SPEED_SET_NORMAL, CAMERA_SPEED_SET_SLOW, CAMERA_SPEED_SET_UPDATE_DELTA, CONFIG_AUTO_PARRY, CONFIG_AI_THREAT_TABLE, CONFIG_AI_GROUP_STRATEGY, CONFIG_AI_MOB_FEAR, CONFIG_AI_ANTI_CIRCLE, CONFIG_AUTOSTACK_NEW_ITEMS, CONFIG_DO_DECAPITATE, CONFIG_DO_HEADBASH, CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE, CONFIG_ENABLE_ANY_REGENERATION, CONFIG_ENABLE_GLOBAL_REGENERATION, CONFIG_ENABLE_HEALTH_REGENERATION, CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE, CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS, CONFIG_ENTER_DEATH, CONFIG_ENTER_GANKMODE, CONFIG_OVERRIDE_CHARGING_TIMERS, CONFIG_OVERRIDE_ENCHANTMENT_TIMER, CONFIG_OVERRIDE_RECALL_TIMERS, CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS, CONFIG_OVERRIDE_TELEPORT_TIMERS, CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION, CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE, CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE, CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING, CONFIG_PRINT_VALUES, CONFIG_TARGET_SELF, CONFIG_RESEARCH_CRAFTED, CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES, CONFIG_USE_SHORT_CORPSE_TIMER, CONFIG_USE_SHORT_GANKMODE_TIMER, CONFIG_VISUALIZE_TARGET_HARVESTING, CHANGE_GLOBAL_LOOT_TIME_INTERVAL, GM_ANNOUNCEMENT, GM_BAN, GM_UNBAN, GM_MUTE, GM_UNMUTE, GM_WARN, GM_FORCE_RECALL_OF_PLAYER, GM_GODMODE, GM_INVISIBILITY, GM_HIDE, GM_UNLOCK_RECIPE, GM_LOCK_RECIPE, GM_KICK, GM_RECALL_OF_PLAYER, GM_RESET_CAMP_FLAG, GM_AREA_MESSAGE, GM_TELEPORT_TO_PLAYER, GM_TELEPORT_TO_POSITION, GM_TELEPORT_TO_TILE, GM_TELEPORT_TO_CITY, GM_TELEPORT_TO_COORD, GM_QUICK_TELEPORT_TO_PLAYER, GM_QUICK_TELEPORT_TO_POSITION, GM_QUICK_TELEPORT_TO_TILE, GM_QUICK_TELEPORT_TO_CITY, GM_QUICK_TELEPORT_TO_COORD, GM_MONITOR_ENABLE, GM_MONITOR_DISABLE, GM_MONITOR_LIST, GM_PLAYER_MONITOR, GM_ENABLE_NEWBIE_PROTECTION, GM_DISABLE_NEWBIE_PROTECTION, GM_SET_NEWBIE_PROTECTION, GM_LIST_PLAYERS, GM_PLAYER_CHANGE_NAME, GM_PLAYER_ITEM_LIST, GM_POPUP_TELL, GM_ATTACH, GM_DETACH, GM_CLEARITEMS, GM_PLAY_MONSTER, GM_PLAY_MONSTER_NO_MORE, GM_JUMP, GM_NOTIFY_ENABLE, GM_NOTIFY_DISABLE, GM_CLAN_INFO, GM_CLAN_MEMBERS, GM_CLAN_RELATIONS, GM_CLAN_HOLDINGS, GM_CLANCITY_OWNER, GM_CHANGE_RACE_ALLIANCE_CITY_OWNER, GM_CLANCITY_HISTORY, GM_CLANCITY_BINDSTONE, GM_PLAYER_BINDSTONE, GM_INVENTORY_QUERY_PLAYER, GM_INVENTORY_LIST_PLAYER, GM_INVENTORY_QUERY_CLAN, GM_INVENTORY_LIST_CLAN, GM_SEAFORTRESS_INFO, GM_TRIAL_ACCOUNT, GM_SEAFORTRESS_TIME_ADJUST, GM_MAINTENANCE, GM_MAINTENANCE_PRINT, GM_NODEVAULT, GM_CITYBUFF, GM_CLANTASKS, SET_CAMP, SET_PLAYER_NAME, SPAWN_CORPSE, SPAWN_MONSTER, SPAWN_MONSTERS, SPAWN_PACK, SPAWN_RESOURCE, SPAWN_RESOURCE_MESH, SPAWN_WILDLIFE, SPECIALEFFECT_DUMP_ALL, SPECIALEFFECT_SET_ENABLE_CREATION, SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL, SPECIALEFFECT_START, SPECIALEFFECT_START_MAIN, SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX, BINDSTONE_RECALL, CAPITAL_RECALL, HOUSE_RECALL, STUCK, SUMMON_PLAYER, PLAYER_ALIASES, PVP_ATTRIBUTE_SET, TRANSACTION_TRIGGER_DEFAULT_FAILURE, TRANSACTION_TRIGGER_FAILURE, XML_ATTRIBUTE_INFO_HARVESTER, XML_RELOAD_MISSILE_INFO_LIST, XML_VERIFY_RESOURCE, ENV_TOGGLE_STATE, ENV_SET_TIME, ENV_SET_REALSEC_GAMETIMESEC, GM_WORLD_EVENT_TRIGGER, GM_WORLD_EVENT_STATUS, PLAYTIME_QUERY, GM_SAY, GM_SAY_PLAYER, GM_VOICEMUTE, GM_VOICEUNMUTE, SPAWN_VENDOR, ADD_GOLD, SET_MASTERY, SET_ESSENCE, SET_HEALTH, SET_MANA, SET_STAMINA, HEAL_FULL, MASTERY_CD, MASTERY_CAPSTONE, MASTERY_AURA, MASTERY_TAUNT, SUMMON_PET, DISMISS_PET, GM_PERSIST_DROPS, GM_LIST_NEARBY, COMPANION, COMPANION_DISMISS, MASTERY_RAIN, COMPANION_ATTACK, MASTERY_LEVEL, MASTERY_ESSENCE, PVP_MARK, DEBUFF_ME, MASTERY_SWAP, MASTERY_GATE, WHERE_AM_I, MASTERY_FORGET, SLAYER_BOARD, SLAYER_TAKE, SLAYER_STATUS, SLAYER_ABANDON, SLAYER_BUY, TELEGRAPH_ME, SLAYER_BUY_SLOT, SLAYER_DEV_POINTS, SLAYER_TALISMAN, SLAYER_GIVE_TALISMAN, TELEGRAPH_TEST, TELEGRAPH_DIST, SLAYER_BUY_RECALL, SLAYER_TALISMAN_PURGE, SLAYER_TURNIN, SLAYER_COMPLETE, SLAYER_POINTS_GRANT, SLAYER_POINTS_REMOVE, SET_MASTERY_FOR_PLAYER, SET_ESSENCE_FOR_PLAYER, MASTERY_FORGET_FOR_PLAYER, MASTERY_CD_FOR_PLAYER, SLAYER_POINTS_GRANT_FOR_PLAYER, SLAYER_POINTS_REMOVE_FOR_PLAYER, SLAYER_GIVE_TALISMAN_FOR_PLAYER, SLAYER_COMPLETE_FOR_PLAYER, SLAYER_TALISMAN_PURGE_FOR_PLAYER, NEWPLAYER_HELPER, NEWPLAYER_LEAVE, GM_NEWPLAYER_MUTE, GM_NEWPLAYER_UNMUTE, SLAYER_XP_GRANT, SLAYER_GUIDE_PATH, SLAYER_GUIDE_LESSON, SLAYER_GUIDE_RESTART, SLAYER_XP_GRANT_FOR_PLAYER, MASTERY_RANK, MOUNT_SKIN_EXAMPLES, GM_INSTANCES, GM_INSTANCE_GOTO, GM_INSTANCE_RETURN, SLAYER_SET_LEVEL, SLAYER_SET_LEVEL_FOR_PLAYER, MASTERY_XP_GRANT, MASTERY_XP_GRANT_FOR_PLAYER, SLAYER_XP_REMOVE, SLAYER_XP_REMOVE_FOR_PLAYER, MASTERY_XP_REMOVE, MASTERY_XP_REMOVE_FOR_PLAYER, GM_SURVEY, AUTO_EAT_TOGGLE};
    }

    static {
        kdj = SFChatProxyForGamelogic$CommandTypes.dui();
    }
}

