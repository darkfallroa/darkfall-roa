// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.framework.webgate.journal.harvester.SFPlayerJournalDestructionHarvester;

public class ejb {
    public static ehm aab(ehn ehn2) {
        if (!ehn2.ablf.containsKey(ebs.atr("WebGateRequest"))) {
            nhv.aav(5, "SFPlayerJournalHarvesterFactory", "Cannot create harvester.Missing Required Type.Show default Journal Start Page");
            ehn2.ablf.put(ebs.atr("WebGateRequest"), String.valueOf(SFWebGateJournalRequest.StartPageHarvester.ordinal()));
        }
        try {
            int n = Integer.parseInt((String)ehn2.ablf.get(ebs.atr("WebGateRequest")));
            SFWebGateJournalRequest sFWebGateJournalRequest = SFWebGateJournalRequest.getRequestByType(n);
            boolean bl = ehn2.abob.klb();
            switch (sFWebGateJournalRequest) {
                case StartPageHarvester: {
                    return new ekk(ehn2);
                }
                case MenuHarvester: {
                    return new ejs(ehn2);
                }
                case HouseHarvester: {
                    return new ejh(ehn2);
                }
                case HouseManagementAction: {
                    return new eji(ehn2);
                }
                case NotesHarvester: {
                    return new ejt(ehn2);
                }
                case NotesManagementAction: {
                    return new ejw(ehn2);
                }
                case PveParentHarvester: {
                    return new ekj(ehn2);
                }
                case PveDetailsHarvester: {
                    return new ekc(ehn2);
                }
                case PveDetailsRatioHarvester: {
                    return new ekf(ehn2);
                }
                case PveOverviewHarvester: {
                    return new ekh(ehn2);
                }
                case PlayersKillsDeathsHarvester: {
                    ejx ejx2 = new ejx(ehn2);
                    return ejx2;
                }
                case PlayersKillsDeathsOverviewHarvester: {
                    eka eka2 = new eka(ehn2);
                    return eka2;
                }
                case GanksHarvester: {
                    eiv eiv2 = new eiv(ehn2);
                    eiv2.ave(true);
                    return eiv2;
                }
                case RevivesHarvester: {
                    eiv eiv3 = new eiv(ehn2);
                    eiv3.ave(false);
                    return eiv3;
                }
                case AchievementsHarvester: {
                    return new ehq(ehn2);
                }
                case AchievementActionHandler: {
                    return new ehp(ehn2);
                }
                case MeditationHarvester: {
                    return new ejq(ehn2);
                }
                case MeditationActionHandler: {
                    return new ejo(ehn2);
                }
                case FriendsRegisteredActionManager: {
                    return new eii(ehn2);
                }
                case FriendsRequestsActionManager: {
                    return new eik(ehn2);
                }
                case FriendsRegisteredHarvester: {
                    return new eip(ehn2);
                }
                case FriendsRequestParent: {
                    return new egw(ehn2);
                }
                case FriendsRequestsHarvester: {
                    return new eis(ehn2);
                }
                case FriendsMyRequestsHarvester: {
                    return new eim(ehn2);
                }
                case GetAllPlayersInGame: {
                    return new eiy(ehn2);
                }
                case IgnoredPlayersHarvester: {
                    return new ejj(ehn2);
                }
                case DestructionHarvester: {
                    return new SFPlayerJournalDestructionHarvester(ehn2);
                }
                case DestructionDetaisHarvester: {
                    return new ehy(ehn2);
                }
                case CreationHarvester: {
                    return new ehw(ehn2);
                }
                case CreationOverviewHarvester: {
                    String string = (String)ehn2.ablf.get(ebs.atr("odo"));
                    boolean bl2 = Boolean.parseBoolean(string);
                    if (!bl2) {
                        return new ehx(ehn2);
                    }
                    return new eht(ehn2);
                }
                case CreationDetailsHarvester: {
                    return new eht(ehn2);
                }
                case EnchantedHarvester: {
                    return new eib(ehn2);
                }
                case TradeRoutesHarvester: {
                    return new ekl(ehn2);
                }
                case HighScorePlayerCategoriesHarvester: {
                    return new ejg(ehn2);
                }
                case HighscoreCommon: {
                    return new ejd(ehn2);
                }
                case HighScoreFactionCategoriesHarvester: {
                    return new eih(ehn2);
                }
                case HighScoreFactionHumanHarvester: 
                case HighScoreFactionOrkHarvester: 
                case HighScoreFactionAlfarHarvester: {
                    return new eie(ehn2);
                }
                case HighscoreControlPoints: {
                    return new ehr(ehn2);
                }
            }
            nhv.aav(5, "SFPlayerJournalHarvesterFactory", "Cannot create harvester for: " + String.valueOf((Object)sFWebGateJournalRequest));
            return null;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFPlayerJournalHarvesterFactory", "WebgateRequest Invalid : " + (String)ehn2.ablf.get(ebs.atr("WebGateRequest")));
            return null;
        }
    }

    private ejb() {
    }
}

