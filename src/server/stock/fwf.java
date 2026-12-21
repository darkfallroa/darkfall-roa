// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;

class fwf {
    static final /* synthetic */ int[] apU;
    static final /* synthetic */ int[] gVW;

    static {
        gVW = new int[SFContextConstants$ContextCommandTypes.values().length];
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.OPEN_LOCAL_SAFE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.INVITE_TO_CLAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.WHISPER_TO_PLAYER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.INVITE_TO_PARTY.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.INVITE_PLAYER_TO_HOUSE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.TRANSFER_HOUSE_TO_PLAYER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.START_PLAYER_TRADE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.BUILD_CITY.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.BIND_TO_CITY.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.gVW[SFContextConstants$ContextCommandTypes.PAY_HOUSE_TAXES.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        apU = new int[SFSessionConstants$SessionTypes.values().length];
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_BANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_CRAFTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_ENCHANTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_STORAGE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_TRADING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fwf.apU[SFSessionConstants$SessionTypes.SESSION_VENDOR.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

