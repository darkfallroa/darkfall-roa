// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFDarkfallConfig;

public class qjt {
    private static final String cfje = "chatnotificationcategories.xml";
    private static final Map cfjf = new LinkedHashMap();
    private static final Map cfjg = new HashMap();
    private static final Map cfjh = new HashMap();
    private static final Map cfji = new HashMap();
    private static final Set ckaa = new HashSet();
    private static final Map cswi = new HashMap();
    private static final Map cswj = new HashMap();
    private static final Set cfjj = new LinkedHashSet();
    private static final Map cfjk = new HashMap();
    private static final Set cfjl = new HashSet();
    private static final Set cswk = new LinkedHashSet();
    private static final Set cswl = new LinkedHashSet();
    private static final Map clcj = new HashMap();
    private static boolean jcl = false;
    private static final String[][] cfjm;
    private static final Set clpx;
    private static final Map ciyk;
    private static final String ciyl = "yourself";

    public static String cpf(String string) {
        if (string == null) {
            return null;
        }
        if (string.equals("Race Alliance")) {
            return "Faction";
        }
        if (string.startsWith("Race Alliance ")) {
            return "Faction " + string.substring("Race Alliance ".length());
        }
        if (string.equals("System Messages")) {
            return "System";
        }
        if (string.equals("All Chat")) {
            return "All";
        }
        return string;
    }

    private static void aai(String string, String string2, String string3) {
        cfjf.put(string, string2);
        cfjg.put(string, string3);
    }

    private static void aab(String string, String string2, String string3, String string4, String string5) {
        qjt.aaa(string, string2, string3, string4, string5, false);
    }

    private static void aaa(String string, String string2, String string3, String string4, String string5, boolean bl) {
        qjt.aaa(string, string2, string3, string4, string5, bl, null);
    }

    private static void aaa(String string, String string2, String string3, String string4, String string5, boolean bl, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        qjt.aai(string2, string3, string4);
        cfjh.put(string, string2);
        cfjj.add(string2);
        cfjk.put(string2, string5);
        if (bl) {
            cfjl.add(string2);
        }
        if (sFPlayerAccessLevelType != null) {
            clcj.put(string2, sFPlayerAccessLevelType);
        }
    }

