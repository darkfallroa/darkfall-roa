// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class gnr {
    public static final /* synthetic */ int[] gUl;

    static {
        gUl = new int[SFWebGateClanRequest.values().length];
        try {
            gnr.gUl[SFWebGateClanRequest.PublicBoard.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PrivateBoard.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.OfficerBoard.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Administrators.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ApplyToClanAction.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.BannerHarvester.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Boards.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.BrowseClansHarvester.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RankManagementAction.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CharterHarvester.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanManagementHarvester.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultHarvester.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CreateClanAction.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ConfigurationHarvester.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.DiplomacyHarvester.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.UpdateCharterAction.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.MottoHarvester.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RanksHarvester.ordinal()] = 25;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()] = 26;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()] = 27;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.NewsReelHarvester.ordinal()] = 28;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.HoldingsHarvester.ordinal()] = 29;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()] = 30;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.FortressesHarvester.ordinal()] = 31;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ControlPoints.ordinal()] = 32;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()] = 33;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()] = 34;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()] = 35;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()] = 36;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Information.ordinal()] = 37;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.KillOnSightHarvester.ordinal()] = 38;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.LeaveAction.ordinal()] = 39;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.MemberManagementAction.ordinal()] = 40;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Members.ordinal()] = 41;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.MenuHarvester.ordinal()] = 42;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.OptionsHarvester.ordinal()] = 43;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.OverviewHarvester.ordinal()] = 44;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Personal.ordinal()] = 45;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PoliticsHarvester.ordinal()] = 46;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RecruitmentHarvester.ordinal()] = 47;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RecruitsHarvester.ordinal()] = 48;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Root.ordinal()] = 49;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterHarvester.ordinal()] = 50;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersHarvester.ordinal()] = 51;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()] = 52;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.UpdateMottoAction.ordinal()] = 53;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.StartPageHarvester.ordinal()] = 54;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()] = 55;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()] = 56;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()] = 57;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()] = 58;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.Statistics.ordinal()] = 59;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()] = 60;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()] = 61;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()] = 62;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()] = 63;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()] = 64;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()] = 65;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()] = 66;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()] = 67;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()] = 68;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()] = 69;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()] = 70;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()] = 71;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()] = 72;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.ordinal()] = 73;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()] = 74;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()] = 75;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()] = 76;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()] = 77;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CitiesHarvester.ordinal()] = 78;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CityPopulationHarvester.ordinal()] = 79;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()] = 80;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            gnr.gUl[SFWebGateClanRequest.BankPolicyHarvester.ordinal()] = 81;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

