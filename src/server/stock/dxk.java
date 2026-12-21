// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class dxk {
    public static izp b(dzx dzx2) {
        if (!dzx2.dzA.containsKey(fin.iW("WebGateRequest"))) {
            dkh.c(5, "SFPlayerClanHarvesterFactory", "Cannot create harvester.Missing Required Type.Show default Clan Start Page");
            dzx2.dzA.put(fin.iW("WebGateRequest"), String.valueOf(SFWebGateClanRequest.StartPageHarvester.ordinal()));
        }
        try {
            int n2 = Integer.parseInt((String)dzx2.dzA.get(fin.iW("WebGateRequest")));
            SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.getRequestByType(n2);
            switch (sFWebGateClanRequest) {
                case StartPageHarvester: {
                    return new kpd(dzx2);
                }
                case MenuHarvester: {
                    return new bfp(dzx2);
                }
                case BannerHarvester: {
                    return new blf(dzx2);
                }
                case PoliticalMapStartPage: {
                    return new cus(dzx2);
                }
                case PoliticalMapHarvester: {
                    return new kmg(dzx2);
                }
                case PoliticalMapCitiesHarvester: {
                    return new aqc(dzx2);
                }
                case PoliticalMapCitiesRelationsHarvester: {
                    return new ghv(dzx2);
                }
                case BankPolicyHarvester: {
                    return new mbk(dzx2);
                }
                case ClanManagementHarvester: {
                    return new dfz(dzx2);
                }
                case MottoHarvester: {
                    return new iue(dzx2);
                }
                case UpdateMottoAction: {
                    return new azp(dzx2);
                }
                case BannedPlayersHarvester: {
                    return new zw(dzx2);
                }
                case GetAllPlayersInGame: {
                    return new gsg(dzx2);
                }
                case KillOnSightManagementAction: {
                    return new hdn(dzx2);
                }
                case Members: {
                    return new lrt(dzx2);
                }
                case MemberManagementAction: {
                    return new efb(dzx2);
                }
                case RanksHarvester: {
                    return new dce(dzx2);
                }
                case RankManagementAction: {
                    return new cny(dzx2);
                }
                case RecruitsHarvester: {
                    return new guy(dzx2);
                }
                case ApplicationsToClanManagementAction: {
                    return new lat(dzx2);
                }
                case PoliticsHarvester: {
                    return new bcr(dzx2);
                }
                case ClanPoliticsActionHandler: {
                    return new ejx(dzx2);
                }
                case GetClansForPoliticsHarvester: {
                    return new lyv(dzx2);
                }
                case ClanVaultHarvester: {
                    return new dnx(dzx2);
                }
                case ConfigurationHarvester: {
                    return new ikr(dzx2);
                }
                case ConfigurationManagementAction: {
                    return new dil(dzx2);
                }
                case OverviewHarvester: {
                    return new cpr(dzx2);
                }
                case RostersHarvester: {
                    return new ejh(dzx2);
                }
                case RostersRosterHarvester: {
                    return new aef(dzx2);
                }
                case RostersRosterFightingHarvester: {
                    return new fkq(dzx2);
                }
                case RostersRosterSupportHarvester: {
                    return new bcu(dzx2);
                }
                case RostersRosterGankingHarvester: {
                    return new iyf(dzx2);
                }
                case RostersRosterFightingMemberStatsHarvester: 
                case RostersRosterGankingMemberStatsHarvester: 
                case RostersRosterSupportMemberStatsHarvester: {
                    return new jdc(dzx2);
                }
                case DiplomacyHarvester: {
                    return new ioi(dzx2);
                }
                case CharterHarvester: {
                    return new aos(dzx2);
                }
                case UpdateCharterAction: {
                    return new dg(dzx2);
                }
                case HoldingsHarvester: {
                    return new hco(dzx2);
                }
                case HoldingsCityBuildingsHarvester: {
                    return new bsx(dzx2);
                }
                case HoldingsCityPopulationHarvester: {
                    return new fwy(dzx2);
                }
                case HoldingsCityMayorManagementAction: {
                    return new dsa(dzx2);
                }
                case HoldingsMembersForMayorHarvester: {
                    return new hf(dzx2);
                }
                case CitiesHarvester: {
                    hco hco2 = new hco(dzx2);
                    hco2.jk(true);
                    return hco2;
                }
                case CityPopulationHarvester: {
                    fwy fwy2 = new fwy(dzx2);
                    fwy2.jk(true);
                    return fwy2;
                }
                case CityBindStoneManagementAction: {
                    return new ich(dzx2);
                }
                case FortressesHarvester: {
                    return new cia(dzx2);
                }
                case FortresHistoryHarvester: {
                    return new ltn(dzx2);
                }
                case NewsReelHarvester: {
                    return new hiz(dzx2);
                }
                case KillOnSightHarvester: {
                    return new amm(dzx2);
                }
                case GuardPolicyHarvester: {
                    return new iiq(dzx2);
                }
                case RecruitmentHarvester: {
                    return new gk(dzx2);
                }
                case ApplyToClanAction: {
                    return new egw(dzx2);
                }
                case ControlPoints: {
                    return new hgh(dzx2);
                }
                case ClanVaultStatisticsHarvester: {
                    return new gkk(dzx2);
                }
                case ClanVaultStatisticsOverviewHarvester: {
                    return new khg(dzx2);
                }
                case ClanVaultStatisticsResourceOverviewHarvester: {
                    return new kwo(dzx2);
                }
                case ClanVaultStatisticsPlayerResourceOverviewHarvester: {
                    return new ffm(dzx2);
                }
                case ClanVaultItemsHarvester: {
                    return new jrn(dzx2);
                }
                case ClanEmpireHarvester: {
                    return new hvr(dzx2);
                }
                case ClanEmpireChallengesHarvester: {
                    return new avw(dzx2);
                }
                case ClanEmpireChallengesDetailsHarvester: {
                    return new dlh(dzx2);
                }
                case ClanEmpireChallengesDetailsCitiesHarvester: {
                    return new hmx(dzx2);
                }
                case ClanEmpireChallengesCitiesHarvester: {
                    return new kyw(dzx2);
                }
                case ClanEmpireStructuresHarvester: {
                    return new i(dzx2);
                }
                case ClanEmpireStructuresDetailsHarvester: {
                    return new dn(dzx2);
                }
                case BrowseClansHarvester: {
                    return new hgx(dzx2);
                }
                case CreateClanStartHarvester: {
                    return new loe(dzx2);
                }
                case CreateClanAction: {
                    return new job(dzx2);
                }
                case OptionsHarvester: {
                    return new dyr(dzx2);
                }
                case LeaveAction: {
                    return new bjo(dzx2);
                }
            }
            dkh.c(5, "SFPlayerClanHarvesterFactory", "Cannot create harvester for: " + n2);
            return null;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFPlayerClanHarvesterFactory", "WebgateRequest Invalid : " + (String)dzx2.dzA.get(fin.iW("WebGateRequest")));
            return null;
        }
    }

    private dxk() {
    }
}

