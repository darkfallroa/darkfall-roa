// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lsg {
    public static final nmk bhrb = new nmk(0, 1, 0);
    public static String bhrc = "EnabledInBlueTile";
    public static String bhrd = "EnabledInYellowTile";
    public static String bhre = "EnabledInRedTile";
    public static final String cxgg = "EnabledInForeignCapitalTile";
    public static final String bhrf = "CooldownInSeconds";
    public static final String bhrg = "LostDurabilityFraction";
    public static final String bhrh = "TimeSinceItemLastAttached";
    public static final String bhri = "UseFractionOfCurrentDurabilityStrategy";
    public static final String bhrj = "MinimumDurability";
    public static final String bhrk = "resourceTypeName";
    public static final String cjua = "DestroyEnabled";
    public static final String cjub = "DestroyChanceOnDeath";
    public static final String cjuc = "MaxItemsDestroyedPerDeath";
    public static final String cxgh = "DestroyOnlyOnPvpDeath";
    public static final String cxgi = "SpareGearOnAllyKill";
    public static final String bhrl = "value";
    public static final String bhrm = "SFDurabilityLossOnGankConfigurationInfoParser";

    public void bgg(String string) {
        if (string == null) {
            throw new ach("filePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrb);
        try {
            ccr ccr2 = SFGamelogicInfo.sey();
            ccr2.ahe(Float.valueOf(this.aae(document, bhrg)).floatValue());
            ccr2.ahd(Float.valueOf(this.aae(document, bhrf)).floatValue());
            ccr2.adu(Double.valueOf(this.aae(document, bhrh)));
            ccr2.aks(Boolean.valueOf(this.aae(document, bhri)));
            ccr2.akr(Boolean.valueOf(this.aae(document, bhrc)));
            ccr2.akp(Boolean.valueOf(this.aae(document, bhrd)));
            ccr2.akq(Boolean.valueOf(this.aae(document, bhre)));
            ccr2.bwn(Boolean.valueOf(this.aae(document, cxgg, "false")));
            ccr2.bui(Boolean.valueOf(this.aae(document, cjua, "false")));
            ccr2.bdz(Float.valueOf(this.aae(document, cjub, "0.0")).floatValue());
            ccr2.epf(Integer.valueOf(this.aae(document, cjuc, "-1")));
            ccr2.bwo(Boolean.valueOf(this.aae(document, cxgh, "true")));
            ccr2.bwp(Boolean.valueOf(this.aae(document, cxgi, "true")));
            NodeList nodeList = document.getElementsByTagName(bhrj);
            if (nodeList.getLength() == 0) {
                throw new acf("Missing minimum durability config!");
            }
            for (int i = 0; i < nodeList.getLength(); ++i) {
                nhz nhz2 = this.abz(nodeList.item(i));
                if (nhz2.getFirst() == null) {
                    ccr2.ahf(((Float)nhz2.shb()).floatValue());
                    continue;
                }
                ccr2.flt().add(nhz2);
            }
            nhv.aav(2, bhrm, "Parsed: " + String.valueOf(ccr2));
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private nhz abz(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Integer n = null;
        Node node2 = namedNodeMap.getNamedItem(bhrk);
        if (node2 != null) {
            n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
        }
        Float f = Float.valueOf(namedNodeMap.getNamedItem(bhrl).getNodeValue());
        return new nhz(n, f);
    }

    private String aae(Document document, String string) {
        Node node = this.aaf(document, string);
        NamedNodeMap namedNodeMap = node.getAttributes();
        return namedNodeMap.getNamedItem(bhrl).getNodeValue();
    }

    private String aae(Document document, String string, String string2) {
        NodeList nodeList = document.getElementsByTagName(string);
        if (nodeList.getLength() != 1) {
            return string2;
        }
        NamedNodeMap namedNodeMap = nodeList.item(0).getAttributes();
        Node node = namedNodeMap.getNamedItem(bhrl);
        if (node == null) {
            return string2;
        }
        return node.getNodeValue();
    }

    private Node aaf(Document document, String string) {
        NodeList nodeList = document.getElementsByTagName(string);
        if (nodeList.getLength() != 1) {
            nhv.acz(bhrm, String.format("Non single node with tag %s, found %d.", string, nodeList.getLength()));
            throw new acf("Parsing failed");
        }
        return nodeList.item(0);
    }
}

