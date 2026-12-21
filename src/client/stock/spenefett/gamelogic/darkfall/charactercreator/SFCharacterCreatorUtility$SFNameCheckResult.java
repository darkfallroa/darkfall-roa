// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

public final class SFCharacterCreatorUtility$SFNameCheckResult
extends Enum {
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult NameOK = new SFCharacterCreatorUtility$SFNameCheckResult("NameOK", 0);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult InvalidCharacters = new SFCharacterCreatorUtility$SFNameCheckResult("InvalidCharacters", 1);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult NotLongEnough = new SFCharacterCreatorUtility$SFNameCheckResult("NotLongEnough", 2);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult TooLong = new SFCharacterCreatorUtility$SFNameCheckResult("TooLong", 3);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult ContainsReservedWord = new SFCharacterCreatorUtility$SFNameCheckResult("ContainsReservedWord", 4);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult TooManyDigits = new SFCharacterCreatorUtility$SFNameCheckResult("TooManyDigits", 5);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult AlreadyInUse = new SFCharacterCreatorUtility$SFNameCheckResult("AlreadyInUse", 6);
    public static final /* enum */ SFCharacterCreatorUtility$SFNameCheckResult ServerError = new SFCharacterCreatorUtility$SFNameCheckResult("ServerError", 7);
    public static final SFCharacterCreatorUtility$SFNameCheckResult[] VALUES;
    private static final /* synthetic */ SFCharacterCreatorUtility$SFNameCheckResult[] auf;

    public static SFCharacterCreatorUtility$SFNameCheckResult[] values() {
        return (SFCharacterCreatorUtility$SFNameCheckResult[])auf.clone();
    }

    public static SFCharacterCreatorUtility$SFNameCheckResult valueOf(String string) {
        return Enum.valueOf(SFCharacterCreatorUtility$SFNameCheckResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterCreatorUtility$SFNameCheckResult() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCharacterCreatorUtility$SFNameCheckResult[] ahi() {
        return new SFCharacterCreatorUtility$SFNameCheckResult[]{NameOK, InvalidCharacters, NotLongEnough, TooLong, ContainsReservedWord, TooManyDigits, AlreadyInUse, ServerError};
    }

    static {
        auf = SFCharacterCreatorUtility$SFNameCheckResult.ahi();
        VALUES = SFCharacterCreatorUtility$SFNameCheckResult.values();
    }
}

