// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public enum SFChatFilterActionType {
    SetValue,
    ClearValue,
    AddValue,
    RemoveValue,
    ReplaceText,
    CallTable;

    public static final SFChatFilterActionType[] VALUES;

    static {
        VALUES = SFChatFilterActionType.values();
    }
}

