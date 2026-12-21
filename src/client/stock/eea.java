// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;

public class eea {
    public static ece aab(ecf ecf2) {
        if (!ecf2.ablf.containsKey(ebs.atr("WebGateRequest"))) {
            nhv.aav(5, "SFPlayerClanHarvesterFactory", "Cannot create harvester.Missing Required Type.Show default Clan Start Page");
            ecf2.ablf.put(ebs.atr("WebGateRequest"), String.valueOf(SFWebGateClanRequest.StartPageHarvester.ordinal()));
        }
        try {
            int n = Integer.parseInt((String)ecf2.ablf.get(ebs.atr("WebGateRequest")));
            SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.getRequestByType(n);
            switch (sFWebGateClanRequest) {
                case StartPageHarvester: {
                    return new eft(ecf2);
                }
                case MenuHarvester: {
                    return new eet(ecf2);
                }
                case BannerHarvester: {
                    return new ecr(ecf2);
                }
                case PoliticalMapStartPage: {
                    return new efe(ecf2);
                }
                case PoliticalMapHarvester: {
                    return new efc(ecf2);
                }
                case PoliticalMapCitiesHarvester: {
                    return new efa(ecf2);
                }
                case PoliticalMapCitiesRelationsHarvester: {
                    return new efb(ecf2);
                }
                case BankPolicyHarvester: {
                    return new ecm(ecf2);
                }
                case ClanManagementHarvester: {
                    return new edk(ecf2);
                }
                case MottoHarvester: {
                    return new eev(ecf2);
                }
                case UpdateMottoAction: {
                    return new egb(ecf2);
                }
                case BannedPlayersHarvester: {
                    return new eco(ecf2);
                }
                case GetAllPlayersInGame: {
                    return new edt(ecf2);
                }
                case KillOnSightManagementAction: {
                    return new eek(ecf2);
                }
                case Members: {
                    return new eem(ecf2);
                }
                case MemberManagementAction: {
                    return new eeo(ecf2);
                }
                case RanksHarvester: {
                    return new efg(ecf2);
                }
                case RankManagementAction: {
                    return new efh(ecf2);
                }
                case RecruitsHarvester: {
                    return new edl(ecf2);
                }
                case ApplicationsToClanManagementAction: {
                    return new ecj(ecf2);
                }
                case PoliticsHarvester: {
                    return new eff(ecf2);
                }
                case ClanPoliticsActionHandler: {
                    return new ech(ecf2);
                }
                case GetClansForPoliticsHarvester: {
                    return new edx(ecf2);
                }
                case ClanVaultHarvester: {
                    return new egc(ecf2);
                }
                case ConfigurationHarvester: {
                    return new edh(ecf2);
                }
                case ConfigurationManagementAction: {
                    return new edi(ecf2);
                }
                case OverviewHarvester: {
                    return new eey(ecf2);
                }
                case RostersHarvester: {
                    return new efo(ecf2);
                }
                case RostersRosterHarvester: {
                    return new efp(ecf2);
                }
                case RostersRosterFightingHarvester: {
                    return new efk(ecf2);
                }
                case RostersRosterSupportHarvester: {
                    return new efr(ecf2);
                }
                case RostersRosterGankingHarvester: {
                    return new efm(ecf2);
                }
                case RostersRosterFightingMemberStatsHarvester: 
                case RostersRosterGankingMemberStatsHarvester: 
                case RostersRosterSupportMemberStatsHarvester: {
                    return new edu(ecf2);
                }
                case DiplomacyHarvester: {
                    return new edp(ecf2);
                }
                case CharterHarvester: {
                    return new edb(ecf2);
                }
                case UpdateCharterAction: {
                    return new ega(ecf2);
                }
                case HoldingsHarvester: {
                    return new eeg(ecf2);
                }
                case HoldingsCityBuildingsHarvester: {
                    return new eec(ecf2);
                }
                case HoldingsCityPopulationHarvester: {
                    return new eef(ecf2);
                }
                case HoldingsCityMayorManagementAction: {
                    return new eee(ecf2);
                }
                case HoldingsMembersForMayorHarvester: {
                    return new eei(ecf2);
                }
                case CitiesHarvester: {
                    eeg eeg2 = new eeg(ecf2);
                    eeg2.avc(true);
                    return eeg2;
                }
                case CityPopulationHarvester: {
                    eef eef2 = new eef(ecf2);
                    eef2.avc(true);
                    return eef2;
                }
                case CityBindStoneManagementAction: {
                    return new edf(ecf2);
                }
                case FortressesHarvester: {
                    return new eds(ecf2);
                }
                case FortresHistoryHarvester: {
                    return new edr(ecf2);
                }
                case NewsReelHarvester: {
                    return new eew(ecf2);
                }
                case KillOnSightHarvester: {
                    return new eej(ecf2);
                }
                case GuardPolicyHarvester: {
                    return new edy(ecf2);
                }
                case RecruitmentHarvester: {
                    return new efj(ecf2);
                }
                case ApplyToClanAction: {
                    return new ecl(ecf2);
                }
                case ControlPoints: {
                    return new edj(ecf2);
                }
                case ClanVaultStatisticsHarvester: {
                    return new egf(ecf2);
                }
                case ClanVaultStatisticsOverviewHarvester: {
                    return new egj(ecf2);
                }
                case ClanVaultStatisticsResourceOverviewHarvester: {
                    return new egt(ecf2);
                }
                case ClanVaultStatisticsPlayerResourceOverviewHarvester: {
                    return new ego(ecf2);
                }
                case ClanVaultItemsHarvester: {
                    return new egd(ecf2);
                }
                case ClanEmpireHarvester: {
                    return new edg(ecf2);
                }
                case ClanEmpireChallengesHarvester: {
                    return new ecy(ecf2);
                }
                case ClanEmpireChallengesDetailsHarvester: {
                    return new ecv(ecf2);
                }
                case ClanEmpireChallengesDetailsCitiesHarvester: {
                    return new ect(ecf2);
                }
                case ClanEmpireChallengesCitiesHarvester: {
                    return new edc(ecf2);
                }
                case ClanEmpireStructuresHarvester: {
                    return new efx(ecf2);
                }
                case ClanEmpireStructuresDetailsHarvester: {
                    return new efu(ecf2);
                }
                case BrowseClansHarvester: {
                    return new ecs(ecf2);
                }
                case CreateClanStartHarvester: {
                    return new edo(ecf2);
                }
                case CreateClanAction: {
                    return new edn(ecf2);
                }
                case OptionsHarvester: {
                    return new eeq(ecf2);
                }
                case LeaveAction: {
                    return new eer(ecf2);
                }
            }
            nhv.aav(5, "SFPlayerClanHarvesterFactory", "Cannot create harvester for: " + n);
            return null;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerClanHarvesterFactory", "WebgateRequest Invalid : " + (String)ecf2.ablf.get(ebs.atr("WebGateRequest")));
            return null;
        }
    }

    private eea() {
    }
}

