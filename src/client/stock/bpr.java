// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

class bpr {
    static final /* synthetic */ int[] mck;
    static final /* synthetic */ int[] mcl;

    static {
        mcl = new int[SFClanOperationsResult.values().length];
        try {
            bpr.mcl[SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.NO_PEACE_OFFER_TO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.NO_PEACE_OFFER_FROM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.STATE_ALREADY_SET.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.ANOTHER_WAR_ALREADY_REQUESTED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.CAN_NOT_START_ANOTHER_WAR.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mcl[SFClanOperationsResult.NOT_ENOUGH_GOLD_TO_START_A_WAR.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        mck = new int[SFClanPoliticsTypes.values().length];
        try {
            bpr.mck[SFClanPoliticsTypes.ALLIED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.FRIEND.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.WARY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.NEUTRAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.ENEMY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.PEACE_TREATY_REJECT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            bpr.mck[SFClanPoliticsTypes.WAR_EXPIRED.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

