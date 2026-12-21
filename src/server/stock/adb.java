// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class adb {
    public static final String rm = "SFHouseUpgradeDefinitions";
    public static final String aiL = "SFUpgradeAliasDefinition";
    public static final String aiM = "SFRealUpgrade";
    public static final String aiN = "ResourceType";
    public static final String aiO = "ExtensionResourceType";
    public static final String aiP = "SFUpgradeDefinition";
    public static final String aiQ = "AttachPointName";
    public static final String aiR = "SFPreReqList";
    public static final String aiS = "SFResource";
    public static final String aiT = "SFHouseResourceType";
    public static hhc bi = new hhc(0, 1);

    public cfc bB(String string) {
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        if (!kqo.qG(string = "xml-files/server/playerhouse/" + string)) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.c(document, string);
    }

    private cfc c(Document document, String string) {
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(bi)) {
            return null;
        }
        cfc cfc2 = new cfc();
        List list = jqv.h(aiL, node);
        bry bry2 = this.o(list);
        cfc2.a(bry2);
        List list2 = jqv.h(aiT, node);
        for (Node node2 : list2) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(aiN);
            assert (node3 != null);
            int n2 = hsj.bvJ().getType(node3.getNodeValue());
            assert (n2 > 0);
            list = jqv.h(aiP, node2);
            for (Node node4 : list) {
                bsy bsy2 = this.w(node4);
                cfc2.a(n2, bsy2);
            }
        }
        return cfc2;
    }

    private bry o(List list) {
        bry bry2 = new bry();
        for (Node node : list) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = namedNodeMap.getNamedItem(aiN);
            assert (node2 != null);
            String string = node2.getNodeValue();
            int n2 = hsj.bvJ().getType(string);
            assert (n2 > 0);
            ArrayList arrayList = kvs.cgy();
            List list2 = jqv.h(aiM, node);
            if (list2 != null && !list2.isEmpty()) {
                for (Node node3 : list2) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem(aiO);
                    assert (node2 != null);
                    String string2 = node2.getNodeValue();
                    int n3 = hsj.bvJ().getType(string2);
                    arrayList.add(n3);
                }
            }
            if (arrayList.isEmpty()) continue;
            bry2.c(n2, arrayList);
        }
        return bry2;
    }

    private bsy w(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(aiN);
        assert (node2 != null);
        int n2 = hsj.bvJ().getType(node2.getNodeValue());
        if (n2 <= 0) {
            // empty if block
        }
        assert (n2 > 0);
        node2 = namedNodeMap.getNamedItem(aiO);
        assert (node2 != null);
        int n3 = hsj.bvJ().getType(node2.getNodeValue());
        if (n3 <= 0) {
            // empty if block
        }
        assert (n3 > 0);
        assert (n2 != n3);
        node2 = namedNodeMap.getNamedItem(aiQ);
        assert (node2 != null);
        String string = node2.getNodeValue();
        assert (string != null);
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h(aiR, node);
        for (Node node3 : list) {
            namedNodeMap = node3.getAttributes();
            node2 = namedNodeMap.getNamedItem(aiN);
            assert (node2 != null);
            int n4 = hsj.bvJ().getType(node2.getNodeValue());
            assert (n4 > 0);
            arrayList.add(n4);
        }
        bsy bsy2 = new bsy();
        bsy2.S(n2);
        bsy2.jf(n3);
        bsy2.setAttachPointName(string);
        bsy2.P(arrayList);
        return bsy2;
    }
}

