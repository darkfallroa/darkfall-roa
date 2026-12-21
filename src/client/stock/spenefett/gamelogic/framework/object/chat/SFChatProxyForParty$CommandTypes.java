// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForParty$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYCREATE = new SFChatProxyForParty$CommandTypes("PARTYCREATE", 0);
    public static final /* enum */ SFChatProxyForParty$CommandTypes INVITE = new SFChatProxyForParty$CommandTypes("INVITE", 1);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTY_INVITE_PLAYER_BY_PSOGUID = new SFChatProxyForParty$CommandTypes("PARTY_INVITE_PLAYER_BY_PSOGUID", 2);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYLEAVE = new SFChatProxyForParty$CommandTypes("PARTYLEAVE", 3);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYOFFERALL = new SFChatProxyForParty$CommandTypes("PARTYOFFERALL", 4);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYOFFER = new SFChatProxyForParty$CommandTypes("PARTYOFFER", 5);
    public static final /* enum */ SFChatProxyForParty$CommandTypes WAYPOINTREMOVE = new SFChatProxyForParty$CommandTypes("WAYPOINTREMOVE", 6);
    public static final /* enum */ SFChatProxyForParty$CommandTypes WAYPOINT = new SFChatProxyForParty$CommandTypes("WAYPOINT", 7);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTY_TOGGLE_DISPLAY = new SFChatProxyForParty$CommandTypes("PARTY_TOGGLE_DISPLAY", 8);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYKICK = new SFChatProxyForParty$CommandTypes("PARTYKICK", 9);
    public static final /* enum */ SFChatProxyForParty$CommandTypes LINKPARTY = new SFChatProxyForParty$CommandTypes("LINKPARTY", 10);
    public static final /* enum */ SFChatProxyForParty$CommandTypes UNLINK = new SFChatProxyForParty$CommandTypes("UNLINK", 11);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYAPPLY = new SFChatProxyForParty$CommandTypes("PARTYAPPLY", 12);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYAPPLYCANCEL = new SFChatProxyForParty$CommandTypes("PARTYAPPLYCANCEL", 13);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYACCEPT = new SFChatProxyForParty$CommandTypes("PARTYACCEPT", 14);
    public static final /* enum */ SFChatProxyForParty$CommandTypes PARTYDECLINE = new SFChatProxyForParty$CommandTypes("PARTYDECLINE", 15);
    public static final /* enum */ SFChatProxyForParty$CommandTypes WAYPOINTAT = new SFChatProxyForParty$CommandTypes("WAYPOINTAT", 16);
    public static final /* enum */ SFChatProxyForParty$CommandTypes COMMANDERWAYPOINTAT = new SFChatProxyForParty$CommandTypes("COMMANDERWAYPOINTAT", 17);
    public static final /* enum */ SFChatProxyForParty$CommandTypes COMMANDERWAYPOINTREMOVE = new SFChatProxyForParty$CommandTypes("COMMANDERWAYPOINTREMOVE", 18);
    private static final /* synthetic */ SFChatProxyForParty$CommandTypes[] kfl;

    public static SFChatProxyForParty$CommandTypes[] values() {
        return (SFChatProxyForParty$CommandTypes[])kfl.clone();
    }

    public static SFChatProxyForParty$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForParty$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForParty$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForParty$CommandTypes[] dvg() {
        return new SFChatProxyForParty$CommandTypes[]{PARTYCREATE, INVITE, PARTY_INVITE_PLAYER_BY_PSOGUID, PARTYLEAVE, PARTYOFFERALL, PARTYOFFER, WAYPOINTREMOVE, WAYPOINT, PARTY_TOGGLE_DISPLAY, PARTYKICK, LINKPARTY, UNLINK, PARTYAPPLY, PARTYAPPLYCANCEL, PARTYACCEPT, PARTYDECLINE, WAYPOINTAT, COMMANDERWAYPOINTAT, COMMANDERWAYPOINTREMOVE};
    }

    static {
        kfl = SFChatProxyForParty$CommandTypes.dvg();
    }
}