    public static void uyy() {
        Object object;
        Object object2;
        if (jcl) {
            return;
        }
        jcl = true;
        String string = "xml-files/client/chat/chatnotificationcategories.xml";
        Document document = lrq.bfx(string);
        if (document == null) {
            return;
        }
        NodeList nodeList = document.getDocumentElement().getElementsByTagName("Category");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element = (Element)nodeList.item(i);
            object2 = element.getAttribute("Key");
            if (((String)object2).isEmpty()) continue;
            qjt.aai((String)object2, element.getAttribute("Label"), element.getAttribute("Color"));
        }
        NodeList nodeList2 = document.getDocumentElement().getElementsByTagName("Style");
        for (int i = 0; i < nodeList2.getLength(); ++i) {
            object2 = (Element)nodeList2.item(i);
            object = object2.getAttribute("Name");
            if (object == null || ((String)object).trim().isEmpty()) continue;
            double d = 0.0;
            try {
                d = Double.parseDouble(object2.getAttribute("Seconds"));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            float f = 0.0f;
            try {
                f = Float.parseFloat(object2.getAttribute("Scale"));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            cswj.put(((String)object).trim(), new rxg(((String)object).trim(), d, f, rxg.cpr(object2.getAttribute("Motion"))));
        }
        NodeList nodeList3 = document.getDocumentElement().getElementsByTagName("Type");
        for (int i = 0; i < nodeList3.getLength(); ++i) {
            object = (Element)nodeList3.item(i);
            String string2 = object.getAttribute("Name");
            String string3 = object.getAttribute("Category");
            if (!string2.isEmpty() && !string3.isEmpty()) {
                cfji.put(string2, string3);
            }
            if (!string2.isEmpty() && "true".equalsIgnoreCase(object.getAttribute("Onscreen"))) {
                ckaa.add(string2);
            }
            String string4 = object.getAttribute("Highlight");
            if (string2.isEmpty() || string4 == null || string4.trim().isEmpty()) continue;
            cswi.put(string2, string4.trim());
        }
    }

    private static String ccp(String string) {
        String string2 = (String)cfji.get(string);
        if (string2 != null) {
            return string2;
        }
        for (String[] stringArray : cfjm) {
            for (int i = 0; i < stringArray.length - 1; ++i) {
                if (!string.contains(stringArray[i])) continue;
                return stringArray[stringArray.length - 1];
            }
        }
        return "system";
    }

    public static String aaa(biz biz2, String string) {
        if (biz2.pje()) {
            return qjt.ccp(biz2.jtg.name());
        }
        if (biz2.pjh()) {
            return "private";
        }
        String string2 = (String)cfjh.get(string);
        return string2 != null ? string2 : "system";
    }

    public static boolean cer(String string) {
        return cfjh.containsKey(string) || clpx.contains(string);
    }

    public static String ccq(String string) {
        return (String)cfjh.get(string);
    }

    public static String ccr(String string) {
        String string2 = (String)cfjf.get(string);
        return string2 != null ? string2 : string;
    }

    public static String ccs(String string) {
        String string2 = (String)cfjg.get(string);
        return string2 != null ? string2 : "silver";
    }

    public static String cct(String string) {
        return (String)cfjk.get(string);
    }

    public static String ccu(String string) {
        for (Map.Entry entry : cfjk.entrySet()) {
            if (!((String)entry.getValue()).equals(string)) continue;
            return qjt.ccr((String)entry.getKey());
        }
        return null;
    }

    public static String ccv(String string) {
        for (Map.Entry entry : cfjk.entrySet()) {
            if (!((String)entry.getValue()).equals(string)) continue;
            return (String)entry.getKey();
        }
        return null;
    }

    public static List acm(String[] stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HashSet<String> hashSet = null;
        if (stringArray != null && stringArray.length > 0) {
            hashSet = new HashSet<String>();
            for (String string2 : stringArray) {
                hashSet.add(string2);
            }
        }
        boolean bl = SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.isGM();
        for (String string : cfjj) {
            String string2;
            string2 = (String)cfjk.get(string);
            if (string2 == null || (hashSet != null ? !hashSet.contains(string2) : !qjt.chf(string))) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static boolean aac(String string, String[] stringArray) {
        if (string == null || stringArray == null || stringArray.length == 0) {
            return true;
        }
        for (String string2 : stringArray) {
            if (!string2.equals(string)) continue;
            return true;
        }
        return false;
    }

    public static Set uza() {
        return cfjf.keySet();
    }

    public static boolean cdv(String string) {
        return cfjl.contains(string);
    }

    public static boolean vgd() {
        return SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.isGM();
    }

    public static Set vge() {
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        for (String string : qjt.uza()) {
            if (!qjt.chf(string)) continue;
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    public static Set yau() {
        return Collections.unmodifiableSet(cswl);
    }

    public static boolean chf(String string) {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = (SFPlayerAccessLevelType)((Object)clcj.get(string));
        if (sFPlayerAccessLevelType == null) {
            return !qjt.cdv(string) || qjt.vgd();
        }
        return SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.ordinal() >= sFPlayerAccessLevelType.ordinal();
    }

    public static SFPlayerAccessLevelType chg(String string) {
        return (SFPlayerAccessLevelType)((Object)clcj.get(string));
    }

    public static Set uzb() {
        return cfjj;
    }

    public static Set yav() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(cfjj);
        linkedHashSet.removeAll(cswk);
        return linkedHashSet;
    }

    public static Set vke() {
        return qjt.abj(qjt.uzb());
    }

    public static Set vvr() {
        return qjt.abj(qjt.uzc());
    }

    private static Set abj(Set set2) {
        Set set3 = qjt.vge();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
        for (String string : set2) {
            if (!set3.contains(string)) continue;
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    public static Set uzc() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(cfjf.keySet());
        linkedHashSet.removeAll(cfjj);
        return linkedHashSet;
    }

    public static List ccw(String string) {
        ArrayList<SFChatConstants$ChatNotificationType> arrayList = new ArrayList<SFChatConstants$ChatNotificationType>();
        for (SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType : SFChatConstants$ChatNotificationType.values()) {
            if (!qjt.ccp(sFChatConstants$ChatNotificationType.name()).equals(string)) continue;
            arrayList.add(sFChatConstants$ChatNotificationType);
        }
        return arrayList;
    }

    private static String aeg(String string, String string2) {
        char c = '^';
        char c2 = 'C';
        char c3 = 'N';
        return "" + c + c2 + string2 + c + string + c + c3 + c;
    }

    public static String aad(biz biz2, String string) {
        int n;
        int n2;
        if (string == null || biz2 == null || biz2.jti == null) {
            return string;
        }
        if (!biz2.pje()) {
            return string;
        }
        if (!qjt.chk(qjt.aaa(biz2, null))) {
            return string;
        }
        String[] stringArray = biz2.jti;
        String string2 = qjt.aac(biz2);
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            String string3 = stringArray[n2];
            if (string3 == null || string3.length() == 0) continue;
            String string4 = (String)ciyk.get(string3.toLowerCase());
            if (string4 == null && qjt.cex(string3)) {
                string4 = string2;
            } else if (string4 == null) {
                if (n2 != 0) continue;
                string4 = "gold";
            }
            if (string4 == null || (n = string.indexOf(string3)) < 0) continue;
            arrayList.add(new int[]{n, n + string3.length()});
            arrayList2.add(string4);
        }
        if (arrayList.isEmpty()) {
            return string;
        }
        if (string2 != null) {
            int n3;
            n2 = string.length();
            for (n3 = 0; n3 < arrayList.size(); ++n3) {
                n2 = Math.min(n2, ((int[])arrayList.get(n3))[0]);
            }
            if (n2 > 0) {
                n3 = qjt.acg(string, n2);
                if (n3 >= 0) {
                    int n4 = n3 + ciyl.length();
                    arrayList.add(new int[]{0, n3});
                    arrayList2.add(string2);
                    arrayList.add(new int[]{n3, n4});
                    arrayList2.add("gold");
                    if (n4 < n2) {
                        arrayList.add(new int[]{n4, n2});
                        arrayList2.add(string2);
                    }
                } else {
                    arrayList.add(new int[]{0, n2});
                    arrayList2.add(string2);
                }
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n5 = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            n = -1;
            for (int j = 0; j < arrayList.size(); ++j) {
                if (((int[])arrayList.get(j))[0] < n5 || n >= 0 && ((int[])arrayList.get(j))[0] >= ((int[])arrayList.get(n))[0]) continue;
                n = j;
            }
            if (n < 0) break;
            int[] nArray = (int[])arrayList.get(n);
            stringBuilder.append(string, n5, nArray[0]);
            stringBuilder.append(qjt.aeg(string.substring(nArray[0], nArray[1]), (String)arrayList2.get(n)));
            n5 = nArray[1];
            ((int[])arrayList.get((int)n))[0] = -1;
        }
        stringBuilder.append(string.substring(n5));
        return stringBuilder.toString();
    }

    private static int acg(String string, int n) {
        int n2 = string.toLowerCase().indexOf(ciyl);
        return n2 >= 0 && n2 + ciyl.length() <= n ? n2 : -1;
    }

    private static boolean cex(String string) {
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (Character.isDigit(c) || c == '.' || c == '-' || c == '+' || c == ',') continue;
            return false;
        }
        return true;
    }

    private static String aac(biz biz2) {
        String string = biz2.jtg.name();
        if (string.contains("HEAL") || string.contains("BOOST") || string.contains("RESTORE") || string.contains("GAIN") || string.contains("INCREASE")) {
            return "acid";
        }
        if (string.contains("DAMAGE") || string.contains("DRAIN") || string.contains("DEATH") || string.contains("KILL") || string.contains("DECREASE")) {
            return "red";
        }
        return null;
    }

    private static boolean chk(String string) {
        return "combat".equals(string) || "clankills".equals(string) || "partykills".equals(string);
    }

    private static boolean aad(biz biz2) {
        if (biz2 == null || biz2.jtk == null) {
            return false;
        }
        if (biz2.jtk.equals("<self>")) {
            return true;
        }
        String string = SFClientStateInfo.kaj().awb();
        return string != null && biz2.jtk.equalsIgnoreCase(string);
    }

    public static String aaa(biz biz2, String string, String string2) {
        return qjt.aaa(biz2, string, string2, null);
    }

    private static boolean aaf(biz biz2, String string) {
        return biz2.pje() && "quest".equals(string) && biz2.jtk != null && !biz2.jtk.isEmpty();
    }

    public static String aaa(biz biz2, String string, String string2, qju qju2) {
        String string3;
        Set set2;
        String string4 = qjt.aaa(biz2, string);
        if (string4.equals("private") && string != null && string2.equals(string.toLowerCase().replaceAll(" ", "_"))) {
            return "";
        }
        if (qju2 != null && (set2 = qju2.uzf()).size() == 1 && set2.contains(string4) && !qjt.aaf(biz2, string4)) {
            return "";
        }
        set2 = biz2.pje() ? biz2.jtg.name() : null;
        String string5 = string3 = set2 != null ? qjs.cfjb.ccl((String)((Object)set2)) : null;
        if (string3 == null) {
            string3 = qjs.cfjb.ccl(string4);
        }
        if (string3 == null) {
            string3 = qjt.ccs(string4);
        }
        Object object = string4.equals("private") ? "PM" + (qjt.aad(biz2) ? ">" : "<") : (qjt.aaf(biz2, string4) ? biz2.jtk : qjt.ccr(string4));
        char c = '^';
        char c2 = 'C';
        char c3 = 'N';
        String string6 = "" + c + c2 + string3 + c + "[" + (String)object + "]" + c + c3 + c;
        String string7 = qjt.aae(biz2, string4);
        if (string7 != null) {
            string6 = string6 + c + c2 + "silver" + c + "[" + string7 + "]" + c + c3 + c;
        }
        return string6 + " ";
    }

    private static String aae(biz biz2, String string) {
        if (!qjt.chk(string) || !biz2.pje() || biz2.jtg == null) {
            return null;
        }
        return biz2.jtg.name().contains("SELF") ? "Self" : "Others";
    }

    public static boolean cfs(String string) {
        qjt.uyy();
        return string != null && ckaa.contains(string);
    }

    public static String cpg(String string) {
        qjt.uyy();
        return string == null ? null : (String)cswi.get(string);
    }

    public static rxg cph(String string) {
        return qjt.cpi(qjt.cpg(string));
    }

    public static rxg cpi(String string) {
        qjt.uyy();
        if (string == null) {
            return null;
        }
        rxg rxg2 = (rxg)cswj.get(string);
        return rxg2 != null ? rxg2 : rxg.cswz;
    }

    static {
        qjt.aab("Public", "say", "Public", "white", "say");
        qjt.aab("Clan", "clan_say", "Clan", "green", "say_clan");
        qjt.aab("Clan Officers", "clan_officers", "Officers", "green", "say_clan_officers");
        qjt.aab("Clan Alliance", "clan_alliance", "Clan Allies", "acid", "say_clan_alliance");
        qjt.aab("Party", "party", "Party", "blue", "say_party");
        qjt.aab("Trade", "trade", "Trade", "gold", "say_trade");
        if (SFChatConstants.RaceChatEnabled) {
            qjt.aab("Race", "race", "Race", "purple", "say_race");
        } else {
            cswl.add("race");
        }
        qjt.aab("Race Alliance", "race_alliance", "Faction", "light purple", "say_alliance");
        qjt.aaa("GM", "gm", "GM", "red", "say_gm", true, SFPlayerAccessLevelType.TRAINEE);
        qjt.aaa("Admins", "admins", "Admins", "red", "say_admin", true, SFPlayerAccessLevelType.ADMIN);
        qjt.aaa("Master GM", "mgm", "Master GM", "red", "say_mgm", true, SFPlayerAccessLevelType.MASTER);
        qjt.aab("New Players", "newplayers", "Help", "cyan", "say_newplayers");
        qjt.aab("Chaos Racial", "chaos", "Chaos", "light red", "say_chaos");
        qjt.aab("Recruitment", "recruitment", "Recruitment", "orange", "say_recruitment");
        qjt.aaa("Global", "global", "Global", "yellow", "say_global", true, SFPlayerAccessLevelType.EXPERIENCED);
        for (SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel : SFChatConstants$GMRaceChannel.values()) {
            if (!sFChatConstants$GMRaceChannel.isAvailable()) {
                cswl.add(sFChatConstants$GMRaceChannel.CategoryKey);
                continue;
            }
            String string = qjt.cpf(sFChatConstants$GMRaceChannel.displayTarget());
            qjt.aaa(sFChatConstants$GMRaceChannel.displayTarget(), sFChatConstants$GMRaceChannel.CategoryKey, string, sFChatConstants$GMRaceChannel.isAlliance() ? "light purple" : "purple", sFChatConstants$GMRaceChannel.Command, true, SFPlayerAccessLevelType.GAME_MASTER_01);
            cswk.add(sFChatConstants$GMRaceChannel.CategoryKey);
        }
        qjt.aai("private", "Private", "darkfall");
        cfjj.add("private");
        qjt.aai("clankills", "Clan Kills", "green");
        qjt.aai("partykills", "Party Kills", "blue");
        qjt.aai("worldevents", "World Event", "yellow");
        qjt.aai("eventupdates", "Active Event", "orange");
        qjt.aai("combat", "Combat", "red");
        qjt.aai("inventory", "Inventory", "silver");
        qjt.aai("market", "Market", "gold");
        qjt.aai("bindstone", "Travel", "cyan");
        qjt.aai("quest", "Quests", "gold");
        qjt.aai("skill", "Skills", "blue");
        qjt.aai("xp", "XP Gain", "acid");
        qjt.aai("prosperity", "Prosperity", "gold");
        qjt.aai("social", "Social", "acid");
        qjt.aai("clan", "Holdings", "green");
        qjt.aai("alignment", "Alignment", "light purple");
        qjt.aai("system", "System", "silver");
        cfjm = new String[][]{{"XP_GAIN", "xp"}, {"PROSPERITY", "STRUCTURE_BUILT", "prosperity"}, {"VILLAGE", "CONTROL_POINT", "FORTRESS", "TRADE_ROUTE", "RESOURCE_MINE", "WORLD_EVENT", "worldevents"}, {"DAMAGE", "DEATH", "HEAL", "DRAIN", "GANK", "REVIVE", "MARKED", "MODIFIER", "combat"}, {"INVENTORY", "inventory"}, {"MARKET", "market"}, {"BINDSTONE", "bindstone"}, {"QUEST", "TASK", "quest"}, {"SKILL", "ATTRIBUTE", "RESEARCH", "skill"}, {"SOCIAL", "FRIEND", "social"}, {"CONQUEST", "CLAN", "GLYPH", "clan"}, {"ALIGNMENT", "alignment"}};
        clpx = new LinkedHashSet<String>(Arrays.asList("ClanKills", "PartyKills"));
        ciyk = new HashMap();
        ciyk.put("health", "red");
        ciyk.put("stamina", "yellow");
        ciyk.put("mana", "cyan");
    }
}

