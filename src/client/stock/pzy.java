// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class pzy {
    private static final nmk ccnt = new nmk(0, 1);

    public static List uqr() {
        Document document;
        ArrayList arrayList = ner.rzj();
        String string = "xml-files/server/nodevault/nodevaults.xml";
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, ccnt);
        }
        catch (acf acf2) {
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName("SFNodeVault");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            NamedNodeMap namedNodeMap = node.getAttributes();
            if (namedNodeMap == null) continue;
            pzw pzw2 = new pzw();
            pzw2.setName(pzy.aaa(namedNodeMap, "Name"));
            pzw2.aev(pzy.aaa(namedNodeMap, "CityName"));
            String string2 = pzy.aaa(namedNodeMap, "NodeResource");
            int n = -1;
            if (string2 != null && (n = SFGamelogicInfo.sby().arm(string2)) <= 0) {
                n = -1;
            }
            pzw2.efs(n);
            pzw2.akk(pzy.aaa(namedNodeMap, "Fill100", 1000.0));
            pzw2.akl(pzy.aaa(namedNodeMap, "OverfillCeiling", 1500.0));
            pzw2.akm(pzy.aaa(namedNodeMap, "DecayPerSec", 0.5));
            pzw2.eft(pzy.aaa(namedNodeMap, "OpenTelegraphSecs", 600));
            pzw2.akn(pzy.aaa(namedNodeMap, "HarvestWeight", 1.0));
            pzw2.ako(pzy.aaa(namedNodeMap, "MobKillWeight", 1.0));
            pzw2.efv(pzy.aaa(namedNodeMap, "ResiegeCooldownSecs", 0));
            pzw2.efu(pzy.aab(namedNodeMap, "LootSpawnResource", "r_WE Leenspar Mine", pzw2.getName()));
            pzw2.cer(pzy.aab(namedNodeMap, "LootResource", "r_leenspar ore", pzw2.getName()));
            pzw2.efy(pzy.aaa(namedNodeMap, "PostEmptyCooldownSecs", 0));
            pzw2.akp(pzy.aaa(namedNodeMap, "MapPublicPercent", 90.0));
            pzy.aaa(node, pzw2);
            arrayList.add(pzw2);
        }
        nhv.aav(3, "SFNodeVaultConfigParser", "NodeVault: loaded " + arrayList.size());
        return arrayList;
    }

    private static String aaa(NamedNodeMap namedNodeMap, String string) {
        Node node = namedNodeMap.getNamedItem(string);
        return node == null ? null : node.getNodeValue();
    }

    private static double aaa(NamedNodeMap namedNodeMap, String string, double d) {
        String string2 = pzy.aaa(namedNodeMap, string);
        return string2 == null ? d : Double.parseDouble(string2);
    }

    private static int aaa(NamedNodeMap namedNodeMap, String string, int n) {
        String string2 = pzy.aaa(namedNodeMap, string);
        return string2 == null ? n : Integer.parseInt(string2);
    }

    private static void aaa(Node node, pzw pzw2) {
        NodeList nodeList = node.getChildNodes();
        if (nodeList == null) {
            return;
        }
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            int n4;
            String string;
            NamedNodeMap namedNodeMap;
            Node node2 = nodeList.item(i);
            if (node2 == null || node2.getNodeType() != 1 || (namedNodeMap = node2.getAttributes()) == null) continue;
            String string2 = node2.getNodeName();
            if ("HarvestResource".equals(string2)) {
                string = pzy.aaa(namedNodeMap, "resource");
                int n5 = n4 = string == null ? -1 : SFGamelogicInfo.sby().arm(string);
                if (n4 <= 0) continue;
                pzw2.aah(n4, pzy.aaa(namedNodeMap, "percent", 0.0));
                ++n;
                continue;
            }
            if ("MobTier".equals(string2)) {
                string = pzy.aaa(namedNodeMap, "tier");
                n4 = pzy.bza(string);
                if (n4 <= 0) continue;
                pzw2.aai(n4, pzy.aaa(namedNodeMap, "percent", 0.0));
                ++n2;
                continue;
            }
            if (!"Payout".equals(string2)) continue;
            string = pzy.aaa(namedNodeMap, "resource");
            int n6 = n4 = string == null ? -1 : SFGamelogicInfo.sby().arm(string);
            if (n4 <= 0) {
                // empty if block
            }
            int n7 = pzy.aaa(namedNodeMap, "at100", 0);
            int n8 = pzy.aaa(namedNodeMap, "at150", 0);
            pzw2.aaa(new pzx(n4, n7, n8));
            ++n3;
        }
    }

    private static int bza(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.trim().toUpperCase();
        if ("VERY_EASY".equals(string2)) {
            return SFResourceConstants.uph;
        }
        if ("EASY".equals(string2)) {
            return SFResourceConstants.upi;
        }
        if ("MEDIUM".equals(string2)) {
            return SFResourceConstants.upj;
        }
        if ("HARD".equals(string2)) {
            return SFResourceConstants.upk;
        }
        if ("VERY_HARD".equals(string2)) {
            return SFResourceConstants.upl;
        }
        if ("BOSS".equals(string2)) {
            return SFResourceConstants.upm;
        }
        if ("CHAMPION".equals(string2)) {
            return SFResourceConstants.upo;
        }
        if ("DUNGEON".equals(string2)) {
            return SFResourceConstants.upn;
        }
        return -1;
    }

    private static int aab(NamedNodeMap namedNodeMap, String string, String string2, String string3) {
        int n;
        String string4 = pzy.aaa(namedNodeMap, string);
        if (string4 == null || string4.trim().isEmpty()) {
            string4 = string2;
        }
        if ((n = SFGamelogicInfo.sby().arm(string4)) <= 0) {
            return -1;
        }
        return n;
    }
}

