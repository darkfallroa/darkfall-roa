// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class bom {
    static final /* synthetic */ int[] lrv;
    static final /* synthetic */ int[] lrw;

    static {
        lrw = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            bom.lrw[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lrv = new int[SFClanConquestOperationsResult.values().length];
        try {
            bom.lrv[SFClanConquestOperationsResult.TOO_SOON_TO_START_ANOTHER_CHALLENGE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bom.lrv[SFClanConquestOperationsResult.CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

