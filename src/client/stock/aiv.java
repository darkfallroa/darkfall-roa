// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class aiv {
    static final /* synthetic */ int[] dxo;

    static {
        dxo = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            aiv.dxo[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aiv.dxo[SFConfirmationDialogConstants$ButtonTypes.Ignore.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            aiv.dxo[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

