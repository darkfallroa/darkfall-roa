// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class bws {
    static final /* synthetic */ int[] nlv;

    static {
        nlv = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            bws.nlv[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bws.nlv[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

