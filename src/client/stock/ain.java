// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;

class ain {
    static final /* synthetic */ int[] dpy;
    static final /* synthetic */ int[] dpz;
    static final /* synthetic */ int[] dqa;

    static {
        dqa = new int[SFConfirmationDialogConstants$ButtonTypes.values().length];
        try {
            ain.dqa[SFConfirmationDialogConstants$ButtonTypes.Accept.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dqa[SFConfirmationDialogConstants$ButtonTypes.Ignore.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dqa[SFConfirmationDialogConstants$ButtonTypes.Decline.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dpz = new int[SFClanOperationsResult.values().length];
        try {
            ain.dpz[SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.TARGET_PLAYER_ON_TUTORIAL_ISLAND.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpz[SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dpy = new int[SFPlayerApplicationCheckResult.values().length];
        try {
            ain.dpy[SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_A_MEMBER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.SOURCE_PLAYER_NOT_ENOUGH_RANK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.SYSTEM_NOT_READY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_HAS_ANOTHER_ACTIVE_CHECK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.CLAN_DOES_NOT_ACCEPT_APPLICATIONS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_IS_BANNED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_IN_KOS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_RACE_NOT_ALLOWED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_LOW.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_ALIGNMENT_TOO_HIGH.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_ALREADY_A_MEMBER.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_CAN_APPLY.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ain.dpy[SFPlayerApplicationCheckResult.PLAYER_HAS_ALREADY_APPLIED.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

