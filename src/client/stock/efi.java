// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class efi {
    static final /* synthetic */ int[] abyk;

    static {
        abyk = new int[SFClanOperationsResult.values().length];
        try {
            efi.abyk[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.PLAYER_RANK_ALREADY_CHANGED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.PROMOTION_OPERATION_SUCCESSFULL.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.DEMOTION_OPERATION_SUCCESSFULL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.CLAN_NEEDS_A_NEW_SUPREME_GENERAL_FIRST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.NEW_RANK_IS_THE_SAME.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            efi.abyk[SFClanOperationsResult.TARGET_MEMBER_IS_TRIAL_ACCOUNT_AND_CANNOT_BE_PROMOTED.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

