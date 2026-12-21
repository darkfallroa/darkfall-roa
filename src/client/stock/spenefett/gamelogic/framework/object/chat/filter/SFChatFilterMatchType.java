// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public final class SFChatFilterMatchType
extends Enum {
    public static final /* enum */ SFChatFilterMatchType IsSet = new SFChatFilterMatchType("IsSet", 0);
    public static final /* enum */ SFChatFilterMatchType LexicalEqual = new SFChatFilterMatchType("LexicalEqual", 1);
    public static final /* enum */ SFChatFilterMatchType ContainsString = new SFChatFilterMatchType("ContainsString", 2);
    public static final /* enum */ SFChatFilterMatchType BeginsWithString = new SFChatFilterMatchType("BeginsWithString", 3);
    public static final /* enum */ SFChatFilterMatchType EndsWithString = new SFChatFilterMatchType("EndsWithString", 4);
    public static final /* enum */ SFChatFilterMatchType LexicalLess = new SFChatFilterMatchType("LexicalLess", 5);
    public static final /* enum */ SFChatFilterMatchType LexicalGreater = new SFChatFilterMatchType("LexicalGreater", 6);
    public static final /* enum */ SFChatFilterMatchType LexicalLessEqual = new SFChatFilterMatchType("LexicalLessEqual", 7);
    public static final /* enum */ SFChatFilterMatchType LexicalGreaterEqual = new SFChatFilterMatchType("LexicalGreaterEqual", 8);
    public static final /* enum */ SFChatFilterMatchType RegexMatch = new SFChatFilterMatchType("RegexMatch", 9);
    public static final /* enum */ SFChatFilterMatchType Equal = new SFChatFilterMatchType("Equal", 10);
    public static final /* enum */ SFChatFilterMatchType Less = new SFChatFilterMatchType("Less", 11);
    public static final /* enum */ SFChatFilterMatchType Greater = new SFChatFilterMatchType("Greater", 12);
    public static final /* enum */ SFChatFilterMatchType LessEqual = new SFChatFilterMatchType("LessEqual", 13);
    public static final /* enum */ SFChatFilterMatchType GreaterEqual = new SFChatFilterMatchType("GreaterEqual", 14);
    private static final /* synthetic */ SFChatFilterMatchType[] ktt;

    public static SFChatFilterMatchType[] values() {
        return (SFChatFilterMatchType[])ktt.clone();
    }

    public static SFChatFilterMatchType valueOf(String string) {
        return Enum.valueOf(SFChatFilterMatchType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatFilterMatchType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatFilterMatchType[] dwo() {
        return new SFChatFilterMatchType[]{IsSet, LexicalEqual, ContainsString, BeginsWithString, EndsWithString, LexicalLess, LexicalGreater, LexicalLessEqual, LexicalGreaterEqual, RegexMatch, Equal, Less, Greater, LessEqual, GreaterEqual};
    }

    static {
        ktt = SFChatFilterMatchType.dwo();
    }
}

