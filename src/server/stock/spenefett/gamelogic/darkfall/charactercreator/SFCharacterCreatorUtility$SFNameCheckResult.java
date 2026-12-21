// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

public enum SFCharacterCreatorUtility$SFNameCheckResult {
    NameOK,
    InvalidCharacters,
    NotLongEnough,
    TooLong,
    ContainsReservedWord,
    TooManyDigits,
    AlreadyInUse,
    ServerError;

    public static final SFCharacterCreatorUtility$SFNameCheckResult[] VALUES;

    static {
        VALUES = SFCharacterCreatorUtility$SFNameCheckResult.values();
    }
}

