// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class fsl {
    static final /* synthetic */ int[] Kz;

    static {
        Kz = new int[SFClanOperationsResult.values().length];
        try {
            fsl.Kz[SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.PLAYER_APPLICATION_REJECTED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fsl.Kz[SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

