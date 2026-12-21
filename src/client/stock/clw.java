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
import spenefett.util.SFGamelogicInfo;

public class clw {
    private final String qbp = "xml-files/server/obelisk/obeliskspawninginfo.xml".toLowerCase();
    private static final String qbq = "SFObeliskResourceSpawnInfo";
    private static final String qbr = "ResourceType";
    private static final String qbs = "GlobalCap";
    private static final String qbt = "SFObeliskAreaSpawnRule";
    private static final String qbu = "AreaName";
    private static final String qbv = "AmountToSpawn";
    private static final String qbw = "IgnoreGlobalCap";
    private static final String qbx = "DebugOnly";
    private static final String qby = "SFObelisk";
    private static final nmk qbz = new nmk(0, 1);

    public List gkn() {
        ArrayList arrayList = ner.rzj();
        Document document = this.cki();
        if (document == null) {
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(qbq);
        if (nodeList.getLength() == 0) {
            nhv.acv("SFObeliskSpawningInformationParser", "parseResourceSpawnInfos() No nodes found");
            return arrayList;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            arrayList.add(this.aak(nodeList.item(i)));
        }
        return arrayList;
    }

    private clv aak(Node node) {
        clv clv2 = new clv();
        NamedNodeMap namedNodeMap = node.getAttributes();
        clv2.bfd(this.aal(node));
        Node node2 = namedNodeMap.getNamedItem(qbs);
        int n = node2 == null ? 0 : Integer.parseInt(node2.getNodeValue());
        clv2.bfe(n);
        return clv2;
    }

    private int aal(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(qbr);
        if (node2 == null) {
            nhv.acz("SFObeliskSpawningInformationParser", "getResourceTypeFromNode.() No nodes found");
            return -1;
        }
        return SFGamelogicInfo.sby().arm(node2.getNodeValue());
    }

    public List acj(List list) {
        ArrayList arrayList = ner.rzj();
        Document document = this.cki();
        if (document == null) {
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(qbt);
        if (nodeList.getLength() == 0) {
            nhv.acv("SFObeliskSpawningInformationParser", "parseObeliskAreaSpawnRules() No nodes found");
            return arrayList;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            cls cls2 = this.aaa(nodeList.item(i), list);
            if (cls2 == null) continue;
            arrayList.add(cls2);
        }
        return arrayList;
    }

    private cls aaa(Node node, List list) {
        boolean bl;
        cls cls2 = new cls();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(qbx);
        if (node2 != null && (bl = Boolean.parseBoolean(node2.getNodeValue()))) {
            nhv.aav(4, "SFObeliskSpawningInformationParser", "Ignoring an obelisk area spawn rule because it's debug only!");
            return null;
        }
        node2 = namedNodeMap.getNamedItem(qbu);
        String string = node2.getNodeValue();
        for (dfd dfd2 : list) {
            if (!dfd2.erb().equalsIgnoreCase(string)) continue;
            cls2.bfc(dfd2.ihw());
            cls2.aix(dfd2.gji());
            cls2.aiy(dfd2.gjj());
            cls2.aiz(dfd2.ihx());
            cls2.aja(dfd2.ihy());
            cls2.anm(dfd2.erb());
            cls2.ait(dfd2.ihl());
            cls2.aiu(dfd2.ihm());
            cls2.aiv(dfd2.ihn());
            cls2.aiw(dfd2.iho());
            break;
        }
        if (cls2.erb().equalsIgnoreCase("N/A")) {
            nhv.acz("SFObeliskSpawningInformationParser", "parseObeliskAreaSpawnRuleNode: Missing area name");
            return null;
        }
        node2 = namedNodeMap.getNamedItem(qbv);
        int n = node2 == null ? 0 : Integer.parseInt(node2.getNodeValue());
        cls2.bfb(n);
        node2 = namedNodeMap.getNamedItem(qbw);
        boolean bl2 = false;
        if (node2 != null) {
            bl2 = Boolean.parseBoolean(node2.getNodeValue());
        }
        cls2.anm(bl2);
        ArrayList arrayList = ner.rzj();
        List list2 = lrq.aac(qby, node);
        if (list2.size() == 0) {
            nhv.acz("SFObeliskSpawningInformationParser", "parseObeliskAreaSpawnRuleNode: Missing obelisk nodes");
            return null;
        }
        for (Node node3 : list2) {
            arrayList.add(this.aal(node3));
        }
        cls2.aci(arrayList);
        return cls2;
    }

    private Document cki() {
        try {
            Document document = lrq.bfw(this.qbp);
            lrq.aaa(document, qbz);
            return document;
        }
        catch (acf acf2) {
            assert (false);
            return null;
        }
    }
}

