// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForGamelogic$CommandTypes;

class aaq {
    static final /* synthetic */ int[] acf;

    static {
        acf = new int[SFChatProxyForGamelogic$CommandTypes.values().length];
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_COMMIT_SUICIDE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_CREATE_PICKUP_SPAWNER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_ENGINE_DATA.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_PLAYER_SESSION_MANAGER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_GANK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_KILL_EXTERNAL_OBJECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_EFFECT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_INVULNERABILITY_EFFECT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_DAMAGE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_EFFECT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_REVIVE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ACTION_SET_BINDPOSITION.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ADM_MAKE_GAME_MASTER.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.ADM_SET_PLAYER_ACCESS_LEVEL.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_RESTORE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_SAVE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_TOGGLE_UNARMED_VIEW.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_FAST.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_MAX.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_NORMAL.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_SLOW.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_UPDATE_DELTA.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTO_PARRY.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTOSTACK_NEW_ITEMS.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_DECAPITATE.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_HEADBASH.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ANY_REGENERATION.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_GLOBAL_REGENERATION.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_HEALTH_REGENERATION.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_DEATH.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_GANKMODE.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_CHARGING_TIMERS.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_ENCHANTMENT_TIMER.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RECALL_TIMERS.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_TELEPORT_TIMERS.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_PRINT_VALUES.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_TARGET_SELF.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_CORPSE_TIMER.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_GANKMODE_TIMER.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CONFIG_VISUALIZE_TARGET_HARVESTING.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.CHANGE_GLOBAL_LOOT_TIME_INTERVAL.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_BAN.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_FORCE_RECALL_OF_PLAYER.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_CHANGE_NAME.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_GODMODE.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_INVISIBILITY.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TRIAL_ACCOUNT.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_KICK.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_RECALL_OF_PLAYER.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_RESET_CAMP_FLAG.ordinal()] = 60;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_AREA_MESSAGE.ordinal()] = 61;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_PLAYER.ordinal()] = 62;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_PLAYER.ordinal()] = 63;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_POSITION.ordinal()] = 64;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_POSITION.ordinal()] = 65;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_COORD.ordinal()] = 66;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_COORD.ordinal()] = 67;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_TILE.ordinal()] = 68;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_TILE.ordinal()] = 69;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_CITY.ordinal()] = 70;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_CITY.ordinal()] = 71;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_ENABLE.ordinal()] = 72;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_DISABLE.ordinal()] = 73;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_LIST.ordinal()] = 74;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_MONITOR.ordinal()] = 75;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_ITEM_LIST.ordinal()] = 76;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_ATTACH.ordinal()] = 77;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_DETACH.ordinal()] = 78;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLEARITEMS.ordinal()] = 79;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_POPUP_TELL.ordinal()] = 80;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_SET_NEWBIE_PROTECTION.ordinal()] = 81;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_ENABLE_NEWBIE_PROTECTION.ordinal()] = 82;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_DISABLE_NEWBIE_PROTECTION.ordinal()] = 83;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_LIST_PLAYERS.ordinal()] = 84;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER.ordinal()] = 85;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER_NO_MORE.ordinal()] = 86;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_JUMP.ordinal()] = 87;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_ENABLE.ordinal()] = 88;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_DISABLE.ordinal()] = 89;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLAN_INFO.ordinal()] = 90;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLAN_MEMBERS.ordinal()] = 91;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLAN_RELATIONS.ordinal()] = 92;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLAN_HOLDINGS.ordinal()] = 93;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_OWNER.ordinal()] = 94;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_HISTORY.ordinal()] = 95;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_BINDSTONE.ordinal()] = 96;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_BINDSTONE.ordinal()] = 97;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_PLAYER.ordinal()] = 98;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_PLAYER.ordinal()] = 99;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_CLAN.ordinal()] = 100;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_CLAN.ordinal()] = 101;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.GM_SEAFORTRESS_INFO.ordinal()] = 102;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SET_CAMP.ordinal()] = 103;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SET_PLAYER_NAME.ordinal()] = 104;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_CORPSE.ordinal()] = 105;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTER.ordinal()] = 106;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTERS.ordinal()] = 107;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE.ordinal()] = 108;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE_MESH.ordinal()] = 109;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPAWN_WILDLIFE.ordinal()] = 110;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_DUMP_ALL.ordinal()] = 111;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SET_ENABLE_CREATION.ordinal()] = 112;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL.ordinal()] = 113;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START.ordinal()] = 114;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START_MAIN.ordinal()] = 115;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX.ordinal()] = 116;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.BINDSTONE_RECALL.ordinal()] = 117;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.HOUSE_RECALL.ordinal()] = 118;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.STUCK.ordinal()] = 119;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.SUMMON_PLAYER.ordinal()] = 120;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_DEFAULT_FAILURE.ordinal()] = 121;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_FAILURE.ordinal()] = 122;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.XML_ATTRIBUTE_INFO_HARVESTER.ordinal()] = 123;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.XML_RELOAD_MISSILE_INFO_LIST.ordinal()] = 124;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aaq.acf[SFChatProxyForGamelogic$CommandTypes.XML_VERIFY_RESOURCE.ordinal()] = 125;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

