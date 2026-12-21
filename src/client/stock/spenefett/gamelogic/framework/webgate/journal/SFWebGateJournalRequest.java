// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.webgate.journal;

import java.util.ArrayList;
import java.util.List;

public final class SFWebGateJournalRequest
extends Enum {
    public static final /* enum */ SFWebGateJournalRequest Root = new SFWebGateJournalRequest("Root", 0);
    public static final /* enum */ SFWebGateJournalRequest StartPageHarvester = new SFWebGateJournalRequest("StartPageHarvester", 1);
    public static final /* enum */ SFWebGateJournalRequest MenuHarvester = new SFWebGateJournalRequest("MenuHarvester", 2);
    public static final /* enum */ SFWebGateJournalRequest QuestsParent = new SFWebGateJournalRequest("QuestsParent", 3);
    public static final /* enum */ SFWebGateJournalRequest AchievementActionHandler = new SFWebGateJournalRequest("AchievementActionHandler", 4);
    public static final /* enum */ SFWebGateJournalRequest AchievementsHarvester = new SFWebGateJournalRequest("AchievementsHarvester", 5);
    public static final /* enum */ SFWebGateJournalRequest HouseParent = new SFWebGateJournalRequest("HouseParent", 6);
    public static final /* enum */ SFWebGateJournalRequest HouseHarvester = new SFWebGateJournalRequest("HouseHarvester", 7);
    public static final /* enum */ SFWebGateJournalRequest HouseManagementAction = new SFWebGateJournalRequest("HouseManagementAction", 8);
    public static final /* enum */ SFWebGateJournalRequest MeditationParent = new SFWebGateJournalRequest("MeditationParent", 9);
    public static final /* enum */ SFWebGateJournalRequest MeditationHarvester = new SFWebGateJournalRequest("MeditationHarvester", 10);
    public static final /* enum */ SFWebGateJournalRequest MeditationActionHandler = new SFWebGateJournalRequest("MeditationActionHandler", 11);
    public static final /* enum */ SFWebGateJournalRequest NotesParent = new SFWebGateJournalRequest("NotesParent", 12);
    public static final /* enum */ SFWebGateJournalRequest NotesHarvester = new SFWebGateJournalRequest("NotesHarvester", 13);
    public static final /* enum */ SFWebGateJournalRequest NotesManagementAction = new SFWebGateJournalRequest("NotesManagementAction", 14);
    public static final /* enum */ SFWebGateJournalRequest FightsParent = new SFWebGateJournalRequest("FightsParent", 15);
    public static final /* enum */ SFWebGateJournalRequest PlayersKillsDeathsHarvester = new SFWebGateJournalRequest("PlayersKillsDeathsHarvester", 16);
    public static final /* enum */ SFWebGateJournalRequest PlayersKillsDeathsOverviewHarvester = new SFWebGateJournalRequest("PlayersKillsDeathsOverviewHarvester", 17);
    public static final /* enum */ SFWebGateJournalRequest GanksHarvester = new SFWebGateJournalRequest("GanksHarvester", 18);
    public static final /* enum */ SFWebGateJournalRequest RevivesHarvester = new SFWebGateJournalRequest("RevivesHarvester", 19);
    public static final /* enum */ SFWebGateJournalRequest PveParentHarvester = new SFWebGateJournalRequest("PveParentHarvester", 20);
    public static final /* enum */ SFWebGateJournalRequest PveDetailsHarvester = new SFWebGateJournalRequest("PveDetailsHarvester", 21);
    public static final /* enum */ SFWebGateJournalRequest PveDetailsRatioHarvester = new SFWebGateJournalRequest("PveDetailsRatioHarvester", 22);
    public static final /* enum */ SFWebGateJournalRequest PveOverviewHarvester = new SFWebGateJournalRequest("PveOverviewHarvester", 23);
    public static final /* enum */ SFWebGateJournalRequest FriendsParent = new SFWebGateJournalRequest("FriendsParent", 24);
    public static final /* enum */ SFWebGateJournalRequest FriendsRegisteredHarvester = new SFWebGateJournalRequest("FriendsRegisteredHarvester", 25);
    public static final /* enum */ SFWebGateJournalRequest FriendsRequestParent = new SFWebGateJournalRequest("FriendsRequestParent", 26);
    public static final /* enum */ SFWebGateJournalRequest FriendsRequestsHarvester = new SFWebGateJournalRequest("FriendsRequestsHarvester", 27);
    public static final /* enum */ SFWebGateJournalRequest FriendsMyRequestsHarvester = new SFWebGateJournalRequest("FriendsMyRequestsHarvester", 28);
    public static final /* enum */ SFWebGateJournalRequest IgnoredPlayersHarvester = new SFWebGateJournalRequest("IgnoredPlayersHarvester", 29);
    public static final /* enum */ SFWebGateJournalRequest FriendsRequestsActionManager = new SFWebGateJournalRequest("FriendsRequestsActionManager", 30);
    public static final /* enum */ SFWebGateJournalRequest FriendsRegisteredActionManager = new SFWebGateJournalRequest("FriendsRegisteredActionManager", 31);
    public static final /* enum */ SFWebGateJournalRequest PlayerStatisticsParent = new SFWebGateJournalRequest("PlayerStatisticsParent", 32);
    public static final /* enum */ SFWebGateJournalRequest DestructionHarvester = new SFWebGateJournalRequest("DestructionHarvester", 33);
    public static final /* enum */ SFWebGateJournalRequest DestructionDetaisHarvester = new SFWebGateJournalRequest("DestructionDetaisHarvester", 34);
    public static final /* enum */ SFWebGateJournalRequest CreationHarvester = new SFWebGateJournalRequest("CreationHarvester", 35);
    public static final /* enum */ SFWebGateJournalRequest CreationOverviewHarvester = new SFWebGateJournalRequest("CreationOverviewHarvester", 36);
    public static final /* enum */ SFWebGateJournalRequest CreationDetailsHarvester = new SFWebGateJournalRequest("CreationDetailsHarvester", 37);
    public static final /* enum */ SFWebGateJournalRequest EnchantedHarvester = new SFWebGateJournalRequest("EnchantedHarvester", 38);
    public static final /* enum */ SFWebGateJournalRequest TradeRoutesHarvester = new SFWebGateJournalRequest("TradeRoutesHarvester", 39);
    public static final /* enum */ SFWebGateJournalRequest GlobalStatisticsParent = new SFWebGateJournalRequest("GlobalStatisticsParent", 40);
    public static final /* enum */ SFWebGateJournalRequest HighScorePlayerCategoriesHarvester = new SFWebGateJournalRequest("HighScorePlayerCategoriesHarvester", 41);
    public static final /* enum */ SFWebGateJournalRequest HighscoreCommon = new SFWebGateJournalRequest("HighscoreCommon", 42);
    public static final /* enum */ SFWebGateJournalRequest HighScoreMonsterHarvester = new SFWebGateJournalRequest("HighScoreMonsterHarvester", 43);
    public static final /* enum */ SFWebGateJournalRequest HighScoreShipsHarvester = new SFWebGateJournalRequest("HighScoreShipsHarvester", 44);
    public static final /* enum */ SFWebGateJournalRequest HighScoreWarhulksHarvester = new SFWebGateJournalRequest("HighScoreWarhulksHarvester", 45);
    public static final /* enum */ SFWebGateJournalRequest HighScoreCannonsHarvester = new SFWebGateJournalRequest("HighScoreCannonsHarvester", 46);
    public static final /* enum */ SFWebGateJournalRequest HighScoreCityElementsHarvester = new SFWebGateJournalRequest("HighScoreCityElementsHarvester", 47);
    public static final /* enum */ SFWebGateJournalRequest HighScoreCraftingHarvester = new SFWebGateJournalRequest("HighScoreCraftingHarvester", 48);
    public static final /* enum */ SFWebGateJournalRequest HighScoreEnchantedHarvester = new SFWebGateJournalRequest("HighScoreEnchantedHarvester", 49);
    public static final /* enum */ SFWebGateJournalRequest HighScoreFactionCategoriesHarvester = new SFWebGateJournalRequest("HighScoreFactionCategoriesHarvester", 50);
    public static final /* enum */ SFWebGateJournalRequest HighscoreFactionCommon = new SFWebGateJournalRequest("HighscoreFactionCommon", 51);
    public static final /* enum */ SFWebGateJournalRequest HighScoreFactionHumanHarvester = new SFWebGateJournalRequest("HighScoreFactionHumanHarvester", 52);
    public static final /* enum */ SFWebGateJournalRequest HighScoreFactionOrkHarvester = new SFWebGateJournalRequest("HighScoreFactionOrkHarvester", 53);
    public static final /* enum */ SFWebGateJournalRequest HighScoreFactionAlfarHarvester = new SFWebGateJournalRequest("HighScoreFactionAlfarHarvester", 54);
    public static final /* enum */ SFWebGateJournalRequest HighscoreControlPoints = new SFWebGateJournalRequest("HighscoreControlPoints", 55);
    public static final /* enum */ SFWebGateJournalRequest GetAllPlayersInGame = new SFWebGateJournalRequest("GetAllPlayersInGame", 56);
    public static final SFWebGateJournalRequest[] Values;
    private static ehl[] acdq;
    private static final /* synthetic */ SFWebGateJournalRequest[] acdr;

    public static SFWebGateJournalRequest[] values() {
        return (SFWebGateJournalRequest[])acdr.clone();
    }

    public static SFWebGateJournalRequest valueOf(String string) {
        return Enum.valueOf(SFWebGateJournalRequest.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWebGateJournalRequest() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFWebGateJournalRequest.getValueCount();
    }

    public static final SFWebGateJournalRequest getValueByOrdinal(int n) {
        if (n < 0 || n >= SFWebGateJournalRequest.getValueCount()) {
            return null;
        }
        return Values[n];
    }

    private static void klu() {
        int n;
        acdq = new ehl[SFWebGateJournalRequest.values().length];
        for (n = 0; n < SFWebGateJournalRequest.values().length; ++n) {
            SFWebGateJournalRequest.acdq[n] = new ehl();
        }
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.GlobalStatisticsParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScorePlayerCategoriesHarvester.ordinal()].acds = GlobalStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreMonsterHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreShipsHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreWarhulksHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreCannonsHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreCityElementsHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreCraftingHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreEnchantedHarvester.ordinal()].acds = HighScorePlayerCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreFactionCategoriesHarvester.ordinal()].acds = GlobalStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreFactionHumanHarvester.ordinal()].acds = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreFactionOrkHarvester.ordinal()].acds = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighScoreFactionAlfarHarvester.ordinal()].acds = HighScoreFactionCategoriesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HighscoreControlPoints.ordinal()].acds = GlobalStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.NotesParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.NotesHarvester.ordinal()].acds = NotesParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.NotesManagementAction.ordinal()].acds = NotesHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FightsParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PlayersKillsDeathsHarvester.ordinal()].acds = FightsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PlayersKillsDeathsOverviewHarvester.ordinal()].acds = PlayersKillsDeathsHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PveParentHarvester.ordinal()].acds = FightsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PveOverviewHarvester.ordinal()].acds = PveParentHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PveDetailsHarvester.ordinal()].acds = PveParentHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PveDetailsRatioHarvester.ordinal()].acds = PveDetailsHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.RevivesHarvester.ordinal()].acds = FightsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.GanksHarvester.ordinal()].acds = FightsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.QuestsParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.AchievementsHarvester.ordinal()].acds = QuestsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.AchievementActionHandler.ordinal()].acds = AchievementsHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.MeditationParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.MeditationHarvester.ordinal()].acds = MeditationParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.MeditationActionHandler.ordinal()].acds = MeditationHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HouseParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HouseHarvester.ordinal()].acds = HouseParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.HouseManagementAction.ordinal()].acds = HouseHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.PlayerStatisticsParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.DestructionHarvester.ordinal()].acds = PlayerStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.DestructionDetaisHarvester.ordinal()].acds = DestructionHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.CreationHarvester.ordinal()].acds = PlayerStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.CreationOverviewHarvester.ordinal()].acds = CreationHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.CreationDetailsHarvester.ordinal()].acds = CreationOverviewHarvester;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.EnchantedHarvester.ordinal()].acds = PlayerStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.TradeRoutesHarvester.ordinal()].acds = PlayerStatisticsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FriendsParent.ordinal()].acds = Root;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FriendsRegisteredHarvester.ordinal()].acds = FriendsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.IgnoredPlayersHarvester.ordinal()].acds = FriendsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FriendsRequestParent.ordinal()].acds = FriendsParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FriendsRequestsHarvester.ordinal()].acds = FriendsRequestParent;
        SFWebGateJournalRequest.acdq[SFWebGateJournalRequest.FriendsMyRequestsHarvester.ordinal()].acds = FriendsRequestParent;
        for (n = 0; n < SFWebGateJournalRequest.values().length; ++n) {
            ehl ehl2 = acdq[n];
            if (ehl2.acds == null) continue;
            if (SFWebGateJournalRequest.acdq[ehl2.acds.ordinal()].abnr == null) {
                SFWebGateJournalRequest.acdq[ehl2.acds.ordinal()].abnr = new ArrayList();
            }
            SFWebGateJournalRequest.acdq[ehl2.acds.ordinal()].abnr.add(SFWebGateJournalRequest.values()[n]);
        }
    }

    public List getChildren() {
        if (acdq == null) {
            SFWebGateJournalRequest.klu();
        }
        ehl ehl2 = acdq[this.ordinal()];
        if (ehl2.abnr == null) {
            return null;
        }
        ArrayList<SFWebGateJournalRequest> arrayList = new ArrayList<SFWebGateJournalRequest>();
        for (int i = 0; i < ehl2.abnr.size(); ++i) {
            arrayList.add((SFWebGateJournalRequest)((Object)ehl2.abnr.get(i)));
        }
        return arrayList;
    }

    public static SFWebGateJournalRequest getRequestByType(int n) {
        if (SFWebGateJournalRequest.values().length > n && n >= 0) {
            return SFWebGateJournalRequest.values()[n];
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
        switch (this.ordinal()) {
            case 24: {
                return "Social";
            }
            case 3: {
                return "Quests";
            }
            case 15: {
                return "PvP And PvE";
            }
            case 40: {
                return "Highscore";
            }
            case 32: {
                return "Personal Stats";
            }
            case 12: {
                return "Notes";
            }
            case 4: {
                return "AchievementActionHandler";
            }
            case 5: {
                return "Achievements";
            }
            case 6: {
                return "Housing";
            }
            case 7: {
                return "PlayerHouse";
            }
            case 8: {
                return "HouseManagement";
            }
            case 30: {
                return "FriendsRequestsActionManager";
            }
            case 31: {
                return "FriendsRegisteredActionManager";
            }
            case 25: {
                return "Friends";
            }
            case 26: {
                return "RequestsTabs";
            }
            case 27: {
                return "Requests";
            }
            case 28: {
                return "MyRequests";
            }
            case 29: {
                return "Ignored";
            }
            case 18: {
                return "Ganks";
            }
            case 2: {
                return "Menu";
            }
            case 20: {
                return "Vs Monsters";
            }
            case 21: {
                return "Details";
            }
            case 22: {
                return "DetailsOverview";
            }
            case 23: {
                return "PvEOverview";
            }
            case 13: {
                return "Personal Notes";
            }
            case 16: {
                return "Vs Players";
            }
            case 17: {
                return "PvP Overview";
            }
            case 19: {
                return "Revives";
            }
            case 1: {
                return "Start Page";
            }
            case 33: {
                return "Destruction";
            }
            case 34: {
                return "DestructionDetails";
            }
            case 35: {
                return "Crafting";
            }
            case 36: 
            case 37: {
                return "CraftingDetails";
            }
            case 38: {
                return "Enchanting";
            }
            case 39: {
                return "Trade Route";
            }
            case 41: {
                return "Player";
            }
            case 42: {
                return "HighscoreList";
            }
            case 43: {
                return "Monsters";
            }
            case 44: {
                return "Ships";
            }
            case 45: {
                return "Warhulks";
            }
            case 46: {
                return "Cannons";
            }
            case 47: {
                return "City Elements";
            }
            case 48: {
                return "Crafting";
            }
            case 49: {
                return "Enchanting";
            }
            case 50: {
                return "Faction";
            }
            case 51: {
                return "HighscoreFactionList";
            }
            case 52: {
                return "Human Dwarf Mirdain";
            }
            case 53: {
                return "Mahirim Ork";
            }
            case 54: {
                return "Alfar";
            }
            case 55: {
                return "HighscoreControlPoints";
            }
            case 56: {
                return "GetAllPlayers";
            }
            case 9: {
                return "Meditation";
            }
            case 10: {
                return "Meditation";
            }
            case 11: {
                return "MeditationActionHandler";
            }
        }
        return "Unknown";
    }

    public String getDisplayName() {
        switch (this.ordinal()) {
            case 24: {
                return "Social";
            }
            case 3: {
                return "Quests";
            }
            case 15: {
                return "PvP And PvE";
            }
            case 40: {
                return "Highscore";
            }
            case 32: {
                return "Personal Stats";
            }
            case 12: {
                return "Notes";
            }
            case 4: {
                return "AchievementActionHandler";
            }
            case 5: {
                return "Achievements";
            }
            case 6: {
                return "Housing";
            }
            case 7: {
                return "House";
            }
            case 8: {
                return "HouseManagement";
            }
            case 30: {
                return "FriendsRequestsActionManager";
            }
            case 31: {
                return "FriendsRegisteredActionManager";
            }
            case 25: {
                return "Friends";
            }
            case 26: {
                return "Requests";
            }
            case 27: {
                return "Received";
            }
            case 28: {
                return "Sent";
            }
            case 29: {
                return "Ignored";
            }
            case 18: {
                return "Ganks";
            }
            case 2: {
                return "Menu";
            }
            case 20: {
                return "Vs Monsters";
            }
            case 21: {
                return "Details";
            }
            case 22: {
                return "DetailsOverview";
            }
            case 23: {
                return "Overview";
            }
            case 13: {
                return "Personal Notes";
            }
            case 16: {
                return "Vs Players";
            }
            case 17: {
                return "PvP Overview";
            }
            case 19: {
                return "Revives";
            }
            case 1: {
                return "Start Page";
            }
            case 33: {
                return "Destruction";
            }
            case 34: {
                return "DestructionDetails";
            }
            case 35: {
                return "Crafting";
            }
            case 36: {
                return "CraftingOverView";
            }
            case 37: {
                return "CraftingDetails";
            }
            case 38: {
                return "Enchanting";
            }
            case 39: {
                return "Trade Routes";
            }
            case 41: {
                return "Player";
            }
            case 42: {
                return "HighscoreList";
            }
            case 43: {
                return "Monsters";
            }
            case 44: {
                return "Ships";
            }
            case 45: {
                return "Warhulks";
            }
            case 46: {
                return "Cannons";
            }
            case 47: {
                return "City Elements";
            }
            case 48: {
                return "Crafting";
            }
            case 49: {
                return "Enchanting";
            }
            case 50: {
                return "Faction";
            }
            case 51: {
                return "HighscoreFactionList";
            }
            case 52: {
                return "Human Dwarf Mirdain";
            }
            case 53: {
                return "Mahirim Ork";
            }
            case 54: {
                return "Alfar";
            }
            case 55: {
                return "Control Points";
            }
            case 56: {
                return "GetAllPlayers";
            }
            case 9: {
                return "Meditation";
            }
            case 10: {
                return "Meditation";
            }
            case 11: {
                return "MeditationActionHandler";
            }
        }
        return "Unknown";
    }

    private static /* synthetic */ SFWebGateJournalRequest[] kns() {
        return new SFWebGateJournalRequest[]{Root, StartPageHarvester, MenuHarvester, QuestsParent, AchievementActionHandler, AchievementsHarvester, HouseParent, HouseHarvester, HouseManagementAction, MeditationParent, MeditationHarvester, MeditationActionHandler, NotesParent, NotesHarvester, NotesManagementAction, FightsParent, PlayersKillsDeathsHarvester, PlayersKillsDeathsOverviewHarvester, GanksHarvester, RevivesHarvester, PveParentHarvester, PveDetailsHarvester, PveDetailsRatioHarvester, PveOverviewHarvester, FriendsParent, FriendsRegisteredHarvester, FriendsRequestParent, FriendsRequestsHarvester, FriendsMyRequestsHarvester, IgnoredPlayersHarvester, FriendsRequestsActionManager, FriendsRegisteredActionManager, PlayerStatisticsParent, DestructionHarvester, DestructionDetaisHarvester, CreationHarvester, CreationOverviewHarvester, CreationDetailsHarvester, EnchantedHarvester, TradeRoutesHarvester, GlobalStatisticsParent, HighScorePlayerCategoriesHarvester, HighscoreCommon, HighScoreMonsterHarvester, HighScoreShipsHarvester, HighScoreWarhulksHarvester, HighScoreCannonsHarvester, HighScoreCityElementsHarvester, HighScoreCraftingHarvester, HighScoreEnchantedHarvester, HighScoreFactionCategoriesHarvester, HighscoreFactionCommon, HighScoreFactionHumanHarvester, HighScoreFactionOrkHarvester, HighScoreFactionAlfarHarvester, HighscoreControlPoints, GetAllPlayersInGame};
    }

    static {
        acdr = SFWebGateJournalRequest.kns();
        Values = (SFWebGateJournalRequest[])SFWebGateJournalRequest.class.getEnumConstants();
        acdq = null;
    }
}

