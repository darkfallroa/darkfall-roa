// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

class fc {
    static final /* synthetic */ int[] ig;
    static final /* synthetic */ int[] ih;

    static {
        ih = new int[SFClanKOSOperationResultType.values().length];
        try {
            fc.ih[SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ih[SFClanKOSOperationResultType.VALUE_ALREADY_SET.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        ig = new int[SFClanKOSOperationType.values().length];
        try {
            fc.ig[SFClanKOSOperationType.GetGuardOperationPolicy.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            fc.ig[SFClanKOSOperationType.ChangeGuardOperationPolicy.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

