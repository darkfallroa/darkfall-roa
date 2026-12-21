// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;

public class fvh {
    public static ipq b(iwb iwb2) {
        if (!iwb2.dzA.containsKey(fin.iW("WebGateRequest"))) {
            dkh.c(5, "SFPlayerJournalHarvesterFactory", "Cannot create harvester.Missing Required Type.Show default Journal Start Page");
            iwb2.dzA.put(fin.iW("WebGateRequest"), String.valueOf(SFWebGateJournalRequest.StartPageHarvester.ordinal()));
        }
        try {
            int n2 = Integer.parseInt((String)iwb2.dzA.get(fin.iW("WebGateRequest")));
            SFWebGateJournalRequest sFWebGateJournalRequest = SFWebGateJournalRequest.getRequestByType(n2);
            boolean bl2 = iwb2.eNN.bpg();
            switch (sFWebGateJournalRequest) {
                case StartPageHarvester: {
                    return new cva(iwb2);
                }
                case MenuHarvester: {
                    return new dvr(iwb2);
                }
                case HouseHarvester: {
                    return new esl(iwb2);
                }
                case HouseManagementAction: {
                    return new gfs(iwb2);
                }
                case NotesHarvester: {
                    return new bvt(iwb2);
                }
                case NotesManagementAction: {
                    return new ack(iwb2);
                }
                case PveParentHarvester: {
                    return new bzr(iwb2);
                }
                case PveDetailsHarvester: {
                    return new fbb(iwb2);
                }
                case PveDetailsRatioHarvester: {
                    return new gev(iwb2);
                }
                case PveOverviewHarvester: {
                    return new aab(iwb2);
                }
                case PlayersKillsDeathsHarvester: {
                    flk flk2 = new flk(iwb2);
                    return flk2;
                }
                case PlayersKillsDeathsOverviewHarvester: {
                    chs chs2 = new chs(iwb2);
                    return chs2;
                }
                case GanksHarvester: {
                    lhd lhd2 = new lhd(iwb2);
                    lhd2.oK(true);
                    return lhd2;
                }
                case RevivesHarvester: {
                    lhd lhd3 = new lhd(iwb2);
                    lhd3.oK(false);
                    return lhd3;
                }
                case AchievementsHarvester: {
                    return new ehu(iwb2);
                }
                case AchievementActionHandler: {
                    return new fce(iwb2);
                }
                case QuestsDiaryHarvester: {
                    return new kcg(iwb2);
                }
                case QuestsDiaryDetailsHarvester: {
                    if (bl2) {
                        return new iii(iwb2);
                    }
                    return new kcg(iwb2);
                }
                case CancelActiveQuestAction: {
                    if (bl2) {
                        return new gid(iwb2);
                    }
                    return new kcg(iwb2);
                }
                case ActiveQuestDetailedTextHarvester: {
                    if (bl2) {
                        return new eoy(iwb2);
                    }
                    return new kcg(iwb2);
                }
                case MeditationHarvester: {
                    return new fhi(iwb2);
                }
                case MeditationActionHandler: {
                    return new mbu(iwb2);
                }
                case FriendsRegisteredActionManager: {
                    return new hem(iwb2);
                }
                case FriendsRequestsActionManager: {
                    return new km(iwb2);
                }
                case FriendsRegisteredHarvester: {
                    return new emj(iwb2);
                }
                case FriendsRequestParent: {
                    return new kqc(iwb2);
                }
                case FriendsRequestsHarvester: {
                    return new frb(iwb2);
                }
                case FriendsMyRequestsHarvester: {
                    return new eos(iwb2);
                }
                case GetAllPlayersInGame: {
                    return new ef(iwb2);
                }
                case IgnoredPlayersHarvester: {
                    return new hv(iwb2);
                }
                case DestructionHarvester: {
                    return new jjg(iwb2);
                }
                case DestructionDetaisHarvester: {
                    return new acl(iwb2);
                }
                case CreationHarvester: {
                    return new gxy(iwb2);
                }
                case CreationOverviewHarvester: {
                    String string = (String)iwb2.dzA.get(fin.iW("odo"));
                    boolean bl3 = Boolean.parseBoolean(string);
                    if (!bl3) {
                        return new dxz(iwb2);
                    }
                    return new dnp(iwb2);
                }
                case CreationDetailsHarvester: {
                    return new dnp(iwb2);
                }
                case EnchantedHarvester: {
                    return new lhg(iwb2);
                }
                case TradeRoutesHarvester: {
                    return new ihy(iwb2);
                }
                case HighScorePlayerCategoriesHarvester: {
                    return new dr(iwb2);
                }
                case HighscoreCommon: {
                    return new jpq(iwb2);
                }
                case HighScoreFactionCategoriesHarvester: {
                    return new bdh(iwb2);
                }
                case HighScoreFactionHumanHarvester: 
                case HighScoreFactionOrkHarvester: 
                case HighScoreFactionAlfarHarvester: {
                    return new epr(iwb2);
                }
                case HighscoreControlPoints: {
                    return new mn(iwb2);
                }
            }
            dkh.c(5, "SFPlayerJournalHarvesterFactory", "Cannot create harvester for: " + (Object)((Object)sFWebGateJournalRequest));
            return null;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFPlayerJournalHarvesterFactory", "WebgateRequest Invalid : " + (String)iwb2.dzA.get(fin.iW("WebGateRequest")));
            return null;
        }
    }

    private fvh() {
    }
}

