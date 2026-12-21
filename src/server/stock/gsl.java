// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;

class gsl {
    static final /* synthetic */ int[] eum;

    static {
        eum = new int[SFCharacterCreatorUtility$SFNameCheckResult.values().length];
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.ServerError.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.TooLong.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gsl.eum[SFCharacterCreatorUtility$SFNameCheckResult.NameOK.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

