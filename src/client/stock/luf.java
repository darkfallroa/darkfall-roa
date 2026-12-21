// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;

public class luf {
    public static final String biae = "SFHouseUpgradeDefinitions";
    public static final String biaf = "SFUpgradeAliasDefinition";
    public static final String biag = "SFRealUpgrade";
    public static final String biah = "ResourceType";
    public static final String biai = "ExtensionResourceType";
    public static final String biaj = "SFUpgradeDefinition";
    public static final String biak = "AttachPointName";
    public static final String bial = "SFPreReqList";
    public static final String biam = "SFResource";
    public static final String bian = "SFHouseResourceType";
    public static nmk hlo = new nmk(0, 1);

    public cvz bib(String object) {
        if (!((String)(object = ((String)object).toLowerCase())).endsWith(".xml")) {
            object = (String)object + ".xml";
        }
        if (!lqq.bey((String)(object = "xml-files/server/playerhouse/" + (String)object))) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aan(document, (String)object);
    }

    private cvz aan(Document document, String string) {
        Node node = lrq.aaa(biae, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(hlo)) {
            return null;
        }
        cvz cvz2 = new cvz();
        List list = lrq.aac(biaf, node);
        cwa cwa2 = this.aew(list);
        cvz2.aaa(cwa2);
        List list2 = lrq.aac(bian, node);
        for (Node node2 : list2) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(biah);
            assert (node3 != null);
            int n = SFGamelogicInfo.sby().arm(node3.getNodeValue());
            assert (n > 0);
            list = lrq.aac(biaj, node2);
            for (Node node4 : list) {
                cvy cvy2 = this.aen(node4);
                cvz2.aaa(n, cvy2);
            }
        }
        return cvz2;
    }

    private cwa aew(List list) {
        cwa cwa2 = new cwa();
        for (Node node : list) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = namedNodeMap.getNamedItem(biah);
            assert (node2 != null);
            String string = node2.getNodeValue();
            int n = SFGamelogicInfo.sby().arm(string);
            assert (n > 0);
            ArrayList arrayList = ner.rzj();
            List list2 = lrq.aac(biag, node);
            if (list2 != null && !list2.isEmpty()) {
                for (Node node3 : list2) {
                    namedNodeMap = node3.getAttributes();
                    node2 = namedNodeMap.getNamedItem(biai);
                    assert (node2 != null);
                    String string2 = node2.getNodeValue();
                    int n2 = SFGamelogicInfo.sby().arm(string2);
                    arrayList.add(n2);
                }
            }
            if (arrayList.isEmpty()) continue;
            cwa2.aai(n, arrayList);
        }
        return cwa2;
    }

    private cvy aen(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(biah);
        assert (node2 != null);
        int n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
        if (n <= 0) {
            // empty if block
        }
        assert (n > 0);
        node2 = namedNodeMap.getNamedItem(biai);
        assert (node2 != null);
        int n2 = SFGamelogicInfo.sby().arm(node2.getNodeValue());
        if (n2 <= 0) {
            // empty if block
        }
        assert (n2 > 0);
        assert (n != n2);
        node2 = namedNodeMap.getNamedItem(biak);
        assert (node2 != null);
        String string = node2.getNodeValue();
        assert (string != null);
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac(bial, node);
        for (Node node3 : list) {
            namedNodeMap = node3.getAttributes();
            node2 = namedNodeMap.getNamedItem(biah);
            assert (node2 != null);
            int n3 = SFGamelogicInfo.sby().arm(node2.getNodeValue());
            assert (n3 > 0);
            arrayList.add(n3);
        }
        cvy cvy2 = new cvy();
        cvy2.bkl(n);
        cvy2.bkm(n2);
        cvy2.aoy(string);
        cvy2.acl(arrayList);
        return cvy2;
    }
}

