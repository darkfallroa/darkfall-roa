// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

class bll {
    static final /* synthetic */ int[] kvb;

    static {
        kvb = new int[SFChatFilterRuleOption.values().length];
        try {
            bll.kvb[SFChatFilterRuleOption.Stop.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bll.kvb[SFChatFilterRuleOption.RestartAll.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bll.kvb[SFChatFilterRuleOption.Restart.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bll.kvb[SFChatFilterRuleOption.Return.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bll.kvb[SFChatFilterRuleOption.Continue.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

