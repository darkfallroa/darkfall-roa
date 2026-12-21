// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class qxi {
    public static final nmk cjud = new nmk(0, 1, 0);
    public static final String cjue = "EffectivenessScalingEnabled";
    public static final String cjuf = "MaxPowerReduction";
    public static final String cjug = "ScalingStartLossFraction";
    public static final String cjuh = "RepairServiceEnabled";
    public static final String cjui = "RepairWearEnabled";
    public static final String cjuj = "RepairCostMultiplier";
    public static final String cjuk = "MinimumRepairCost";
    public static final String cjul = "RepairWearFraction";
    public static final String cjum = "WornOutFloorFraction";
    public static final String cjun = "RepairRateLimitSeconds";
    public static final String cjuo = "RepairCostTierMultiplier";
    public static final String cjup = "RankCostMultiplier";
    public static final String cxgj = "EnchantMaterialValue";
    public static final String cjuq = "resourceTypeName";
    public static final String cjur = "minRank";
    public static final String cxgk = "minQuality";
    public static final String cjus = "value";
    public static final String cjut = "SFItemDurabilityConfigurationInfoParser";

    public void cfo(String string) {
        if (string == null) {
            throw new ach("filePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, cjud);
            qwv qwv2 = SFGamelogicInfo.vva();
            qwv2.buj(Boolean.valueOf(this.aaf(document, cjue, "false")));
            qwv2.buk(Boolean.valueOf(this.aaf(document, cjuh, "false")));
            qwv2.bul(Boolean.valueOf(this.aaf(document, cjui, "false")));
            qwv2.bec(Float.valueOf(this.aaf(document, cjuj, "1.0")).floatValue());
            qwv2.bed(Float.valueOf(this.aaf(document, cjuk, "1.0")).floatValue());
            qwv2.bee(Float.valueOf(this.aaf(document, cjul, "0.0")).floatValue());
            qwv2.bef(Float.valueOf(this.aaf(document, cjum, "0.0")).floatValue());
            qwv2.beg(Float.valueOf(this.aaf(document, cjun, "1.0")).floatValue());
            this.aaa(document, cjuf, qwv2, true);
            this.aaa(document, cjug, qwv2, false);
            this.aaa(document, qwv2);
            this.aab(document, qwv2);
            this.aac(document, qwv2);
            nhv.aav(2, cjut, "Parsed: " + String.valueOf(qwv2));
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private void aaa(Document document, String string, qwv qwv2, boolean bl) {
        NodeList nodeList = document.getElementsByTagName(string);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            Node node = namedNodeMap.getNamedItem(cjus);
            if (node == null) continue;
            float f = Float.valueOf(node.getNodeValue()).floatValue();
            Node node2 = namedNodeMap.getNamedItem(cjuq);
            if (node2 == null) {
                if (bl) {
                    qwv2.bea(f);
                    continue;
                }
                qwv2.beb(f);
                continue;
            }
            Integer n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
            if (n == null || n <= 0) {
                nhv.acz(cjut, "Unknown resourceTypeName '" + node2.getNodeValue() + "' for tag " + string);
                continue;
            }
            if (bl) {
                qwv2.vuj().add(new nhz(n, Float.valueOf(f)));
                continue;
            }
            qwv2.vuk().add(new nhz(n, Float.valueOf(f)));
        }
    }

    private void aaa(Document document, qwv qwv2) {
        NodeList nodeList = document.getElementsByTagName(cjuo);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            Node node = namedNodeMap.getNamedItem(cjus);
            if (node == null) continue;
            Node node2 = namedNodeMap.getNamedItem(cjuq);
            if (node2 == null) {
                nhv.acz(cjut, "Ignoring RepairCostTierMultiplier without a resourceTypeName; the default is fixed at 1.0");
                continue;
            }
            Integer n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
            if (n == null || n <= 0) {
                nhv.acz(cjut, "Unknown resourceTypeName '" + node2.getNodeValue() + "' for tag RepairCostTierMultiplier");
                continue;
            }
            qwv2.vur().add(new nhz(n, Float.valueOf(node.getNodeValue())));
        }
    }

    private void aab(Document document, qwv qwv2) {
        NodeList nodeList = document.getElementsByTagName(cjup);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            Node node = namedNodeMap.getNamedItem(cjur);
            Node node2 = namedNodeMap.getNamedItem(cjus);
            if (node == null || node2 == null) continue;
            qwv2.vut().add(new nhz(Float.valueOf(node.getNodeValue()), Float.valueOf(node2.getNodeValue())));
        }
    }

    private void aac(Document document, qwv qwv2) {
        NodeList nodeList = document.getElementsByTagName(cxgj);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            Node node = namedNodeMap.getNamedItem(cxgk);
            Node node2 = namedNodeMap.getNamedItem(cjus);
            if (node == null || node2 == null) continue;
            qwv2.wwe().add(new nhz(Float.valueOf(node.getNodeValue()), Float.valueOf(node2.getNodeValue())));
        }
    }

    private String aaf(Document document, String string, String string2) {
        NodeList nodeList = document.getElementsByTagName(string);
        if (nodeList.getLength() != 1) {
            return string2;
        }
        NamedNodeMap namedNodeMap = nodeList.item(0).getAttributes();
        Node node = namedNodeMap.getNamedItem(cjus);
        if (node == null) {
            return string2;
        }
        return node.getNodeValue();
    }
}

