// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class cxv {
    static final /* synthetic */ int[] Kz;

    static {
        Kz = new int[SFClanOperationsResult.values().length];
        try {
            cxv.Kz[SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxv.Kz[SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

