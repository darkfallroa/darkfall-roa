// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForServer$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForServer$CommandTypes MSG = new SFChatProxyForServer$CommandTypes("MSG", 0);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY = new SFChatProxyForServer$CommandTypes("SAY", 1);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN = new SFChatProxyForServer$CommandTypes("SAY_CLAN", 2);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN_OFFICERS = new SFChatProxyForServer$CommandTypes("SAY_CLAN_OFFICERS", 3);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_PARTY = new SFChatProxyForServer$CommandTypes("SAY_PARTY", 4);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GLOBAL = new SFChatProxyForServer$CommandTypes("SAY_GLOBAL", 5);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_NODE = new SFChatProxyForServer$CommandTypes("SAY_NODE", 6);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM = new SFChatProxyForServer$CommandTypes("SAY_GM", 7);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_MGM = new SFChatProxyForServer$CommandTypes("SAY_MGM", 8);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_ADMIN = new SFChatProxyForServer$CommandTypes("SAY_ADMIN", 9);
    public static final /* enum */ SFChatProxyForServer$CommandTypes GM_HELP = new SFChatProxyForServer$CommandTypes("GM_HELP", 10);
    public static final /* enum */ SFChatProxyForServer$CommandTypes GM_REPORT = new SFChatProxyForServer$CommandTypes("GM_REPORT", 11);
    public static final /* enum */ SFChatProxyForServer$CommandTypes IGNORE = new SFChatProxyForServer$CommandTypes("IGNORE", 12);
    public static final /* enum */ SFChatProxyForServer$CommandTypes UNIGNORE = new SFChatProxyForServer$CommandTypes("UNIGNORE", 13);
    public static final /* enum */ SFChatProxyForServer$CommandTypes IGNORELIST = new SFChatProxyForServer$CommandTypes("IGNORELIST", 14);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ANNOTATION_ADD = new SFChatProxyForServer$CommandTypes("ANNOTATION_ADD", 15);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ANNOTATION_ADD_AT_POSITION = new SFChatProxyForServer$CommandTypes("ANNOTATION_ADD_AT_POSITION", 16);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ANNOTATION_REMOVE = new SFChatProxyForServer$CommandTypes("ANNOTATION_REMOVE", 17);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ANNOTATION_LIST = new SFChatProxyForServer$CommandTypes("ANNOTATION_LIST", 18);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RACE = new SFChatProxyForServer$CommandTypes("SAY_RACE", 19);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RACE_ALLIANCE = new SFChatProxyForServer$CommandTypes("SAY_RACE_ALLIANCE", 20);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN_ALLIES = new SFChatProxyForServer$CommandTypes("SAY_CLAN_ALLIES", 21);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_CLAN_ALIAS", 22);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN_OFFICERS_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_CLAN_OFFICERS_ALIAS", 23);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_PARTY_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_PARTY_ALIAS", 24);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RACE_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_RACE_ALIAS", 25);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RACE_ALLIANCE_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_RACE_ALLIANCE_ALIAS", 26);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CLAN_ALLIES_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_CLAN_ALLIES_ALIAS", 27);
    public static final /* enum */ SFChatProxyForServer$CommandTypes MSG_ALIAS = new SFChatProxyForServer$CommandTypes("MSG_ALIAS", 28);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_TRADE = new SFChatProxyForServer$CommandTypes("SAY_TRADE", 29);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_TRADE_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_TRADE_ALIAS", 30);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RECRUITMENT = new SFChatProxyForServer$CommandTypes("SAY_RECRUITMENT", 31);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_RECRUITMENT_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_RECRUITMENT_ALIAS", 32);
    public static final /* enum */ SFChatProxyForServer$CommandTypes TEAM = new SFChatProxyForServer$CommandTypes("TEAM", 33);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SPAMCHAT = new SFChatProxyForServer$CommandTypes("SPAMCHAT", 34);
    public static final /* enum */ SFChatProxyForServer$CommandTypes TEST = new SFChatProxyForServer$CommandTypes("TEST", 35);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ROLL = new SFChatProxyForServer$CommandTypes("ROLL", 36);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ROLL_CLAN = new SFChatProxyForServer$CommandTypes("ROLL_CLAN", 37);
    public static final /* enum */ SFChatProxyForServer$CommandTypes ROLL_PARTY = new SFChatProxyForServer$CommandTypes("ROLL_PARTY", 38);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CHAOS = new SFChatProxyForServer$CommandTypes("SAY_CHAOS", 39);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_CHAOS_ALIAS = new SFChatProxyForServer$CommandTypes("SAY_CHAOS_ALIAS", 40);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_NEWPLAYERS = new SFChatProxyForServer$CommandTypes("SAY_NEWPLAYERS", 41);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_EVENTS = new SFChatProxyForServer$CommandTypes("SAY_GM_EVENTS", 42);
    public static final /* enum */ SFChatProxyForServer$CommandTypes VOICEMUTE = new SFChatProxyForServer$CommandTypes("VOICEMUTE", 43);
    public static final /* enum */ SFChatProxyForServer$CommandTypes VOICEUNMUTE = new SFChatProxyForServer$CommandTypes("VOICEUNMUTE", 44);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_HUMAN = new SFChatProxyForServer$CommandTypes("SAY_GM_HUMAN", 45);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_DWARF = new SFChatProxyForServer$CommandTypes("SAY_GM_DWARF", 46);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_MIRDAIN = new SFChatProxyForServer$CommandTypes("SAY_GM_MIRDAIN", 47);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_ORK = new SFChatProxyForServer$CommandTypes("SAY_GM_ORK", 48);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_MAHIRIM = new SFChatProxyForServer$CommandTypes("SAY_GM_MAHIRIM", 49);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_ALFAR = new SFChatProxyForServer$CommandTypes("SAY_GM_ALFAR", 50);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_MDH = new SFChatProxyForServer$CommandTypes("SAY_GM_MDH", 51);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_MO = new SFChatProxyForServer$CommandTypes("SAY_GM_MO", 52);
    public static final /* enum */ SFChatProxyForServer$CommandTypes SAY_GM_ARA = new SFChatProxyForServer$CommandTypes("SAY_GM_ARA", 53);
    private static final /* synthetic */ SFChatProxyForServer$CommandTypes[] kpq;

    public static SFChatProxyForServer$CommandTypes[] values() {
        return (SFChatProxyForServer$CommandTypes[])kpq.clone();
    }

    public static SFChatProxyForServer$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForServer$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForServer$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForServer$CommandTypes[] dvz() {
        return new SFChatProxyForServer$CommandTypes[]{MSG, SAY, SAY_CLAN, SAY_CLAN_OFFICERS, SAY_PARTY, SAY_GLOBAL, SAY_NODE, SAY_GM, SAY_MGM, SAY_ADMIN, GM_HELP, GM_REPORT, IGNORE, UNIGNORE, IGNORELIST, ANNOTATION_ADD, ANNOTATION_ADD_AT_POSITION, ANNOTATION_REMOVE, ANNOTATION_LIST, SAY_RACE, SAY_RACE_ALLIANCE, SAY_CLAN_ALLIES, SAY_CLAN_ALIAS, SAY_CLAN_OFFICERS_ALIAS, SAY_PARTY_ALIAS, SAY_RACE_ALIAS, SAY_RACE_ALLIANCE_ALIAS, SAY_CLAN_ALLIES_ALIAS, MSG_ALIAS, SAY_TRADE, SAY_TRADE_ALIAS, SAY_RECRUITMENT, SAY_RECRUITMENT_ALIAS, TEAM, SPAMCHAT, TEST, ROLL, ROLL_CLAN, ROLL_PARTY, SAY_CHAOS, SAY_CHAOS_ALIAS, SAY_NEWPLAYERS, SAY_GM_EVENTS, VOICEMUTE, VOICEUNMUTE, SAY_GM_HUMAN, SAY_GM_DWARF, SAY_GM_MIRDAIN, SAY_GM_ORK, SAY_GM_MAHIRIM, SAY_GM_ALFAR, SAY_GM_MDH, SAY_GM_MO, SAY_GM_ARA};
    }

    static {
        kpq = SFChatProxyForServer$CommandTypes.dvz();
    }
}

