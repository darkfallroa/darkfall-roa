// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;

class eel {
    static final /* synthetic */ int[] abvz;
    static final /* synthetic */ int[] abwa;

    static {
        abwa = new int[SFClanKOSOperationResultType.values().length];
        try {
            eel.abwa[SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.PLAYER_ADDED_IN_KOS_LIST.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.PLAYER_REMOVED_FROM_KOS_LIST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.PLAYER_MEMBER_OF_CLAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.KOS_LIST_FULL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.PLAYER_ALREADY_ON_KOSLIST.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.PLAYER_NOT_IN_KOS_LIST.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abwa[SFClanKOSOperationResultType.UNKNOWN_RESULT.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        abvz = new int[SFClanKOSOperationType.values().length];
        try {
            eel.abvz[SFClanKOSOperationType.AddPlayer.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            eel.abvz[SFClanKOSOperationType.RemovePlayer.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

