// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class pzn {
    private static final nmk cclr = new nmk(0, 1);

    public static pzm ulm() {
        Object object;
        int n;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Document document;
        pzm pzm2 = new pzm();
        String string = "xml-files/server/clantasks/clantasks.xml";
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, cclr);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFClanTaskConfigParser", "parseClanTaskConfig() Failed to load: " + string + " - using built-in defaults");
            return pzm2;
        }
        NodeList nodeList = document.getElementsByTagName("Tier");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            object5 = nodeList.item(i);
            object4 = object5.getAttributes();
            if (object4 == null) continue;
            String string2 = pzn.aaa((NamedNodeMap)object4, "Name");
            int n2 = pzn.aaa((NamedNodeMap)object4, "Index", -1);
            if (n2 < 0 || n2 >= 7) continue;
            pzm2.akn(n2, pzn.aaa((NamedNodeMap)object4, "KillTarget", pzm2.ees(n2)));
            pzm2.ako(n2, pzn.aaa((NamedNodeMap)object4, "RewardPoints", pzm2.eet(n2)));
            pzm2.akp(n2, pzn.aaa((NamedNodeMap)object4, "RewardPlatinum", pzm2.eeu(n2)));
        }
        NodeList nodeList2 = document.getElementsByTagName("Maintenance");
        if (nodeList2.getLength() > 0 && (object5 = nodeList2.item(0).getAttributes()) != null) {
            pzm2.eev(pzn.aaa((NamedNodeMap)object5, "CityCost", pzm2.ulg()));
            pzm2.eew(pzn.aaa((NamedNodeMap)object5, "HamletCost", pzm2.ulh()));
        }
        if ((object5 = document.getElementsByTagName("Resets")).getLength() > 0 && (object4 = object5.item(0).getAttributes()) != null) {
            pzm2.eex(pzn.aaa((NamedNodeMap)object4, "DailyHourUTC", pzm2.uli()));
            pzm2.eey(pzn.aaa((NamedNodeMap)object4, "WeeklyDayUTC", pzm2.ulj()));
            pzm2.eez(pzn.aaa((NamedNodeMap)object4, "WeeklyHourUTC", pzm2.ulk()));
        }
        object4 = document.getElementsByTagName("GatherResource");
        for (int i = 0; i < object4.getLength(); ++i) {
            NamedNodeMap namedNodeMap = object4.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            object3 = pzn.aaa(namedNodeMap, "Name");
            object2 = pzn.aaa(namedNodeMap, "Tier");
            if (object3 == null || ((String)object3).isEmpty() || object2 == null) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() GatherResource entry missing Name/Tier attribute, skipping");
                continue;
            }
            int n3 = pzn.aaa(namedNodeMap, "Amount", 0);
            if (((String)object2).equalsIgnoreCase("daily")) {
                pzm2.aac(5, (String)object3, n3);
                continue;
            }
            if (((String)object2).equalsIgnoreCase("weekly")) {
                pzm2.aac(6, (String)object3, n3);
                continue;
            }
            nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() GatherResource '" + (String)object3 + "' has unknown Tier '" + (String)object2 + "' (expected daily/weekly), skipping");
        }
        NodeList nodeList3 = document.getElementsByTagName("TierPin");
        for (int i = 0; i < nodeList3.getLength(); ++i) {
            object3 = nodeList3.item(i).getAttributes();
            if (object3 == null) continue;
            object2 = pzn.aaa((NamedNodeMap)object3, "Name");
            String string3 = pzn.aaa((NamedNodeMap)object3, "Tier");
            if (object2 == null || ((String)object2).isEmpty() || string3 == null || string3.isEmpty()) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() TierPin entry missing Name/Tier attribute, skipping");
                continue;
            }
            n = -1;
            for (int j = 0; j < pzm.cclh.length; ++j) {
                if (!string3.equalsIgnoreCase(pzm.cclh[j])) continue;
                n = j;
                break;
            }
            if (n < 0) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() TierPin '" + (String)object2 + "' has unknown Tier '" + string3 + "', skipping");
                continue;
            }
            pzm2.acj((String)object2, n);
        }
        NodeList nodeList4 = document.getElementsByTagName("MobTarget");
        for (int i = 0; i < nodeList4.getLength(); ++i) {
            object2 = nodeList4.item(i).getAttributes();
            if (object2 == null) continue;
            String string4 = pzn.aaa((NamedNodeMap)object2, "Name");
            n = pzn.aaa((NamedNodeMap)object2, "Amount", 0);
            if (string4 == null || string4.isEmpty() || n <= 0) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() MobTarget entry missing Name or a positive Amount, skipping");
                continue;
            }
            pzm2.acs(string4, n);
        }
        NodeList nodeList5 = document.getElementsByTagName("ExcludedMob");
        for (int i = 0; i < nodeList5.getLength(); ++i) {
            String string5;
            NamedNodeMap namedNodeMap = nodeList5.item(i).getAttributes();
            if (namedNodeMap == null || (string5 = pzn.aaa(namedNodeMap, "Name")) == null || string5.isEmpty()) continue;
            pzm2.bzn(string5);
        }
        NodeList nodeList6 = document.getElementsByTagName("MobFamilies");
        if (nodeList6.getLength() > 0) {
            NamedNodeMap namedNodeMap = nodeList6.item(0).getAttributes();
            String string6 = namedNodeMap != null ? pzn.aaa(namedNodeMap, "Enabled") : null;
            pzm2.bwh("true".equalsIgnoreCase(string6));
            String string7 = namedNodeMap != null ? pzn.aaa(namedNodeMap, "ShowMembers") : null;
            pzm2.bwi("true".equalsIgnoreCase(string7));
        }
        NodeList nodeList7 = document.getElementsByTagName("SingleMobBranch");
        for (int i = 0; i < nodeList7.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList7.item(i).getAttributes();
            Object object6 = object = namedNodeMap != null ? pzn.aaa(namedNodeMap, "Name") : null;
            if (object == null || ((String)object).isEmpty()) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() SingleMobBranch entry missing Name, skipping");
                continue;
            }
            pzm2.cju((String)object);
        }
        NodeList nodeList8 = document.getElementsByTagName("NotAFamily");
        for (int i = 0; i < nodeList8.getLength(); ++i) {
            String string8;
            object = nodeList8.item(i).getAttributes();
            String string9 = string8 = object != null ? pzn.aaa((NamedNodeMap)object, "Name") : null;
            if (string8 == null || string8.isEmpty()) {
                nhv.aav(4, "SFClanTaskConfigParser", "parseClanTaskConfig() NotAFamily entry missing Name, skipping");
                continue;
            }
            pzm2.cjv(string8);
        }
        NodeList nodeList9 = document.getElementsByTagName("Capital");
        if (nodeList9.getLength() > 0 && (object = nodeList9.item(0).getAttributes()) != null) {
            pzm2.bwj("true".equalsIgnoreCase(pzn.aaa((NamedNodeMap)object, "Enabled")));
            pzm2.bfg(pzn.aaa((NamedNodeMap)object, "Radius", pzm2.wtb()));
            pzm2.bfh(pzn.aaa((NamedNodeMap)object, "MinPresence", pzm2.wtc()));
            pzm2.exf(pzn.aaa((NamedNodeMap)object, "MinCandidates", pzm2.wtd()));
            pzm2.exg(pzn.aaa((NamedNodeMap)object, "CooldownDays", pzm2.wte()));
        }
        nhv.aav(3, "SFClanTaskConfigParser", "ClanTaskConfig: loaded");
        return pzm2;
    }

    private static String aaa(NamedNodeMap namedNodeMap, String string) {
        Node node = namedNodeMap.getNamedItem(string);
        return node == null ? null : node.getNodeValue();
    }

    private static int aaa(NamedNodeMap namedNodeMap, String string, int n) {
        String string2 = pzn.aaa(namedNodeMap, string);
        if (string2 == null) {
            return n;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFClanTaskConfigParser", "parseInt() Attribute '" + string + "' has malformed value '" + string2 + "', falling back to default " + n);
            return n;
        }
    }

    private static float aaa(NamedNodeMap namedNodeMap, String string, float f) {
        String string2 = pzn.aaa(namedNodeMap, string);
        if (string2 == null) {
            return f;
        }
        try {
            return Float.parseFloat(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFClanTaskConfigParser", "parseFloat() Attribute '" + string + "' has malformed value '" + string2 + "', falling back to default " + f);
            return f;
        }
    }
}

