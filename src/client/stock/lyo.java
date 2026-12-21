// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lyo {
    public static final String bipe = "SFXML";
    public static final String bipf = "PrimaryResourceType";
    public static final String bipg = "MineRegrowRate";
    public static final String biph = "MineMaxQuantity";
    public static final String bipi = "PrimaryResourceTypeMaxDeliver";
    public static final String bipj = "MineResourceInitialValue";
    public static final String bipk = "SecondaryResourceType";
    public static final String bipl = "SecondaryResourceTypesMaxDeliver";
    public static final String bipm = "SecondaryResourceTypeRandomChance";
    public static final String bipn = "IsRareMine";
    public static final String bipo = "RareResourceType";
    public static final String bipp = "RareResourceTypeMaxDeliver";
    public static final String bipq = "RareResourceTypeRandomChance";
    public static final String bipr = "RareMineMaxQuantity";
    public static final String bips = "SFMineInfo";
    public static final nmk bipt = new nmk(0, 1, 0);

    public void bkr(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bipt);
        try {
            NodeList nodeList = document.getElementsByTagName(bips);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdq();
            bbg bbg2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                bbg2 = null;
                try {
                    bbg2 = this.alf(nodeList.item(i));
                    string2 = SFGamelogicInfo.sby().dww(bbg2.cnt());
                    if (map2.containsKey(new Integer(bbg2.cnt()))) {
                        throw new acf("A Mine with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(bbg2.cnt()), bbg2);
                    continue;
                }
                catch (acf acf2) {
                    if (bbg2 != null && string2 != null) {
                        throw new acf("Parsing of Mine With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of Mine " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private bbg alf(Node node) {
        Object object;
        Object object2;
        Object object3;
        String string;
        String string2;
        Object object4;
        Object object5;
        String string3 = this.aae(node, "SFResourceName", true);
        int n = SFGamelogicInfo.sby().arm(string3);
        if (n < 0) {
            throw new aci("Node 'SFResourceName' has invalid value [" + string3 + "]");
        }
        bbg bbg2 = new bbg();
        bbg2.aqn(n);
        int n2 = this.aan(node, biph);
        float f = this.aam(node, bipg);
        float f2 = this.aam(node, bipi);
        float f3 = this.aam(node, bipj);
        boolean bl = this.aao(node, bipn);
        assert (n2 != 0);
        assert (f2 != 0.0f);
        bbg2.adm(n2);
        bbg2.adl(f);
        bbg2.adk(f2);
        bbg2.adj(f3);
        bbg2.afq(bl);
        int n3 = 0;
        ArrayList arrayList = ner.rzj();
        while ((object5 = this.aae(node, (String)(object4 = bipf + n3), false)) != null) {
            int n4 = SFGamelogicInfo.sby().arm((String)object5);
            arrayList.add(n4);
            ++n3;
        }
        assert (n3 > 0) : "Need ATLEAST 1 primary resourcetype!";
        bbg2.abe(arrayList);
        n3 = 0;
        object4 = ner.rzj();
        object5 = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        while ((string2 = this.aae(node, string = bipk + n3, false)) != null) {
            String string4 = bipm + n3;
            object3 = Float.valueOf(this.aam(node, string4));
            object2 = bipl + n3;
            object = Float.valueOf(this.aam(node, (String)object2));
            int n5 = SFGamelogicInfo.sby().arm(string2);
            object4.add(n5);
            object5.add(object3);
            arrayList2.add(object);
            ++n3;
        }
        bbg2.abc((List)object4);
        bbg2.abb((List)object5);
        bbg2.abd(arrayList2);
        int n6 = -1;
        float f4 = -1.0f;
        float f5 = -1.0f;
        object3 = bipo;
        object2 = this.aae(node, (String)object3, false);
        if (object2 != null) {
            object = bipq;
            f4 = this.aam(node, (String)object);
            String string5 = bipp;
            f5 = this.aam(node, string5);
            n6 = SFGamelogicInfo.sby().arm((String)object2);
            int n7 = this.aan(node, bipr);
            bbg2.aqo(n6);
            bbg2.adn(f4);
            bbg2.ado(f5);
            bbg2.adp(n7);
        }
        return bbg2;
    }

    private String aae(Node node, String string, boolean bl) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            if (bl) {
                throw new aci("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = lrq.aay(node2);
        if ((string2 == null || string2.trim().equals("")) && bl) {
            throw new aci("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private boolean aao(Node node, String string) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            return false;
        }
        return lrq.abf(node2);
    }

    private float aam(Node node, String string) {
        Node node2 = lrq.aad(string, node);
        float f = lrq.aba(node2);
        return f;
    }

    private int aan(Node node, String string) {
        Node node2 = lrq.aad(string, node);
        int n = lrq.abd(node2);
        return n;
    }

    public boolean bks(String string) {
        String string2 = "xml-files/server/gamelogicinfo/mineinfotemplate.xml";
        Document document = lrq.bfw(string2);
        lrq.aaa(document, bipt);
        string2 = "xml-files/server/gamelogicinfo/mineinfolist.xml";
        Document document2 = lrq.bfw(string2);
        lrq.aaa(document2, bipt);
        try {
            if (this.aab(string, document2)) {
                return false;
            }
            Node node = lrq.aaa(bipe, (Node)document);
            Node node2 = lrq.aaa(bips, node);
            if (node2 == null) {
                return false;
            }
            Node node3 = lrq.aaa("SFResourceName", node2);
            if (node3 == null) {
                throw new aci("Node 'SFResourceName' does not exist.");
            }
            Node node4 = this.aas(node3);
            node4.setNodeValue(string);
            Node node5 = lrq.aaa(bipe, (Node)document2);
            Node node6 = document2.importNode(node2, true);
            node5.appendChild(node6);
            lrr.aaa(document2, SFDarkfallConfig.bprh + string2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
        return true;
    }

    private boolean aab(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName(bips);
        if (nodeList.getLength() == 0) {
            return false;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            try {
                String string2 = this.aae(nodeList.item(i), "SFResourceName", true);
                if (!string.equalsIgnoreCase(string2)) continue;
                return true;
            }
            catch (acf acf2) {
                throw new acf("Parsing of Mine " + i + " failed.", acf2);
            }
        }
        return false;
    }

    public Node aas(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }
}

