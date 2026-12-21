// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.clan;

import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;

public final class SFWebGateClanRequest
extends Enum {
    public static final /* enum */ SFWebGateClanRequest Root = new SFWebGateClanRequest("Root", 0);
    public static final /* enum */ SFWebGateClanRequest StartPageHarvester = new SFWebGateClanRequest("StartPageHarvester", 1);
    public static final /* enum */ SFWebGateClanRequest BannerHarvester = new SFWebGateClanRequest("BannerHarvester", 2);
    public static final /* enum */ SFWebGateClanRequest MenuHarvester = new SFWebGateClanRequest("MenuHarvester", 3);
    public static final /* enum */ SFWebGateClanRequest PoliticalMapStartPage = new SFWebGateClanRequest("PoliticalMapStartPage", 4);
    public static final /* enum */ SFWebGateClanRequest PoliticalMapHarvester = new SFWebGateClanRequest("PoliticalMapHarvester", 5);
    public static final /* enum */ SFWebGateClanRequest PoliticalMapCitiesHarvester = new SFWebGateClanRequest("PoliticalMapCitiesHarvester", 6);
    public static final /* enum */ SFWebGateClanRequest PoliticalMapCitiesRelationsHarvester = new SFWebGateClanRequest("PoliticalMapCitiesRelationsHarvester", 7);
    public static final /* enum */ SFWebGateClanRequest Administrators = new SFWebGateClanRequest("Administrators", 8);
    public static final /* enum */ SFWebGateClanRequest BankPolicyHarvester = new SFWebGateClanRequest("BankPolicyHarvester", 9);
    public static final /* enum */ SFWebGateClanRequest ClanVaultHarvester = new SFWebGateClanRequest("ClanVaultHarvester", 10);
    public static final /* enum */ SFWebGateClanRequest ClanManagementHarvester = new SFWebGateClanRequest("ClanManagementHarvester", 11);
    public static final /* enum */ SFWebGateClanRequest BannedPlayersHarvester = new SFWebGateClanRequest("BannedPlayersHarvester", 12);
    public static final /* enum */ SFWebGateClanRequest Members = new SFWebGateClanRequest("Members", 13);
    public static final /* enum */ SFWebGateClanRequest MemberManagementAction = new SFWebGateClanRequest("MemberManagementAction", 14);
    public static final /* enum */ SFWebGateClanRequest RanksHarvester = new SFWebGateClanRequest("RanksHarvester", 15);
    public static final /* enum */ SFWebGateClanRequest RankManagementAction = new SFWebGateClanRequest("RankManagementAction", 16);
    public static final /* enum */ SFWebGateClanRequest RecruitsHarvester = new SFWebGateClanRequest("RecruitsHarvester", 17);
    public static final /* enum */ SFWebGateClanRequest ApplicationsToClanManagementAction = new SFWebGateClanRequest("ApplicationsToClanManagementAction", 18);
    public static final /* enum */ SFWebGateClanRequest MottoHarvester = new SFWebGateClanRequest("MottoHarvester", 19);
    public static final /* enum */ SFWebGateClanRequest UpdateMottoAction = new SFWebGateClanRequest("UpdateMottoAction", 20);
    public static final /* enum */ SFWebGateClanRequest PoliticsHarvester = new SFWebGateClanRequest("PoliticsHarvester", 21);
    public static final /* enum */ SFWebGateClanRequest GetClansForPoliticsHarvester = new SFWebGateClanRequest("GetClansForPoliticsHarvester", 22);
    public static final /* enum */ SFWebGateClanRequest ClanPoliticsActionHandler = new SFWebGateClanRequest("ClanPoliticsActionHandler", 23);
    public static final /* enum */ SFWebGateClanRequest ConfigurationHarvester = new SFWebGateClanRequest("ConfigurationHarvester", 24);
    public static final /* enum */ SFWebGateClanRequest ConfigurationManagementAction = new SFWebGateClanRequest("ConfigurationManagementAction", 25);
    public static final /* enum */ SFWebGateClanRequest CitiesHarvester = new SFWebGateClanRequest("CitiesHarvester", 26);
    public static final /* enum */ SFWebGateClanRequest CityPopulationHarvester = new SFWebGateClanRequest("CityPopulationHarvester", 27);
    public static final /* enum */ SFWebGateClanRequest CityBindStoneManagementAction = new SFWebGateClanRequest("CityBindStoneManagementAction", 28);
    public static final /* enum */ SFWebGateClanRequest Information = new SFWebGateClanRequest("Information", 29);
    public static final /* enum */ SFWebGateClanRequest CharterHarvester = new SFWebGateClanRequest("CharterHarvester", 30);
    public static final /* enum */ SFWebGateClanRequest UpdateCharterAction = new SFWebGateClanRequest("UpdateCharterAction", 31);
    public static final /* enum */ SFWebGateClanRequest DiplomacyHarvester = new SFWebGateClanRequest("DiplomacyHarvester", 32);
    public static final /* enum */ SFWebGateClanRequest KillOnSightHarvester = new SFWebGateClanRequest("KillOnSightHarvester", 33);
    public static final /* enum */ SFWebGateClanRequest GetAllPlayersInGame = new SFWebGateClanRequest("GetAllPlayersInGame", 34);
    public static final /* enum */ SFWebGateClanRequest KillOnSightManagementAction = new SFWebGateClanRequest("KillOnSightManagementAction", 35);
    public static final /* enum */ SFWebGateClanRequest GuardPolicyHarvester = new SFWebGateClanRequest("GuardPolicyHarvester", 36);
    public static final /* enum */ SFWebGateClanRequest OverviewHarvester = new SFWebGateClanRequest("OverviewHarvester", 37);
    public static final /* enum */ SFWebGateClanRequest HoldingsHarvester = new SFWebGateClanRequest("HoldingsHarvester", 38);
    public static final /* enum */ SFWebGateClanRequest HoldingsCityPopulationHarvester = new SFWebGateClanRequest("HoldingsCityPopulationHarvester", 39);
    public static final /* enum */ SFWebGateClanRequest HoldingsCityBuildingsHarvester = new SFWebGateClanRequest("HoldingsCityBuildingsHarvester", 40);
    public static final /* enum */ SFWebGateClanRequest HoldingsMembersForMayorHarvester = new SFWebGateClanRequest("HoldingsMembersForMayorHarvester", 41);
    public static final /* enum */ SFWebGateClanRequest HoldingsCityMayorManagementAction = new SFWebGateClanRequest("HoldingsCityMayorManagementAction", 42);
    public static final /* enum */ SFWebGateClanRequest FortressesHarvester = new SFWebGateClanRequest("FortressesHarvester", 43);
    public static final /* enum */ SFWebGateClanRequest FortresHistoryHarvester = new SFWebGateClanRequest("FortresHistoryHarvester", 44);
    public static final /* enum */ SFWebGateClanRequest ControlPoints = new SFWebGateClanRequest("ControlPoints", 45);
    public static final /* enum */ SFWebGateClanRequest RostersHarvester = new SFWebGateClanRequest("RostersHarvester", 46);
    public static final /* enum */ SFWebGateClanRequest RostersRosterHarvester = new SFWebGateClanRequest("RostersRosterHarvester", 47);
    public static final /* enum */ SFWebGateClanRequest RostersRosterFightingHarvester = new SFWebGateClanRequest("RostersRosterFightingHarvester", 48);
    public static final /* enum */ SFWebGateClanRequest RostersRosterSupportHarvester = new SFWebGateClanRequest("RostersRosterSupportHarvester", 49);
    public static final /* enum */ SFWebGateClanRequest RostersRosterGankingHarvester = new SFWebGateClanRequest("RostersRosterGankingHarvester", 50);
    public static final /* enum */ SFWebGateClanRequest RostersRosterFightingMemberStatsHarvester = new SFWebGateClanRequest("RostersRosterFightingMemberStatsHarvester", 51);
    public static final /* enum */ SFWebGateClanRequest RostersRosterGankingMemberStatsHarvester = new SFWebGateClanRequest("RostersRosterGankingMemberStatsHarvester", 52);
    public static final /* enum */ SFWebGateClanRequest RostersRosterSupportMemberStatsHarvester = new SFWebGateClanRequest("RostersRosterSupportMemberStatsHarvester", 53);
    public static final /* enum */ SFWebGateClanRequest NewsReelHarvester = new SFWebGateClanRequest("NewsReelHarvester", 54);
    public static final /* enum */ SFWebGateClanRequest RecruitmentHarvester = new SFWebGateClanRequest("RecruitmentHarvester", 55);
    public static final /* enum */ SFWebGateClanRequest ApplyToClanAction = new SFWebGateClanRequest("ApplyToClanAction", 56);
    public static final /* enum */ SFWebGateClanRequest Personal = new SFWebGateClanRequest("Personal", 57);
    public static final /* enum */ SFWebGateClanRequest BrowseClansHarvester = new SFWebGateClanRequest("BrowseClansHarvester", 58);
    public static final /* enum */ SFWebGateClanRequest CreateClanStartHarvester = new SFWebGateClanRequest("CreateClanStartHarvester", 59);
    public static final /* enum */ SFWebGateClanRequest CreateClanAction = new SFWebGateClanRequest("CreateClanAction", 60);
    public static final /* enum */ SFWebGateClanRequest OptionsHarvester = new SFWebGateClanRequest("OptionsHarvester", 61);
    public static final /* enum */ SFWebGateClanRequest LeaveAction = new SFWebGateClanRequest("LeaveAction", 62);
    public static final /* enum */ SFWebGateClanRequest Boards = new SFWebGateClanRequest("Boards", 63);
    public static final /* enum */ SFWebGateClanRequest PrivateBoard = new SFWebGateClanRequest("PrivateBoard", 64);
    public static final /* enum */ SFWebGateClanRequest PublicBoard = new SFWebGateClanRequest("PublicBoard", 65);
    public static final /* enum */ SFWebGateClanRequest OfficerBoard = new SFWebGateClanRequest("OfficerBoard", 66);
    public static final /* enum */ SFWebGateClanRequest Statistics = new SFWebGateClanRequest("Statistics", 67);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireHarvester = new SFWebGateClanRequest("ClanEmpireHarvester", 68);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireChallengesHarvester = new SFWebGateClanRequest("ClanEmpireChallengesHarvester", 69);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireChallengesDetailsHarvester = new SFWebGateClanRequest("ClanEmpireChallengesDetailsHarvester", 70);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireChallengesDetailsDefenceHarvester = new SFWebGateClanRequest("ClanEmpireChallengesDetailsDefenceHarvester", 71);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireChallengesDetailsCitiesHarvester = new SFWebGateClanRequest("ClanEmpireChallengesDetailsCitiesHarvester", 72);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireChallengesCitiesHarvester = new SFWebGateClanRequest("ClanEmpireChallengesCitiesHarvester", 73);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireStructuresHarvester = new SFWebGateClanRequest("ClanEmpireStructuresHarvester", 74);
    public static final /* enum */ SFWebGateClanRequest ClanEmpireStructuresDetailsHarvester = new SFWebGateClanRequest("ClanEmpireStructuresDetailsHarvester", 75);
    public static final /* enum */ SFWebGateClanRequest ClanVaultStatisticsHarvester = new SFWebGateClanRequest("ClanVaultStatisticsHarvester", 76);
    public static final /* enum */ SFWebGateClanRequest ClanVaultStatisticsOverviewHarvester = new SFWebGateClanRequest("ClanVaultStatisticsOverviewHarvester", 77);
    public static final /* enum */ SFWebGateClanRequest ClanVaultStatisticsResourceOverviewHarvester = new SFWebGateClanRequest("ClanVaultStatisticsResourceOverviewHarvester", 78);
    public static final /* enum */ SFWebGateClanRequest ClanVaultStatisticsPlayerResourceOverviewHarvester = new SFWebGateClanRequest("ClanVaultStatisticsPlayerResourceOverviewHarvester", 79);
    public static final /* enum */ SFWebGateClanRequest ClanVaultItemsHarvester = new SFWebGateClanRequest("ClanVaultItemsHarvester", 80);
    private static jvo[] dGL;
    private static final /* synthetic */ SFWebGateClanRequest[] dGM;

    public static SFWebGateClanRequest[] values() {
        return (SFWebGateClanRequest[])dGM.clone();
    }

    public static SFWebGateClanRequest valueOf(String string) {
        return Enum.valueOf(SFWebGateClanRequest.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateClanRequest() {
        void var2_-1;
        void var1_-1;
    }

    public static SFWebGateClanRequest getRequestByType(int n2) {
        if (SFWebGateClanRequest.values().length > n2 && n2 > 0) {
            return SFWebGateClanRequest.values()[n2];
        }
        return StartPageHarvester;
    }

    private static void aev() {
        int n2;
        dGL = new jvo[SFWebGateClanRequest.values().length];
        for (n2 = 0; n2 < SFWebGateClanRequest.values().length; ++n2) {
            SFWebGateClanRequest.dGL[n2] = new jvo();
        }
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Root.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Administrators.ordinal()].jSK = Root;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Administrators.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeAdministratorsSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Boards.ordinal()].jSK = Root;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Boards.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeBoardsSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Information.ordinal()].jSK = Root;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Information.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeInformationSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Statistics.ordinal()].jSK = Root;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Statistics.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeStatisticsSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Personal.ordinal()].jSK = Root;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Personal.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToPersonalSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OverviewHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OverviewHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeOverview();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeRostersSection();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterHarvester.ordinal()].jSK = RostersHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeRoster();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.DiplomacyHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.DiplomacyHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeDiplomacy();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CharterHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CharterHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeCharter();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeHoldings();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.FortressesHarvester.ordinal()].jSK = Personal;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.FortressesHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeFortresses();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()].jSK = FortressesHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeFortresDetails();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RecruitmentHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RecruitmentHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeRecruitment();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ControlPoints.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ControlPoints.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeControlPoints();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.KillOnSightHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.KillOnSightHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeKillOnSight();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()].jSK = KillOnSightHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangeKillOnSight();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()].jSK = GetAllPlayersInGame;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangeKillOnSight();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.NewsReelHarvester.ordinal()].jSK = Information;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.NewsReelHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeNewsReel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()].jSK = HoldingsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeCityPopulation();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()].jSK = HoldingsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeBuildings();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()].jSK = HoldingsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeMayors();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()].jSK = HoldingsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangeMayors();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()].jSK = RostersHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeFighting();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()].jSK = RostersHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeSupport();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()].jSK = RostersHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeGanking();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()].jSK = RostersRosterFightingHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()].jSK = RostersRosterGankingHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()].jSK = RostersRosterSupportHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PublicBoard.ordinal()].jSK = Boards;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PublicBoard.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeePublicBoard();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PrivateBoard.ordinal()].jSK = Boards;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PrivateBoard.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeePrivateBoard();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OfficerBoard.ordinal()].jSK = Boards;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OfficerBoard.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeOfficerBoard();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BankPolicyHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BankPolicyHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeBankPolicy();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanManagementHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanManagementHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeClanControls();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeClanVault();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ConfigurationHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ConfigurationHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeConfiguration();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MottoHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MottoHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeMotto();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticsHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeePolitics();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CitiesHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CitiesHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CityPopulationHarvester.ordinal()].jSK = CityPopulationHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CityPopulationHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()].jSK = CitiesHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RecruitsHarvester.ordinal()].jSK = ClanManagementHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RecruitsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeRecruits();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Members.ordinal()].jSK = ClanManagementHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.Members.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeMembers();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MemberManagementAction.ordinal()].jSK = Members;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MemberManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToPerformMemberOperation();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()].jSK = ClanManagementHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeBannedPlayers();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RanksHarvester.ordinal()].jSK = ClanManagementHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RanksHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeRanks();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()].jSK = Administrators;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeGuardPolicy();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BrowseClansHarvester.ordinal()].jSK = Personal;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BrowseClansHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToBrowseClans();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()].jSK = Personal;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OptionsHarvester.ordinal()].jSK = Personal;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.OptionsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeOptions();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()].jSK = Statistics;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredClanAccessToSeeInventoryContent();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()].jSK = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()].jSL = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()].jSK = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()].jSL = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()].jSK = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()].jSL = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()].jSK = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()].jSL = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()].jSK = Statistics;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeClanEmpire();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()].jSK = ClanEmpireHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeChallenges();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()].jSK = ClanEmpireChallengesHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.ordinal()].jSK = ClanEmpireChallengesHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()].jSK = ClanEmpireChallengesDetailsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeCitiesDetails();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()].jSK = ClanEmpireHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeCities();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()].jSK = ClanEmpireHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeStructures();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()].jSK = ClanEmpireStructuresHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToSeeStructuresDetails();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MenuHarvester.ordinal()].jSK = MenuHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.MenuHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.StartPageHarvester.ordinal()].jSK = StartPageHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.StartPageHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BannerHarvester.ordinal()].jSK = BannerHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.BannerHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()].jSK = PoliticalMapStartPage;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()].jSK = PoliticalMapHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()].jSK = PoliticalMapCitiesHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()].jSK = PoliticalMapCitiesRelationsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ApplyToClanAction.ordinal()].jSK = RecruitmentHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ApplyToClanAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToApplyToClan();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RankManagementAction.ordinal()].jSK = RanksHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.RankManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToPerformMemberOperation();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()].jSK = RecruitsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToHandleRecruits();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()].jSK = PoliticsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangePolitics();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()].jSK = ClanPoliticsActionHandler;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangePolitics();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CreateClanAction.ordinal()].jSK = CreateClanStartHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.CreateClanAction.ordinal()].jSL = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.LeaveAction.ordinal()].jSK = OptionsHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.LeaveAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToLeaveFromClan();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.UpdateMottoAction.ordinal()].jSK = MottoHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.UpdateMottoAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToEditMotto();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.UpdateCharterAction.ordinal()].jSK = CharterHarvester;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.UpdateCharterAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToEditCharter();
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()].jSK = ConfigurationManagementAction;
        SFWebGateClanRequest.dGL[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()].jSL = SFClanAccessLevelType.getRequiredRankToChangeConfiguration();
        for (n2 = 0; n2 < SFWebGateClanRequest.values().length; ++n2) {
            jvo jvo2 = dGL[n2];
            if (jvo2.jSK != null) {
                if (SFWebGateClanRequest.dGL[jvo2.jSK.ordinal()].cKG == null) {
                    SFWebGateClanRequest.dGL[jvo2.jSK.ordinal()].cKG = new ArrayList();
                }
                SFWebGateClanRequest.dGL[jvo2.jSK.ordinal()].cKG.add(SFWebGateClanRequest.values()[n2]);
                continue;
            }
            if (n2 != Root.ordinal()) assert (false);
        }
    }

    public List getChildren(SFClanAccessLevelType sFClanAccessLevelType) {
        if (dGL == null) {
            SFWebGateClanRequest.aev();
        }
        jvo jvo2 = dGL[this.ordinal()];
        if (jvo2.cKG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jvo2.cKG.size(); ++i2) {
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)jvo2.cKG.get(i2));
            if (SFWebGateClanRequest.dGL[sFWebGateClanRequest.ordinal()].jSL.ordinal() > sFClanAccessLevelType.ordinal()) continue;
            arrayList.add(jvo2.cKG.get(i2));
        }
        return arrayList;
    }

    public SFClanForumType getForumItem() {
        switch (this) {
            case PublicBoard: {
                return SFClanForumType.PublicForum;
            }
            case PrivateBoard: {
                return SFClanForumType.PrivateForum;
            }
            case OfficerBoard: {
                return SFClanForumType.ManagementForum;
            }
        }
        assert (false);
        return null;
    }

    public SFClanAccessLevelType getRequiredAccessLevel() {
        if (dGL == null) {
            SFWebGateClanRequest.aev();
        }
        return SFWebGateClanRequest.dGL[this.ordinal()].jSL;
    }

    public boolean isGroup() {
        if (dGL == null) {
            SFWebGateClanRequest.aev();
        }
        return SFWebGateClanRequest.dGL[this.ordinal()].cKG == null;
    }

    public String toString() {
        return this.getName();
    }

    public String getName() {
        switch (this) {
            case Administrators: {
                return "Administrators";
            }
            case ApplicationsToClanManagementAction: {
                return "Manage Player's Applications";
            }
            case ApplyToClanAction: {
                return "Apply To Clan";
            }
            case BannedPlayersHarvester: {
                return "Banned";
            }
            case GetAllPlayersInGame: {
                return "GetPlayers";
            }
            case KillOnSightManagementAction: {
                return "Kill On Sight Management Action";
            }
            case BannerHarvester: {
                return "Banner";
            }
            case Boards: {
                return "Boards";
            }
            case BrowseClansHarvester: {
                return "Browse Clans";
            }
            case GetClansForPoliticsHarvester: {
                return "PoliticsAddClan";
            }
            case RankManagementAction: {
                return "Change Player's Ranks";
            }
            case CharterHarvester: {
                return "Charter";
            }
            case ClanManagementHarvester: {
                return "Management";
            }
            case ClanVaultHarvester: {
                return "Clan Vault";
            }
            case CreateClanStartHarvester: {
                return "Create Clan";
            }
            case CreateClanAction: {
                return "Create A New Clan";
            }
            case ConfigurationHarvester: {
                return "Configuration";
            }
            case ConfigurationManagementAction: {
                return "Configuration Management";
            }
            case DiplomacyHarvester: {
                return "Diplomacy";
            }
            case UpdateCharterAction: {
                return "Edit Clan's Charter";
            }
            case MottoHarvester: {
                return "Motto";
            }
            case RanksHarvester: {
                return "Ranks";
            }
            case RostersRosterFightingHarvester: {
                return "Fighting";
            }
            case GuardPolicyHarvester: {
                return "Guard Policy";
            }
            case NewsReelHarvester: {
                return "News Reel";
            }
            case HoldingsHarvester: {
                return "Holdings";
            }
            case FortresHistoryHarvester: {
                return "FortressHistory";
            }
            case FortressesHarvester: {
                return "Fortresses";
            }
            case ControlPoints: {
                return "ClanControlPoints";
            }
            case HoldingsCityPopulationHarvester: {
                return "GetCityPopulationInfo";
            }
            case HoldingsCityBuildingsHarvester: {
                return "GetCityBuildings";
            }
            case HoldingsMembersForMayorHarvester: {
                return "AddMayor";
            }
            case HoldingsCityMayorManagementAction: {
                return "ChangeCityMayor";
            }
            case Information: {
                return "Information";
            }
            case KillOnSightHarvester: {
                return "Kill On Sight";
            }
            case LeaveAction: {
                return "Leave";
            }
            case MemberManagementAction: {
                return "Manage Clan's Members";
            }
            case Members: {
                return "Members";
            }
            case MenuHarvester: {
                return "Menu Harvester";
            }
            case OfficerBoard: {
                return "Officer Board";
            }
            case OptionsHarvester: {
                return "Options";
            }
            case OverviewHarvester: {
                return "Overview";
            }
            case Personal: {
                return "Personal";
            }
            case PoliticsHarvester: {
                return "Politics";
            }
            case PrivateBoard: {
                return "Private Board";
            }
            case PublicBoard: {
                return "Public Board";
            }
            case RecruitmentHarvester: {
                return "Recruitment";
            }
            case RecruitsHarvester: {
                return "Recruits";
            }
            case Root: {
                return "Root";
            }
            case RostersRosterHarvester: {
                return "All";
            }
            case RostersHarvester: {
                return "Roster";
            }
            case ClanPoliticsActionHandler: {
                return "Set Clan Politic";
            }
            case UpdateMottoAction: {
                return "Set Clan's Motto";
            }
            case StartPageHarvester: {
                return "Start Page Harvester";
            }
            case PoliticalMapStartPage: {
                return "Political Map Start Page Harvester";
            }
            case PoliticalMapHarvester: {
                return "Political Map Harvester";
            }
            case PoliticalMapCitiesHarvester: {
                return "Political Map Cities Harvester";
            }
            case PoliticalMapCitiesRelationsHarvester: {
                return "Political Map Cities Relations Harvester";
            }
            case Statistics: {
                return "Statistics";
            }
            case RostersRosterSupportHarvester: {
                return "Support";
            }
            case RostersRosterGankingHarvester: {
                return "Ganking";
            }
            case RostersRosterFightingMemberStatsHarvester: {
                return "FightingMemberStats";
            }
            case RostersRosterGankingMemberStatsHarvester: {
                return "GankingMemberStats";
            }
            case RostersRosterSupportMemberStatsHarvester: {
                return "SupportMemberStats";
            }
            case ClanVaultStatisticsHarvester: {
                return "Vault Statistics";
            }
            case ClanVaultStatisticsOverviewHarvester: {
                return "Vault Overview";
            }
            case ClanVaultStatisticsResourceOverviewHarvester: {
                return "Resources";
            }
            case ClanVaultStatisticsPlayerResourceOverviewHarvester: {
                return "PlayerResourcesOverview";
            }
            case ClanVaultItemsHarvester: {
                return "Current Items";
            }
            case ClanEmpireHarvester: {
                return "Clan Empire";
            }
            case ClanEmpireChallengesHarvester: {
                return "Challenges";
            }
            case ClanEmpireChallengesDetailsHarvester: {
                return "ChallengesDetails";
            }
            case ClanEmpireChallengesDetailsDefenceHarvester: {
                return "ChallengesDetailsDefence";
            }
            case ClanEmpireChallengesDetailsCitiesHarvester: {
                return "ChallengesDetailsCities";
            }
            case ClanEmpireChallengesCitiesHarvester: {
                return "Cities";
            }
            case ClanEmpireStructuresHarvester: {
                return "Structures";
            }
            case ClanEmpireStructuresDetailsHarvester: {
                return "StructuresDetails";
            }
            case CitiesHarvester: {
                return "BindManage";
            }
            case CityPopulationHarvester: {
                return "GetCityPopulationEdit";
            }
            case CityBindStoneManagementAction: {
                return "GetCityPopulationEdit";
            }
            case BankPolicyHarvester: {
                return "ClanBank Policy";
            }
        }
        return "Unknown";
    }

    public String getDisplayName() {
        switch (this) {
            case Administrators: {
                return "Administrators";
            }
            case ApplicationsToClanManagementAction: {
                return "Manage Player's Applications";
            }
            case ApplyToClanAction: {
                return "Apply To Clan";
            }
            case BannedPlayersHarvester: {
                return "Banned";
            }
            case GetAllPlayersInGame: {
                return "GetPlayers";
            }
            case KillOnSightManagementAction: {
                return "Kill On Sight Management Action";
            }
            case BannerHarvester: {
                return "Banner";
            }
            case Boards: {
                return "Boards";
            }
            case BrowseClansHarvester: {
                return "Browse Clans";
            }
            case GetClansForPoliticsHarvester: {
                return "PoliticsAddClan";
            }
            case RankManagementAction: {
                return "Change Player's Ranks";
            }
            case CharterHarvester: {
                return "Charter";
            }
            case ClanManagementHarvester: {
                return "Management";
            }
            case ClanVaultHarvester: {
                return "Clan Vault";
            }
            case CreateClanStartHarvester: {
                return "Create Clan";
            }
            case CreateClanAction: {
                return "Create A New Clan";
            }
            case ConfigurationHarvester: {
                return "Configuration";
            }
            case ConfigurationManagementAction: {
                return "Configuration Management";
            }
            case DiplomacyHarvester: {
                return "Diplomacy";
            }
            case UpdateCharterAction: {
                return "Edit Clan's Charter";
            }
            case MottoHarvester: {
                return "Motto";
            }
            case RanksHarvester: {
                return "Ranks";
            }
            case RostersRosterFightingHarvester: {
                return "Fighting";
            }
            case GuardPolicyHarvester: {
                return "Guard Policy";
            }
            case NewsReelHarvester: {
                return "News Reel";
            }
            case HoldingsHarvester: {
                return "Holdings";
            }
            case FortresHistoryHarvester: {
                return "FortressHistory";
            }
            case FortressesHarvester: {
                return "Fortresses";
            }
            case ControlPoints: {
                return "Control Points";
            }
            case HoldingsCityPopulationHarvester: {
                return "GetCityPopulationInfo";
            }
            case HoldingsCityBuildingsHarvester: {
                return "GetCityBuildings";
            }
            case HoldingsMembersForMayorHarvester: {
                return "AddMayor";
            }
            case HoldingsCityMayorManagementAction: {
                return "ChangeCityMayor";
            }
            case Information: {
                return "Information";
            }
            case KillOnSightHarvester: {
                return "Kill On Sight";
            }
            case LeaveAction: {
                return "Leave";
            }
            case MemberManagementAction: {
                return "Manage Clan's Members";
            }
            case Members: {
                return "Members";
            }
            case MenuHarvester: {
                return "Menu Harvester";
            }
            case OfficerBoard: {
                return "Officer Board";
            }
            case OptionsHarvester: {
                return "Options";
            }
            case OverviewHarvester: {
                return "Overview";
            }
            case Personal: {
                return "Personal";
            }
            case PoliticsHarvester: {
                return "Politics";
            }
            case PrivateBoard: {
                return "Private Board";
            }
            case PublicBoard: {
                return "Public Board";
            }
            case RecruitmentHarvester: {
                return "Recruitment";
            }
            case RecruitsHarvester: {
                return "Recruits";
            }
            case Root: {
                return "Root";
            }
            case RostersRosterHarvester: {
                return "All";
            }
            case RostersHarvester: {
                return "Roster";
            }
            case ClanPoliticsActionHandler: {
                return "Set Clan Politic";
            }
            case UpdateMottoAction: {
                return "Set Clan's Motto";
            }
            case StartPageHarvester: {
                return "Start Page Harvester";
            }
            case PoliticalMapStartPage: {
                return "Political Map Start Page Harvester";
            }
            case PoliticalMapHarvester: {
                return "Political Map Harvester";
            }
            case PoliticalMapCitiesHarvester: {
                return "Political Map Cities Harvester";
            }
            case PoliticalMapCitiesRelationsHarvester: {
                return "Political Map Cities Relations Harvester";
            }
            case Statistics: {
                return "Statistics";
            }
            case RostersRosterSupportHarvester: {
                return "Support";
            }
            case RostersRosterGankingHarvester: {
                return "Ganking";
            }
            case RostersRosterFightingMemberStatsHarvester: {
                return "FightingMemberStats";
            }
            case RostersRosterGankingMemberStatsHarvester: {
                return "GankingMemberStats";
            }
            case RostersRosterSupportMemberStatsHarvester: {
                return "SupportMemberStats";
            }
            case ClanVaultStatisticsHarvester: {
                return "Vault Statistics";
            }
            case ClanVaultStatisticsOverviewHarvester: {
                return "Overview";
            }
            case ClanVaultStatisticsResourceOverviewHarvester: {
                return "Resources";
            }
            case ClanVaultStatisticsPlayerResourceOverviewHarvester: {
                return "Players";
            }
            case ClanVaultItemsHarvester: {
                return "Current Items";
            }
            case ClanEmpireHarvester: {
                return "Clan Empire";
            }
            case ClanEmpireChallengesHarvester: {
                return "Challenges";
            }
            case ClanEmpireChallengesDetailsHarvester: {
                return "ChallengesDetails";
            }
            case ClanEmpireChallengesDetailsCitiesHarvester: {
                return "ChallengesDetailsCities";
            }
            case ClanEmpireChallengesCitiesHarvester: {
                return "Cities";
            }
            case ClanEmpireStructuresHarvester: {
                return "Structures";
            }
            case ClanEmpireStructuresDetailsHarvester: {
                return "StructuresDetails";
            }
            case CitiesHarvester: {
                return "Manage Binds";
            }
            case CityPopulationHarvester: {
                return "GetCityPopulationEdit";
            }
            case CityBindStoneManagementAction: {
                return "CityBindStoneManagementAction";
            }
            case BankPolicyHarvester: {
                return "Bank Policy";
            }
        }
        return "Unknown";
    }

    static {
        dGM = new SFWebGateClanRequest[]{Root, StartPageHarvester, BannerHarvester, MenuHarvester, PoliticalMapStartPage, PoliticalMapHarvester, PoliticalMapCitiesHarvester, PoliticalMapCitiesRelationsHarvester, Administrators, BankPolicyHarvester, ClanVaultHarvester, ClanManagementHarvester, BannedPlayersHarvester, Members, MemberManagementAction, RanksHarvester, RankManagementAction, RecruitsHarvester, ApplicationsToClanManagementAction, MottoHarvester, UpdateMottoAction, PoliticsHarvester, GetClansForPoliticsHarvester, ClanPoliticsActionHandler, ConfigurationHarvester, ConfigurationManagementAction, CitiesHarvester, CityPopulationHarvester, CityBindStoneManagementAction, Information, CharterHarvester, UpdateCharterAction, DiplomacyHarvester, KillOnSightHarvester, GetAllPlayersInGame, KillOnSightManagementAction, GuardPolicyHarvester, OverviewHarvester, HoldingsHarvester, HoldingsCityPopulationHarvester, HoldingsCityBuildingsHarvester, HoldingsMembersForMayorHarvester, HoldingsCityMayorManagementAction, FortressesHarvester, FortresHistoryHarvester, ControlPoints, RostersHarvester, RostersRosterHarvester, RostersRosterFightingHarvester, RostersRosterSupportHarvester, RostersRosterGankingHarvester, RostersRosterFightingMemberStatsHarvester, RostersRosterGankingMemberStatsHarvester, RostersRosterSupportMemberStatsHarvester, NewsReelHarvester, RecruitmentHarvester, ApplyToClanAction, Personal, BrowseClansHarvester, CreateClanStartHarvester, CreateClanAction, OptionsHarvester, LeaveAction, Boards, PrivateBoard, PublicBoard, OfficerBoard, Statistics, ClanEmpireHarvester, ClanEmpireChallengesHarvester, ClanEmpireChallengesDetailsHarvester, ClanEmpireChallengesDetailsDefenceHarvester, ClanEmpireChallengesDetailsCitiesHarvester, ClanEmpireChallengesCitiesHarvester, ClanEmpireStructuresHarvester, ClanEmpireStructuresDetailsHarvester, ClanVaultStatisticsHarvester, ClanVaultStatisticsOverviewHarvester, ClanVaultStatisticsResourceOverviewHarvester, ClanVaultStatisticsPlayerResourceOverviewHarvester, ClanVaultItemsHarvester};
        dGL = null;
    }
}

