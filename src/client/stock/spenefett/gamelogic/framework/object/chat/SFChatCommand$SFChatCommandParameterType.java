// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

public final class SFChatCommand$SFChatCommandParameterType
extends Enum {
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType BOOLEAN = new SFChatCommand$SFChatCommandParameterType("BOOLEAN", 0);
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType INTEGER = new SFChatCommand$SFChatCommandParameterType("INTEGER", 1);
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType DOUBLE = new SFChatCommand$SFChatCommandParameterType("DOUBLE", 2);
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType FLOAT = new SFChatCommand$SFChatCommandParameterType("FLOAT", 3);
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType STRING = new SFChatCommand$SFChatCommandParameterType("STRING", 4);
    public static final /* enum */ SFChatCommand$SFChatCommandParameterType SINGLE_STRING = new SFChatCommand$SFChatCommandParameterType("SINGLE_STRING", 5);
    public static final SFChatCommand$SFChatCommandParameterType[] VALUES;
    private static final /* synthetic */ SFChatCommand$SFChatCommandParameterType[] jqt;

    public static SFChatCommand$SFChatCommandParameterType[] values() {
        return (SFChatCommand$SFChatCommandParameterType[])jqt.clone();
    }

    public static SFChatCommand$SFChatCommandParameterType valueOf(String string) {
        return Enum.valueOf(SFChatCommand$SFChatCommandParameterType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatCommand$SFChatCommandParameterType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatCommand$SFChatCommandParameterType[] dsn() {
        return new SFChatCommand$SFChatCommandParameterType[]{BOOLEAN, INTEGER, DOUBLE, FLOAT, STRING, SINGLE_STRING};
    }

    static {
        jqt = SFChatCommand$SFChatCommandParameterType.dsn();
        VALUES = SFChatCommand$SFChatCommandParameterType.values();
    }
}

