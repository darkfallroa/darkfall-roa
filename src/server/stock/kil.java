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

public class kil
extends jqv {
    private dwg kse = new dwg();

    public Map ql(String string) {
        Map map2 = null;
        Document document = kil.pL("worldbuilder/logicobject_library.xml");
        NodeList nodeList = document.getElementsByTagName("VersionInformation");
        Node node = null;
        if (nodeList.getLength() > 0) {
            node = nodeList.item(0);
        }
        boolean bl2 = false;
        hhc hhc2 = kil.t(document);
        if (hhc2.getMajor() == 0 && hhc2.getMinor() == 1) {
            map2 = this.u(document);
        } else {
            dkh.print("SFObjectListFileParser: Version (" + hhc2.getMajor() + "," + hhc2.getMinor() + ") not supported!");
        }
        return map2;
    }

    private Map u(Document document) {
        Map map2 = kvs.cgz();
        NodeList nodeList = document.getElementsByTagName("SFCategory");
        Node node = null;
        List list = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node = nodeList.item(i2);
            NamedNodeMap namedNodeMap = node.getAttributes();
            Node node2 = namedNodeMap.getNamedItem("ID");
            String string = node2.getNodeValue();
            list = this.eu(node);
            map2.put(string, list);
        }
        return map2;
    }

    private List eu(Node node) {
        NodeList nodeList = node.getChildNodes();
        ArrayList arrayList = kvs.cgy();
        Node node2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            frs frs2;
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("SFLogicObject") || (frs2 = this.ev(node2)) == null) continue;
            arrayList.add(frs2);
        }
        return arrayList;
    }

    private frs ev(Node node) {
        frs frs2 = null;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        Object var5_5 = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("DescriptionFilename")) continue;
            string = kil.dJ(node2);
        }
        if (string != null) {
            frs2 = this.kse.hA(string);
        } else {
            dkh.print("SFLogicObjectListFileParser: Could not create new SFLogicObjectDesc. A variable was null!");
        }
        return frs2;
    }
}

