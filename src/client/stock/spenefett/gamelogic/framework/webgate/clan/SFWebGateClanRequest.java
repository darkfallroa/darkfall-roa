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
    private static ecd[] abno;
    private static final /* synthetic */ SFWebGateClanRequest[] abnp;

    public static SFWebGateClanRequest[] values() {
        return (SFWebGateClanRequest[])abnp.clone();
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

    public static SFWebGateClanRequest getRequestByType(int n) {
        if (SFWebGateClanRequest.values().length > n && n > 0) {
            return SFWebGateClanRequest.values()[n];
        }
        return StartPageHarvester;
    }

    private static void klu() {
        int n;
        abno = new ecd[SFWebGateClanRequest.values().length];
        for (n = 0; n < SFWebGateClanRequest.values().length; ++n) {
            SFWebGateClanRequest.abno[n] = new ecd();
        }
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Root.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Administrators.ordinal()].abns = Root;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Administrators.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeAdministratorsSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Boards.ordinal()].abns = Root;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Boards.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeBoardsSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Information.ordinal()].abns = Root;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Information.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeInformationSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Statistics.ordinal()].abns = Root;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Statistics.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeStatisticsSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Personal.ordinal()].abns = Root;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Personal.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToPersonalSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OverviewHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OverviewHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeOverview();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeRostersSection();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterHarvester.ordinal()].abns = RostersHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeRoster();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.DiplomacyHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.DiplomacyHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeDiplomacy();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CharterHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CharterHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeCharter();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeHoldings();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.FortressesHarvester.ordinal()].abns = Personal;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.FortressesHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeFortresses();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()].abns = FortressesHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.FortresHistoryHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeFortresDetails();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RecruitmentHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RecruitmentHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeRecruitment();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ControlPoints.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ControlPoints.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeControlPoints();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.KillOnSightHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.KillOnSightHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeKillOnSight();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()].abns = KillOnSightHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GetAllPlayersInGame.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangeKillOnSight();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()].abns = GetAllPlayersInGame;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.KillOnSightManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangeKillOnSight();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.NewsReelHarvester.ordinal()].abns = Information;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.NewsReelHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeNewsReel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()].abns = HoldingsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeCityPopulation();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()].abns = HoldingsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeBuildings();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()].abns = HoldingsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeMayors();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()].abns = HoldingsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangeMayors();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()].abns = RostersHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterFightingHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeFighting();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()].abns = RostersHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterSupportHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeSupport();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()].abns = RostersHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterGankingHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeGanking();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()].abns = RostersRosterFightingHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterFightingMemberStatsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()].abns = RostersRosterGankingHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterGankingMemberStatsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()].abns = RostersRosterSupportHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RostersRosterSupportMemberStatsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeAdditionalMemberStats();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PublicBoard.ordinal()].abns = Boards;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PublicBoard.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeePublicBoard();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PrivateBoard.ordinal()].abns = Boards;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PrivateBoard.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeePrivateBoard();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OfficerBoard.ordinal()].abns = Boards;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OfficerBoard.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeOfficerBoard();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BankPolicyHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BankPolicyHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeBankPolicy();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanManagementHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanManagementHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeClanControls();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeClanVault();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ConfigurationHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ConfigurationHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeConfiguration();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MottoHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MottoHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeMotto();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticsHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeePolitics();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CitiesHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CitiesHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CityPopulationHarvester.ordinal()].abns = CityPopulationHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CityPopulationHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()].abns = CitiesHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRangToManageBindedPlayers();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RecruitsHarvester.ordinal()].abns = ClanManagementHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RecruitsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeRecruits();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Members.ordinal()].abns = ClanManagementHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.Members.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeMembers();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MemberManagementAction.ordinal()].abns = Members;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MemberManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToPerformMemberOperation();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()].abns = ClanManagementHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BannedPlayersHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeBannedPlayers();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RanksHarvester.ordinal()].abns = ClanManagementHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RanksHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeRanks();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()].abns = Administrators;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GuardPolicyHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeGuardPolicy();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BrowseClansHarvester.ordinal()].abns = Personal;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BrowseClansHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToBrowseClans();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()].abns = Personal;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CreateClanStartHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OptionsHarvester.ordinal()].abns = Personal;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.OptionsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeOptions();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()].abns = Statistics;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredClanAccessToSeeInventoryContent();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()].abns = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.ordinal()].abnt = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()].abns = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsResourceOverviewHarvester.ordinal()].abnt = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()].abns = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.ordinal()].abnt = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()].abns = ClanVaultStatisticsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanVaultItemsHarvester.ordinal()].abnt = ClanVaultStatisticsHarvester.getRequiredAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()].abns = Statistics;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeClanEmpire();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()].abns = ClanEmpireHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeChallenges();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()].abns = ClanEmpireChallengesHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.ordinal()].abns = ClanEmpireChallengesHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()].abns = ClanEmpireChallengesDetailsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeCitiesDetails();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()].abns = ClanEmpireHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeCities();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()].abns = ClanEmpireHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireStructuresHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeStructures();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()].abns = ClanEmpireStructuresHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToSeeStructuresDetails();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MenuHarvester.ordinal()].abns = MenuHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.MenuHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.StartPageHarvester.ordinal()].abns = StartPageHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.StartPageHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BannerHarvester.ordinal()].abns = BannerHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.BannerHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()].abns = PoliticalMapStartPage;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapStartPage.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()].abns = PoliticalMapHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()].abns = PoliticalMapCitiesHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapCitiesHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()].abns = PoliticalMapCitiesRelationsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.PoliticalMapCitiesRelationsHarvester.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ApplyToClanAction.ordinal()].abns = RecruitmentHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ApplyToClanAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToApplyToClan();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RankManagementAction.ordinal()].abns = RanksHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.RankManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToPerformMemberOperation();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()].abns = RecruitsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToHandleRecruits();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()].abns = PoliticsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangePolitics();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()].abns = ClanPoliticsActionHandler;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangePolitics();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CreateClanAction.ordinal()].abns = CreateClanStartHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.CreateClanAction.ordinal()].abnt = SFClanAccessLevelType.getPublicAccessLevel();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.LeaveAction.ordinal()].abns = OptionsHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.LeaveAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToLeaveFromClan();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.UpdateMottoAction.ordinal()].abns = MottoHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.UpdateMottoAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToEditMotto();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.UpdateCharterAction.ordinal()].abns = CharterHarvester;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.UpdateCharterAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToEditCharter();
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()].abns = ConfigurationManagementAction;
        SFWebGateClanRequest.abno[SFWebGateClanRequest.ConfigurationManagementAction.ordinal()].abnt = SFClanAccessLevelType.getRequiredRankToChangeConfiguration();
        for (n = 0; n < SFWebGateClanRequest.values().length; ++n) {
            ecd ecd2 = abno[n];
            if (ecd2.abns != null) {
                if (SFWebGateClanRequest.abno[ecd2.abns.ordinal()].abnr == null) {
                    SFWebGateClanRequest.abno[ecd2.abns.ordinal()].abnr = new ArrayList();
                }
                SFWebGateClanRequest.abno[ecd2.abns.ordinal()].abnr.add(SFWebGateClanRequest.values()[n]);
                continue;
            }
            if (n != Root.ordinal()) assert (false);
        }
    }

    public List getChildren(SFClanAccessLevelType sFClanAccessLevelType) {
        if (abno == null) {
            SFWebGateClanRequest.klu();
        }
        ecd ecd2 = abno[this.ordinal()];
        if (ecd2.abnr == null) {
            return null;
        }
        ArrayList<SFWebGateClanRequest> arrayList = new ArrayList<SFWebGateClanRequest>();
        for (int i = 0; i < ecd2.abnr.size(); ++i) {
            SFWebGateClanRequest sFWebGateClanRequest = (SFWebGateClanRequest)((Object)ecd2.abnr.get(i));
            if (SFWebGateClanRequest.abno[sFWebGateClanRequest.ordinal()].abnt.ordinal() > sFClanAccessLevelType.ordinal()) continue;
            arrayList.add((SFWebGateClanRequest)((Object)ecd2.abnr.get(i)));
        }
        return arrayList;
    }

    public SFClanForumType getForumItem() {
        switch (this.ordinal()) {
            case 65: {
                return SFClanForumType.PublicForum;
            }
            case 64: {
                return SFClanForumType.PrivateForum;
            }
            case 66: {
                return SFClanForumType.ManagementForum;
            }
        }
        assert (false);
        return null;
    }

    public SFClanAccessLevelType getRequiredAccessLevel() {
        if (abno == null) {
            SFWebGateClanRequest.klu();
        }
        return SFWebGateClanRequest.abno[this.ordinal()].abnt;
    }

    public boolean isGroup() {
        if (abno == null) {
            SFWebGateClanRequest.klu();
        }
        return SFWebGateClanRequest.abno[this.ordinal()].abnr == null;
    }

    public String toString() {
        return this.getName();
    }

    public String getName() {
        switch (this.ordinal()) {
            case 8: {
                return "Administrators";
            }
            case 18: {
                return "Manage Player's Applications";
            }
            case 56: {
                return "Apply To Clan";
            }
            case 12: {
                return "Banned";
            }
            case 34: {
                return "GetPlayers";
            }
            case 35: {
                return "Kill On Sight Management Action";
            }
            case 2: {
                return "Banner";
            }
            case 63: {
                return "Boards";
            }
            case 58: {
                return "Browse Clans";
            }
            case 22: {
                return "PoliticsAddClan";
            }
            case 16: {
                return "Change Player's Ranks";
            }
            case 30: {
                return "Charter";
            }
            case 11: {
                return "Management";
            }
            case 10: {
                return "Clan Vault";
            }
            case 59: {
                return "Create Clan";
            }
            case 60: {
                return "Create A New Clan";
            }
            case 24: {
                return "Configuration";
            }
            case 25: {
                return "Configuration Management";
            }
            case 32: {
                return "Diplomacy";
            }
            case 31: {
                return "Edit Clan's Charter";
            }
            case 19: {
                return "Motto";
            }
            case 15: {
                return "Ranks";
            }
            case 48: {
                return "Fighting";
            }
            case 36: {
                return "Guard Policy";
            }
            case 54: {
                return "News Reel";
            }
            case 38: {
                return "Holdings";
            }
            case 44: {
                return "FortressHistory";
            }
            case 43: {
                return "Fortresses";
            }
            case 45: {
                return "ClanControlPoints";
            }
            case 39: {
                return "GetCityPopulationInfo";
            }
            case 40: {
                return "GetCityBuildings";
            }
            case 41: {
                return "AddMayor";
            }
            case 42: {
                return "ChangeCityMayor";
            }
            case 29: {
                return "Information";
            }
            case 33: {
                return "Kill On Sight";
            }
            case 62: {
                return "Leave";
            }
            case 14: {
                return "Manage Clan's Members";
            }
            case 13: {
                return "Members";
            }
            case 3: {
                return "Menu Harvester";
            }
            case 66: {
                return "Officer Board";
            }
            case 61: {
                return "Options";
            }
            case 37: {
                return "Overview";
            }
            case 57: {
                return "Personal";
            }
            case 21: {
                return "Politics";
            }
            case 64: {
                return "Private Board";
            }
            case 65: {
                return "Public Board";
            }
            case 55: {
                return "Recruitment";
            }
            case 17: {
                return "Recruits";
            }
            case 0: {
                return "Root";
            }
            case 47: {
                return "All";
            }
            case 46: {
                return "Roster";
            }
            case 23: {
                return "Set Clan Politic";
            }
            case 20: {
                return "Set Clan's Motto";
            }
            case 1: {
                return "Start Page Harvester";
            }
            case 4: {
                return "Political Map Start Page Harvester";
            }
            case 5: {
                return "Political Map Harvester";
            }
            case 6: {
                return "Political Map Cities Harvester";
            }
            case 7: {
                return "Political Map Cities Relations Harvester";
            }
            case 67: {
                return "Statistics";
            }
            case 49: {
                return "Support";
            }
            case 50: {
                return "Ganking";
            }
            case 51: {
                return "FightingMemberStats";
            }
            case 52: {
                return "GankingMemberStats";
            }
            case 53: {
                return "SupportMemberStats";
            }
            case 76: {
                return "Vault Statistics";
            }
            case 77: {
                return "Vault Overview";
            }
            case 78: {
                return "Resources";
            }
            case 79: {
                return "PlayerResourcesOverview";
            }
            case 80: {
                return "Current Items";
            }
            case 68: {
                return "Clan Empire";
            }
            case 69: {
                return "Challenges";
            }
            case 70: {
                return "ChallengesDetails";
            }
            case 71: {
                return "ChallengesDetailsDefence";
            }
            case 72: {
                return "ChallengesDetailsCities";
            }
            case 73: {
                return "Cities";
            }
            case 74: {
                return "Structures";
            }
            case 75: {
                return "StructuresDetails";
            }
            case 26: {
                return "BindManage";
            }
            case 27: {
                return "GetCityPopulationEdit";
            }
            case 28: {
                return "GetCityPopulationEdit";
            }
            case 9: {
                return "ClanBank Policy";
            }
        }
        return "Unknown";
    }

    public String getDisplayName() {
        switch (this.ordinal()) {
            case 8: {
                return "Administrators";
            }
            case 18: {
                return "Manage Player's Applications";
            }
            case 56: {
                return "Apply To Clan";
            }
            case 12: {
                return "Banned";
            }
            case 34: {
                return "GetPlayers";
            }
            case 35: {
                return "Kill On Sight Management Action";
            }
            case 2: {
                return "Banner";
            }
            case 63: {
                return "Boards";
            }
            case 58: {
                return "Browse Clans";
            }
            case 22: {
                return "PoliticsAddClan";
            }
            case 16: {
                return "Change Player's Ranks";
            }
            case 30: {
                return "Charter";
            }
            case 11: {
                return "Management";
            }
            case 10: {
                return "Clan Vault";
            }
            case 59: {
                return "Create Clan";
            }
            case 60: {
                return "Create A New Clan";
            }
            case 24: {
                return "Configuration";
            }
            case 25: {
                return "Configuration Management";
            }
            case 32: {
                return "Diplomacy";
            }
            case 31: {
                return "Edit Clan's Charter";
            }
            case 19: {
                return "Motto";
            }
            case 15: {
                return "Ranks";
            }
            case 48: {
                return "Fighting";
            }
            case 36: {
                return "Guard Policy";
            }
            case 54: {
                return "News Reel";
            }
            case 38: {
                return "Holdings";
            }
            case 44: {
                return "FortressHistory";
            }
            case 43: {
                return "Fortresses";
            }
            case 45: {
                return "Control Points";
            }
            case 39: {
                return "GetCityPopulationInfo";
            }
            case 40: {
                return "GetCityBuildings";
            }
            case 41: {
                return "AddMayor";
            }
            case 42: {
                return "ChangeCityMayor";
            }
            case 29: {
                return "Information";
            }
            case 33: {
                return "Kill On Sight";
            }
            case 62: {
                return "Leave";
            }
            case 14: {
                return "Manage Clan's Members";
            }
            case 13: {
                return "Members";
            }
            case 3: {
                return "Menu Harvester";
            }
            case 66: {
                return "Officer Board";
            }
            case 61: {
                return "Options";
            }
            case 37: {
                return "Overview";
            }
            case 57: {
                return "Personal";
            }
            case 21: {
                return "Politics";
            }
            case 64: {
                return "Private Board";
            }
            case 65: {
                return "Public Board";
            }
            case 55: {
                return "Recruitment";
            }
            case 17: {
                return "Recruits";
            }
            case 0: {
                return "Root";
            }
            case 47: {
                return "All";
            }
            case 46: {
                return "Roster";
            }
            case 23: {
                return "Set Clan Politic";
            }
            case 20: {
                return "Set Clan's Motto";
            }
            case 1: {
                return "Start Page Harvester";
            }
            case 4: {
                return "Political Map Start Page Harvester";
            }
            case 5: {
                return "Political Map Harvester";
            }
            case 6: {
                return "Political Map Cities Harvester";
            }
            case 7: {
                return "Political Map Cities Relations Harvester";
            }
            case 67: {
                return "Statistics";
            }
            case 49: {
                return "Support";
            }
            case 50: {
                return "Ganking";
            }
            case 51: {
                return "FightingMemberStats";
            }
            case 52: {
                return "GankingMemberStats";
            }
            case 53: {
                return "SupportMemberStats";
            }
            case 76: {
                return "Vault Statistics";
            }
            case 77: {
                return "Overview";
            }
            case 78: {
                return "Resources";
            }
            case 79: {
                return "Players";
            }
            case 80: {
                return "Current Items";
            }
            case 68: {
                return "Clan Empire";
            }
            case 69: {
                return "Challenges";
            }
            case 70: {
                return "ChallengesDetails";
            }
            case 72: {
                return "ChallengesDetailsCities";
            }
            case 73: {
                return "Cities";
            }
            case 74: {
                return "Structures";
            }
            case 75: {
                return "StructuresDetails";
            }
            case 26: {
                return "Manage Binds";
            }
            case 27: {
                return "GetCityPopulationEdit";
            }
            case 28: {
                return "CityBindStoneManagementAction";
            }
            case 9: {
                return "Bank Policy";
            }
        }
        return "Unknown";
    }

    private static /* synthetic */ SFWebGateClanRequest[] klv() {
        return new SFWebGateClanRequest[]{Root, StartPageHarvester, BannerHarvester, MenuHarvester, PoliticalMapStartPage, PoliticalMapHarvester, PoliticalMapCitiesHarvester, PoliticalMapCitiesRelationsHarvester, Administrators, BankPolicyHarvester, ClanVaultHarvester, ClanManagementHarvester, BannedPlayersHarvester, Members, MemberManagementAction, RanksHarvester, RankManagementAction, RecruitsHarvester, ApplicationsToClanManagementAction, MottoHarvester, UpdateMottoAction, PoliticsHarvester, GetClansForPoliticsHarvester, ClanPoliticsActionHandler, ConfigurationHarvester, ConfigurationManagementAction, CitiesHarvester, CityPopulationHarvester, CityBindStoneManagementAction, Information, CharterHarvester, UpdateCharterAction, DiplomacyHarvester, KillOnSightHarvester, GetAllPlayersInGame, KillOnSightManagementAction, GuardPolicyHarvester, OverviewHarvester, HoldingsHarvester, HoldingsCityPopulationHarvester, HoldingsCityBuildingsHarvester, HoldingsMembersForMayorHarvester, HoldingsCityMayorManagementAction, FortressesHarvester, FortresHistoryHarvester, ControlPoints, RostersHarvester, RostersRosterHarvester, RostersRosterFightingHarvester, RostersRosterSupportHarvester, RostersRosterGankingHarvester, RostersRosterFightingMemberStatsHarvester, RostersRosterGankingMemberStatsHarvester, RostersRosterSupportMemberStatsHarvester, NewsReelHarvester, RecruitmentHarvester, ApplyToClanAction, Personal, BrowseClansHarvester, CreateClanStartHarvester, CreateClanAction, OptionsHarvester, LeaveAction, Boards, PrivateBoard, PublicBoard, OfficerBoard, Statistics, ClanEmpireHarvester, ClanEmpireChallengesHarvester, ClanEmpireChallengesDetailsHarvester, ClanEmpireChallengesDetailsDefenceHarvester, ClanEmpireChallengesDetailsCitiesHarvester, ClanEmpireChallengesCitiesHarvester, ClanEmpireStructuresHarvester, ClanEmpireStructuresDetailsHarvester, ClanVaultStatisticsHarvester, ClanVaultStatisticsOverviewHarvester, ClanVaultStatisticsResourceOverviewHarvester, ClanVaultStatisticsPlayerResourceOverviewHarvester, ClanVaultItemsHarvester};
    }

    static {
        abnp = SFWebGateClanRequest.klv();
        abno = null;
    }
}

