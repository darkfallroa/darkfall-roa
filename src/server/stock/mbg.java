// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationType;

class mbg {
    static final /* synthetic */ int[] lGr;
    static final /* synthetic */ int[] lGs;

    static {
        lGs = new int[SFClanBankOperationResultType.values().length];
        try {
            mbg.lGs[SFClanBankOperationResultType.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGs[SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGs[SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGs[SFClanBankOperationResultType.ERROR_IN_PROCESSING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGs[SFClanBankOperationResultType.UNKNOWN_RESULT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGs[SFClanBankOperationResultType.VALUE_ALREADY_SET.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lGr = new int[SFClanBankOperationType.values().length];
        try {
            mbg.lGr[SFClanBankOperationType.GetBankOperationPolicy.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbg.lGr[SFClanBankOperationType.ChangeBankOperationPolicy.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

