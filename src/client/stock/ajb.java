// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class ajb {
    static final /* synthetic */ int[] ebq;
    static final /* synthetic */ int[] ebr;

    static {
        ebr = new int[SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.values().length];
        try {
            ajb.ebr[SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.LAWFUL_PLAYER_IN_LAWLESS_PARTY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajb.ebr[SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.LAWLESS_PLAYER_IN_LAWFUL_PARTY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ebq = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            ajb.ebq[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajb.ebq[SFConfirmationDialogConstants$ButtonTypes.Ignore.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ajb.ebq[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

