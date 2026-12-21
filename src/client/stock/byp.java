// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class byp {
    static final /* synthetic */ int[] nta;

    static {
        nta = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            byp.nta[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            byp.nta[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

