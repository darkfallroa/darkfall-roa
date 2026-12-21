// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationType;

class ecn {
    static final /* synthetic */ int[] abph;
    static final /* synthetic */ int[] abpi;

    static {
        abpi = new int[SFClanBankOperationResultType.values().length];
        try {
            ecn.abpi[SFClanBankOperationResultType.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abpi[SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abpi[SFClanBankOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abpi[SFClanBankOperationResultType.ERROR_IN_PROCESSING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abpi[SFClanBankOperationResultType.UNKNOWN_RESULT.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abpi[SFClanBankOperationResultType.VALUE_ALREADY_SET.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        abph = new int[SFClanBankOperationType.values().length];
        try {
            ecn.abph[SFClanBankOperationType.GetBankOperationPolicy.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecn.abph[SFClanBankOperationType.ChangeBankOperationPolicy.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

