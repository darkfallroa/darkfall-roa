// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage$ResultTypes;

public class sfz {
    public static final /* synthetic */ int[] cvjn;
    public static final /* synthetic */ int[] cvjo;
    public static final /* synthetic */ int[] cvjp;

    static {
        cvjp = new int[SFCharacterToClientSQLResultMessage$ResultTypes.values().length];
        try {
            sfz.cvjp[SFCharacterToClientSQLResultMessage$ResultTypes.SKIN_RESULT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjp[SFCharacterToClientSQLResultMessage$ResultTypes.CLAN_RELATION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cvjo = new int[SFClanOperationsResult.values().length];
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_SET_AS_ALLY.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_SET_AS_ENEMY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_SET_AS_NEUTRAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_SET_AS_FRIEND.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_SET_AS_WEARY.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.WAR_TIMER_STARTED.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.TIME_STILL_FROZEN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.NOT_ENOUGH_GOLD_TO_START_A_WAR.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.STATE_ALREADY_SET.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.INVALID_ACCESS_LEVEL.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.WAR_ALREADY_REQUESTED.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.ANOTHER_WAR_ALREADY_REQUESTED.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CAN_NOT_START_ANOTHER_WAR.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.PEACE_OFFER_SENT.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.PEACE_OFFER_ACCEPTED.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.PEACE_OFFER_REJECTED.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.PEACE_OFFER_CANCELED.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.NO_PEACE_OFFER_FROM.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.NO_PEACE_OFFER_TO.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjo[SFClanOperationsResult.NO_RESULT.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        cvjn = new int[SFWarpGateClanManager$ClanRequestType.values().length];
        try {
            sfz.cvjn[SFWarpGateClanManager$ClanRequestType.BrowseClan.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjn[SFWarpGateClanManager$ClanRequestType.ClanConfiguration.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            sfz.cvjn[SFWarpGateClanManager$ClanRequestType.OwnClanMotto.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

