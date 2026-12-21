// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public final class SFChatFilterRuleOption
extends Enum {
    public static final /* enum */ SFChatFilterRuleOption Continue = new SFChatFilterRuleOption("Continue", 0);
    public static final /* enum */ SFChatFilterRuleOption Return = new SFChatFilterRuleOption("Return", 1);
    public static final /* enum */ SFChatFilterRuleOption Stop = new SFChatFilterRuleOption("Stop", 2);
    public static final /* enum */ SFChatFilterRuleOption Restart = new SFChatFilterRuleOption("Restart", 3);
    public static final /* enum */ SFChatFilterRuleOption RestartAll = new SFChatFilterRuleOption("RestartAll", 4);
    public static final SFChatFilterRuleOption[] VALUES;
    private static final /* synthetic */ SFChatFilterRuleOption[] kut;

    public static SFChatFilterRuleOption[] values() {
        return (SFChatFilterRuleOption[])kut.clone();
    }

    public static SFChatFilterRuleOption valueOf(String string) {
        return Enum.valueOf(SFChatFilterRuleOption.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatFilterRuleOption() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatFilterRuleOption[] dwz() {
        return new SFChatFilterRuleOption[]{Continue, Return, Stop, Restart, RestartAll};
    }

    static {
        kut = SFChatFilterRuleOption.dwz();
        VALUES = SFChatFilterRuleOption.values();
    }
}

