// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

class iow {
    static final /* synthetic */ int[] gUl;

    static {
        gUl = new int[SFWebGateClanRequest.values().length];
        try {
            iow.gUl[SFWebGateClanRequest.StartPageHarvester.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.MenuHarvester.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.BannerHarvester.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.BankPolicyHarvester.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanManagementHarvester.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.MottoHarvester.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.UpdateMottoAction.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.Members.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.MemberManagementAction.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RanksHarvester.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RankManagementAction.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RecruitsHarvester.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.PoliticsHarvester.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultHarvester.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ConfigurationHarvester.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.OverviewHarvester.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersHarvester.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterHarvester.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.DiplomacyHarvester.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CharterHarvester.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.UpdateCharterAction.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.HoldingsHarvester.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CitiesHarvester.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CityPopulationHarvester.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.FortressesHarvester.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.NewsReelHarvester.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.KillOnSightHarvester.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.RecruitmentHarvester.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ApplyToClanAction.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ControlPoints.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()] = 60;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()] = 61;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()] = 62;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()] = 63;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()] = 64;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()] = 65;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()] = 66;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.BrowseClansHarvester.ordinal()] = 67;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()] = 68;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.CreateClanAction.ordinal()] = 69;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.OptionsHarvester.ordinal()] = 70;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iow.gUl[SFWebGateClanRequest.LeaveAction.ordinal()] = 71;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

