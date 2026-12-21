// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class avh {
    public static final /* synthetic */ int[] qs;

    static {
        qs = new int[SFWebGateJournalRequest.values().length];
        try {
            avh.qs[SFWebGateJournalRequest.FriendsParent.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.QuestsParent.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FightsParent.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.GlobalStatisticsParent.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PlayerStatisticsParent.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.NotesParent.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.QuestsDiaryHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.ActiveQuestDetailedTextHarvester.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.CancelActiveQuestAction.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.AchievementActionHandler.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.AchievementsHarvester.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HouseParent.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HouseHarvester.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HouseManagementAction.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsRegisteredHarvester.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsRequestParent.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsRequestsHarvester.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.FriendsMyRequestsHarvester.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.GanksHarvester.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.MenuHarvester.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PveParentHarvester.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PveDetailsHarvester.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PveOverviewHarvester.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.NotesHarvester.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PlayersKillsDeathsHarvester.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.RevivesHarvester.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.StartPageHarvester.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.DestructionHarvester.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.CreationHarvester.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.EnchantedHarvester.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.TradeRoutesHarvester.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScorePlayerCategoriesHarvester.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighscoreCommon.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreMonsterHarvester.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreShipsHarvester.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreWarhulksHarvester.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreCannonsHarvester.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreCityElementsHarvester.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreCraftingHarvester.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreEnchantedHarvester.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighscoreFactionCommon.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.HighscoreControlPoints.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.GetAllPlayersInGame.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.MeditationParent.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.MeditationHarvester.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            avh.qs[SFWebGateJournalRequest.MeditationActionHandler.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

