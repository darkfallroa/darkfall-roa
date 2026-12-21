// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public final class SFChatFilterActionType
extends Enum {
    public static final /* enum */ SFChatFilterActionType SetValue = new SFChatFilterActionType("SetValue", 0);
    public static final /* enum */ SFChatFilterActionType ClearValue = new SFChatFilterActionType("ClearValue", 1);
    public static final /* enum */ SFChatFilterActionType AddValue = new SFChatFilterActionType("AddValue", 2);
    public static final /* enum */ SFChatFilterActionType RemoveValue = new SFChatFilterActionType("RemoveValue", 3);
    public static final /* enum */ SFChatFilterActionType ReplaceText = new SFChatFilterActionType("ReplaceText", 4);
    public static final /* enum */ SFChatFilterActionType CallTable = new SFChatFilterActionType("CallTable", 5);
    public static final SFChatFilterActionType[] VALUES;
    private static final /* synthetic */ SFChatFilterActionType[] ktb;

    public static SFChatFilterActionType[] values() {
        return (SFChatFilterActionType[])ktb.clone();
    }

    public static SFChatFilterActionType valueOf(String string) {
        return Enum.valueOf(SFChatFilterActionType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatFilterActionType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatFilterActionType[] dwk() {
        return new SFChatFilterActionType[]{SetValue, ClearValue, AddValue, RemoveValue, ReplaceText, CallTable};
    }

    static {
        ktb = SFChatFilterActionType.dwk();
        VALUES = SFChatFilterActionType.values();
    }
}

