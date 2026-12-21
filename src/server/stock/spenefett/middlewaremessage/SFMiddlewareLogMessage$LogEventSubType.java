// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

public enum SFMiddlewareLogMessage$LogEventSubType {
    None,
    Connect_Connect,
    Connect_Disconnect,
    Chat_Global,
    Chat_Node,
    Chat_Area,
    Chat_User,
    Chat_Clan,
    Chat_ClanOfficers,
    Chat_Party,
    Chat_GM,
    Chat_MGM,
    Chat_Admin,
    Account_LoginSucceeded,
    Account_LoginFailedPassword,
    Account_LoginFailedDisabled,
    Account_LoginFailedWorldAccess,
    Account_LoginFailedNotOpen,
    Account_LoginFailedInvalidCharacter,
    Account_LoginFailedInvalidToken,
    Account_LoginFailedNoNodeIDs,
    Account_Disconnect,
    Account_LoginFailedAlreadyLoggedIn,
    Account_SuspiciousEvent,
    Account_Kick,
    Account_Ban,
    Chat_Race,
    Chat_Race_Alliance,
    Chat_Clan_Alliance,
    Acccount_PList,
    Account_SysInfo,
    System_Unspawn,
    System_Persistence,
    Account_ClearItems,
    Account_EquipItems;

    public static SFMiddlewareLogMessage$LogEventSubType[] VALUES;

    static {
        VALUES = SFMiddlewareLogMessage$LogEventSubType.values();
    }
}

