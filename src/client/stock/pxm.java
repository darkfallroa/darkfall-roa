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

public class pxm
extends lrq {
    private luh cbtg = new luh();

    public Map byr(String string) {
        Map map2 = null;
        Document document = pxm.bfx("worldbuilder/logicobject_library.xml");
        NodeList nodeList = document.getElementsByTagName("VersionInformation");
        Node node = null;
        if (nodeList.getLength() > 0) {
            node = nodeList.item(0);
        }
        boolean bl = false;
        nmk nmk2 = pxm.aab(document);
        if (nmk2.smh() == 0 && nmk2.smi() == 1) {
            map2 = this.aau(document);
        } else {
            nhv.brk("SFObjectListFileParser: Version (" + nmk2.smh() + "," + nmk2.smi() + ") not supported!");
        }
        return map2;
    }

    private Map aau(Document document) {
        Map map2 = ner.rzk();
        NodeList nodeList = document.getElementsByTagName("SFCategory");
        Node node = null;
        List list = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node = nodeList.item(i);
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = namedNodeMap.getNamedItem("ID");
            String string = node2.getNodeValue();
            list = this.amr(node);
            map2.put(string, list);
        }
        return map2;
    }

    private List amr(Node node) {
        NodeList nodeList = node.getChildNodes();
        ArrayList arrayList = ner.rzj();
        Node node2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            cgg cgg2;
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("SFLogicObject") || (cgg2 = this.ams(node2)) == null) continue;
            arrayList.add(cgg2);
        }
        return arrayList;
    }

    private cgg ams(Node node) {
        cgg cgg2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        Object var5_5 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = pxm.aay(node2);
        }
        if (string != null) {
            cgg2 = this.cbtg.bid(string);
        } else {
            nhv.brk("SFLogicObjectListFileParser: Could not create new SFLogicObjectDesc. A variable was null!");
        }
        return cgg2;
    }
}

