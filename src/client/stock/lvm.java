// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lvm {
    nhv ajf = nhv.sgx();
    nmk hlo = new nmk(0, 1);

    public nna bjf(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/parts/" + string);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aat(document, lqq.bfc(string));
    }

    private nna aat(Document document, String string) {
        nmk nmk2;
        nna nna2 = null;
        Node node = lrq.aaa("SFAnimationPartTemplate", (Node)document);
        if (node != null && (nmk2 = lrq.aab(document)).equals(this.hlo)) {
            nna2 = this.agv(node);
            nna2.avo(string);
        }
        return nna2;
    }

    private nna agv(Node node) {
        Object object;
        nna nna2 = null;
        int n = 0;
        String[] stringArray = null;
        String string = null;
        String string2 = null;
        String string3 = "";
        Node node2 = lrq.aaa("NumberOfParts", node);
        if (node2 == null) {
            object = "Error parsing AnimationPartTemplate. No \"\" node!";
            assert (false) : object;
        }
        n = lrq.abd(node2);
        object = lrq.aaa("Directory", node);
        if (object != null) {
            string3 = lrq.aay((Node)object);
        }
        if (n > 0) {
            stringArray = new String[n];
            NodeList nodeList = node.getChildNodes();
            Node node3 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node3 = nodeList.item(i);
                for (int j = 0; j < n; ++j) {
                    if (!node3.getNodeName().equals("AnimationPart" + Integer.toString(j))) continue;
                    stringArray[j] = lrq.aay(node3);
                }
                if (node3.getNodeName().equals("Name")) {
                    string = lrq.aay(node3);
                }
                if (!node3.getNodeName().equals("AnimationFilename")) continue;
                string2 = lrq.aay(node3);
            }
            Node node4 = lrq.aaa("SFASFileList", node);
            Map map2 = this.agw(node4);
            nna2 = new nna();
            nna2.setName(string);
            nna2.dyt(n);
            nna2.acb(stringArray);
            nna2.bto(string2);
            nna2.abk(map2);
            nna2.blq(string3);
        } else {
            String string4 = "Number of Animation Parts is Zero or less!";
            assert (false) : string4;
        }
        return nna2;
    }

    private Map agw(Node node) {
        Map map2 = ner.rzk();
        if (node != null) {
            List list = lrq.aac("SFASFile", node);
            for (Node node2 : list) {
                this.aaa(node2, map2);
            }
        }
        return map2;
    }

    private void aaa(Node node, Map map2) {
        List list;
        Node node2 = lrq.aaa("Filename", node);
        String string = null;
        if (node2 != null) {
            string = lrq.aay(node2);
        }
        if ((list = lrq.aac("PSAFile", node)) == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (Node node3 : list) {
            String string2 = lrq.aay(node3);
            arrayList.add(string2);
        }
        if (!arrayList.isEmpty() && string != null) {
            map2.put(string, arrayList);
        }
    }
}

