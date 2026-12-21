// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class ees {
    static final /* synthetic */ int[] abwi;

    static {
        abwi = new int[SFClanOperationsResult.values().length];
        try {
            ees.abwi[SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ees.abwi[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ees.abwi[SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

