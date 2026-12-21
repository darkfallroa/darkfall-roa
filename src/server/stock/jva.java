// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;

class jva {
    static final /* synthetic */ int[] apU;
    static final /* synthetic */ int[] jRK;
    static final /* synthetic */ int[] gVW;

    static {
        gVW = new int[SFContextConstants$ContextCommandTypes.values().length];
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.BIND_TO_CITY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.BUILD_CITY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.INVITE_PLAYER_TO_HOUSE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.INVITE_TO_CLAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.INVITE_TO_PARTY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.OPEN_CLAN_ACCOUNT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.OPEN_LOCAL_SAFE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.PAY_HOUSE_TAXES.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.START_PLAYER_TRADE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.WHISPER_TO_PLAYER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.TRANSFER_HOUSE_TO_PLAYER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.gVW[SFContextConstants$ContextCommandTypes.UNSPAWN_OBJECT.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        jRK = new int[SFContextSession$States.values().length];
        try {
            jva.jRK[SFContextSession$States.AWAITING_REQUESTING_COMMAND_LIST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.jRK[SFContextSession$States.AWAITING_SENDING_COMMAND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        apU = new int[SFSessionConstants$SessionTypes.values().length];
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_BANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_CRAFTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_ENCHANTING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_STORAGE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_TRADING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            jva.apU[SFSessionConstants$SessionTypes.SESSION_VENDOR.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

