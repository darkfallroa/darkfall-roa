// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public final class SFContextConstants$ContextCommandTypes
extends Enum {
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_CLAN_ACCOUNT = new SFContextConstants$ContextCommandTypes("OPEN_CLAN_ACCOUNT", 0, nfb.bsjy);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_CLAN_ACCOUNT2 = new SFContextConstants$ContextCommandTypes("OPEN_CLAN_ACCOUNT2", 1, nfb.bsjz);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_CLAN_ACCOUNT3 = new SFContextConstants$ContextCommandTypes("OPEN_CLAN_ACCOUNT3", 2, nfb.bska);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_CLAN_ACCOUNT4 = new SFContextConstants$ContextCommandTypes("OPEN_CLAN_ACCOUNT4", 3, nfb.bskb);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_CLAN_ACCOUNT5 = new SFContextConstants$ContextCommandTypes("OPEN_CLAN_ACCOUNT5", 4, nfb.bskc);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_LOCAL_SAFE = new SFContextConstants$ContextCommandTypes("OPEN_LOCAL_SAFE", 5, nfb.bskd);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_PERSONAL_ACCOUNT = new SFContextConstants$ContextCommandTypes("OPEN_PERSONAL_ACCOUNT", 6, nfb.bske);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_PERSONAL_ACCOUNT2 = new SFContextConstants$ContextCommandTypes("OPEN_PERSONAL_ACCOUNT2", 7, nfb.bskf);
    public static final /* enum */ SFContextConstants$ContextCommandTypes INVITE_TO_CLAN = new SFContextConstants$ContextCommandTypes("INVITE_TO_CLAN", 8, nfb.bskh);
    public static final /* enum */ SFContextConstants$ContextCommandTypes INVITE_TO_PARTY = new SFContextConstants$ContextCommandTypes("INVITE_TO_PARTY", 9, nfb.bski);
    public static final /* enum */ SFContextConstants$ContextCommandTypes INVITE_TO_DUEL = new SFContextConstants$ContextCommandTypes("INVITE_TO_DUEL", 10, nfb.bskj);
    public static final /* enum */ SFContextConstants$ContextCommandTypes START_PLAYER_TRADE = new SFContextConstants$ContextCommandTypes("START_PLAYER_TRADE", 11, nfb.bskk);
    public static final /* enum */ SFContextConstants$ContextCommandTypes WHISPER_TO_PLAYER = new SFContextConstants$ContextCommandTypes("WHISPER_TO_PLAYER", 12, nfb.bskl);
    public static final /* enum */ SFContextConstants$ContextCommandTypes BIND_TO_CITY = new SFContextConstants$ContextCommandTypes("BIND_TO_CITY", 13, nfb.bsko);
    public static final /* enum */ SFContextConstants$ContextCommandTypes BUILD_CITY = new SFContextConstants$ContextCommandTypes("BUILD_CITY", 14, nfb.bskp);
    public static final /* enum */ SFContextConstants$ContextCommandTypes CITY_MAINTENANCE = new SFContextConstants$ContextCommandTypes("CITY_MAINTENANCE", 15, nfb.bskq);
    public static final /* enum */ SFContextConstants$ContextCommandTypes UNSPAWN_OBJECT = new SFContextConstants$ContextCommandTypes("UNSPAWN_OBJECT", 16, nfb.bskr);
    public static final /* enum */ SFContextConstants$ContextCommandTypes PAY_HOUSE_TAXES = new SFContextConstants$ContextCommandTypes("PAY_HOUSE_TAXES", 17, nfb.bsks);
    public static final /* enum */ SFContextConstants$ContextCommandTypes TRANSFER_HOUSE_TO_PLAYER = new SFContextConstants$ContextCommandTypes("TRANSFER_HOUSE_TO_PLAYER", 18, nfb.bskt);
    public static final /* enum */ SFContextConstants$ContextCommandTypes INVITE_PLAYER_TO_HOUSE = new SFContextConstants$ContextCommandTypes("INVITE_PLAYER_TO_HOUSE", 19, nfb.bsku);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_MARKET = new SFContextConstants$ContextCommandTypes("OPEN_MARKET", 20, nfb.bskv);
    public static final /* enum */ SFContextConstants$ContextCommandTypes OPEN_BILLBOARD = new SFContextConstants$ContextCommandTypes("OPEN_BILLBOARD", 21, nfb.bskw);
    public static final /* enum */ SFContextConstants$ContextCommandTypes CHAOS_BINDSTONE_MENU = new SFContextConstants$ContextCommandTypes("CHAOS_BINDSTONE_MENU", 22, nfb.bskx);
    public static final /* enum */ SFContextConstants$ContextCommandTypes CHAOS_BINDSTONE_ATTACK = new SFContextConstants$ContextCommandTypes("CHAOS_BINDSTONE_ATTACK", 23, nfb.bsky);
    public static final /* enum */ SFContextConstants$ContextCommandTypes BIND_TO_CHAOS_STONE = new SFContextConstants$ContextCommandTypes("BIND_TO_CHAOS_STONE", 24, nfb.bskz);
    public static final /* enum */ SFContextConstants$ContextCommandTypes MUTE_VOICE = new SFContextConstants$ContextCommandTypes("MUTE_VOICE", 25, nfb.bskm);
    public static final /* enum */ SFContextConstants$ContextCommandTypes UNMUTE_VOICE = new SFContextConstants$ContextCommandTypes("UNMUTE_VOICE", 26, nfb.bskn);
    public static final /* enum */ SFContextConstants$ContextCommandTypes HOLDING_PROSPERITY = new SFContextConstants$ContextCommandTypes("HOLDING_PROSPERITY", 27, nfb.chrv);
    public static final /* enum */ SFContextConstants$ContextCommandTypes CHAOS_BINDSTONE_CANCEL_CHALLENGE = new SFContextConstants$ContextCommandTypes("CHAOS_BINDSTONE_CANCEL_CHALLENGE", 28, nfb.cldk);
    private final nlg vqg;
    private static final /* synthetic */ SFContextConstants$ContextCommandTypes[] vqh;

    public static SFContextConstants$ContextCommandTypes[] values() {
        return (SFContextConstants$ContextCommandTypes[])vqh.clone();
    }

    public static SFContextConstants$ContextCommandTypes valueOf(String string) {
        return Enum.valueOf(SFContextConstants$ContextCommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFContextConstants$ContextCommandTypes() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.vqg = var3_1;
    }

    public static SFContextConstants$ContextCommandTypes getContextCommandType(int n) {
        SFContextConstants$ContextCommandTypes[] sFContextConstants$ContextCommandTypesArray = SFContextConstants$ContextCommandTypes.values();
        if (n < 0 || n >= sFContextConstants$ContextCommandTypesArray.length) {
            nhv.aav(5, "ContextCommandTypes", "getContextCommandType() Ordinal is invalid.");
            return null;
        }
        return sFContextConstants$ContextCommandTypesArray[n];
    }

    public nlg getUtterance() {
        return this.vqg;
    }

    private static /* synthetic */ SFContextConstants$ContextCommandTypes[] iix() {
        return new SFContextConstants$ContextCommandTypes[]{OPEN_CLAN_ACCOUNT, OPEN_CLAN_ACCOUNT2, OPEN_CLAN_ACCOUNT3, OPEN_CLAN_ACCOUNT4, OPEN_CLAN_ACCOUNT5, OPEN_LOCAL_SAFE, OPEN_PERSONAL_ACCOUNT, OPEN_PERSONAL_ACCOUNT2, INVITE_TO_CLAN, INVITE_TO_PARTY, INVITE_TO_DUEL, START_PLAYER_TRADE, WHISPER_TO_PLAYER, BIND_TO_CITY, BUILD_CITY, CITY_MAINTENANCE, UNSPAWN_OBJECT, PAY_HOUSE_TAXES, TRANSFER_HOUSE_TO_PLAYER, INVITE_PLAYER_TO_HOUSE, OPEN_MARKET, OPEN_BILLBOARD, CHAOS_BINDSTONE_MENU, CHAOS_BINDSTONE_ATTACK, BIND_TO_CHAOS_STONE, MUTE_VOICE, UNMUTE_VOICE, HOLDING_PROSPERITY, CHAOS_BINDSTONE_CANCEL_CHALLENGE};
    }

    static {
        vqh = SFContextConstants$ContextCommandTypes.iix();
    }
}

