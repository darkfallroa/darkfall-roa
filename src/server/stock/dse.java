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

public class dse {
    dkh Ua = dkh.aqz();
    hhc bi = new hhc(0, 1);

    public iyb gR(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/parts/" + string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.l(document, kqo.qK(string));
    }

    private iyb l(Document document, String string) {
        hhc hhc2;
        iyb iyb2 = null;
        Node node = jqv.f("SFAnimationPartTemplate", document);
        if (node != null && (hhc2 = jqv.t(document)).equals(this.bi)) {
            iyb2 = this.aY(node);
            iyb2.aL(string);
        }
        return iyb2;
    }

    private iyb aY(Node node) {
        Object object;
        iyb iyb2 = null;
        int n2 = 0;
        String[] stringArray = null;
        String string = null;
        String string2 = null;
        String string3 = "";
        Node node2 = jqv.f("NumberOfParts", node);
        if (node2 == null) {
            object = "Error parsing AnimationPartTemplate. No \"\" node!";
            assert (false) : object;
        }
        n2 = jqv.dO(node2);
        object = jqv.f("Directory", node);
        if (object != null) {
            string3 = jqv.dJ((Node)object);
        }
        if (n2 > 0) {
            stringArray = new String[n2];
            NodeList nodeList = node.getChildNodes();
            Node node3 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node3 = nodeList.item(i2);
                for (int i3 = 0; i3 < n2; ++i3) {
                    if (!node3.getNodeName().equals("AnimationPart" + Integer.toString(i3))) continue;
                    stringArray[i3] = jqv.dJ(node3);
                }
                if (node3.getNodeName().equals("Name")) {
                    string = jqv.dJ(node3);
                }
                if (!node3.getNodeName().equals("AnimationFilename")) continue;
                string2 = jqv.dJ(node3);
            }
            Node node4 = jqv.f("SFASFileList", node);
            Map map2 = this.aZ(node4);
            iyb2 = new iyb();
            iyb2.setName(string);
            iyb2.Ev(n2);
            iyb2.z(stringArray);
            iyb2.oR(string2);
            iyb2.w(map2);
            iyb2.setDirectory(string3);
        } else {
            String string4 = "Number of Animation Parts is Zero or less!";
            assert (false) : string4;
        }
        return iyb2;
    }

    private Map aZ(Node node) {
        Map map2 = kvs.cgz();
        if (node != null) {
            List list = jqv.h("SFASFile", node);
            for (Node node2 : list) {
                this.a(node2, map2);
            }
        }
        return map2;
    }

    private void a(Node node, Map map2) {
        List list;
        Node node2 = jqv.f("Filename", node);
        String string = null;
        if (node2 != null) {
            string = jqv.dJ(node2);
        }
        if ((list = jqv.h("PSAFile", node)) == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (Node node3 : list) {
            String string2 = jqv.dJ(node3);
            arrayList.add(string2);
        }
        if (!arrayList.isEmpty() && string != null) {
            map2.put(string, arrayList);
        }
    }
}

