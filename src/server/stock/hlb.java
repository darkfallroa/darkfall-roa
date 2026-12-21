// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFDarkfallConfig$SortSearchBy;

class hlb {
    static final /* synthetic */ int[] dMM;
    static final /* synthetic */ int[] cQb;
    static final /* synthetic */ int[] lGX;
    static final /* synthetic */ int[] gUi;

    static {
        gUi = new int[SFClanPoliticsTypes.values().length];
        try {
            hlb.gUi[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.gUi[SFClanPoliticsTypes.ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.gUi[SFClanPoliticsTypes.FRIEND.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.gUi[SFClanPoliticsTypes.NEUTRAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.gUi[SFClanPoliticsTypes.WARY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        lGX = new int[SFClanBankAccessPolicy.values().length];
        try {
            hlb.lGX[SFClanBankAccessPolicy.AccessOnlyToClan.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.lGX[SFClanBankAccessPolicy.AccessToAllButEnemies.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.lGX[SFClanBankAccessPolicy.AccessToAllies.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.lGX[SFClanBankAccessPolicy.AccessToAll.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cQb = new int[SFDarkfallConfig$SortSearchBy.values().length];
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.RANK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.ALIGNMENT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.GENDER.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.RACE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.GAME_STATUS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.cQb[SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        dMM = new int[SFClanMemberOperations.values().length];
        try {
            hlb.dMM[SFClanMemberOperations.MemberJoin.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.dMM[SFClanMemberOperations.ApplicationRejected.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.dMM[SFClanMemberOperations.MemberBan.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.dMM[SFClanMemberOperations.MemberUnban.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.dMM[SFClanMemberOperations.MemberKick.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hlb.dMM[SFClanMemberOperations.MemberLeave.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

