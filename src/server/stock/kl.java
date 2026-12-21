// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

class kl {
    static final /* synthetic */ int[] qs;

    static {
        qs = new int[SFWebGateJournalRequest.values().length];
        try {
            kl.qs[SFWebGateJournalRequest.StartPageHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.MenuHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HouseHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HouseManagementAction.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.NotesHarvester.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.NotesManagementAction.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PveParentHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PveDetailsHarvester.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PveOverviewHarvester.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PlayersKillsDeathsHarvester.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.GanksHarvester.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.RevivesHarvester.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.AchievementsHarvester.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.AchievementActionHandler.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.QuestsDiaryHarvester.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.CancelActiveQuestAction.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.ActiveQuestDetailedTextHarvester.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.MeditationHarvester.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.MeditationActionHandler.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsRegisteredHarvester.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsRequestParent.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsRequestsHarvester.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.FriendsMyRequestsHarvester.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.GetAllPlayersInGame.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.DestructionHarvester.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.CreationHarvester.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.EnchantedHarvester.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.TradeRoutesHarvester.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighScorePlayerCategoriesHarvester.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighscoreCommon.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kl.qs[SFWebGateJournalRequest.HighscoreControlPoints.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

