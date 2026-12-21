// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class ggv {
    static final /* synthetic */ int[] gUi;
    static final /* synthetic */ int[] Ky;

    static {
        Ky = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            ggv.Ky[SFConfirmationDialogConstants$ButtonTypes.ACCEPT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.Ky[SFConfirmationDialogConstants$ButtonTypes.DECLINE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        gUi = new int[SFClanPoliticsTypes.values().length];
        try {
            ggv.gUi[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.gUi[SFClanPoliticsTypes.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.gUi[SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.gUi[SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.gUi[SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ggv.gUi[SFClanPoliticsTypes.PEACE_TREATY_REJECT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

