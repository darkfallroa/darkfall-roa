// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatProxyForServer$CommandTypes;

class gd {
    static final /* synthetic */ int[] ku;

    static {
        ku = new int[SFChatProxyForServer$CommandTypes.values().length];
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.MSG.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.MSG_ALIAS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_GM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.GM_HELP.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.GM_REPORT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_MGM.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_ADMIN.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_RACE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_RACE_ALIAS.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE_ALIAS.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_TRADE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_TRADE_ALIAS.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES_ALIAS.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN_ALIAS.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS_ALIAS.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_PARTY.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_PARTY_ALIAS.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_GLOBAL.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_NODE.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SAY_CHAOS.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.IGNORE.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.UNIGNORE.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.IGNORELIST.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.TEAM.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ANNOTATION_ADD.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ANNOTATION_LIST.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ANNOTATION_REMOVE.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.SPAMCHAT.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ROLL.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ROLL_CLAN.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gd.ku[SFChatProxyForServer$CommandTypes.ROLL_PARTY.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

