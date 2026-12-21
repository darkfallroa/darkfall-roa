// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForSkill$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ADD_TO_PLAYER = new SFChatProxyForSkill$CommandTypes("SKILL_ADD_TO_PLAYER", 0);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_LEVEL_FOR_PLAYER = new SFChatProxyForSkill$CommandTypes("SKILL_SET_LEVEL_FOR_PLAYER", 1);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ADD_ALL_PLAYER = new SFChatProxyForSkill$CommandTypes("SKILL_ADD_ALL_PLAYER", 2);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_ALL_PLAYER = new SFChatProxyForSkill$CommandTypes("SKILL_SET_ALL_PLAYER", 3);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ADD = new SFChatProxyForSkill$CommandTypes("SKILL_ADD", 4);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ADD_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_ADD_ALL", 5);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ALWAYS_FAIL = new SFChatProxyForSkill$CommandTypes("SKILL_ALWAYS_FAIL", 6);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ALWAYS_FAIL_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_ALWAYS_FAIL_ALL", 7);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ALWAYS_SUCCEED = new SFChatProxyForSkill$CommandTypes("SKILL_ALWAYS_SUCCEED", 8);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_ALWAYS_SUCCEED_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_ALWAYS_SUCCEED_ALL", 9);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_EXTENSION_ADD = new SFChatProxyForSkill$CommandTypes("SKILL_EXTENSION_ADD", 10);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_EXTENSION_PRINT = new SFChatProxyForSkill$CommandTypes("SKILL_EXTENSION_PRINT", 11);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_EXTENSION_PRINT_AVAILABLE = new SFChatProxyForSkill$CommandTypes("SKILL_EXTENSION_PRINT_AVAILABLE", 12);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_EXTENSION_REMOVE = new SFChatProxyForSkill$CommandTypes("SKILL_EXTENSION_REMOVE", 13);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_PRINT_LEVEL = new SFChatProxyForSkill$CommandTypes("SKILL_PRINT_LEVEL", 14);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_REMOVE_COOLDOWN_TIMERS = new SFChatProxyForSkill$CommandTypes("SKILL_REMOVE_COOLDOWN_TIMERS", 15);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_REMOVE_SKILL_CHECK_RULES = new SFChatProxyForSkill$CommandTypes("SKILL_REMOVE_SKILL_CHECK_RULES", 16);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_LEVEL = new SFChatProxyForSkill$CommandTypes("SKILL_SET_LEVEL", 17);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_LEVEL_FOR_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_SET_LEVEL_FOR_ALL", 18);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_MAX_LEVEL = new SFChatProxyForSkill$CommandTypes("SKILL_SET_MAX_LEVEL", 19);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_MIN_LEVEL = new SFChatProxyForSkill$CommandTypes("SKILL_SET_MIN_LEVEL", 20);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_POWER_GROUP_FOR_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_SET_POWER_GROUP_FOR_ALL", 21);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE = new SFChatProxyForSkill$CommandTypes("SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE", 22);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_STOP_ALL = new SFChatProxyForSkill$CommandTypes("SKILL_STOP_ALL", 23);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_XP_GAIN_MODIFIER_PRINT = new SFChatProxyForSkill$CommandTypes("SKILL_XP_GAIN_MODIFIER_PRINT", 24);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_XP_GAIN_MODIFIER_SET = new SFChatProxyForSkill$CommandTypes("SKILL_XP_GAIN_MODIFIER_SET", 25);
    public static final /* enum */ SFChatProxyForSkill$CommandTypes SKILL_RESEARCH_WIPE = new SFChatProxyForSkill$CommandTypes("SKILL_RESEARCH_WIPE", 26);
    private static final /* synthetic */ SFChatProxyForSkill$CommandTypes[] kpu;

    public static SFChatProxyForSkill$CommandTypes[] values() {
        return (SFChatProxyForSkill$CommandTypes[])kpu.clone();
    }

    public static SFChatProxyForSkill$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForSkill$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForSkill$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForSkill$CommandTypes[] dwg() {
        return new SFChatProxyForSkill$CommandTypes[]{SKILL_ADD_TO_PLAYER, SKILL_SET_LEVEL_FOR_PLAYER, SKILL_ADD_ALL_PLAYER, SKILL_SET_ALL_PLAYER, SKILL_ADD, SKILL_ADD_ALL, SKILL_ALWAYS_FAIL, SKILL_ALWAYS_FAIL_ALL, SKILL_ALWAYS_SUCCEED, SKILL_ALWAYS_SUCCEED_ALL, SKILL_EXTENSION_ADD, SKILL_EXTENSION_PRINT, SKILL_EXTENSION_PRINT_AVAILABLE, SKILL_EXTENSION_REMOVE, SKILL_PRINT_LEVEL, SKILL_REMOVE_COOLDOWN_TIMERS, SKILL_REMOVE_SKILL_CHECK_RULES, SKILL_SET_LEVEL, SKILL_SET_LEVEL_FOR_ALL, SKILL_SET_MAX_LEVEL, SKILL_SET_MIN_LEVEL, SKILL_SET_POWER_GROUP_FOR_ALL, SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE, SKILL_STOP_ALL, SKILL_XP_GAIN_MODIFIER_PRINT, SKILL_XP_GAIN_MODIFIER_SET, SKILL_RESEARCH_WIPE};
    }

    static {
        kpu = SFChatProxyForSkill$CommandTypes.dwg();
    }
}

