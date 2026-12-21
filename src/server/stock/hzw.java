// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

class hzw {
    static final /* synthetic */ int[] iHu;

    static {
        iHu = new int[SFChatFilterRuleOption.values().length];
        try {
            hzw.iHu[SFChatFilterRuleOption.Stop.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hzw.iHu[SFChatFilterRuleOption.RestartAll.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hzw.iHu[SFChatFilterRuleOption.Restart.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hzw.iHu[SFChatFilterRuleOption.Return.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hzw.iHu[SFChatFilterRuleOption.Continue.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

