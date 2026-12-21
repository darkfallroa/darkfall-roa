// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class een {
    static final /* synthetic */ int[] abwd;

    static {
        abwd = new int[SFClanOperationsResult.values().length];
        try {
            een.abwd[SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            een.abwd[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            een.abwd[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            een.abwd[SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

