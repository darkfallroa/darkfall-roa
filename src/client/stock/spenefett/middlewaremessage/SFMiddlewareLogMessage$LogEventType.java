// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

public final class SFMiddlewareLogMessage$LogEventType
extends Enum {
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType Unknown = new SFMiddlewareLogMessage$LogEventType("Unknown", 0);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType Connect = new SFMiddlewareLogMessage$LogEventType("Connect", 1);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType CharacterCreation = new SFMiddlewareLogMessage$LogEventType("CharacterCreation", 2);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType PositionUpdate = new SFMiddlewareLogMessage$LogEventType("PositionUpdate", 3);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType Chat = new SFMiddlewareLogMessage$LogEventType("Chat", 4);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType Account = new SFMiddlewareLogMessage$LogEventType("Account", 5);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventType System = new SFMiddlewareLogMessage$LogEventType("System", 6);
    public static SFMiddlewareLogMessage$LogEventType[] VALUES;
    private static final /* synthetic */ SFMiddlewareLogMessage$LogEventType[] biuu;

    public static SFMiddlewareLogMessage$LogEventType[] values() {
        return (SFMiddlewareLogMessage$LogEventType[])biuu.clone();
    }

    public static SFMiddlewareLogMessage$LogEventType valueOf(String string) {
        return Enum.valueOf(SFMiddlewareLogMessage$LogEventType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMiddlewareLogMessage$LogEventType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMiddlewareLogMessage$LogEventType[] qqr() {
        return new SFMiddlewareLogMessage$LogEventType[]{Unknown, Connect, CharacterCreation, PositionUpdate, Chat, Account, System};
    }

    static {
        biuu = SFMiddlewareLogMessage$LogEventType.qqr();
        VALUES = SFMiddlewareLogMessage$LogEventType.values();
    }
}

