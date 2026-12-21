// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class ecp {
    static final /* synthetic */ int[] abpy;
    static final /* synthetic */ int[] abpz;

    static {
        abpz = new int[SFClanOperationsResult.values().length];
        try {
            ecp.abpz[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecp.abpz[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecp.abpz[SFClanOperationsResult.PLAYER_IS_NOT_BANNED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ecp.abpz[SFClanOperationsResult.PLAYER_UNBANNED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        abpy = new int[SFClanMemberOperations.values().length];
        try {
            ecp.abpy[SFClanMemberOperations.MemberUnban.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

