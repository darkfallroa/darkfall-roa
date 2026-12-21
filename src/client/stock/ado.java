// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.object.SFObject$States;

public class ado {
    public static final /* synthetic */ int[] aqo;
    public static final /* synthetic */ int[] aqp;

    static {
        aqp = new int[SFCharacterCreatorUtility$SFNameCheckResult.values().length];
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.AlreadyInUse.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.ContainsReservedWord.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.InvalidCharacters.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.NotLongEnough.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.ServerError.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.TooLong.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqp[SFCharacterCreatorUtility$SFNameCheckResult.TooManyDigits.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        aqo = new int[SFObject$States.values().length];
        try {
            ado.aqo[SFObject$States.UNINITIALIZED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqo[SFObject$States.INITIALIZED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqo[SFObject$States.READY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqo[SFObject$States.RUNNING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqo[SFObject$States.PREPARE_FOR_CLEANUP.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ado.aqo[SFObject$States.CLEANUP.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

