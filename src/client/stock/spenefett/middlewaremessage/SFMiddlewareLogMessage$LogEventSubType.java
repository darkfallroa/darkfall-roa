// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.middlewaremessage;

public final class SFMiddlewareLogMessage$LogEventSubType
extends Enum {
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType None = new SFMiddlewareLogMessage$LogEventSubType("None", 0);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Connect_Connect = new SFMiddlewareLogMessage$LogEventSubType("Connect_Connect", 1);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Connect_Disconnect = new SFMiddlewareLogMessage$LogEventSubType("Connect_Disconnect", 2);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Global = new SFMiddlewareLogMessage$LogEventSubType("Chat_Global", 3);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Node = new SFMiddlewareLogMessage$LogEventSubType("Chat_Node", 4);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Area = new SFMiddlewareLogMessage$LogEventSubType("Chat_Area", 5);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_User = new SFMiddlewareLogMessage$LogEventSubType("Chat_User", 6);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Clan = new SFMiddlewareLogMessage$LogEventSubType("Chat_Clan", 7);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_ClanOfficers = new SFMiddlewareLogMessage$LogEventSubType("Chat_ClanOfficers", 8);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Party = new SFMiddlewareLogMessage$LogEventSubType("Chat_Party", 9);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_GM = new SFMiddlewareLogMessage$LogEventSubType("Chat_GM", 10);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_MGM = new SFMiddlewareLogMessage$LogEventSubType("Chat_MGM", 11);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Admin = new SFMiddlewareLogMessage$LogEventSubType("Chat_Admin", 12);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginSucceeded = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginSucceeded", 13);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedPassword = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedPassword", 14);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedDisabled = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedDisabled", 15);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedWorldAccess = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedWorldAccess", 16);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedNotOpen = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedNotOpen", 17);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedInvalidCharacter = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedInvalidCharacter", 18);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedInvalidToken = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedInvalidToken", 19);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedNoNodeIDs = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedNoNodeIDs", 20);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_Disconnect = new SFMiddlewareLogMessage$LogEventSubType("Account_Disconnect", 21);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_LoginFailedAlreadyLoggedIn = new SFMiddlewareLogMessage$LogEventSubType("Account_LoginFailedAlreadyLoggedIn", 22);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_SuspiciousEvent = new SFMiddlewareLogMessage$LogEventSubType("Account_SuspiciousEvent", 23);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_Kick = new SFMiddlewareLogMessage$LogEventSubType("Account_Kick", 24);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_Ban = new SFMiddlewareLogMessage$LogEventSubType("Account_Ban", 25);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Race = new SFMiddlewareLogMessage$LogEventSubType("Chat_Race", 26);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Race_Alliance = new SFMiddlewareLogMessage$LogEventSubType("Chat_Race_Alliance", 27);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Clan_Alliance = new SFMiddlewareLogMessage$LogEventSubType("Chat_Clan_Alliance", 28);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Acccount_PList = new SFMiddlewareLogMessage$LogEventSubType("Acccount_PList", 29);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_SysInfo = new SFMiddlewareLogMessage$LogEventSubType("Account_SysInfo", 30);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType System_Unspawn = new SFMiddlewareLogMessage$LogEventSubType("System_Unspawn", 31);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType System_Persistence = new SFMiddlewareLogMessage$LogEventSubType("System_Persistence", 32);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_ClearItems = new SFMiddlewareLogMessage$LogEventSubType("Account_ClearItems", 33);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Account_EquipItems = new SFMiddlewareLogMessage$LogEventSubType("Account_EquipItems", 34);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_NewPlayers = new SFMiddlewareLogMessage$LogEventSubType("Chat_NewPlayers", 35);
    public static final /* enum */ SFMiddlewareLogMessage$LogEventSubType Chat_Trade = new SFMiddlewareLogMessage$LogEventSubType("Chat_Trade", 36);
    public static SFMiddlewareLogMessage$LogEventSubType[] VALUES;
    private static final /* synthetic */ SFMiddlewareLogMessage$LogEventSubType[] biut;

    public static SFMiddlewareLogMessage$LogEventSubType[] values() {
        return (SFMiddlewareLogMessage$LogEventSubType[])biut.clone();
    }

    public static SFMiddlewareLogMessage$LogEventSubType valueOf(String string) {
        return Enum.valueOf(SFMiddlewareLogMessage$LogEventSubType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMiddlewareLogMessage$LogEventSubType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMiddlewareLogMessage$LogEventSubType[] qqq() {
        return new SFMiddlewareLogMessage$LogEventSubType[]{None, Connect_Connect, Connect_Disconnect, Chat_Global, Chat_Node, Chat_Area, Chat_User, Chat_Clan, Chat_ClanOfficers, Chat_Party, Chat_GM, Chat_MGM, Chat_Admin, Account_LoginSucceeded, Account_LoginFailedPassword, Account_LoginFailedDisabled, Account_LoginFailedWorldAccess, Account_LoginFailedNotOpen, Account_LoginFailedInvalidCharacter, Account_LoginFailedInvalidToken, Account_LoginFailedNoNodeIDs, Account_Disconnect, Account_LoginFailedAlreadyLoggedIn, Account_SuspiciousEvent, Account_Kick, Account_Ban, Chat_Race, Chat_Race_Alliance, Chat_Clan_Alliance, Acccount_PList, Account_SysInfo, System_Unspawn, System_Persistence, Account_ClearItems, Account_EquipItems, Chat_NewPlayers, Chat_Trade};
    }

    static {
        biut = SFMiddlewareLogMessage$LogEventSubType.qqq();
        VALUES = SFMiddlewareLogMessage$LogEventSubType.values();
    }
}

