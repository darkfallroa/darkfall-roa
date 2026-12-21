// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.webgate;

import dfhost.webgate.ClanWebHost;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public final class ClanHtml {
    static final String[] REQ = new String[]{"Root", "StartPageHarvester", "BannerHarvester", "MenuHarvester", "PoliticalMapStartPage", "PoliticalMapHarvester", "PoliticalMapCitiesHarvester", "PoliticalMapCitiesRelationsHarvester", "Administrators", "BankPolicyHarvester", "ClanVaultHarvester", "ClanManagementHarvester", "BannedPlayersHarvester", "Members", "MemberManagementAction", "RanksHarvester", "RankManagementAction", "RecruitsHarvester", "ApplicationsToClanManagementAction", "MottoHarvester", "UpdateMottoAction", "PoliticsHarvester", "GetClansForPoliticsHarvester", "ClanPoliticsActionHandler", "ConfigurationHarvester", "ConfigurationManagementAction", "CitiesHarvester", "CityPopulationHarvester", "CityBindStoneManagementAction", "Information", "CharterHarvester", "UpdateCharterAction", "DiplomacyHarvester", "KillOnSightHarvester", "GetAllPlayersInGame", "KillOnSightManagementAction", "GuardPolicyHarvester", "OverviewHarvester", "HoldingsHarvester", "HoldingsCityPopulationHarvester", "HoldingsCityBuildingsHarvester", "HoldingsMembersForMayorHarvester", "HoldingsCityMayorManagementAction", "FortressesHarvester", "FortresHistoryHarvester", "ControlPoints", "RostersHarvester", "RostersRosterHarvester", "RostersRosterFightingHarvester", "RostersRosterSupportHarvester", "RostersRosterGankingHarvester", "RostersRosterFightingMemberStatsHarvester", "RostersRosterGankingMemberStatsHarvester", "RostersRosterSupportMemberStatsHarvester", "NewsReelHarvester", "RecruitmentHarvester", "ApplyToClanAction", "Personal", "BrowseClansHarvester", "CreateClanStartHarvester", "CreateClanAction", "OptionsHarvester", "LeaveAction", "Boards", "PrivateBoard", "PublicBoard", "OfficerBoard", "Statistics", "ClanEmpireHarvester", "ClanEmpireChallengesHarvester", "ClanEmpireChallengesDetailsHarvester", "ClanEmpireChallengesDetailsDefenceHarvester", "ClanEmpireChallengesDetailsCitiesHarvester", "ClanEmpireChallengesCitiesHarvester", "ClanEmpireStructuresHarvester", "ClanEmpireStructuresDetailsHarvester", "ClanVaultStatisticsHarvester", "ClanVaultStatisticsOverviewHarvester", "ClanVaultStatisticsResourceOverviewHarvester", "ClanVaultStatisticsPlayerResourceOverviewHarvester", "ClanVaultItemsHarvester"};
    static final String[] JREQ = new String[]{"Root", "StartPageHarvester", "MenuHarvester", "QuestsParent", "ActiveQuestDetailedTextHarvester", "CancelActiveQuestAction", "QuestsDiaryHarvester", "QuestsDiaryDetailsHarvester", "AchievementActionHandler", "AchievementsHarvester", "HouseParent", "HouseHarvester", "HouseManagementAction", "MeditationParent", "MeditationHarvester", "MeditationActionHandler", "NotesParent", "NotesHarvester", "NotesManagementAction", "FightsParent", "PlayersKillsDeathsHarvester", "PlayersKillsDeathsOverviewHarvester", "GanksHarvester", "RevivesHarvester", "PveParentHarvester", "PveDetailsHarvester", "PveDetailsRatioHarvester", "PveOverviewHarvester", "FriendsParent", "FriendsRegisteredHarvester", "FriendsRequestParent", "FriendsRequestsHarvester", "FriendsMyRequestsHarvester", "IgnoredPlayersHarvester", "FriendsRequestsActionManager", "FriendsRegisteredActionManager", "PlayerStatisticsParent", "DestructionHarvester", "DestructionDetaisHarvester", "CreationHarvester", "CreationOverviewHarvester", "CreationDetailsHarvester", "EnchantedHarvester", "TradeRoutesHarvester", "GlobalStatisticsParent", "HighScorePlayerCategoriesHarvester", "HighscoreCommon", "HighScoreMonsterHarvester", "HighScoreShipsHarvester", "HighScoreWarhulksHarvester", "HighScoreCannonsHarvester", "HighScoreCityElementsHarvester", "HighScoreCraftingHarvester", "HighScoreEnchantedHarvester", "HighScoreFactionCategoriesHarvester", "HighscoreFactionCommon", "HighScoreFactionHumanHarvester", "HighScoreFactionOrkHarvester", "HighScoreFactionAlfarHarvester", "HighscoreControlPoints", "GetAllPlayersInGame"};
    static final String CLAN = "QETUO";
    static final String JOURNAL = "WRYIP";
    static final Group[] JOURNAL_GROUPS = new Group[]{new Group("Home", new Nav[]{ClanHtml.n("Start", 1, new String[0]), ClanHtml.n("Menu", 2, new String[0])}, new int[0]), new Group("Quests", new Nav[]{ClanHtml.n("Active quests", 6, "QuestFilter", "0"), ClanHtml.n("Quest diary", 6, "QuestFilter", "1"), ClanHtml.n("Achievements", 9, new String[0])}, 3, 4, 5, 7, 8), new Group("Character", new Nav[]{ClanHtml.n("House", 11, new String[0]), ClanHtml.n("Meditation", 14, new String[0]), ClanHtml.n("Notes", 17, new String[0])}, 10, 12, 13, 15, 16, 18), new Group("Combat", new Nav[]{ClanHtml.n("Kills/deaths", 20, new String[0]), ClanHtml.n("Ganks", 22, new String[0]), ClanHtml.n("Revives", 23, new String[0]), ClanHtml.n("PvE", 24, new String[0]), ClanHtml.n("Destruction", 37, new String[0])}, 19, 21, 25, 26, 27, 38), new Group("Social", new Nav[]{ClanHtml.n("Friends", 29, new String[0]), ClanHtml.n("Friend requests", 31, new String[0]), ClanHtml.n("My requests", 32, new String[0]), ClanHtml.n("Ignored", 33, new String[0]), ClanHtml.n("Players in game", 60, new String[0])}, 28, 30, 34, 35), new Group("World", new Nav[]{ClanHtml.n("Creation", 39, new String[0]), ClanHtml.n("Enchanted", 42, new String[0]), ClanHtml.n("Trade routes", 43, new String[0]), ClanHtml.n("Control points", 59, new String[0])}, 40, 41), new Group("Rankings", new Nav[]{ClanHtml.n("Highscores", 45, new String[0]), ClanHtml.n("Faction highscores", 54, new String[0])}, 36, 44, 46, 47, 48, 49, 50, 51, 52, 53, 55, 56, 57, 58)};
    static final Group CLAN_HOME = new Group("Home", new Nav[]{ClanHtml.n("Start", 1, new String[0]), ClanHtml.n("Browse clans", 58, new String[0]), ClanHtml.n("Create clan", 59, new String[0]), ClanHtml.n("Political map", 4, new String[0])}, 2, 3, 5, 6, 7, 56, 60);
    static final Group[] CLAN_GROUPS = new Group[]{new Group("Clan", new Nav[]{ClanHtml.n("Overview", 37, new String[0]), ClanHtml.n("Members", 13, new String[0]), ClanHtml.n("Ranks", 15, new String[0]), ClanHtml.n("Recruits", 17, new String[0]), ClanHtml.n("Rosters", 46, new String[0]), ClanHtml.n("News", 54, new String[0])}, 14, 16, 18, 29, 47, 48, 49, 50, 51, 52, 53), new Group("Profile", new Nav[]{ClanHtml.n("Charter", 30, new String[0]), ClanHtml.n("Motto", 19, new String[0]), ClanHtml.n("Recruitment", 55, new String[0]), ClanHtml.n("Configuration", 24, new String[0]), ClanHtml.n("Options", 61, new String[0])}, 20, 25, 31, 62), new Group("Politics", new Nav[]{ClanHtml.n("Politics", 21, new String[0]), ClanHtml.n("Diplomacy", 32, new String[0]), ClanHtml.n("Kill on sight", 33, new String[0]), ClanHtml.n("Banned", 12, new String[0])}, 22, 23, 34, 35), new Group("Territory", new Nav[]{ClanHtml.n("Holdings", 38, new String[0]), ClanHtml.n("Cities", 26, new String[0]), ClanHtml.n("City building", 901, new String[0]), ClanHtml.n("Guard policy", 36, new String[0])}, 27, 28, 39, 40, 41, 42, 43, 44, 45, 68, 69, 70, 71, 72, 73, 74), new Group("Treasury", new Nav[]{ClanHtml.n("Vault", 10, new String[0]), ClanHtml.n("Vault items", 80, new String[0]), ClanHtml.n("Vault stats", 76, new String[0]), ClanHtml.n("Bank policy", 9, new String[0])}, 77, 78, 79)};
    static final Map<String, String[]> EMPTY = new HashMap<String, String[]>();
    static final String[] POLITICS;
    static final String[] BANK;
    static final String[] RANKS;
    static final String[] RACES;
    static final Set<String> SKIP;
    static final Map<String, String> LABELS;
    static final Map<String, Integer> PARENT;
    static final String CSS_VERSION;

    private ClanHtml() {
    }

    static Nav n(String string, int n, String ... stringArray) {
        return new Nav(string, n, stringArray);
    }

    static void empty(String string, int n, String string2, String string3) {
        EMPTY.put(string + n, new String[]{string2, string3});
    }

    static boolean isJournal(Map<String, String> map2) {
        return JOURNAL.equals(map2.get("RequestOwner"));
    }

    static String owner(Map<String, String> map2) {
        String string = map2.get("RequestOwner");
        return string == null || string.length() == 0 ? CLAN : string;
    }

    static String reqName(int n) {
        return n >= 0 && n < REQ.length ? REQ[n] : "Request" + n;
    }

    static String reqName(Map<String, String> map2, int n) {
        if (ClanHtml.isJournal(map2)) {
            return n >= 0 && n < JREQ.length ? JREQ[n] : "Request" + n;
        }
        return ClanHtml.reqName(n);
    }

    public static String describe(Map<String, String> map2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            if (entry.getKey().equals("CharacterKey")) continue;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : " ").append(entry.getKey()).append('=').append(entry.getValue().length() > 40 ? entry.getValue().substring(0, 40) + ".." : entry.getValue());
        }
        return stringBuilder.toString();
    }

    public static String noKeyPage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ClanHtml.head("Darkfall Infinite", null)).append(ClanHtml.header("WEB GATE"));
        stringBuilder.append("<div id='main'><div class='hero'><img src='/static/wordmark_512.png' width='256' height='64' alt='Darkfall Infinite'/></div>");
        stringBuilder.append(ClanHtml.card("Clans and journal", "<p>This page needs the session key the game client adds to the address (<code>?CharacterKey=...&amp;RequestOwner=QETUO</code> for the Clans window, <code>WRYIP</code> for the Journal).</p><p>Open it from the <b>Clans</b> or <b>Journal</b> button of the in-game menu bar.</p><p class='hint'>Sent here from the client? The key was lost: log out and in again (the key is made at login) and re-open the window.</p>", null));
        stringBuilder.append("</div>").append(ClanHtml.foot());
        return stringBuilder.toString();
    }

    public static String errorPage(String string, Map<String, String> map2) {
        boolean bl = ClanHtml.isJournal(map2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ClanHtml.head((bl ? "Journal" : "Clans") + " - error", null)).append(ClanHtml.header(bl ? "JOURNAL" : "CLANS"));
        stringBuilder.append(ClanHtml.nav(map2, map2.get("ClanID"), -1));
        stringBuilder.append("<div id='main'>").append(ClanHtml.pageHead(bl ? "Journal" : "Clans", "Something went wrong"));
        stringBuilder.append(ClanHtml.banner("err", string));
        stringBuilder.append("<p>").append(ClanHtml.a(map2, 1, null, "Back to the start page", "btn", new String[0])).append("</p></div>").append(ClanHtml.foot());
        return stringBuilder.toString();
    }

    public static String render(String string, Map<String, String> map2, boolean bl) {
        String string2;
        boolean bl2;
        Object object2;
        Document document = ClanWebHost.parse(string);
        int n = ClanHtml.intOf(map2.get("WebGateRequest"), 1);
        boolean bl3 = ClanHtml.isJournal(map2);
        String string22 = (bl3 ? "Journal - " : "Clans - ") + ClanHtml.reqName(map2, n);
        if (document == null) {
            return ClanHtml.head(string22, null) + ClanHtml.header(bl3 ? "JOURNAL" : "CLANS") + ClanHtml.nav(map2, map2.get("ClanID"), n) + "<div id='main'>" + ClanHtml.banner("err", "The clan server answered with something that is not XML.") + "<pre class='raw'>" + ClanHtml.h(string) + "</pre></div>" + ClanHtml.foot();
        }
        Element element = document.getDocumentElement();
        String string3 = ClanHtml.textOfChild(element, "ClanID");
        if (string3 == null) {
            string3 = map2.get("ClanID");
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>(map2);
        if (string3 != null) {
            linkedHashMap.put("ClanID", string3);
        }
        R r = new R(linkedHashMap, string3, n);
        Element element2 = ClanHtml.objectData(element);
        ClanHtml.readTemplates(element, r);
        StringBuilder stringBuilder = new StringBuilder(16384);
        stringBuilder.append(ClanHtml.head(string22, null)).append(ClanHtml.header(bl3 ? "JOURNAL" : "CLANS")).append(ClanHtml.nav(linkedHashMap, string3, n));
        stringBuilder.append("<div id='main'>");
        String string4 = ClanHtml.objectName(element);
        stringBuilder.append(ClanHtml.pageHead(ClanHtml.crumb(linkedHashMap, n), ClanHtml.pageTitle(linkedHashMap, n, string4)));
        Element element3 = ClanHtml.child(ClanHtml.child(element, "ResultNode"), "Result");
        if (element3 != null) {
            object2 = ClanHtml.textOfChild(element3, "Message");
            if (object2 != null && ((String)object2).trim().length() > 0) {
                stringBuilder.append(ClanHtml.banner(ClanHtml.tone((String)object2), (String)object2));
            }
            if (ClanHtml.textOfChild(element, "ReloadPage") != null) {
                stringBuilder.append("<p>").append(ClanHtml.a(linkedHashMap, 1, string3, "Continue to the start page", "btn", new String[0])).append("</p>");
            }
            ++r.shown;
        }
        boolean bl4 = bl2 = (object2 = ClanHtml.child(element, "ObjectData")) != null && "true".equals(ClanHtml.textOfChild((Element)object2, "Logout")) && "EXTBRM".equals(ClanHtml.textOfChild(element, "RequestOwner"));
        if (bl2) {
            stringBuilder.append(ClanHtml.banner("warn", "The game does not know this session (yet). The key is registered when you log in; if the web gate was restarted after your login, or this is an old window, close the window and open it again from the menu bar - or log out and in."));
            ++r.shown;
        }
        if (!bl2 && n == 1 && bl3) {
            stringBuilder.append(ClanHtml.journalDashboard(linkedHashMap));
            ++r.shown;
        }
        if (!bl3 && ClanHtml.textOfChild(element, "GetOverview") != null) {
            stringBuilder.append(ClanHtml.clanDashboard(linkedHashMap, string3));
            ++r.shown;
        }
        ArrayList<Element> arrayList2 = new ArrayList<Element>();
        for (Element arrayList3 : ClanHtml.children(element, "Menu")) {
            arrayList2.addAll(ClanHtml.children(arrayList3, "MenuItem"));
        }
        if (element2 != null) {
            arrayList2.addAll(ClanHtml.children(element2, "MenuItem"));
            for (Element element4 : ClanHtml.children(element2, "Menu")) {
                arrayList2.addAll(ClanHtml.children(element4, "MenuItem"));
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator<Element> iterator2 = new StringBuilder("<div class='chips'>");
            for (Element element5 : arrayList2) {
                r.used.add(element5);
                Object object = ClanHtml.textOfChild(element5, "MenuItemID");
                String string5 = ClanHtml.textOfChild(element5, "MenuItemName");
                if (object == null || string5 == null) continue;
                ((StringBuilder)((Object)iterator2)).append(ClanHtml.a(linkedHashMap, ClanHtml.intOf((String)object, 1), string3, string5, "chip", new String[0])).append(' ');
            }
            stringBuilder.append(ClanHtml.card("Menu", ((StringBuilder)((Object)iterator2)).append("</div>").toString(), null));
            ++r.shown;
        }
        if (element2 != null) {
            stringBuilder.append(ClanHtml.filters(r, element2));
        }
        if (bl3) {
            ClanHtml.journalForms(stringBuilder, r, element, element2);
        } else {
            int n2 = stringBuilder.length();
            ClanHtml.forms(stringBuilder, r, element, element2);
            if (stringBuilder.length() > n2) {
                ++r.shown;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        ArrayList<Element> arrayList = new ArrayList<Element>();
        for (Object object : ClanHtml.children(element, null)) {
            if (ClanHtml.skip((Element)object) || object.getNodeName().equals("ObjectData")) continue;
            arrayList.add((Element)object);
        }
        if (element2 != null && !bl2) {
            for (Object object : ClanHtml.children(element2, null)) {
                if (ClanHtml.skip((Element)object)) continue;
                arrayList.add((Element)object);
            }
        }
        ClanHtml.sections(stringBuilder2, r, arrayList);
        stringBuilder.append((CharSequence)stringBuilder2);
        String string6 = string2 = element2 == null ? null : ClanHtml.textOfChild(ClanHtml.child(element2, "PostData"), "PostLoad");
        if (!(string2 == null || ClanHtml.intOf(string2, n) == n || bl3 && n == 6)) {
            stringBuilder.append("<p>").append(ClanHtml.a(linkedHashMap, ClanHtml.intOf(string2, n), string3, "Show details", "btn btn2", ClanHtml.keep(linkedHashMap))).append("</p>");
        }
        if (r.shown == 0 && !bl2) {
            stringBuilder.append(ClanHtml.emptyState(r));
        }
        if (bl) {
            stringBuilder.append(ClanHtml.card("Raw XML", "<pre class='raw'>" + ClanHtml.h(string) + "</pre>", null));
        }
        stringBuilder.append("</div>");
        stringBuilder.append("<div id='ft'>").append(ClanHtml.a(linkedHashMap, n, string3, "Reload", null, ClanHtml.keep(linkedHashMap))).append(" &middot; ").append("<a class='dev' href='").append(ClanHtml.href(linkedHashMap, n, string3, true, ClanHtml.keep(linkedHashMap))).append("'>Show XML</a>").append("<span class='fr'>").append(ClanHtml.h(ClanHtml.reqName(linkedHashMap, n))).append("</span></div>");
        return stringBuilder.append(ClanHtml.foot()).toString();
    }

    static String[] keep(Map<String, String> map2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : new String[]{"QuestFilter", "FightFilter", "GankReviveFilter", "TimeFilter", "OwnerFilter", "RefID", "ComplexName"}) {
            if (map2.get(string) == null) continue;
            arrayList.add(string);
            arrayList.add(map2.get(string));
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    static boolean skip(Element element) {
        String string = element.getNodeName();
        return SKIP.contains(string) || ClanHtml.isTemplate(string) || string.startsWith("Trigger") || string.startsWith("Grid") || string.endsWith("LiveFilter") || string.endsWith("LiveFilters");
    }

    static boolean isTemplate(String string) {
        if (string.length() < 4 || !string.startsWith("df")) {
            return false;
        }
        for (int i = 2; i < string.length(); ++i) {
            if (Character.isDigit(string.charAt(i))) continue;
            return false;
        }
        return true;
    }

    static Element objectData(Element element) {
        Element element2 = ClanHtml.child(element, "ObjectData");
        if (!(element2 == null || ClanHtml.child(element2, null) == null && "true".equals(ClanHtml.textOfChild(element2, "Logout")))) {
            return element2;
        }
        for (Element element3 : ClanHtml.children(element, null)) {
            Element element4;
            if (!ClanHtml.isTemplate(element3.getNodeName()) || (element4 = ClanHtml.findElement(element3, "ObjectData")) == null) continue;
            return element4;
        }
        return element2;
    }

    static Element findElement(Element element, String string) {
        for (Element element2 : ClanHtml.children(element, null)) {
            if (element2.getNodeName().equals(string)) {
                return element2;
            }
            Element element3 = ClanHtml.findElement(element2, string);
            if (element3 == null) continue;
            return element3;
        }
        return null;
    }

    static String objectName(Element element) {
        Element element2 = ClanHtml.child(element, "ObjectName");
        if (element2 == null) {
            return null;
        }
        Element element3 = ClanHtml.child(element2, "SFString");
        String string = element3 != null && element3.hasAttribute("Value") ? element3.getAttribute("Value") : element2.getTextContent();
        return string == null || string.trim().length() == 0 ? null : string.trim();
    }

    static void readTemplates(Element element, R r) {
        for (Element element2 : ClanHtml.children(element, null)) {
            if (!ClanHtml.isTemplate(element2.getNodeName())) continue;
            ClanHtml.scanGrids(element2, r);
        }
    }

    private static void scanGrids(Element element, R r) {
        Element element2 = ClanHtml.child(element, "df1053203872");
        Element element3 = ClanHtml.child(element, "df594802987");
        if (element2 != null && element3 != null) {
            String string = ClanHtml.cfgValue(element2, "xml_Row");
            if (r.prefixMsg == null) {
                r.prefixMsg = ClanHtml.cfgValue(element2, "prefixmsg");
            }
            if (string != null) {
                String[] stringArray = string.trim().split("\\s+");
                String string2 = stringArray[stringArray.length - 1];
                ArrayList<String[]> arrayList = new ArrayList<String[]>();
                for (Element element4 : ClanHtml.children(element3, "df989823560")) {
                    String string3 = ClanHtml.cfgValue(ClanHtml.child(element4, "df1053203872"), "display");
                    String string4 = null;
                    for (Element element5 : ClanHtml.children(ClanHtml.child(element4, "df152191768"), "df96558173")) {
                        if (!"displayContent".equals(element5.getAttribute("df3781504"))) continue;
                        string4 = element5.getTextContent().trim();
                    }
                    if (string3 == null || string4 == null) continue;
                    arrayList.add(new String[]{string3, string4, ClanHtml.cfgValue(ClanHtml.child(element4, "df1053203872"), "align")});
                }
                if (!arrayList.isEmpty() && !r.specs.containsKey(string2)) {
                    r.specs.put(string2, arrayList);
                }
            }
        }
        for (Element element6 : ClanHtml.children(element, null)) {
            if (!ClanHtml.isTemplate(element6.getNodeName())) continue;
            ClanHtml.scanGrids(element6, r);
        }
    }

    static String cfgValue(Element element, String string) {
        for (Element element2 : ClanHtml.children(element, "df948661592")) {
            if (!string.equals(element2.getAttribute("df3781504"))) continue;
            return element2.getTextContent().trim();
        }
        return null;
    }

    static String journalDashboard(Map<String, String> map2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<div class='welcome'><div class='wt'>Your journal</div><div class='ws'>Quests, fights, friends and rankings - everything Agon remembers about you.</div></div>");
        stringBuilder.append("<div class='tiles cf'>");
        for (int i = 1; i < JOURNAL_GROUPS.length; ++i) {
            Group group = JOURNAL_GROUPS[i];
            StringBuilder stringBuilder2 = new StringBuilder();
            for (Nav nav : group.items) {
                stringBuilder2.append(ClanHtml.a(map2, nav.req, null, nav.label, "chip", nav.kv)).append(' ');
            }
            stringBuilder.append(i % 2 == 1 ? "<div class='tile tl'>" : "<div class='tile'>").append(ClanHtml.card(group.name.equals("World") ? "World & economy" : group.name, stringBuilder2.toString(), null)).append("</div>");
        }
        return stringBuilder.append("</div>").toString();
    }

    static String clanDashboard(Map<String, String> map2, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        if (string == null) {
            stringBuilder.append("<div class='welcome'><div class='wt'>You are not in a clan</div><div class='ws'>Clans hold cities, run wars and share a vault. Join one, or found your own for 2,000 gold.</div><div class='wa'>").append(ClanHtml.a(map2, 58, null, "Browse clans", "btn", new String[0])).append(' ').append(ClanHtml.a(map2, 59, null, "Create a clan", "btn btn2", new String[0])).append("</div></div>");
            return stringBuilder.toString();
        }
        stringBuilder.append("<div class='tiles cf'>");
        int n = 0;
        for (Group group : CLAN_GROUPS) {
            StringBuilder stringBuilder2 = new StringBuilder();
            for (Nav nav : group.items) {
                stringBuilder2.append(ClanHtml.a(map2, nav.req, string, nav.label, "chip", nav.kv)).append(' ');
            }
            stringBuilder.append(n++ % 2 == 0 ? "<div class='tile tl'>" : "<div class='tile'>").append(ClanHtml.card(group.name, stringBuilder2.toString(), null)).append("</div>");
        }
        return stringBuilder.append("</div>").toString();
    }

    static String filters(R r, Element element) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        ClanHtml.collectFilters(element, arrayList, 0);
        if (arrayList.isEmpty()) {
            return "";
        }
        String string = ClanHtml.filterParam(r, element, (Element)arrayList.get(0));
        if (string == null) {
            return "";
        }
        String string2 = r.ctx.get(string);
        if (string2 == null) {
            string2 = ClanHtml.textOfChild(element, string);
        }
        StringBuilder stringBuilder = new StringBuilder("<div class='filters'>");
        for (Element element2 : arrayList) {
            String string3 = ClanHtml.textOfChild(element2, "Index");
            String string4 = ClanHtml.textOfChild(element2, "Name");
            if (string3 == null || string4 == null) continue;
            boolean bl = string2 != null ? string2.equals(string3) : "true".equals(ClanHtml.textOfChild(element2, "Selected"));
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>(r.ctx);
            linkedHashMap.remove(string);
            stringBuilder.append(ClanHtml.a(linkedHashMap, r.wr, r.clanId, ClanHtml.pretty(string4), bl ? "pill on" : "pill", ClanHtml.withKv(ClanHtml.keep(linkedHashMap), string, string3))).append(' ');
        }
        return stringBuilder.append("</div>").toString();
    }

    private static void collectFilters(Element element, List<Element> list, int n) {
        for (Element element2 : ClanHtml.children(element, null)) {
            String string = element2.getNodeName();
            if ((string.endsWith("LiveFilter") || string.equals("QuestFilter") || string.equals("MeditationFilter")) && ClanHtml.child(element2, "Index") != null && ClanHtml.child(element2, "Name") != null) {
                list.add(element2);
                continue;
            }
            if (n >= 2 || !string.endsWith("LiveFilters") && !string.endsWith("LiveFilter") && !string.endsWith("Filters")) continue;
            ClanHtml.collectFilters(element2, list, n + 1);
        }
    }

    static String filterParam(R r, Element element, Element element2) {
        String string = element2.getNodeName();
        if (string.equals("QuestFilter") || string.equals("MeditationFilter")) {
            return string;
        }
        if (r.journal) {
            if (r.wr == 20 || r.wr == 21 || r.wr == 25) {
                return "FightFilter";
            }
            if (r.wr == 22 || r.wr == 23) {
                return "GankReviveFilter";
            }
        }
        for (String string2 : new String[]{"FightFilter", "GankReviveFilter", "TimeFilter", "OwnerFilter"}) {
            if (ClanHtml.child(element, string2) == null) continue;
            return string2;
        }
        return null;
    }

    static String[] withKv(String[] stringArray, String string, String string2) {
        String[] stringArray2 = new String[stringArray.length + 2];
        System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
        stringArray2[stringArray.length] = string;
        stringArray2[stringArray.length + 1] = string2;
        return stringArray2;
    }

    private static void forms(StringBuilder stringBuilder, R r, Element element, Element element2) {
        Map<String, String> map2 = r.ctx;
        String string = r.clanId;
        switch (r.wr) {
            case 59: 
            case 60: {
                if (r.wr != 59 && string != null) break;
                stringBuilder.append(ClanHtml.card("Found a clan", ClanHtml.formOpen(map2, 60, null) + ClanHtml.field("Clan name", "<input class='in w100' name='ClanName' size='30' maxlength='30'/>") + "<input class='btn' type='submit' value='Create clan'/><div class='hint'>3-30 letters, up to 3 spaces. Costs 2,000 gold from your backpack; one clan per day.</div></form>", null));
                ++r.shown;
                break;
            }
            case 13: {
                List<Element> list = ClanHtml.children(ClanHtml.child(element, "Players"), "Player");
                if (list.isEmpty()) {
                    list = ClanHtml.allPlayers(element, element2);
                }
                if (list.isEmpty()) break;
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder2 = new StringBuilder(ClanHtml.tableOpen(new String[]{"Member", "Rank", "Race", "Alignment", "State", ""}, new boolean[6]));
                int n = 0;
                for (Element element3 : list) {
                    stringBuilder2.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(ClanHtml.textOfChild(element3, "FullName"))).append("</b><div class='sub'>").append(ClanHtml.h(ClanHtml.textOfChild(element3, "Gender"))).append("</div></td><td>").append(ClanHtml.tag(ClanHtml.textOfChild(element3, "RankName"))).append("</td><td>").append(ClanHtml.h(ClanHtml.textOfChild(element3, "Race"))).append("</td><td>").append(ClanHtml.h(ClanHtml.textOfChild(element3, "Alignment"))).append("</td><td class='nw'>").append(ClanHtml.state(ClanHtml.textOfChild(element3, "State"))).append("</td><td class='act'>");
                    for (Element element4 : ClanHtml.children(ClanHtml.child(element3, "MemberActions"), "MemberAction")) {
                        String string2 = ClanHtml.textOfChild(element4, "MemberActionName");
                        stringBuilder2.append(ClanHtml.formOpen(map2, 14, string)).append(ClanHtml.hidden("OperationType", ClanHtml.textOfChild(element4, "MemberActionIndex"))).append(ClanHtml.hidden("TargetsCharacterIDS", ClanHtml.textOfChild(element3, "CharacterID"))).append(ClanHtml.hidden("TargetsCharacterNameS", ClanHtml.textOfChild(element3, "FullName"))).append("<input class='").append(ClanHtml.btnClass(string2)).append(" btn-s' type='submit' value='").append(ClanHtml.h(string2)).append("'/></form> ");
                    }
                    stringBuilder2.append("</td></tr>");
                }
                stringBuilder.append(ClanHtml.card("Members", stringBuilder2.append("</table>").toString(), String.valueOf(list.size()), true));
                ++r.shown;
                break;
            }
            case 15: {
                Element element5;
                List<Element> list = ClanHtml.children(ClanHtml.child(element, "Players"), "Player");
                if (list.isEmpty()) {
                    list = ClanHtml.allPlayers(element, element2);
                }
                if ((element5 = ClanHtml.child(element, "RanksNode")) == null && element2 != null) {
                    element5 = ClanHtml.child(element2, "RanksNode");
                }
                List<Element> list2 = ClanHtml.children(element5, "Rank");
                if (element5 != null) {
                    r.used.add(element5);
                }
                if (list.isEmpty()) break;
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder3 = new StringBuilder(ClanHtml.tableOpen(new String[]{"Member", "Rank", "New rank"}, new boolean[3]));
                int n = 0;
                for (Element element6 : list) {
                    String string3 = ClanHtml.textOfChild(element6, "Rank");
                    stringBuilder3.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(ClanHtml.textOfChild(element6, "FullName"))).append("</b></td><td>").append(ClanHtml.tag(ClanHtml.textOfChild(element6, "RankName"))).append("</td><td class='act'>").append(ClanHtml.formOpen(map2, 16, string)).append(ClanHtml.hidden("TargetsCharacterIDS", ClanHtml.textOfChild(element6, "CharacterID"))).append(ClanHtml.hidden("TargetsCharacterNameS", ClanHtml.textOfChild(element6, "FullName"))).append(ClanHtml.hidden("TargetsCurrentRanks", string3)).append("<select class='in' name='TargetsNewRanks'>");
                    if (list2.isEmpty()) {
                        for (int i = 1; i < RANKS.length; ++i) {
                            stringBuilder3.append("<option value='").append(i).append("'").append(String.valueOf(i).equals(string3) ? " selected='selected'" : "").append(">").append(ClanHtml.pretty(RANKS[i])).append("</option>");
                        }
                    } else {
                        for (Element element7 : list2) {
                            String string4 = ClanHtml.textOfChild(element7, "RankIndex");
                            stringBuilder3.append("<option value='").append(ClanHtml.h(string4)).append("'").append(string4 != null && string4.equals(string3) ? " selected='selected'" : "").append(">").append(ClanHtml.h(ClanHtml.textOfChild(element7, "RankName"))).append("</option>");
                        }
                    }
                    stringBuilder3.append("</select> <input class='btn btn-s' type='submit' value='Set rank'/></form></td></tr>");
                }
                stringBuilder.append(ClanHtml.card("Ranks", stringBuilder3.append("</table>").toString(), String.valueOf(list.size()), true));
                ++r.shown;
                break;
            }
            case 17: {
                List<Element> list = ClanHtml.allPlayers(element, element2);
                if (list.isEmpty()) break;
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder4 = new StringBuilder(ClanHtml.tableOpen(new String[]{"Applicant", "Race", "Gender", ""}, new boolean[4]));
                int n = 0;
                for (Element element8 : list) {
                    String string5 = ClanHtml.textOfChild(element8, "FullName");
                    if (string5 == null) {
                        string5 = (ClanHtml.textOfChild(element8, "FirstName") + " " + ClanHtml.textOfChild(element8, "LastName")).trim();
                    }
                    stringBuilder4.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(string5)).append("</b></td><td>").append(ClanHtml.h(ClanHtml.textOfChild(element8, "Race"))).append("</td><td>").append(ClanHtml.h(ClanHtml.textOfChild(element8, "Gender"))).append("</td><td class='act'>");
                    int n2 = 5;
                    while (n2 > 0) {
                        stringBuilder4.append(ClanHtml.formOpen(map2, 18, string)).append(ClanHtml.hidden("TargetsCharacterIDS", ClanHtml.textOfChild(element8, "CharacterID"))).append(ClanHtml.hidden("TargetsCharacterNameS", string5)).append(ClanHtml.hidden("ApplicationState", String.valueOf(n2))).append("<input class='").append(n2 == 5 ? "btn" : "btn btn-d").append(" btn-s' type='submit' value='").append(n2 == 5 ? "Accept" : "Reject").append("'/></form> ");
                        n2 = n2 == 5 ? 7 : 0;
                    }
                    stringBuilder4.append("</td></tr>");
                }
                stringBuilder.append(ClanHtml.card("Applications", stringBuilder4.append("</table>").toString(), String.valueOf(list.size()), true));
                ++r.shown;
                break;
            }
            case 19: {
                stringBuilder.append(ClanHtml.card("Clan motto", ClanHtml.formOpen(map2, 20, string) + "<input class='in w100' name='Text' size='60' value='" + ClanHtml.h(ClanHtml.firstText(element, "Motto", "ClanMotto")) + "'/><div class='fa'><input class='btn' type='submit' value='Save motto'/></div></form>", null));
                ClanHtml.markUsedNamed(r, element2, "Motto", "ClanMotto");
                ++r.shown;
                break;
            }
            case 30: {
                stringBuilder.append(ClanHtml.card("Clan charter", ClanHtml.formOpen(map2, 31, string) + "<textarea class='in w100' name='Text' rows='12' cols='60'>" + ClanHtml.h(ClanHtml.firstText(element, "Charter", "CharterText")) + "</textarea><div class='fa'><input class='btn' type='submit' value='Save charter'/></div></form>", null));
                ClanHtml.markUsedNamed(r, element2, "Charter", "CharterText");
                ++r.shown;
                break;
            }
            case 24: {
                stringBuilder.append(ClanHtml.card("Configuration", ClanHtml.formOpen(map2, 25, string) + ClanHtml.field("Accept new members", "<select class='in' name='ConfigurationsAcceptMembers'><option value='true'>Yes</option><option value='false'>No</option></select>") + ClanHtml.field("Allowed races", "<input class='in' name='ConfigurationsRace' size='20' value='1:2:3:4:5:6'/><div class='hint'>Race ids joined by ':' - 1 Human, 2 Dwarf, 3 Mirdain, 4 Alfar, 5 Mahirim, 6 Ork</div>") + ClanHtml.field("Allowed alignments", "<input class='in' name='ConfigurationsAlignments' size='10' value='1:-1'/><div class='hint'>Joined by ':' - 1 good, -1 evil</div>") + "<input class='btn' type='submit' value='Save configuration'/></form>", null));
                ++r.shown;
                break;
            }
            case 58: {
                List<Element> list = ClanHtml.children(ClanHtml.child(element, "Clans"), "Clan");
                if (list.isEmpty() && element2 != null) {
                    list = ClanHtml.children(ClanHtml.child(element2, "Clans"), "Clan");
                }
                if (list.isEmpty()) break;
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder5 = new StringBuilder(ClanHtml.tableOpen(new String[]{"Clan", "Members", "Races", ""}, new boolean[]{false, true, false, false}));
                int n = 0;
                for (Element element9 : list) {
                    String string6 = ClanHtml.textOfChild(element9, "ClanID");
                    stringBuilder5.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.a(map2, 37, string6, ClanHtml.textOfChild(element9, "ClanName"), null, new String[0])).append("</b><div class='sub'>").append(ClanHtml.h(ClanHtml.textOfChild(element9, "FullName"))).append("</div></td><td class='num'>").append(ClanHtml.h(ClanHtml.textOfChild(element9, "MembersNumber"))).append("</td><td>").append(ClanHtml.h(ClanHtml.textOfChild(element9, "Races"))).append("</td><td class='act'>").append(ClanHtml.a(map2, 56, string6, "Apply", "btn btn-s", new String[0])).append("</td></tr>");
                }
                stringBuilder.append(ClanHtml.card("Clans", stringBuilder5.append("</table>").toString(), String.valueOf(list.size()), true));
                ++r.shown;
                break;
            }
            case 21: 
            case 22: {
                List<Element> list = ClanHtml.children(ClanHtml.child(element, "Clans"), "Clan");
                if (list.isEmpty()) {
                    list = ClanHtml.children(element2, "Clan");
                }
                if (list.isEmpty() && element2 != null) {
                    list = ClanHtml.children(ClanHtml.child(element2, "Clans"), "Clan");
                }
                StringBuilder stringBuilder6 = new StringBuilder("<p>").append(ClanHtml.a(map2, 22, string, "List clans to set a relation", "btn btn2", new String[0])).append("</p>");
                if (!list.isEmpty()) {
                    ClanHtml.markUsed(r, list);
                    stringBuilder6.append(ClanHtml.tableOpen(new String[]{"Clan", "Relation"}, new boolean[2]));
                    int n = 0;
                    for (Element element10 : list) {
                        String string7 = ClanHtml.textOfChild(element10, "ClanID");
                        String string8 = ClanHtml.textOfChild(element10, "ClanName");
                        if (string7 == null) continue;
                        stringBuilder6.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(string8)).append("</b></td><td class='act'>").append(ClanHtml.formOpen(map2, 23, string)).append(ClanHtml.hidden("TargetClanID", string7)).append(ClanHtml.hidden("ClanName", string8)).append("<select class='in' name='PoliticAffiliationType'>");
                        for (int i = 0; i < POLITICS.length; ++i) {
                            stringBuilder6.append("<option value='").append(i).append("'").append(i == 2 ? " selected='selected'" : "").append(">").append(POLITICS[i]).append("</option>");
                        }
                        stringBuilder6.append("</select> <input class='btn btn-s' type='submit' value='Set'/></form></td></tr>");
                    }
                    stringBuilder6.append("</table>");
                }
                stringBuilder.append(ClanHtml.card("Relations", stringBuilder6.toString(), list.isEmpty() ? null : String.valueOf(list.size()), !list.isEmpty()));
                break;
            }
            case 9: {
                StringBuilder stringBuilder7 = new StringBuilder(ClanHtml.formOpen(map2, 9, string)).append(ClanHtml.hidden("OperationType", "1")).append("<select class='in' name='ClanBankPolicy'>");
                for (int i = 0; i < BANK.length; ++i) {
                    stringBuilder7.append("<option value='").append(i).append("'>").append(BANK[i]).append("</option>");
                }
                stringBuilder7.append("</select> <input class='btn' type='submit' value='Set policy'/></form>");
                stringBuilder.append(ClanHtml.card("Vault access", stringBuilder7.toString(), null));
                break;
            }
            case 36: {
                List<Element> list = ClanHtml.children(element, "GuardPolicy");
                if (list.isEmpty()) {
                    list = ClanHtml.children(element2, "GuardPolicy");
                }
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder8 = new StringBuilder(ClanHtml.formOpen(map2, 36, string)).append(ClanHtml.hidden("OperationType", "1")).append("<select class='in' name='GuardPolicy'>");
                for (Element element11 : list) {
                    stringBuilder8.append("<option value='").append(ClanHtml.h(ClanHtml.textOfChild(element11, "GuardPolicyIndex"))).append("'>").append(ClanHtml.h(ClanHtml.textOfChild(element11, "GuardPolicyName"))).append("</option>");
                }
                stringBuilder8.append("</select> <input class='btn' type='submit' value='Set'/></form>");
                stringBuilder.append(ClanHtml.card("Guard policy", stringBuilder8.toString(), null));
                break;
            }
            case 33: 
            case 34: {
                List<Element> list = ClanHtml.allPlayers(element, element2);
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder9 = new StringBuilder("<p>").append(ClanHtml.a(map2, 34, string, "List players in game to add", "btn btn2", new String[0])).append("</p>");
                if (!list.isEmpty()) {
                    stringBuilder9.append(ClanHtml.tableOpen(new String[]{"Player", "Kill on sight"}, new boolean[2]));
                    int n = 0;
                    for (Element element12 : list) {
                        String string9 = ClanHtml.textOfChild(element12, "FullName");
                        stringBuilder9.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(string9)).append("</b></td><td class='act'>").append(ClanHtml.formOpen(map2, 35, string)).append(ClanHtml.hidden("TargetsCharacterIDS", ClanHtml.textOfChild(element12, "CharacterID"))).append(ClanHtml.hidden("TargetsCharacterNameS", string9)).append("<select class='in' name='OperationType'><option value='0'>Add to kill-on-sight</option><option value='1'>Remove</option></select> <input class='btn btn-s' type='submit' value='Go'/></form></td></tr>");
                    }
                    stringBuilder9.append("</table>");
                    ++r.shown;
                }
                stringBuilder.append(ClanHtml.card("Kill on sight", stringBuilder9.toString(), list.isEmpty() ? null : String.valueOf(list.size()), !list.isEmpty()));
                break;
            }
            case 12: {
                List<Element> list = ClanHtml.allPlayers(element, element2);
                if (list.isEmpty()) break;
                ClanHtml.markUsed(r, list);
                StringBuilder stringBuilder10 = new StringBuilder(ClanHtml.tableOpen(new String[]{"Player", ""}, new boolean[2]));
                int n = 0;
                for (Element element13 : list) {
                    String string10 = ClanHtml.textOfChild(element13, "FullName");
                    stringBuilder10.append(ClanHtml.tr(n++, list.size())).append("<td><b>").append(ClanHtml.h(string10)).append("</b></td><td class='act'>").append(ClanHtml.formOpen(map2, 12, string)).append(ClanHtml.hidden("OperationType", "1")).append(ClanHtml.hidden("TargetsCharacterIDS", ClanHtml.textOfChild(element13, "CharacterID"))).append(ClanHtml.hidden("TargetsCharacterNameS", string10)).append("<input class='btn btn2 btn-s' type='submit' value='Unban'/></form></td></tr>");
                }
                stringBuilder.append(ClanHtml.card("Banned players", stringBuilder10.append("</table>").toString(), String.valueOf(list.size()), true));
                ++r.shown;
                break;
            }
            case 61: {
                stringBuilder.append(ClanHtml.card("Leave the clan", "<p>Leaving is immediate - there is no confirmation after this click.</p>" + ClanHtml.a(map2, 62, string, "Leave this clan", "btn btn-d", new String[0]), null));
                ++r.shown;
                break;
            }
        }
    }

    private static void journalForms(StringBuilder stringBuilder, R r, Element element, Element element2) {
        Object object;
        Object object2;
        CharSequence charSequence;
        Element element3;
        Iterator<Element> iterator;
        Object object3;
        Map<String, String> map2 = r.ctx;
        switch (r.wr) {
            case 17: 
            case 18: {
                stringBuilder.append(ClanHtml.card("New note", ClanHtml.formOpen(map2, 18, null) + ClanHtml.hidden("OperationType", "3") + ClanHtml.field("Title", "<input class='in w100' name='Title' size='40'/>") + "<textarea class='in w100' name='Text' rows='4' cols='50'></textarea><div class='fa'><input class='btn' type='submit' value='Add note'/></div></form>", null));
                object3 = ClanHtml.children(element2, "Note");
                if (object3.isEmpty()) {
                    object3 = ClanHtml.children(ClanHtml.child(element2, "Notes"), "Note");
                }
                ClanHtml.markUsed(r, object3);
                iterator = object3.iterator();
                while (iterator.hasNext()) {
                    element3 = iterator.next();
                    charSequence = ClanHtml.textOfChild(element3, "NoteID");
                    if (charSequence == null) {
                        charSequence = ClanHtml.textOfChild(element3, "ID");
                    }
                    if (charSequence == null) continue;
                    ++r.shown;
                    object2 = ClanHtml.textOfChild(element3, "TimeData");
                    if (object2 == null) {
                        object2 = ClanHtml.textOfChild(element3, "TimeStamp");
                    }
                    object = ClanHtml.textOfChild(element3, "Text");
                    StringBuilder stringBuilder2 = new StringBuilder();
                    if (object != null) {
                        stringBuilder2.append(ClanHtml.formOpen(map2, 18, null)).append(ClanHtml.hidden("OperationType", "0")).append(ClanHtml.hidden("ID", (String)charSequence)).append(ClanHtml.field("Title", "<input class='in w100' name='Title' size='40' value='" + ClanHtml.h(ClanHtml.textOfChild(element3, "Title")) + "'/>")).append("<textarea class='in w100' name='Text' rows='4' cols='50'>").append(ClanHtml.h((String)object)).append("</textarea>").append("<div class='fa'><input class='btn btn-s' type='submit' value='Save'/> ").append(ClanHtml.a(map2, 18, null, "Delete", "btn btn-d btn-s", new String[]{"OperationType", "1", "ID", charSequence})).append("</div></form>");
                    } else {
                        stringBuilder2.append("<div class='fa'>").append(ClanHtml.a(map2, 18, null, "Open", "btn btn-s", new String[]{"OperationType", "2", "ID", charSequence})).append(' ').append(ClanHtml.formOpen(map2, 18, null)).append(ClanHtml.hidden("OperationType", "1")).append(ClanHtml.hidden("ID", (String)charSequence)).append("<input class='btn btn-d btn-s' type='submit' value='Delete'/></form></div>");
                    }
                    String string = ClanHtml.textOfChild(element3, "Title");
                    stringBuilder.append(ClanHtml.card(string == null || string.length() == 0 ? "Untitled note" : string, stringBuilder2.toString(), (String)object2, false, "note"));
                }
                break;
            }
            case 3: 
            case 4: 
            case 5: {
                break;
            }
            case 14: 
            case 15: {
                stringBuilder.append(ClanHtml.card("Meditation settings", ClanHtml.formOpen(map2, 15, null) + "<table class='form'><tr><td>" + ClanHtml.field("Operation", "<input class='in' name='OperationType' size='3' value='0'/>") + "</td><td>" + ClanHtml.field("Skill id", "<input class='in' name='SkillID' size='6'/>") + "</td><td>" + ClanHtml.field("Points", "<input class='in' name='MeditationPoints' size='6'/>") + "</td></tr><tr><td>" + ClanHtml.field("Enabled", "<select class='in' name='EnableMeditation'><option>true</option><option>false</option></select>") + "</td><td>" + ClanHtml.field("Auto", "<select class='in' name='AutoMeditation'><option>false</option><option>true</option></select>") + "</td><td class='bottom'><input class='btn' type='submit' value='Apply'/></td></tr></table><div class='hint'>Operation codes are the handler's own (mbu); the result message tells when a value is refused.</div></form>", null));
                break;
            }
        }
        if (element2 != null) {
            object3 = ClanHtml.children(element2, "Faction");
            if (object3.isEmpty()) {
                object3 = ClanHtml.children(ClanHtml.child(element2, "Factions"), "Faction");
            }
            if (!object3.isEmpty()) {
                ClanHtml.markUsed(r, object3);
                iterator = ClanHtml.child(element2, "Factions");
                if (iterator != null) {
                    r.used.add((Element)((Object)iterator));
                }
                stringBuilder.append(ClanHtml.factionsCard(r, (List<Element>)object3));
                ++r.shown;
            }
            iterator = ClanHtml.children(ClanHtml.child(element2, "Quests"), "Quest");
            iterator.addAll(ClanHtml.children(element2, "Quest"));
            element3 = ClanHtml.child(element2, "CompletedQuests");
            if (element3 != null) {
                r.used.add(element3);
            }
            if (ClanHtml.child(element2, "Quests") != null) {
                r.used.add(ClanHtml.child(element2, "Quests"));
            }
            if (!iterator.isEmpty()) {
                ClanHtml.markUsed(r, iterator);
                charSequence = new StringBuilder();
                object2 = iterator.iterator();
                while (object2.hasNext()) {
                    object = (Element)object2.next();
                    ((StringBuilder)charSequence).append(ClanHtml.questCard(r, (Element)object, element3));
                }
                stringBuilder.append(ClanHtml.card(r.wr == 4 ? "Quest" : "Quests", ((StringBuilder)charSequence).toString(), iterator.size() > 1 ? String.valueOf(iterator.size()) : null, true));
                ++r.shown;
            }
        }
        if (r.wr == 3 || r.wr == 4 || r.wr == 5) {
            object3 = map2.get("ComplexName");
            if (object3 == null && element2 != null) {
                object3 = ClanHtml.textOfChild(ClanHtml.child(element2, "Quest"), "ComplexName");
            }
            stringBuilder.append(ClanHtml.card("Cancel " + (r.wr == 4 ? "this" : "a") + " quest", ClanHtml.formOpen(map2, 5, null) + ClanHtml.field("Complex quest name", "<input class='in w100' name='ComplexName' size='40' value='" + ClanHtml.h((String)(object3 == null ? "" : object3)) + "'/>") + ClanHtml.field("Index", "<input class='in' name='Index' size='4' value='0'/>") + "<input class='btn btn-d' type='submit' value='Cancel quest'/><div class='hint'>Cancelling drops the quest and its progress.</div></form>", null));
        }
    }

    static String factionsCard(R r, List<Element> list) {
        String string = r.ctx.get("QuestFilter");
        StringBuilder stringBuilder = new StringBuilder(ClanHtml.tableOpen(new String[]{"Faction", "Progress"}, new boolean[]{false, true}));
        int n = 0;
        for (Element element : list) {
            String string2 = ClanHtml.textOfChild(element, "FactionName");
            String string3 = ClanHtml.textOfChild(element, "Counter");
            String string4 = ClanHtml.textOfChild(element, "ProgressBar");
            String string5 = ClanHtml.textOfChild(element, "ProgressStatus");
            stringBuilder.append(ClanHtml.tr(n++, list.size())).append("<td><b>");
            if (r.wr == 6 && string2 != null) {
                String[] stringArray;
                Map<String, String> map2 = r.ctx;
                if (string == null) {
                    String[] stringArray2 = new String[2];
                    stringArray2[0] = "RefID";
                    stringArray = stringArray2;
                    stringArray2[1] = string2;
                } else {
                    String[] stringArray3 = new String[4];
                    stringArray3[0] = "RefID";
                    stringArray3[1] = string2;
                    stringArray3[2] = "QuestFilter";
                    stringArray = stringArray3;
                    stringArray3[3] = string;
                }
                stringBuilder.append(ClanHtml.a(map2, 7, null, string2, null, stringArray));
            } else {
                stringBuilder.append(ClanHtml.h(string2));
            }
            stringBuilder.append("</b></td><td class='num'>");
            if (string4 != null) {
                stringBuilder.append(ClanHtml.progress(string4, string5));
            } else if (string3 != null) {
                stringBuilder.append("<span class='count'>").append(ClanHtml.h(string3)).append("</span> ").append(string3.equals("1") ? "quest" : "quests");
            }
            stringBuilder.append("</td></tr>");
        }
        String string6 = r.wr == 6 ? "<div class='cb hint'>Pick a faction to see its quests.</div>" : "";
        return ClanHtml.card("Factions", stringBuilder.append("</table>").toString() + (String)string6, null, true);
    }

    static String questCard(R r, Element element, Element element2) {
        List<Element> list;
        String string = ClanHtml.textOfChild(element, "ComplexName");
        String string2 = ClanHtml.textOfChild(element, "QuestID");
        String string3 = ClanHtml.textOfChild(element, "Index");
        String string4 = ClanHtml.textOfChild(element, "Progress");
        StringBuilder stringBuilder = new StringBuilder("<div class='quest'>");
        stringBuilder.append("<div class='q-h'>");
        if (string4 != null && string4.endsWith("%")) {
            stringBuilder.append("<span class='q-p'>").append(ClanHtml.h(ClanHtml.roundPct(string4))).append("</span>");
        }
        stringBuilder.append("<span class='q-t'>").append(ClanHtml.h(string == null ? "Quest" : string)).append("</span></div>");
        String string5 = ClanHtml.textOfChild(element, "VendorName");
        String string6 = ClanHtml.textOfChild(element, "TileName");
        if (ClanHtml.nz(string5) || ClanHtml.nz(string6)) {
            stringBuilder.append("<div class='q-m'>").append(ClanHtml.h(ClanHtml.nz(string5) ? string5 : "")).append(ClanHtml.nz(string5) && ClanHtml.nz(string6) ? " &middot; " : "").append(ClanHtml.h(ClanHtml.nz(string6) ? string6 : "")).append("</div>");
        }
        if (string4 != null && string4.endsWith("%")) {
            stringBuilder.append(ClanHtml.bar(string4, string4.startsWith("100")));
        }
        for (String object : new String[]{"SimpleDescription", "ComplexStartText", "Description"}) {
            String string7 = ClanHtml.textOfChild(element, object);
            if (!ClanHtml.nz(string7)) continue;
            stringBuilder.append("<div class='q-d'>").append(ClanHtml.text(string7)).append("</div>");
        }
        ArrayList arrayList = new ArrayList();
        if (element2 != null && string2 != null) {
            for (Element element3 : ClanHtml.children(element2, "CompletedQuest")) {
                if (!string2.equals(ClanHtml.textOfChild(element3, "Index"))) continue;
                arrayList.add(new String[]{ClanHtml.textOfChild(element3, "Sort"), ClanHtml.textOfChild(element3, "Text")});
            }
            Collections.sort(arrayList, new Comparator<String[]>(){

                @Override
                public int compare(String[] stringArray, String[] stringArray2) {
                    return ClanHtml.intOf(stringArray[0], 0) - ClanHtml.intOf(stringArray2[0], 0);
                }
            });
        }
        List<Element> list2 = ClanHtml.children(ClanHtml.child(element, "ProgressMsg"), "ProgressMsgNode");
        if (!arrayList.isEmpty() || !list2.isEmpty()) {
            stringBuilder.append("<ul class='steps'>");
            Iterator<Object> iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                String[] stringArray = (String[])iterator.next();
                stringBuilder.append("<li class='done'>").append(ClanHtml.text(stringArray[1])).append("</li>");
            }
            for (Element element3 : list2) {
                stringBuilder.append("<li class='cur'>").append(ClanHtml.text(element3.getTextContent())).append("</li>");
            }
            stringBuilder.append("</ul>");
        }
        if (!(list = ClanHtml.children(ClanHtml.child(element, "Rewards"), "Reward")).isEmpty()) {
            stringBuilder.append("<div class='rewards'><span class='rl'>Rewards</span> ");
            for (Element element4 : list) {
                String string8 = ClanHtml.textOfChild(element4, "Name");
                stringBuilder.append("<span class='reward'>").append(ClanHtml.h(string8 == null ? element4.getTextContent() : string8)).append("</span> ");
            }
            stringBuilder.append("</div>");
        }
        if (string != null && r.wr != 4) {
            stringBuilder.append("<div class='q-a'>").append(ClanHtml.a(r.ctx, 4, null, "Details", "btn btn2 btn-s", new String[]{"ComplexName", string}));
            if (string3 != null && !"1".equals(r.ctx.get("QuestFilter"))) {
                stringBuilder.append(' ').append(ClanHtml.formOpen(r.ctx, 5, null)).append(ClanHtml.hidden("ComplexName", string)).append(ClanHtml.hidden("Index", string3)).append("<input class='btn btn-d btn-s' type='submit' value='Cancel quest'/></form>");
            }
            stringBuilder.append("</div>");
        }
        return stringBuilder.append("</div>").toString();
    }

    private static List<Element> allPlayers(Element element, Element element2) {
        List<Element> list = ClanHtml.children(ClanHtml.child(element, "Players"), "Player");
        if (list.isEmpty()) {
            list = ClanHtml.children(element2, "Player");
        }
        if (list.isEmpty()) {
            list = ClanHtml.children(ClanHtml.child(element2, "Players"), "Player");
        }
        if (list.isEmpty()) {
            list = ClanHtml.children(ClanHtml.child(element, "ObjectData"), "Player");
        }
        if (list.isEmpty()) {
            list = ClanHtml.children(ClanHtml.child(ClanHtml.child(element, "ObjectData"), "Players"), "Player");
        }
        return list;
    }

    private static void markUsed(R r, List<Element> list) {
        for (Element element : list) {
            r.used.add(element);
            Node node = element.getParentNode();
            if (!(node instanceof Element) || "ObjectData".equals(node.getNodeName()) || "RootNode".equals(node.getNodeName())) continue;
            boolean bl = true;
            for (Element element2 : ClanHtml.children((Element)node, null)) {
                if (list.contains(element2)) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            r.used.add((Element)node);
        }
    }

    private static void markUsedNamed(R r, Element element, String ... stringArray) {
        if (element == null) {
            return;
        }
        for (String string : stringArray) {
            Element element2 = ClanHtml.child(element, string);
            if (element2 == null) continue;
            r.used.add(element2);
        }
    }

    private static void sections(StringBuilder stringBuilder, R r, List<Element> list) {
        Object object;
        ArrayList<Element> arrayList = new ArrayList<Element>();
        LinkedHashMap<String, ArrayList<Element>> linkedHashMap = new LinkedHashMap<String, ArrayList<Element>>();
        for (Element object2 : list) {
            if (r.used.contains(object2)) continue;
            if (ClanHtml.children(object2, null).isEmpty()) {
                object = ClanHtml.value(object2);
                if (object == null || ((String)object).trim().length() <= 0) continue;
                arrayList.add(object2);
                continue;
            }
            object = (List)linkedHashMap.get(object2.getNodeName());
            if (object == null) {
                object = new ArrayList<Element>();
                linkedHashMap.put(object2.getNodeName(), (ArrayList<Element>)object);
            }
            object.add(object2);
        }
        if (!arrayList.isEmpty()) {
            stringBuilder.append(ClanHtml.card("Details", ClanHtml.kvTable(arrayList), null, true));
            r.shown += arrayList.size();
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object object2;
            object = (List)entry.getValue();
            if (object.size() == 1 && ClanHtml.isRowLike((Element)object.get(0)) && !r.specs.containsKey(entry.getKey())) {
                object2 = new ArrayList<Element>();
                for (Element element : ClanHtml.children((Element)object.get(0), null)) {
                    if (ClanHtml.skip(element) || ClanHtml.hiddenField(element.getNodeName()) || !ClanHtml.nz(ClanHtml.value(element))) continue;
                    object2.add(element);
                }
                r.used.add((Element)object.get(0));
                if (object2.isEmpty()) continue;
                stringBuilder.append(ClanHtml.card(ClanHtml.label((String)entry.getKey()), ClanHtml.kvTable(object2, (String)entry.getKey()), null, true));
                r.shown += object2.size();
                continue;
            }
            if (object.size() >= 2 || ClanHtml.isRowLike((Element)object.get(0))) {
                object2 = ClanHtml.table(r, object, (String)entry.getKey());
                if (object2 == null) continue;
                stringBuilder.append(ClanHtml.card(ClanHtml.label(ClanHtml.plural((String)entry.getKey())), object2, String.valueOf(object.size()), true));
                continue;
            }
            object2 = (Element)object.get(0);
            List<Element> list2 = ClanHtml.unused(r, ClanHtml.children(object2, null));
            if (list2.isEmpty()) continue;
            if (ClanHtml.sameName(list2) && (ClanHtml.isRowLike((Element)list2.get(0)) || list2.size() >= 2)) {
                String string = ClanHtml.table(r, list2, ((Element)list2.get(0)).getNodeName());
                if (string == null) continue;
                stringBuilder.append(ClanHtml.card(ClanHtml.label(object2.getNodeName()), string, String.valueOf(list2.size()), true));
                continue;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            ClanHtml.body(stringBuilder2, r, list2, 1);
            if (stringBuilder2.length() <= 0) continue;
            stringBuilder.append(ClanHtml.card(ClanHtml.pretty(object2.getNodeName()), stringBuilder2.toString(), null, false));
        }
    }

    private static void body(StringBuilder stringBuilder, R r, List<Element> list, int n) {
        List<Element> list2;
        ArrayList<Element> arrayList = new ArrayList<Element>();
        LinkedHashMap<String, ArrayList<Element>> linkedHashMap = new LinkedHashMap<String, ArrayList<Element>>();
        for (Element object : list) {
            if (ClanHtml.skip(object) || r.used.contains(object)) continue;
            if (ClanHtml.children(object, null).isEmpty()) {
                if (!ClanHtml.nz(ClanHtml.value(object)) || ClanHtml.hiddenField(object.getNodeName())) continue;
                arrayList.add(object);
                continue;
            }
            list2 = (List)linkedHashMap.get(object.getNodeName());
            if (list2 == null) {
                list2 = new ArrayList<Element>();
                linkedHashMap.put(object.getNodeName(), (ArrayList<Element>)list2);
            }
            list2.add(object);
        }
        if (!arrayList.isEmpty()) {
            stringBuilder.append(ClanHtml.kvTable(arrayList));
            r.shown += arrayList.size();
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object object;
            list2 = (ArrayList<Element>)entry.getValue();
            if (list2.size() >= 2 || ClanHtml.isRowLike((Element)list2.get(0))) {
                object = ClanHtml.table(r, list2, (String)entry.getKey());
                if (object == null) continue;
                stringBuilder.append("<div class='sh'>").append(ClanHtml.h(ClanHtml.pretty(ClanHtml.plural((String)entry.getKey())))).append("</div>").append((String)object);
                continue;
            }
            object = (Element)list2.get(0);
            List<Element> list3 = ClanHtml.unused(r, ClanHtml.children((Element)object, null));
            if (list3.isEmpty()) continue;
            if (ClanHtml.sameName(list3) && (list3.size() >= 2 || ClanHtml.isRowLike(list3.get(0)))) {
                String string = ClanHtml.table(r, list3, list3.get(0).getNodeName());
                if (string == null) continue;
                stringBuilder.append("<div class='sh'>").append(ClanHtml.h(ClanHtml.pretty(object.getNodeName()))).append("</div>").append(string);
                continue;
            }
            if (n >= 4) continue;
            stringBuilder.append("<div class='sh'>").append(ClanHtml.h(ClanHtml.pretty(object.getNodeName()))).append("</div><div class='sub-sec'>");
            ClanHtml.body(stringBuilder, r, list3, n + 1);
            stringBuilder.append("</div>");
        }
    }

    private static String table(R r, List<Element> list, String string) {
        Object object;
        Object object2;
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        List<String[]> list2 = r.specs.get(string);
        if (list2 != null) {
            for (String[] object32 : list2) {
                boolean i = false;
                for (Element element2 : list) {
                    if (ClanHtml.child(element2, object32[1]) == null) continue;
                    i = true;
                    break;
                }
                if (!i || ClanHtml.hiddenField(object32[1])) continue;
                arrayList.add(new String[]{object32[0], object32[1]});
            }
        }
        if (arrayList.isEmpty()) {
            object2 = new LinkedHashSet();
            for (Element element : list) {
                for (Element element2 : ClanHtml.children(element, null)) {
                    if (ClanHtml.skip(element2) || ClanHtml.hiddenField(element2.getNodeName())) continue;
                    object2.add(element2.getNodeName());
                }
            }
            Iterator iterator = object2.iterator();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                arrayList.add(new String[]{ClanHtml.label(string2), string2});
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        object2 = new boolean[arrayList.size()];
        String[] stringArray = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            stringArray[i] = ((String[])arrayList.get(i))[0];
            boolean bl = true;
            boolean bl2 = false;
            for (Element element : list) {
                object = ClanHtml.value(ClanHtml.child(element, ((String[])arrayList.get(i))[1]));
                if (!ClanHtml.nz((String)object)) continue;
                bl2 = true;
                if (ClanHtml.isNumber((String)object)) continue;
                bl = false;
            }
            object2[i] = bl2 && bl;
        }
        StringBuilder stringBuilder = new StringBuilder(ClanHtml.tableOpen(stringArray, (boolean[])object2));
        int n = 0;
        for (Element element : list) {
            r.used.add(element);
            stringBuilder.append(ClanHtml.tr(n++, list.size()));
            for (int i = 0; i < arrayList.size(); ++i) {
                CharSequence charSequence;
                object = ClanHtml.child(element, ((String[])arrayList.get(i))[1]);
                stringBuilder.append(object2[i] != false ? "<td class='num'>" : "<td>");
                if (object == null) {
                    stringBuilder.append("<span class='mute'>&ndash;</span>");
                } else if (ClanHtml.children((Element)object, null).isEmpty()) {
                    charSequence = ClanHtml.value((Element)object);
                    if (((String[])arrayList.get(i))[1].equals("ClanID") && ClanHtml.nz(charSequence)) {
                        stringBuilder.append(ClanHtml.a(r.ctx, 37, charSequence, "clan " + charSequence, null, new String[0]));
                    } else {
                        stringBuilder.append(ClanHtml.cellValue(charSequence, i == 0));
                    }
                } else {
                    charSequence = new StringBuilder();
                    ClanHtml.body((StringBuilder)charSequence, r, ClanHtml.children((Element)object, null), 3);
                    stringBuilder.append(charSequence);
                }
                stringBuilder.append("</td>");
            }
            stringBuilder.append("</tr>");
        }
        r.shown += list.size();
        return stringBuilder.append("</table>").toString();
    }

    static String kvTable(List<Element> list) {
        return ClanHtml.kvTable(list, null);
    }

    static String kvTable(List<Element> list, String string) {
        StringBuilder stringBuilder = new StringBuilder("<table class='kvt'>");
        for (Element element : list) {
            String string2 = "Clan".equals(string) && element.getNodeName().equals("FullName") ? "Leader" : ClanHtml.label(element.getNodeName());
            stringBuilder.append("<tr><td class='k'>").append(ClanHtml.h(string2)).append("</td><td class='v'>").append(ClanHtml.cellValue(ClanHtml.value(element), false)).append("</td></tr>");
        }
        return stringBuilder.append("</table>").toString();
    }

    static String label(String string) {
        String string2 = LABELS.get(string);
        return string2 != null ? string2 : ClanHtml.pretty(string);
    }

    static boolean hiddenField(String string) {
        return string.equals("CharacterID") || string.equals("QuestID") || string.equals("IconFileName") || string.equals("Sort") || string.equals("NoteID") || string.equals("ID") || string.equals("Selected") || string.equals("CityID") || string.endsWith("Index") || string.equals("Index") || string.equals("RemoveName") || string.endsWith("ActionName");
    }

    static List<Element> unused(R r, List<Element> list) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        for (Element element : list) {
            if (r.used.contains(element) || ClanHtml.skip(element)) continue;
            arrayList.add(element);
        }
        return arrayList;
    }

    static boolean sameName(List<Element> list) {
        for (Element element : list) {
            if (element.getNodeName().equals(list.get(0).getNodeName())) continue;
            return false;
        }
        return true;
    }

    private static boolean isRowLike(Element element) {
        List<Element> list = ClanHtml.children(element, null);
        if (list.isEmpty()) {
            return false;
        }
        for (Element element2 : list) {
            if (ClanHtml.children(element2, null).isEmpty()) continue;
            return false;
        }
        return true;
    }

    static String emptyState(R r) {
        String string;
        String string2;
        String[] stringArray = EMPTY.get(ClanHtml.owner(r.ctx) + r.wr);
        if (stringArray != null) {
            string2 = stringArray[0];
            string = stringArray[1];
        } else if (r.prefixMsg != null && r.prefixMsg.length() > 0) {
            string2 = "No " + r.prefixMsg + " yet";
            string = "Nothing to show here right now.";
        } else {
            string2 = "Nothing here yet";
            string = "This page has no entries right now.";
        }
        return "<div class='card'><div class='empty'><div class='ring'><div class='dot'></div></div><div class='et'>" + ClanHtml.h(string2) + "</div><div class='es'>" + ClanHtml.h(string) + "</div></div></div>";
    }

    static String card(String string, String string2, String string3) {
        return ClanHtml.card(string, string2, string3, false);
    }

    static String card(String string, String string2, String string3, boolean bl) {
        return ClanHtml.card(string, string2, string3, bl, null);
    }

    static String card(String string, String string2, String string3, boolean bl, String string4) {
        StringBuilder stringBuilder = new StringBuilder("<div class='card").append(string4 == null ? "" : " " + string4).append("'>");
        if (string != null) {
            stringBuilder.append("<div class='ch'>");
            if (string3 != null) {
                stringBuilder.append("<span class='badge'>").append(ClanHtml.h(string3)).append("</span>");
            }
            stringBuilder.append(ClanHtml.h(string)).append("</div>");
        }
        return stringBuilder.append(bl ? "<div class='cb flush'>" : "<div class='cb'>").append(string2).append("</div></div>").toString();
    }

    static String field(String string, String string2) {
        return "<div class='field'><label>" + ClanHtml.h(string) + "</label>" + string2 + "</div>";
    }

    static String banner(String string, String string2) {
        return "<div class='banner b-" + string + "'>" + ClanHtml.h(string2) + "</div>";
    }

    static String tone(String string) {
        String[] stringArray;
        String string2 = string.toLowerCase();
        String[] stringArray2 = stringArray = new String[]{"fail", "unsuccess", "error", "invalid", "missing", "not ", "n't", "cannot", "can not", "unaivalable", "unavailable", "already", "denied", "banned", "full", "no result", "wait", "insufficient", "sufficient"};
        int n = stringArray2.length;
        for (int i = 0; i < n; ++i) {
            String string3 = stringArray2[i];
            if (!string2.contains(string3)) continue;
            return "err";
        }
        for (String string4 : stringArray2 = new String[]{"success", "saved", "accepted", "created", "added", "removed", "changed", "sent", "applied", "ally", "promoted", "demoted", "rejected"}) {
            if (!string2.contains(string4)) continue;
            return "ok";
        }
        return "info";
    }

    static String tableOpen(String[] stringArray, boolean[] blArray) {
        StringBuilder stringBuilder = new StringBuilder("<table class='grid' cellspacing='0'><tr>");
        for (int i = 0; i < stringArray.length; ++i) {
            stringBuilder.append(blArray[i] ? "<th class='num'>" : "<th>").append(ClanHtml.h(stringArray[i])).append("</th>");
        }
        return stringBuilder.append("</tr>").toString();
    }

    static String tr(int n, int n2) {
        String string = (n % 2 == 1 ? "z" : "") + (n == n2 - 1 ? (n % 2 == 1 ? " last" : "last") : "");
        return string.length() == 0 ? "<tr>" : "<tr class='" + string + "'>";
    }

    static String cellValue(String string, boolean bl) {
        if (string == null) {
            return "";
        }
        String string2 = string.trim();
        if (string2.matches("-?\\d+(\\.\\d+)?%")) {
            return ClanHtml.progress(string2, null);
        }
        if (string2.equalsIgnoreCase("true") || string2.equalsIgnoreCase("false")) {
            return string2.equalsIgnoreCase("true") ? "<span class='tag yes'>Yes</span>" : "<span class='tag no'>No</span>";
        }
        if (ClanHtml.isNumber(string2)) {
            return ClanHtml.h(ClanHtml.groupDigits(string2));
        }
        return bl ? "<b>" + ClanHtml.text(string2) + "</b>" : ClanHtml.text(string2);
    }

    static String progress(String string, String string2) {
        String string3 = ClanHtml.roundPct(string);
        return "<span class='pbar'>" + ClanHtml.bar(string, string3.startsWith("100")) + "</span> <span class='pct'>" + ClanHtml.h(string2 != null ? string2 : string3) + "</span>";
    }

    static String bar(String string, boolean bl) {
        double d;
        try {
            d = Double.parseDouble(string.replace("%", "").trim());
        }
        catch (Exception exception) {
            d = 0.0;
        }
        d = Math.max(0.0, Math.min(100.0, d));
        return "<div class='bar" + (bl ? " full" : "") + "'><div style='width:" + (int)Math.round(d) + "%'></div></div>";
    }

    static String roundPct(String string) {
        try {
            return Math.round(Double.parseDouble(string.replace("%", "").trim())) + "%";
        }
        catch (Exception exception) {
            return string;
        }
    }

    static String tag(String string) {
        return ClanHtml.nz(string) ? "<span class='tag'>" + ClanHtml.h(ClanHtml.pretty(string)) + "</span>" : "";
    }

    static String state(String string) {
        if (!ClanHtml.nz(string)) {
            return "";
        }
        String string2 = string.toLowerCase();
        boolean bl = string2.contains("online") || string2.equals("1") || string2.equals("true");
        return "<span class='dotx " + (bl ? "on" : "off") + "'></span>" + ClanHtml.h(string);
    }

    static String btnClass(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.toLowerCase();
        if (string2.contains("kick") || string2.contains("ban") && !string2.contains("unban") || string2.contains("reject") || string2.contains("delete") || string2.contains("remove") || string2.contains("leave") || string2.contains("cancel") || string2.contains("demote")) {
            return "btn btn-d";
        }
        return "btn btn2";
    }

    static boolean isNumber(String string) {
        return string != null && string.trim().matches("-?[0-9][0-9,]*(\\.[0-9]+)?");
    }

    static String groupDigits(String string) {
        if (!string.matches("-?[0-9]{4,}")) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = string.startsWith("-") ? string.substring(1) : string;
        for (int i = 0; i < string2.length(); ++i) {
            if (i > 0 && (string2.length() - i) % 3 == 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(string2.charAt(i));
        }
        return (string.startsWith("-") ? "-" : "") + stringBuilder;
    }

    static String text(String string) {
        return ClanHtml.h(string == null ? "" : string.trim()).replace("\r\n", "\n").replace("\n", "<br/>");
    }

    static String value(Element element) {
        if (element == null) {
            return null;
        }
        return element.hasAttribute("Value") ? element.getAttribute("Value") : element.getTextContent();
    }

    static boolean nz(String string) {
        return string != null && string.trim().length() > 0;
    }

    static String plural(String string) {
        if (string.endsWith("s")) {
            return string;
        }
        if (string.endsWith("y") && !string.endsWith("ey")) {
            return string.substring(0, string.length() - 1) + "ies";
        }
        return string + "s";
    }

    static String pageHead(String string, String string2) {
        return "<div class='ph'><div class='crumb'>" + ClanHtml.h(string) + "</div><h1>" + ClanHtml.h(string2) + "</h1></div>";
    }

    static String crumb(Map<String, String> map2, int n) {
        boolean bl = ClanHtml.isJournal(map2);
        Group group = ClanHtml.groupOf(map2, n);
        return (bl ? "Journal" : "Clans") + (group != null ? " / " + (group.name.equals("World") ? "World & economy" : group.name) : "");
    }

    static String pageTitle(Map<String, String> map2, int n, String string) {
        Nav nav;
        if (ClanHtml.isJournal(map2)) {
            if (n == 7 && ClanHtml.nz(map2.get("RefID"))) {
                return map2.get("RefID") + ("1".equals(map2.get("QuestFilter")) ? " - solved quests" : " quests");
            }
            if (n == 4) {
                return "Quest details";
            }
            if (n == 5) {
                return "Cancel quest";
            }
        }
        if ((nav = ClanHtml.exactNav(map2, n)) != null) {
            if (nav.req == 1) {
                return ClanHtml.isJournal(map2) ? "Journal" : "Clans";
            }
            return nav.label.substring(0, 1).toUpperCase() + nav.label.substring(1);
        }
        if (string != null && !string.contains("-") && string.length() < 40) {
            return ClanHtml.pretty(string);
        }
        String string2 = ClanHtml.pretty(ClanHtml.reqName(map2, n));
        return string2.replace(" Harvester", "").replace(" Action Handler", "").replace(" Action", "").replace(" Manager", "");
    }

    static Group groupOf(Map<String, String> map2, int n) {
        if (ClanHtml.isJournal(map2)) {
            for (Group group : JOURNAL_GROUPS) {
                if (!group.has(n)) continue;
                return group;
            }
            return null;
        }
        if (CLAN_HOME.has(n)) {
            return CLAN_HOME;
        }
        for (Group group : CLAN_GROUPS) {
            if (!group.has(n)) continue;
            return group;
        }
        return null;
    }

    static void parent(String string, int n, int ... nArray) {
        for (int n2 : nArray) {
            PARENT.put(string + n2, n);
        }
    }

    static Nav currentNav(Map<String, String> map2, int n) {
        Nav nav = ClanHtml.exactNav(map2, n);
        Integer n2 = PARENT.get(ClanHtml.owner(map2) + n);
        return nav != null || n2 == null ? nav : ClanHtml.exactNav(map2, n2);
    }

    static Nav exactNav(Map<String, String> map2, int n) {
        Group group = ClanHtml.groupOf(map2, n);
        if (group == null) {
            return null;
        }
        for (Nav nav : group.items) {
            if (nav.req != n) continue;
            boolean bl = true;
            int n2 = 0;
            while (n2 + 1 < nav.kv.length) {
                String string = map2.get(nav.kv[n2]);
                if (string == null && nav.kv[n2].equals("QuestFilter")) {
                    string = "0";
                }
                if (!nav.kv[n2 + 1].equals(string)) {
                    bl = false;
                }
                n2 += 2;
            }
            if (!bl) continue;
            return nav;
        }
        return null;
    }

    static String head(String string, String string2) {
        return "<!DOCTYPE html>\n<html><head><title>" + ClanHtml.h(string) + "</title><meta http-equiv='Content-Type' content='text/html; charset=UTF-8'/><link rel='stylesheet' type='text/css' href='/style.css?v=" + CSS_VERSION + "'/></head><body>";
    }

    static String header(String string) {
        return "<div id='hd'><table class='hd' cellspacing='0' cellpadding='0'><tr><td class='hd-mark'><img src='/static/mark_64.png' width='26' height='26' alt=''/></td><td class='hd-word'><div class='wm'>DARKFALL</div><div class='wm2'>INFINITE</div></td><td class='hd-sec'><span class='sec'>" + ClanHtml.h(string) + "</span></td></tr></table></div>";
    }

    static String foot() {
        return "</body></html>";
    }

    static String nav(Map<String, String> map2, String string, int n) {
        Group[] groupArray;
        StringBuilder stringBuilder = new StringBuilder("<div id='nav'><div class='groups'>");
        Group group = ClanHtml.groupOf(map2, n);
        Nav nav = ClanHtml.currentNav(map2, n);
        if (ClanHtml.isJournal(map2)) {
            groupArray = JOURNAL_GROUPS;
        } else if (string != null) {
            groupArray = new Group[CLAN_GROUPS.length + 1];
            groupArray[0] = CLAN_HOME;
            System.arraycopy(CLAN_GROUPS, 0, groupArray, 1, CLAN_GROUPS.length);
        } else {
            groupArray = new Group[]{CLAN_HOME};
        }
        if (groupArray.length == 1) {
            for (Nav nav2 : ClanHtml.CLAN_HOME.items) {
                stringBuilder.append(ClanHtml.a(map2, nav2.req, null, nav2.label, nav2 == nav ? "g on" : "g", nav2.kv)).append(' ');
            }
            return stringBuilder.append("</div></div>").toString();
        }
        for (Group object : groupArray) {
            Nav nav2 = object.items[0];
            stringBuilder.append(ClanHtml.a(map2, nav2.req, object == CLAN_HOME ? null : string, object.name, object == group ? "g on" : "g", nav2.kv)).append(' ');
        }
        stringBuilder.append("</div>");
        if (group != null) {
            stringBuilder.append("<div class='tabs'>");
            for (Nav nav3 : group.items) {
                stringBuilder.append(ClanHtml.a(map2, nav3.req, group == CLAN_HOME ? null : string, nav3.label, nav3 == nav ? "t on" : "t", nav3.kv)).append(' ');
            }
            stringBuilder.append("</div>");
        }
        return stringBuilder.append("</div>").toString();
    }

    static String link(Map<String, String> map2, int n, String string, String string2) {
        return ClanHtml.a(map2, n, string, string2, null, new String[0]);
    }

    static String linkRaw(Map<String, String> map2, int n, String string, String string2) {
        return "<a href='" + ClanHtml.href(map2, n, string, true) + "'>" + ClanHtml.h(string2) + "</a>";
    }

    static String a(Map<String, String> map2, int n, String string, String string2, String string3, String[] stringArray) {
        return "<a" + (string3 == null ? "" : " class='" + string3 + "'") + " href='" + ClanHtml.href(map2, n, string, false, stringArray) + "'>" + ClanHtml.h(string2 == null ? "" : string2) + "</a>";
    }

    static String href(Map<String, String> map2, int n, String string, boolean bl) {
        return ClanHtml.href(map2, n, string, bl, new String[0]);
    }

    static String href(Map<String, String> map2, int n, String string, boolean bl, String[] stringArray) {
        StringBuilder stringBuilder = new StringBuilder("/?WebGateRequest=").append(n).append("&amp;RequestOwner=").append(ClanHtml.url(ClanHtml.owner(map2)));
        String string2 = map2.get("CharacterKey");
        if (string2 != null) {
            stringBuilder.append("&amp;CharacterKey=").append(ClanHtml.url(string2));
        }
        if (string != null) {
            stringBuilder.append("&amp;ClanID=").append(ClanHtml.url(string));
        }
        int n2 = 0;
        while (stringArray != null && n2 + 1 < stringArray.length) {
            stringBuilder.append("&amp;").append(ClanHtml.url(stringArray[n2])).append('=').append(ClanHtml.url(stringArray[n2 + 1]));
            n2 += 2;
        }
        if (bl) {
            stringBuilder.append("&amp;raw=true");
        }
        return stringBuilder.toString();
    }

    static String formOpen(Map<String, String> map2, int n, String string) {
        StringBuilder stringBuilder = new StringBuilder("<form method='get' action='/'>").append(ClanHtml.hidden("WebGateRequest", String.valueOf(n))).append(ClanHtml.hidden("RequestOwner", ClanHtml.owner(map2)));
        if (map2.get("CharacterKey") != null) {
            stringBuilder.append(ClanHtml.hidden("CharacterKey", map2.get("CharacterKey")));
        }
        if (string != null) {
            stringBuilder.append(ClanHtml.hidden("ClanID", string));
        }
        return stringBuilder.toString();
    }

    static String hidden(String string, String string2) {
        return "<input type='hidden' name='" + ClanHtml.h(string) + "' value='" + ClanHtml.h(string2 == null ? "" : string2) + "'/>";
    }

    static String h(String string) {
        if (string == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length() + 8);
        block7: for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            switch (c) {
                case '&': {
                    stringBuilder.append("&amp;");
                    continue block7;
                }
                case '<': {
                    stringBuilder.append("&lt;");
                    continue block7;
                }
                case '>': {
                    stringBuilder.append("&gt;");
                    continue block7;
                }
                case '\"': {
                    stringBuilder.append("&quot;");
                    continue block7;
                }
                case '\'': {
                    stringBuilder.append("&#39;");
                    continue block7;
                }
                default: {
                    stringBuilder.append(c);
                }
            }
        }
        return stringBuilder.toString();
    }

    static String url(String string) {
        try {
            return URLEncoder.encode(string, "UTF-8");
        }
        catch (Exception exception) {
            return string;
        }
    }

    static String pretty(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (i > 0 && Character.isUpperCase(c) && Character.isLowerCase(string.charAt(i - 1))) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    static String css() {
        return "html,body{margin:0;padding:0;}body{background:#1a1d22;color:#e8ecf1;font-family:'Segoe UI',Tahoma,Verdana,Arial,sans-serif;font-size:12px;line-height:1.45;}a{color:#9cc3ff;text-decoration:none;}a:hover{color:#fff;}p{margin:0 0 8px 0;}code{font-family:Consolas,'Courier New',monospace;font-size:11px;color:#9cc3ff;background:#15181c;padding:1px 4px;-webkit-border-radius:3px;}::-webkit-scrollbar{width:10px;height:10px;}::-webkit-scrollbar-track{background:#1a1d22;}::-webkit-scrollbar-thumb{background:#4b5563;border:2px solid #1a1d22;-webkit-border-radius:6px;}::-webkit-scrollbar-thumb:hover{background:#64708a;}::-webkit-scrollbar-corner{background:#1a1d22;}#hd{background:#181b20;background:-webkit-gradient(linear,left top,left bottom,from(#242830),to(#16191d));border-bottom:1px solid #0f1114;-webkit-box-shadow:0 1px 0 rgba(59,130,246,0.45);padding:7px 12px;}table.hd{width:100%;border-collapse:collapse;}.hd td{padding:0;vertical-align:middle;}.hd-mark{width:36px;}.hd-mark img{display:block;width:26px;height:26px;-webkit-border-radius:6px;-webkit-box-shadow:0 0 10px rgba(59,130,246,0.40);}.wm{font-size:13px;font-weight:bold;letter-spacing:4px;color:#f1f4f8;line-height:14px;text-shadow:0 1px 0 #000;}.wm2{font-size:8px;font-weight:bold;letter-spacing:6px;color:#3b82f6;line-height:10px;margin-top:2px;}.hd-sec{text-align:right;}.sec{display:inline-block;font-size:10px;font-weight:bold;letter-spacing:2px;color:#9cc3ff;background:#1f3a66;border:1px solid #2d5394;padding:2px 10px;-webkit-border-radius:10px;}#nav{background:#1e2126;border-bottom:1px solid #2a2f37;padding:8px 10px 0 10px;}.groups{padding-bottom:4px;}a.g{display:inline-block;margin:0 2px 5px 0;padding:3px 10px;font-size:11px;font-weight:bold;color:#9aa4b1;background:#272b32;background:-webkit-gradient(linear,left top,left bottom,from(#2c3038),to(#24282e));border:1px solid #3a414b;-webkit-border-radius:11px;}a.g:hover{color:#e8ecf1;border-color:#4a5260;}a.g.on{color:#fff;background:#3b82f6;background:-webkit-gradient(linear,left top,left bottom,from(#4c8ff8),to(#2f72e0));border-color:#2563eb;-webkit-box-shadow:0 1px 5px rgba(59,130,246,0.45);text-shadow:0 -1px 0 rgba(0,0,0,0.25);}.tabs{border-top:1px solid #2a2f37;}a.t{display:inline-block;padding:6px 7px 5px 7px;margin-right:1px;font-size:11px;color:#9aa4b1;border-bottom:2px solid transparent;}a.t:hover{color:#e8ecf1;border-bottom-color:#3a414b;}a.t.on{color:#fff;font-weight:bold;border-bottom-color:#3b82f6;}#main{padding:12px 12px 4px 12px;}.ph{margin:0 0 10px 0;}.crumb{font-size:10px;letter-spacing:1px;text-transform:uppercase;color:#6b7483;}h1{margin:1px 0 0 0;font-size:19px;font-weight:normal;color:#fff;letter-spacing:0.3px;}.hero{text-align:center;padding:14px 0 8px 0;}.card{background:#2a2f37;background:-webkit-gradient(linear,left top,left bottom,from(#2c3139),to(#262a31));border:1px solid #3a414b;-webkit-border-radius:7px;-webkit-box-shadow:0 2px 8px rgba(0,0,0,0.35);margin:0 0 10px 0;overflow:hidden;}.ch{padding:7px 10px;border-bottom:1px solid #353b44;font-size:10px;font-weight:bold;letter-spacing:1px;text-transform:uppercase;color:#9aa4b1;background:rgba(255,255,255,0.025);}.badge{float:right;font-size:10px;letter-spacing:0;color:#9cc3ff;background:#1f3a66;padding:0 7px;-webkit-border-radius:8px;text-transform:none;font-weight:normal;}.note .badge{background:transparent;color:#6b7483;}.note .ch{text-transform:none;letter-spacing:0;font-size:12px;color:#e8ecf1;}.cb{padding:10px;}.cb.flush{padding:0;}.cb.hint{padding:8px 10px;}.sh{padding:8px 10px 4px 10px;font-size:10px;font-weight:bold;letter-spacing:1px;text-transform:uppercase;color:#6b7483;}.cb > .sh:first-child{padding-top:0;}.sub-sec{padding-left:8px;border-left:2px solid #353b44;margin:0 0 6px 2px;}.cf:after{content:'';display:block;clear:both;}table.grid{width:100%;border-collapse:collapse;}.grid th{text-align:left;font-size:10px;font-weight:bold;letter-spacing:0.5px;text-transform:uppercase;color:#6b7483;padding:6px 10px;border-bottom:1px solid #353b44;background:#23272e;white-space:nowrap;}.grid th{padding:6px 8px;}.grid td{padding:6px 8px;border-bottom:1px solid #30353d;vertical-align:middle;}.grid th:first-child,.grid td:first-child{padding-left:10px;}.grid tr.z td{background:rgba(255,255,255,0.03);}.grid tr:hover td{background:rgba(59,130,246,0.09);}.grid tr.last td{border-bottom:0;}.grid .num{text-align:right;white-space:nowrap;}.grid td.act{text-align:right;white-space:nowrap;}.grid td.act form{display:inline;}.sub{font-size:10px;color:#6b7483;}.mute{color:#4b5563;}.nw{white-space:nowrap;}.kvt{width:100%;border-collapse:collapse;}.kvt td{padding:6px 10px;border-bottom:1px solid #30353d;}.kvt tr:last-child td{border-bottom:0;}.kvt td.k{color:#9aa4b1;width:45%;}.kvt td.v{text-align:right;color:#e8ecf1;}.cb .kvt td{padding:5px 0;}.cb.flush .kvt td{padding:6px 10px;}.banner{padding:8px 12px;margin:0 0 10px 0;border:1px solid;border-left-width:4px;-webkit-border-radius:6px;-webkit-box-shadow:0 2px 6px rgba(0,0,0,0.3);}.b-ok{background:#15291c;border-color:#22c55e;color:#c3f2d3;}.b-err{background:#33191c;border-color:#ef4444;color:#ffd4d4;}.b-info{background:#172640;border-color:#3b82f6;color:#d3e3ff;}.b-warn{background:#33280f;border-color:#f59e0b;color:#ffe4b5;}form{margin:0;}.btn,input.btn{display:inline-block;padding:4px 12px;font-family:'Segoe UI',Tahoma,Verdana,Arial,sans-serif;font-size:11px;font-weight:bold;color:#fff;cursor:pointer;border:1px solid #2563eb;-webkit-border-radius:4px;background:#3b82f6;background:-webkit-gradient(linear,left top,left bottom,from(#4c8ff8),to(#2f72e0));-webkit-box-shadow:0 1px 2px rgba(0,0,0,0.4);text-shadow:0 -1px 0 rgba(0,0,0,0.25);margin:0;line-height:15px;}.btn:hover,input.btn:hover{color:#fff;background:#4c8ff8;background:-webkit-gradient(linear,left top,left bottom,from(#5c9bfa),to(#3b82f6));}.btn:active,input.btn:active{background:#2563eb;}.btn2,input.btn2{color:#e8ecf1;border-color:#4b5563;background:#3a414b;background:-webkit-gradient(linear,left top,left bottom,from(#434b57),to(#353b44));}.btn2:hover,input.btn2:hover{background:#4b5563;background:-webkit-gradient(linear,left top,left bottom,from(#4f5864),to(#404853));}.btn-d,input.btn-d{color:#ffb4b4;border-color:#7f2a2a;background:#3a1c1f;background:-webkit-gradient(linear,left top,left bottom,from(#45211f),to(#331819));}.btn-d:hover,input.btn-d:hover{color:#fff;border-color:#ef4444;background:#ef4444;background:-webkit-gradient(linear,left top,left bottom,from(#f05252),to(#d93636));}.btn-s,input.btn-s{padding:2px 9px;font-size:10px;}input,select,textarea{font-family:'Segoe UI',Tahoma,Verdana,Arial,sans-serif;font-size:12px;}.in,input.in,select.in,textarea.in{background:#15181c;color:#e8ecf1;border:1px solid #434b57;-webkit-border-radius:4px;padding:4px 6px;-webkit-box-shadow:inset 0 1px 2px rgba(0,0,0,0.35);}.in:focus{outline:none;border-color:#3b82f6;-webkit-box-shadow:0 0 0 2px rgba(59,130,246,0.25);}select.in{padding:3px 4px;}textarea.in{line-height:1.4;}.w100{width:100%;-webkit-box-sizing:border-box;box-sizing:border-box;}.field{margin:0 0 8px 0;}.field label{display:block;font-size:10px;font-weight:bold;letter-spacing:0.5px;text-transform:uppercase;color:#9aa4b1;margin:0 0 3px 0;}.fa{margin-top:8px;}.fa form{display:inline;}.hint{font-size:11px;color:#6b7483;margin-top:5px;}table.form{border-collapse:collapse;}table.form td{padding:0 10px 0 0;vertical-align:top;}table.form td.bottom{vertical-align:bottom;padding-bottom:9px;}.bar{height:6px;background:#15181c;border:1px solid #353b44;-webkit-border-radius:4px;overflow:hidden;}.bar div{height:6px;background:#3b82f6;background:-webkit-gradient(linear,left top,right top,from(#2563eb),to(#60a5fa));-webkit-border-radius:3px;}.bar.full div{background:#22c55e;background:-webkit-gradient(linear,left top,right top,from(#16a34a),to(#4ade80));}.pbar{display:inline-block;width:70px;vertical-align:middle;}.pct{font-size:11px;color:#9aa4b1;vertical-align:middle;}.tag{display:inline-block;white-space:nowrap;padding:0 7px;font-size:10px;line-height:16px;-webkit-border-radius:3px;background:#1f3a66;color:#9cc3ff;}.tag.yes{background:#15291c;color:#4ade80;}.tag.no{background:#2a2f37;color:#6b7483;}.dotx{display:inline-block;width:7px;height:7px;margin-right:5px;-webkit-border-radius:4px;background:#4b5563;}.dotx.on{background:#22c55e;-webkit-box-shadow:0 0 5px #22c55e;}.count{font-weight:bold;color:#fff;}.chips a.chip,a.chip{display:inline-block;margin:0 3px 5px 0;padding:3px 9px;font-size:11px;color:#cfd6df;background:#1f2329;border:1px solid #3a414b;-webkit-border-radius:11px;}a.chip:hover{color:#fff;border-color:#3b82f6;background:#1f3a66;}.filters{margin:0 0 10px 0;}a.pill{display:inline-block;margin:0 3px 4px 0;padding:2px 10px;font-size:11px;color:#9aa4b1;border:1px solid #3a414b;-webkit-border-radius:10px;}a.pill:hover{color:#fff;border-color:#4a5260;}a.pill.on{color:#fff;background:#1f3a66;border-color:#3b82f6;}.welcome{padding:12px 14px;margin:0 0 10px 0;border:1px solid #2d5394;-webkit-border-radius:7px;background:#1c2a42;background:-webkit-gradient(linear,left top,right bottom,from(#1f3a66),to(#1e2126));-webkit-box-shadow:0 2px 8px rgba(0,0,0,0.35);}.wt{font-size:15px;color:#fff;}.ws{color:#9aa4b1;margin-top:2px;}.wa{margin-top:10px;}.tiles{margin:0 -5px;}.tile{float:left;width:50%;}.tile.tl{clear:left;}.tile .card{margin:0 5px 10px 5px;}.tile .cb{padding:9px 9px 4px 9px;}.quest{padding:10px;border-bottom:1px solid #30353d;}.quest:last-child{border-bottom:0;}.q-t{font-size:13px;font-weight:bold;color:#fff;}.q-p{float:right;font-weight:bold;color:#9cc3ff;}.q-m{font-size:11px;color:#6b7483;margin:1px 0 6px 0;}.q-d{color:#c5cdd8;margin:7px 0 0 0;}.quest .bar{margin-top:4px;}ul.steps{margin:7px 0 0 0;padding:0;list-style:none;}ul.steps li{position:relative;padding:2px 0 2px 16px;color:#9aa4b1;}ul.steps li:before{content:'';position:absolute;left:2px;top:7px;width:6px;height:6px;border:1px solid #4b5563;-webkit-border-radius:4px;}ul.steps li.done{color:#6b7483;}ul.steps li.done:before{background:#22c55e;border-color:#22c55e;}ul.steps li.cur{color:#e8ecf1;}ul.steps li.cur:before{background:#3b82f6;border-color:#3b82f6;-webkit-box-shadow:0 0 5px #3b82f6;}.rewards{margin-top:7px;}.rl{font-size:10px;font-weight:bold;letter-spacing:1px;text-transform:uppercase;color:#6b7483;margin-right:4px;}.reward{display:inline-block;margin:0 3px 3px 0;padding:1px 8px;font-size:11px;color:#d9c7a8;background:#2f2a22;border:1px solid #4a3f2c;-webkit-border-radius:10px;}.q-a{margin-top:9px;}.q-a form{display:inline;}.empty{text-align:center;padding:26px 16px 24px 16px;}.ring{width:36px;height:36px;margin:0 auto 10px auto;border:2px solid #3a414b;-webkit-border-radius:20px;}.ring .dot{width:10px;height:10px;margin:13px auto 0 auto;background:#3b82f6;-webkit-border-radius:6px;-webkit-box-shadow:0 0 10px #3b82f6;}.et{font-size:14px;color:#e8ecf1;}.es{color:#9aa4b1;margin-top:3px;}#ft{padding:6px 12px 12px 12px;font-size:10px;color:#4b5563;}#ft a{color:#6b7483;}#ft a:hover{color:#9cc3ff;}#ft a.dev{color:#4b5563;}.fr{float:right;color:#3a414b;}pre.raw{margin:0;padding:10px;font-family:Consolas,'Courier New',monospace;font-size:10px;color:#9aa4b1;white-space:pre-wrap;word-wrap:break-word;}";
    }

    static Element child(Element element, String string) {
        if (element == null) {
            return null;
        }
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || string != null && !node.getNodeName().equals(string)) continue;
            return (Element)node;
        }
        return null;
    }

    static List<Element> children(Element element, String string) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        if (element == null) {
            return arrayList;
        }
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || string != null && !node.getNodeName().equals(string)) continue;
            arrayList.add((Element)node);
        }
        return arrayList;
    }

    static String textOfChild(Element element, String string) {
        Element element2 = ClanHtml.child(element, string);
        if (element2 == null) {
            return null;
        }
        if (element2.hasAttribute("Value")) {
            return element2.getAttribute("Value");
        }
        return element2.getTextContent();
    }

    static String firstText(Element element, String ... stringArray) {
        for (String string : stringArray) {
            String string2 = ClanHtml.findText(element, string);
            if (string2 == null) continue;
            return string2;
        }
        return "";
    }

    static String findText(Element element, String string) {
        if (element.getNodeName().equals(string) && ClanHtml.children(element, null).isEmpty()) {
            return element.hasAttribute("Value") ? element.getAttribute("Value") : element.getTextContent();
        }
        for (Element element2 : ClanHtml.children(element, null)) {
            Object object;
            if (ClanHtml.isTemplate(element2.getNodeName())) {
                String string2;
                object = ClanHtml.findElement(element2, "ObjectData");
                if (object == null || (string2 = ClanHtml.findText((Element)object, string)) == null) continue;
                return string2;
            }
            object = ClanHtml.findText(element2, string);
            if (object == null) continue;
            return object;
        }
        return null;
    }

    static int intOf(String string, int n) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (Exception exception) {
            return n;
        }
    }

    static {
        ClanHtml.empty(JOURNAL, 6, "No quests here yet", "Talk to a quest giver in any city or village - accepted quests show up here, grouped by faction.");
        ClanHtml.empty(JOURNAL, 7, "No quests for this faction", "Quests you take from this faction's quest givers are listed here.");
        ClanHtml.empty(JOURNAL, 9, "No achievements yet", "Achievements unlock as you fight, craft and explore Agon.");
        ClanHtml.empty(JOURNAL, 11, "You do not own a house", "Buy a house plot in a city to see its rooms and access list here.");
        ClanHtml.empty(JOURNAL, 14, "Nothing to meditate on", "Meditation trains skills while you are offline. Pick a skill once it is available.");
        ClanHtml.empty(JOURNAL, 17, "No notes yet", "Write your first note above - routes, prices, who owes you gold.");
        ClanHtml.empty(JOURNAL, 20, "No kills or deaths recorded", "Your fights against other players are listed here.");
        ClanHtml.empty(JOURNAL, 22, "No ganks recorded", "Fights where you were outnumbered (or outnumbered someone) show up here.");
        ClanHtml.empty(JOURNAL, 23, "No revives recorded", "Players you revive, and those who revive you, are listed here.");
        ClanHtml.empty(JOURNAL, 24, "No PvE records yet", "Monsters you defeat are counted here.");
        ClanHtml.empty(JOURNAL, 29, "No friends yet", "Send a friend request to someone you trust.");
        ClanHtml.empty(JOURNAL, 31, "No friend requests", "Requests other players send you appear here.");
        ClanHtml.empty(JOURNAL, 32, "No open requests", "Friend requests you sent are listed until they are answered.");
        ClanHtml.empty(JOURNAL, 33, "Nobody ignored", "Players you ignore are listed here.");
        ClanHtml.empty(JOURNAL, 37, "Nothing destroyed yet", "Ships, siege engines and buildings you destroy are counted here.");
        ClanHtml.empty(JOURNAL, 39, "Nothing crafted yet", "Items you craft are counted here.");
        ClanHtml.empty(JOURNAL, 42, "Nothing enchanted yet", "Items you enchant are listed here.");
        ClanHtml.empty(JOURNAL, 43, "No trade routes yet", "Trade runs between cities are listed here.");
        ClanHtml.empty(JOURNAL, 45, "No highscores yet", "Rankings fill in as players fight and craft.");
        ClanHtml.empty(JOURNAL, 54, "No faction highscores yet", "Faction rankings fill in as players fight and craft.");
        ClanHtml.empty(JOURNAL, 59, "No control points held", "Captured control points are listed here.");
        ClanHtml.empty(JOURNAL, 60, "Nobody else is online", "Players who are in the game right now are listed here.");
        ClanHtml.empty(CLAN, 13, "No members", "Members appear here once they join.");
        ClanHtml.empty(CLAN, 17, "No applications", "Players who apply to your clan are listed here.");
        ClanHtml.empty(CLAN, 33, "Kill-on-sight list is empty", "Add players your clan should attack on sight.");
        ClanHtml.empty(CLAN, 12, "Nobody is banned", "Players banned from the clan are listed here.");
        ClanHtml.empty(CLAN, 38, "No holdings yet", "Cities and hamlets your clan controls are listed here.");
        ClanHtml.empty(CLAN, 26, "No cities yet", "Cities your clan controls are listed here.");
        ClanHtml.empty(CLAN, 54, "No news", "Clan events are listed here.");
        ClanHtml.empty(CLAN, 58, "No clans yet", "Be the first: create a clan.");
        POLITICS = new String[]{"Enemy", "Wary", "Neutral", "Friend", "Allied"};
        BANK = new String[]{"Access to all", "Access to all but enemies", "Access to allies", "Access only to clan"};
        RANKS = new String[]{"NoMember", "Recruit", "Private", "Corporal", "Sergeant", "Lieutenant", "Captain", "Major", "Colonel", "General", "SupremeGeneral"};
        RACES = new String[]{"Unknown", "Human", "Dwarf", "Mirdain", "Alfar", "Mahirim", "Ork"};
        SKIP = new HashSet<String>(Arrays.asList("RequestID", "XSLName", "WebGateRequest", "RequestOwner", "RequestURI", "SessionKey", "ResultNode", "Data", "Menu", "MenuItem", "GetBanner", "GetMenu", "GetOverview", "PostData", "ClanID", "ReloadPage", "MemberActions", "VersionInformation", "ObjectName", "PluginCase", "Logout", "GameBrowserObject", "QuestFilter", "FightFilter", "GankReviveFilter", "TimeFilter", "OwnerFilter", "MeditationFilter"));
        LABELS = new HashMap<String, String>();
        String[] stringArray = new String[]{"FullName", "Player", "WeightValue", "Score", "TileName", "Location", "TimeData", "Time", "ClanName", "Clan", "MembersNumber", "Members", "RankName", "Rank", "StartCurrentUpdate", "Period start", "EndCurrentUpdate", "Period end", "NextUpdate", "Next update", "MeditationPointStatus", "Meditation points", "CurrentEnableMeditation", "Meditation on", "CurrentAutoMeditation", "Auto meditation", "AffiliationName", "Relation", "ResourceName", "Resource", "CityName", "City", "NoCities", "Cities", "NoHamlets", "Hamlets", "TotalFights", "Fights", "Loses", "Losses", "BankGold", "Gold in bank", "ComplexName", "Quest", "VendorName", "Quest giver", "CurrentAchieve", "Current achievement", "Achieve", "Achievement", "Achieves", "Achievements", "MenuItemName", "Page"};
        int n = 0;
        while (n + 1 < stringArray.length) {
            LABELS.put(stringArray[n], stringArray[n + 1]);
            n += 2;
        }
        PARENT = new HashMap<String, Integer>();
        ClanHtml.parent(JOURNAL, 6, 3, 4, 5, 7);
        ClanHtml.parent(JOURNAL, 9, 8);
        ClanHtml.parent(JOURNAL, 11, 10, 12);
        ClanHtml.parent(JOURNAL, 14, 13, 15);
        ClanHtml.parent(JOURNAL, 17, 16, 18);
        ClanHtml.parent(JOURNAL, 20, 19, 21);
        ClanHtml.parent(JOURNAL, 24, 25, 26, 27);
        ClanHtml.parent(JOURNAL, 29, 28, 35);
        ClanHtml.parent(JOURNAL, 31, 30, 34);
        ClanHtml.parent(JOURNAL, 37, 36, 38);
        ClanHtml.parent(JOURNAL, 39, 40, 41);
        ClanHtml.parent(JOURNAL, 45, 44, 46, 47, 48, 49, 50, 51, 52, 53);
        ClanHtml.parent(JOURNAL, 54, 55, 56, 57, 58);
        ClanHtml.parent(CLAN, 13, 14);
        ClanHtml.parent(CLAN, 15, 16);
        ClanHtml.parent(CLAN, 17, 18);
        ClanHtml.parent(CLAN, 19, 20);
        ClanHtml.parent(CLAN, 21, 22, 23);
        ClanHtml.parent(CLAN, 24, 25);
        ClanHtml.parent(CLAN, 26, 27, 28);
        ClanHtml.parent(CLAN, 30, 31);
        ClanHtml.parent(CLAN, 33, 34, 35);
        ClanHtml.parent(CLAN, 38, 39, 40, 41, 42, 43, 44, 45);
        ClanHtml.parent(CLAN, 46, 47, 48, 49, 50, 51, 52, 53);
        ClanHtml.parent(CLAN, 58, 56);
        ClanHtml.parent(CLAN, 59, 60);
        ClanHtml.parent(CLAN, 61, 62);
        ClanHtml.parent(CLAN, 76, 77, 78, 79);
        CSS_VERSION = Integer.toHexString(ClanHtml.css().hashCode());
    }

    static final class R {
        final Map<String, String> ctx;
        final String clanId;
        final int wr;
        final boolean journal;
        final Set<Element> used = new HashSet<Element>();
        final Map<String, List<String[]>> specs = new HashMap<String, List<String[]>>();
        String prefixMsg;
        int shown;

        R(Map<String, String> map2, String string, int n) {
            this.ctx = map2;
            this.clanId = string;
            this.wr = n;
            this.journal = ClanHtml.isJournal(map2);
        }
    }

    static final class Group {
        final String name;
        final Nav[] items;
        final int[] also;

        Group(String string, Nav[] navArray, int ... nArray) {
            this.name = string;
            this.items = navArray;
            this.also = nArray;
        }

        boolean has(int n) {
            for (Nav nav : this.items) {
                if (nav.req != n) continue;
                return true;
            }
            for (int n2 : this.also) {
                if (n2 != n) continue;
                return true;
            }
            return false;
        }
    }

    static final class Nav {
        final String label;
        final int req;
        final String[] kv;

        Nav(String string, int n, String ... stringArray) {
            this.label = string;
            this.req = n;
            this.kv = stringArray;
        }
    }
}

