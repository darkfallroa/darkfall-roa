// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class knb {
    static final /* synthetic */ int[] azfd;
    static final /* synthetic */ int[] azfe;
    static final /* synthetic */ int[] azff;
    static final /* synthetic */ int[] azfg;
    static final /* synthetic */ int[] azfh;

    static {
        azfh = new int[SFClanPoliticsTypes.values().length];
        try {
            knb.azfh[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfh[SFClanPoliticsTypes.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfh[SFClanPoliticsTypes.FRIEND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfh[SFClanPoliticsTypes.NEUTRAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfh[SFClanPoliticsTypes.WARY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        azfg = new int[SFClanBankAccessPolicy.values().length];
        try {
            knb.azfg[SFClanBankAccessPolicy.AccessOnlyToClan.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfg[SFClanBankAccessPolicy.AccessToAllButEnemies.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfg[SFClanBankAccessPolicy.AccessToAllies.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfg[SFClanBankAccessPolicy.AccessToAll.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        azff = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.RANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.ALIGNMENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.GAME_STATUS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azff[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        azfe = new int[SFClanOperationsResult.values().length];
        try {
            knb.azfe[SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.TARGET_PLAYER_BANNED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.PLAYER_APPLICATION_REJECTED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.TARGET_PLAYER_ON_TUTORIAL_ISLAND.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.PLAYER_ALREADY_BANNED.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.INVALID_OPERATION.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfe[SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        azfd = new int[SFClanMemberOperations.values().length];
        try {
            knb.azfd[SFClanMemberOperations.MemberJoin.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfd[SFClanMemberOperations.ApplicationRejected.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfd[SFClanMemberOperations.MemberBan.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfd[SFClanMemberOperations.MemberUnban.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfd[SFClanMemberOperations.MemberKick.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            knb.azfd[SFClanMemberOperations.MemberLeave.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

