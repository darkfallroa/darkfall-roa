// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;

class dgh {
    static final /* synthetic */ int[] vrn;
    static final /* synthetic */ int[] vro;

    static {
        vro = new int[SFContextSession$States.values().length];
        try {
            dgh.vro[SFContextSession$States.AWAITING_REQUESTING_COMMAND_LIST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vro[SFContextSession$States.AWAITING_SENDING_COMMAND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        vrn = new int[SFSessionConstants$SessionTypes.values().length];
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_BANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_CRAFTING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_MARKET.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_ENCHANTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_STORAGE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_TRADING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgh.vrn[SFSessionConstants$SessionTypes.SESSION_VENDOR.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

