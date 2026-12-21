// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

class ejc {
    static final /* synthetic */ int[] acjt;

    static {
        acjt = new int[SFWebGateJournalRequest.values().length];
        try {
            ejc.acjt[SFWebGateJournalRequest.StartPageHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.MenuHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HouseHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HouseManagementAction.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.NotesHarvester.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.NotesManagementAction.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PveParentHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PveDetailsHarvester.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PveOverviewHarvester.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PlayersKillsDeathsHarvester.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.GanksHarvester.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.RevivesHarvester.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.AchievementsHarvester.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.AchievementActionHandler.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.MeditationHarvester.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.MeditationActionHandler.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsRegisteredActionManager.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsRequestsActionManager.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsRegisteredHarvester.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsRequestParent.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsRequestsHarvester.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.FriendsMyRequestsHarvester.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.GetAllPlayersInGame.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.DestructionHarvester.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.CreationHarvester.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.EnchantedHarvester.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.TradeRoutesHarvester.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighScorePlayerCategoriesHarvester.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighscoreCommon.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ejc.acjt[SFWebGateJournalRequest.HighscoreControlPoints.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

