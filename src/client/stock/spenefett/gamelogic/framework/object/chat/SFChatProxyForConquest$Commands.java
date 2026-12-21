// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForConquest;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

final class SFChatProxyForConquest$Commands
extends Enum {
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_ADJUST_TIMER;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_SET_GRACE_PERIOD;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_CONFIG_SET;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_CONFIG_PRINT;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_STATUS_CLAN;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_STATUS_CITY;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_LOG_CLAN_HISTORY;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_LOG_CITY_HISTORY;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_ABORT_CLAN;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_ABORT_CITY;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_GUI_MONITOR_ENABLE;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_GUI_MONITOR_DISABLE;
    public static final /* enum */ SFChatProxyForConquest$Commands CONQUEST_LIST;
    public static final /* enum */ SFChatProxyForConquest$Commands GLYPH_CANCEL;
    public static final /* enum */ SFChatProxyForConquest$Commands GM_TERRITORY;
    public static final /* enum */ SFChatProxyForConquest$Commands GM_RUNECONQUEST;
    private SFPlayerAccessLevelType kaf = null;
    private nmc kag = null;
    private SFChatCommandParameter[] jrw = null;
    private static final /* synthetic */ SFChatProxyForConquest$Commands[] kah;
    static final /* synthetic */ boolean kai;

    public static SFChatProxyForConquest$Commands[] values() {
        return (SFChatProxyForConquest$Commands[])kah.clone();
    }

    public static SFChatProxyForConquest$Commands valueOf(String string) {
        return Enum.valueOf(SFChatProxyForConquest$Commands.class, string);
    }

    public SFPlayerAccessLevelType getMinimumAccessLevel() {
        return this.kaf;
    }

    public nmc getDescription() {
        return this.kag;
    }

    public SFChatCommandParameter[] getParameters() {
        return this.jrw;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForConquest$Commands(SFChatCommandParameter[] sFChatCommandParameterArray) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        if (!kai && sFChatCommandParameterArray == null) {
            throw new AssertionError();
        }
        if (!kai && var4_2 == null) {
            throw new AssertionError();
        }
        if (!kai && var5_3 == null) {
            throw new AssertionError();
        }
        this.kaf = sFChatCommandParameterArray;
        this.kag = var4_2;
        this.jrw = var5_3;
    }

    public static SFChatProxyForConquest$Commands getValueByOrdinal(int n) {
        if (n < 0 || n >= SFChatProxyForConquest$Commands.values().length) {
            return null;
        }
        return SFChatProxyForConquest$Commands.values()[n];
    }

    public boolean isDebugOnly() {
        switch (this.ordinal()) {
            case 0: 
            case 1: 
            case 2: 
            case 8: 
            case 9: 
            case 13: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFChatProxyForConquest$Commands[] dti() {
        return new SFChatProxyForConquest$Commands[]{CONQUEST_ADJUST_TIMER, CONQUEST_SET_GRACE_PERIOD, CONQUEST_CONFIG_SET, CONQUEST_CONFIG_PRINT, CONQUEST_STATUS_CLAN, CONQUEST_STATUS_CITY, CONQUEST_LOG_CLAN_HISTORY, CONQUEST_LOG_CITY_HISTORY, CONQUEST_ABORT_CLAN, CONQUEST_ABORT_CITY, CONQUEST_GUI_MONITOR_ENABLE, CONQUEST_GUI_MONITOR_DISABLE, CONQUEST_LIST, GLYPH_CANCEL, GM_TERRITORY, GM_RUNECONQUEST};
    }

    static {
        kai = !SFChatProxyForConquest.class.desiredAssertionStatus();
        CONQUEST_ADJUST_TIMER = new SFChatProxyForConquest$Commands("CONQUEST_ADJUST_TIMER", 0, SFPlayerAccessLevelType.ADMIN, new nmc("Command to adjust the current phase-timer for a specific challenge"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the city to adjust the conquest phase timer of")), new SFChatCommandParameter("timer_alteration", SFChatCommandParameter$TYPE.STRING, false, new nmc("The alteration to make to the phase timer - [+|-]x['d'|'h'|'m'] or [+|-][dd:][hh:]mm"))});
        CONQUEST_SET_GRACE_PERIOD = new SFChatProxyForConquest$Commands("CONQUEST_SET_GRACE_PERIOD", 1, SFPlayerAccessLevelType.ADMIN, new nmc("Command to set the grace period time for a specific city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the city to set the grace period time for")), new SFChatCommandParameter("grace_period", SFChatCommandParameter$TYPE.STRING, false, new nmc("The grace period to set for the city - x['d'|'h'|'m'] or [dd:][hh:]mm"))});
        CONQUEST_CONFIG_SET = new SFChatProxyForConquest$Commands("CONQUEST_CONFIG_SET", 2, SFPlayerAccessLevelType.ADMIN, new nmc("Command to set the value of a conquest configuration option"), new SFChatCommandParameter[]{new SFChatCommandParameter("setting_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the conquest configuration setting to set the value of")), new SFChatCommandParameter("setting_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("The value to set for the conquest configuration setting"))});
        CONQUEST_CONFIG_PRINT = new SFChatProxyForConquest$Commands("CONQUEST_CONFIG_PRINT", 3, SFPlayerAccessLevelType.ADMIN, new nmc("Command to print the current value of a conquest configuration option"), new SFChatCommandParameter[]{new SFChatCommandParameter("option_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the conquest configuration option to print the current value of"))});
        CONQUEST_STATUS_CLAN = new SFChatProxyForConquest$Commands("CONQUEST_STATUS_CLAN", 4, SFPlayerAccessLevelType.EXPERIENCED, new nmc("Command to output the current conquest status of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the clan to output the current conquest status of"))});
        CONQUEST_STATUS_CITY = new SFChatProxyForConquest$Commands("CONQUEST_STATUS_CITY", 5, SFPlayerAccessLevelType.EXPERIENCED, new nmc("Command to output the current conquest status of a specific city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the city to output the current conquest status of"))});
        CONQUEST_LOG_CLAN_HISTORY = new SFChatProxyForConquest$Commands("CONQUEST_LOG_CLAN_HISTORY", 6, SFPlayerAccessLevelType.ADMIN, new nmc("Command to display the conquest history of a specific clan in the stats-server log"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the clan to log the conquest history of"))});
        CONQUEST_LOG_CITY_HISTORY = new SFChatProxyForConquest$Commands("CONQUEST_LOG_CITY_HISTORY", 7, SFPlayerAccessLevelType.ADMIN, new nmc("Command to display the conquest history of a specific city in the stats-server log"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the city to log the conquest history of"))});
        CONQUEST_ABORT_CLAN = new SFChatProxyForConquest$Commands("CONQUEST_ABORT_CLAN", 8, SFPlayerAccessLevelType.ADMIN, new nmc("Command to abort one, or all, challenges of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the clan to abort the challenge, or challenges, of")), new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("The name of the city to abort the challenge of, for the specified clan"))});
        CONQUEST_ABORT_CITY = new SFChatProxyForConquest$Commands("CONQUEST_ABORT_CITY", 9, SFPlayerAccessLevelType.ADMIN, new nmc("Command to abort the challenge for a specific city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the city to abort the challenge of"))});
        CONQUEST_GUI_MONITOR_ENABLE = new SFChatProxyForConquest$Commands("CONQUEST_GUI_MONITOR_ENABLE", 10, SFPlayerAccessLevelType.EXPERIENCED, new nmc("Command to enable GUI monitoring of one, or all, challenges for a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the clan to enable GUI monitoring of the challenges of")), new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("The name of the city to enable GUI monitoring of the challenge of, for the specified clan"))});
        CONQUEST_GUI_MONITOR_DISABLE = new SFChatProxyForConquest$Commands("CONQUEST_GUI_MONITOR_DISABLE", 11, SFPlayerAccessLevelType.EXPERIENCED, new nmc("Command to disable GUI monitoring of one, or all, challenges for a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("The name of the clan to disable GUI monitoring of the challenges of")), new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("The name of the city to disable GUI monitoring of the challenge of, for the specified clan"))});
        CONQUEST_LIST = new SFChatProxyForConquest$Commands("CONQUEST_LIST", 12, SFPlayerAccessLevelType.EXPERIENCED, new nmc("Command to list all the currently active challenges in the world"), new SFChatCommandParameter[0]);
        GLYPH_CANCEL = new SFChatProxyForConquest$Commands("GLYPH_CANCEL", 13, SFPlayerAccessLevelType.ADMIN, new nmc("DEBUG-only: starts a defender cancel-channel on the nearest challenged glyph, as if you alt-used it"), new SFChatCommandParameter[0]);
        GM_TERRITORY = new SFChatProxyForConquest$Commands("GM_TERRITORY", 14, SFPlayerAccessLevelType.ADMIN, new nmc("Territory control probe: owner, network members, bonus % and state for a holding, a glyph, or your own tile"), new SFChatCommandParameter[]{new SFChatCommandParameter("sub_command", SFChatCommandParameter$TYPE.STRING, true, new nmc("'status' (default) or 'me' for the tile you are standing on")), new SFChatCommandParameter("name", SFChatCommandParameter$TYPE.STRING, true, new nmc("Holding name, glyph name or glyph tile code; omit for a world summary"))});
        GM_RUNECONQUEST = new SFChatProxyForConquest$Commands("GM_RUNECONQUEST", 15, SFPlayerAccessLevelType.ADMIN, new nmc("Rune conquest probe: '<glyph>' prints the battle on a rune glyph, 'abort <glyph>' voids it"), new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("Glyph name or tile code, optionally preceded by 'abort'"))});
        kah = SFChatProxyForConquest$Commands.dti();
    }
}

