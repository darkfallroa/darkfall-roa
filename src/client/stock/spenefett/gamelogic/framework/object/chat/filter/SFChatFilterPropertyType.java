// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat.filter;

public final class SFChatFilterPropertyType
extends Enum {
    public static final /* enum */ SFChatFilterPropertyType String = new SFChatFilterPropertyType("String", 0);
    public static final /* enum */ SFChatFilterPropertyType Integer = new SFChatFilterPropertyType("Integer", 1);
    public static final /* enum */ SFChatFilterPropertyType Boolean = new SFChatFilterPropertyType("Boolean", 2);
    public static final /* enum */ SFChatFilterPropertyType StringSet = new SFChatFilterPropertyType("StringSet", 3);
    public static final SFChatFilterPropertyType[] VALUES;
    private static final /* synthetic */ SFChatFilterPropertyType[] kup;

    public static SFChatFilterPropertyType[] values() {
        return (SFChatFilterPropertyType[])kup.clone();
    }

    public static SFChatFilterPropertyType valueOf(String string) {
        return Enum.valueOf(SFChatFilterPropertyType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatFilterPropertyType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatFilterPropertyType[] dww() {
        return new SFChatFilterPropertyType[]{String, Integer, Boolean, StringSet};
    }

    static {
        kup = SFChatFilterPropertyType.dww();
        VALUES = SFChatFilterPropertyType.values();
    }
}

