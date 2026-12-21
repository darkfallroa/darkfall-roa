// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class eck {
    static final /* synthetic */ int[] abpa;

    static {
        abpa = new int[SFClanOperationsResult.values().length];
        try {
            eck.abpa[SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.PLAYER_APPLICATION_REJECTED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eck.abpa[SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

