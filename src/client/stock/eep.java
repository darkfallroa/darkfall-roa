// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class eep {
    static final /* synthetic */ int[] abwg;

    static {
        abwg = new int[SFClanOperationsResult.values().length];
        try {
            eep.abwg[SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eep.abwg[SFClanOperationsResult.TARGET_PLAYER_NOT_CLANMEMBER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

