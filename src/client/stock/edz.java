// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

class edz {
    static final /* synthetic */ int[] abvk;
    static final /* synthetic */ int[] abvl;

    static {
        abvl = new int[SFClanKOSOperationResultType.values().length];
        try {
            edz.abvl[SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvl[SFClanKOSOperationResultType.VALUE_ALREADY_SET.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        abvk = new int[SFClanKOSOperationType.values().length];
        try {
            edz.abvk[SFClanKOSOperationType.GetGuardOperationPolicy.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            edz.abvk[SFClanKOSOperationType.ChangeGuardOperationPolicy.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

