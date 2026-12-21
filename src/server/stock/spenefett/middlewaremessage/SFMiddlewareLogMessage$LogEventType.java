// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

public enum SFMiddlewareLogMessage$LogEventType {
    Unknown,
    Connect,
    CharacterCreation,
    PositionUpdate,
    Chat,
    Account,
    System;

    public static SFMiddlewareLogMessage$LogEventType[] VALUES;

    static {
        VALUES = SFMiddlewareLogMessage$LogEventType.values();
    }
}

