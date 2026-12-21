// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal;

import java.util.ArrayList;
import java.util.List;

public enum SFWebGateJournalRequest {
    Root,
    StartPageHarvester,
    MenuHarvester,
    QuestsParent,
    ActiveQuestDetailedTextHarvester,
    CancelActiveQuestAction,
    QuestsDiaryHarvester,
    QuestsDiaryDetailsHarvester,
    AchievementActionHandler,
    AchievementsHarvester,
    HouseParent,
    HouseHarvester,
    HouseManagementAction,
    MeditationParent,
    MeditationHarvester,
    MeditationActionHandler,
    NotesParent,
    NotesHarvester,
    NotesManagementAction,
    FightsParent,
    PlayersKillsDeathsHarvester,
    PlayersKillsDeathsOverviewHarvester,
    GanksHarvester,
    RevivesHarvester,
    PveParentHarvester,
    PveDetailsHarvester,
    PveDetailsRatioHarvester,
    PveOverviewHarvester,
    FriendsParent,
    FriendsRegisteredHarvester,
    FriendsRequestParent,
    FriendsRequestsHarvester,
    FriendsMyRequestsHarvester,
    IgnoredPlayersHarvester,
    FriendsRequestsActionManager,
    FriendsRegisteredActionManager,
    PlayerStatisticsParent,
    DestructionHarvester,
    DestructionDetaisHarvester,
    CreationHarvester,
    CreationOverviewHarvester,
    CreationDetailsHarvester,
    EnchantedHarvester,
    TradeRoutesHarvester,
    GlobalStatisticsParent,
    HighScorePlayerCategoriesHarvester,
    HighscoreCommon,
    HighScoreMonsterHarvester,
    HighScoreShipsHarvester,
    HighScoreWarhulksHarvester,
    HighScoreCannonsHarvester,
    HighScoreCityElementsHarvester,
    HighScoreCraftingHarvester,
    HighScoreEnchantedHarvester,
    HighScoreFactionCategoriesHarvester,
    HighscoreFactionCommon,
    HighScoreFactionHumanHarvester,
    HighScoreFactionOrkHarvester,
    HighScoreFactionAlfarHarvester,
    HighscoreControlPoints,
    GetAllPlayersInGame;

