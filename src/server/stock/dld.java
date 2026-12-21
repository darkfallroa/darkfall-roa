// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager$NameCheckStates;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.object.SFObject$States;

class dld {
    static final /* synthetic */ int[] aKg;
    static final /* synthetic */ int[] eul;
    static final /* synthetic */ int[] eum;

    static {
        eum = new int[SFCharacterCreatorUtility$SFNameCheckResult.values().length];
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.ServerError.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.TooLong.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.eum[SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        eul = new int[SFCharacterCreatorManager$NameCheckStates.values().length];
        try {
            dld.eul[SFCharacterCreatorManager$NameCheckStates.TO_GO_NEXT_SCREEN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aKg = new int[SFObject$States.values().length];
        try {
            dld.aKg[SFObject$States.UNINITIALIZED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.aKg[SFObject$States.INITIALIZED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.aKg[SFObject$States.READY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.aKg[SFObject$States.RUNNING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.aKg[SFObject$States.PREPARE_FOR_CLEANUP.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dld.aKg[SFObject$States.CLEANUP.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

