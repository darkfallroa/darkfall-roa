// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;

class hiy {
    static final /* synthetic */ int[] algd;

    static {
        algd = new int[SFCharacterCreatorUtility$SFNameCheckResult.values().length];
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.ServerError.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.TooLong.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hiy.algd[SFCharacterCreatorUtility$SFNameCheckResult.NameOK.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