    public static final SFWebGateJournalRequest[] Values;
    private static egz[] hxq;

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFWebGateJournalRequest.getValueCount();
    }

    public static final SFWebGateJournalRequest getValueByOrdinal(int n2) {
        if (n2 < 0 || n2 >= SFWebGateJournalRequest.getValueCount()) {
            return null;
        }
        return Values[n2];
    }

    private static void aev() {
        int n2;
        hxq = new egz[SFWebGateJournalRequest.values().length];
        for (n2 = 0; n2 < SFWebGateJournalRequest.values().length; ++n2) {
            SFWebGateJournalRequest.hxq[n2] = new egz();
        }
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.GlobalStatisticsParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScorePlayerCategoriesHarvester.ordinal()].flD = GlobalStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreMonsterHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreShipsHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreWarhulksHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreCannonsHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreCityElementsHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreCraftingHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreEnchantedHarvester.ordinal()].flD = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.ordinal()].flD = GlobalStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()].flD = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()].flD = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()].flD = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HighscoreControlPoints.ordinal()].flD = GlobalStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.NotesParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.NotesHarvester.ordinal()].flD = NotesParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.NotesManagementAction.ordinal()].flD = NotesHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FightsParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PlayersKillsDeathsHarvester.ordinal()].flD = FightsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()].flD = PlayersKillsDeathsHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PveParentHarvester.ordinal()].flD = FightsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PveOverviewHarvester.ordinal()].flD = PveParentHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PveDetailsHarvester.ordinal()].flD = PveParentHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()].flD = PveDetailsHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.RevivesHarvester.ordinal()].flD = FightsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.GanksHarvester.ordinal()].flD = FightsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.QuestsParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.QuestsDiaryHarvester.ordinal()].flD = QuestsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.QuestsDiaryDetailsHarvester.ordinal()].flD = QuestsDiaryHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.AchievementsHarvester.ordinal()].flD = QuestsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.AchievementActionHandler.ordinal()].flD = AchievementsHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.MeditationParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.MeditationHarvester.ordinal()].flD = MeditationParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.MeditationActionHandler.ordinal()].flD = MeditationHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HouseParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HouseHarvester.ordinal()].flD = HouseParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.HouseManagementAction.ordinal()].flD = HouseHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.PlayerStatisticsParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.DestructionHarvester.ordinal()].flD = PlayerStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()].flD = DestructionHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.CreationHarvester.ordinal()].flD = PlayerStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()].flD = CreationHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()].flD = CreationOverviewHarvester;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.EnchantedHarvester.ordinal()].flD = PlayerStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.TradeRoutesHarvester.ordinal()].flD = PlayerStatisticsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FriendsParent.ordinal()].flD = Root;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FriendsRegisteredHarvester.ordinal()].flD = FriendsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()].flD = FriendsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FriendsRequestParent.ordinal()].flD = FriendsParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FriendsRequestsHarvester.ordinal()].flD = FriendsRequestParent;
        SFWebGateJournalRequest.hxq[SFWebGateJournalRequest.FriendsMyRequestsHarvester.ordinal()].flD = FriendsRequestParent;
        for (n2 = 0; n2 < SFWebGateJournalRequest.values().length; ++n2) {
            egz egz2 = hxq[n2];
            if (egz2.flD == null) continue;
            if (SFWebGateJournalRequest.hxq[egz2.flD.ordinal()].cKG == null) {
                SFWebGateJournalRequest.hxq[egz2.flD.ordinal()].cKG = new ArrayList();
            }
            SFWebGateJournalRequest.hxq[egz2.flD.ordinal()].cKG.add(SFWebGateJournalRequest.values()[n2]);
        }
    }

    public List getChildren() {
        if (hxq == null) {
            SFWebGateJournalRequest.aev();
        }
        egz egz2 = hxq[this.ordinal()];
        if (egz2.cKG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < egz2.cKG.size(); ++i2) {
            arrayList.add(egz2.cKG.get(i2));
        }
        return arrayList;
    }

    public static SFWebGateJournalRequest getRequestByType(int n2) {
        if (SFWebGateJournalRequest.values().length > n2 && n2 >= 0) {
            return SFWebGateJournalRequest.values()[n2];
        }
        return StartPageHarvester;
    }

    public int getRequestType() {
        return this.ordinal();
    }

    public String toString() {
        return this.getName();
    }

    public String getName() {
        switch (this) {
            case FriendsParent: {
                return "Social";
            }
            case QuestsParent: {
                return "Quests";
            }
            case FightsParent: {
                return "PvP And PvE";
            }
            case GlobalStatisticsParent: {
                return "Highscore";
            }
            case PlayerStatisticsParent: {
                return "Personal Stats";
            }
            case NotesParent: {
                return "Notes";
            }
            case QuestsDiaryHarvester: {
                return "Diary";
            }
            case QuestsDiaryDetailsHarvester: {
                return "DiaryList";
            }
            case ActiveQuestDetailedTextHarvester: {
                return "QuestsOverview";
            }
            case CancelActiveQuestAction: {
                return "Cancel Quest";
            }
            case AchievementActionHandler: {
                return "AchievementActionHandler";
            }
            case AchievementsHarvester: {
                return "Achievements";
            }
            case HouseParent: {
                return "Housing";
            }
            case HouseHarvester: {
                return "PlayerHouse";
            }
            case HouseManagementAction: {
                return "HouseManagement";
            }
            case FriendsRequestsActionManager: {
                return "FriendsRequestsActionManager";
            }
            case FriendsRegisteredActionManager: {
                return "FriendsRegisteredActionManager";
            }
            case FriendsRegisteredHarvester: {
                return "Friends";
            }
            case FriendsRequestParent: {
                return "RequestsTabs";
            }
            case FriendsRequestsHarvester: {
                return "Requests";
            }
            case FriendsMyRequestsHarvester: {
                return "MyRequests";
            }
            case IgnoredPlayersHarvester: {
                return "Ignored";
            }
            case GanksHarvester: {
                return "Ganks";
            }
            case MenuHarvester: {
                return "Menu";
            }
            case PveParentHarvester: {
                return "Vs Monsters";
            }
            case PveDetailsHarvester: {
                return "Details";
            }
            case PveDetailsRatioHarvester: {
                return "DetailsOverview";
            }
            case PveOverviewHarvester: {
                return "PvEOverview";
            }
            case NotesHarvester: {
                return "Personal Notes";
            }
            case PlayersKillsDeathsHarvester: {
                return "Vs Players";
            }
            case PlayersKillsDeathsOverviewHarvester: {
                return "PvP Overview";
            }
            case RevivesHarvester: {
                return "Revives";
            }
            case StartPageHarvester: {
                return "Start Page";
            }
            case DestructionHarvester: {
                return "Destruction";
            }
            case DestructionDetaisHarvester: {
                return "DestructionDetails";
            }
            case CreationHarvester: {
                return "Crafting";
            }
            case CreationOverviewHarvester: 
            case CreationDetailsHarvester: {
                return "CraftingDetails";
            }
            case EnchantedHarvester: {
                return "Enchanting";
            }
            case TradeRoutesHarvester: {
                return "Trade Route";
            }
            case HighScorePlayerCategoriesHarvester: {
                return "Player";
            }
            case HighscoreCommon: {
                return "HighscoreList";
            }
            case HighScoreMonsterHarvester: {
                return "Monsters";
            }
            case HighScoreShipsHarvester: {
                return "Ships";
            }
            case HighScoreWarhulksHarvester: {
                return "Warhulks";
            }
            case HighScoreCannonsHarvester: {
                return "Cannons";
            }
            case HighScoreCityElementsHarvester: {
                return "City Elements";
            }
            case HighScoreCraftingHarvester: {
                return "Crafting";
            }
            case HighScoreEnchantedHarvester: {
                return "Enchanting";
            }
            case HighScoreFactionCategoriesHarvester: {
                return "Faction";
            }
            case HighscoreFactionCommon: {
                return "HighscoreFactionList";
            }
            case HighScoreFactionHumanHarvester: {
                return "Human Dwarf Mirdain";
            }
            case HighScoreFactionOrkHarvester: {
                return "Mahirim Ork";
            }
            case HighScoreFactionAlfarHarvester: {
                return "Alfar";
            }
            case HighscoreControlPoints: {
                return "HighscoreControlPoints";
            }
            case GetAllPlayersInGame: {
                return "GetAllPlayers";
            }
            case MeditationParent: {
                return "Meditation";
            }
            case MeditationHarvester: {
                return "Meditation";
            }
            case MeditationActionHandler: {
                return "MeditationActionHandler";
            }
        }
        return "Unknown";
    }

    public String getDisplayName() {
        switch (this) {
            case FriendsParent: {
                return "Social";
            }
            case QuestsParent: {
                return "Quests";
            }
            case FightsParent: {
                return "PvP And PvE";
            }
            case GlobalStatisticsParent: {
                return "Highscore";
            }
            case PlayerStatisticsParent: {
                return "Personal Stats";
            }
            case NotesParent: {
                return "Notes";
            }
            case QuestsDiaryHarvester: {
                return "Diary";
            }
            case QuestsDiaryDetailsHarvester: {
                return "DiaryDetails";
            }
            case ActiveQuestDetailedTextHarvester: {
                return "QuestsOverview";
            }
            case CancelActiveQuestAction: {
                return "Cancel Quest";
            }
            case AchievementActionHandler: {
                return "AchievementActionHandler";
            }
            case AchievementsHarvester: {
                return "Achievements";
            }
            case HouseParent: {
                return "Housing";
            }
            case HouseHarvester: {
                return "House";
            }
            case HouseManagementAction: {
                return "HouseManagement";
            }
            case FriendsRequestsActionManager: {
                return "FriendsRequestsActionManager";
            }
            case FriendsRegisteredActionManager: {
                return "FriendsRegisteredActionManager";
            }
            case FriendsRegisteredHarvester: {
                return "Friends";
            }
            case FriendsRequestParent: {
                return "Requests";
            }
            case FriendsRequestsHarvester: {
                return "Received";
            }
            case FriendsMyRequestsHarvester: {
                return "Sent";
            }
            case IgnoredPlayersHarvester: {
                return "Ignored";
            }
            case GanksHarvester: {
                return "Ganks";
            }
            case MenuHarvester: {
                return "Menu";
            }
            case PveParentHarvester: {
                return "Vs Monsters";
            }
            case PveDetailsHarvester: {
                return "Details";
            }
            case PveDetailsRatioHarvester: {
                return "DetailsOverview";
            }
            case PveOverviewHarvester: {
                return "Overview";
            }
            case NotesHarvester: {
                return "Personal Notes";
            }
            case PlayersKillsDeathsHarvester: {
                return "Vs Players";
            }
            case PlayersKillsDeathsOverviewHarvester: {
                return "PvP Overview";
            }
            case RevivesHarvester: {
                return "Revives";
            }
            case StartPageHarvester: {
                return "Start Page";
            }
            case DestructionHarvester: {
                return "Destruction";
            }
            case DestructionDetaisHarvester: {
                return "DestructionDetails";
            }
            case CreationHarvester: {
                return "Crafting";
            }
            case CreationOverviewHarvester: {
                return "CraftingOverView";
            }
            case CreationDetailsHarvester: {
                return "CraftingDetails";
            }
            case EnchantedHarvester: {
                return "Enchanting";
            }
            case TradeRoutesHarvester: {
                return "Trade Routes";
            }
            case HighScorePlayerCategoriesHarvester: {
                return "Player";
            }
            case HighscoreCommon: {
                return "HighscoreList";
            }
            case HighScoreMonsterHarvester: {
                return "Monsters";
            }
            case HighScoreShipsHarvester: {
                return "Ships";
            }
            case HighScoreWarhulksHarvester: {
                return "Warhulks";
            }
            case HighScoreCannonsHarvester: {
                return "Cannons";
            }
            case HighScoreCityElementsHarvester: {
                return "City Elements";
            }
            case HighScoreCraftingHarvester: {
                return "Crafting";
            }
            case HighScoreEnchantedHarvester: {
                return "Enchanting";
            }
            case HighScoreFactionCategoriesHarvester: {
                return "Faction";
            }
            case HighscoreFactionCommon: {
                return "HighscoreFactionList";
            }
            case HighScoreFactionHumanHarvester: {
                return "Human Dwarf Mirdain";
            }
            case HighScoreFactionOrkHarvester: {
                return "Mahirim Ork";
            }
            case HighScoreFactionAlfarHarvester: {
                return "Alfar";
            }
            case HighscoreControlPoints: {
                return "Control Points";
            }
            case GetAllPlayersInGame: {
                return "GetAllPlayers";
            }
            case MeditationParent: {
                return "Meditation";
            }
            case MeditationHarvester: {
                return "Meditation";
            }
            case MeditationActionHandler: {
                return "MeditationActionHandler";
            }
        }
        return "Unknown";
    }

    static {
        Values = (SFWebGateJournalRequest[])SFWebGateJournalRequest.class.getEnumConstants();
        hxq = null;
    }
}

