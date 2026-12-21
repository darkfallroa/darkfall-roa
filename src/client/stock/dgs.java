// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class dgs {
    static final /* synthetic */ int[] vtl;

    static {
        vtl = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            dgs.vtl[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgs.vtl[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dgs.vtl[SFConfirmationDialogConstants$ButtonTypes.Ignore.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

