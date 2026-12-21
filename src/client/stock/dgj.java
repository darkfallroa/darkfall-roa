// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;

class dgj {
    static final /* synthetic */ int[] vru;
    static final /* synthetic */ int[] vrv;

    static {
        vrv = new int[SFContextConstants$ContextCommandTypes.values().length];
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT2.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT3.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT4.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT5.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT2.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_LOCAL_SAFE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.INVITE_TO_CLAN.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.OPEN_MARKET.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_MENU.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_ATTACK.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.BIND_TO_CHAOS_STONE.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.WHISPER_TO_PLAYER.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.MUTE_VOICE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.UNMUTE_VOICE.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.INVITE_TO_PARTY.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.INVITE_TO_DUEL.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.INVITE_PLAYER_TO_HOUSE.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.TRANSFER_HOUSE_TO_PLAYER.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.START_PLAYER_TRADE.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.BUILD_CITY.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.CITY_MAINTENANCE.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.BIND_TO_CITY.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vrv[SFContextConstants$ContextCommandTypes.PAY_HOUSE_TAXES.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        vru = new int[SFSessionConstants$SessionTypes.values().length];
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_BANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_CRAFTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_MARKET.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_ENCHANTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_STORAGE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_TRADING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgj.vru[SFSessionConstants$SessionTypes.SESSION_VENDOR.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

