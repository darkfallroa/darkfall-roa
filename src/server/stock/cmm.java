// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;

class cmm {
    static final /* synthetic */ int[] dMM;
    static final /* synthetic */ int[] Kz;

    static {
        Kz = new int[SFClanOperationsResult.values().length];
        try {
            cmm.Kz[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmm.Kz[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmm.Kz[SFClanOperationsResult.PLAYER_IS_NOT_BANNED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cmm.Kz[SFClanOperationsResult.PLAYER_UNBANNED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dMM = new int[SFClanMemberOperations.values().length];
        try {
            cmm.dMM[SFClanMemberOperations.MemberUnban.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

