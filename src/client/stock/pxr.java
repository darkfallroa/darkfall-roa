// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class pxr {
    private nhv ajf = nhv.sgx();
    private nmk hlo = new nmk(0, 1);

    public List acs(lqo lqo2) {
        ArrayList arrayList = ner.rzj();
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        Node node = lrq.aaa("SFRegionMaterials", (Node)document);
        if (node != null) {
            List list = lrq.aac("SFRegion", node);
            for (int i = 0; i < list.size(); ++i) {
                Node node2 = (Node)list.get(i);
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("OriginalTexture");
                String string = node3.getNodeValue();
                node3 = namedNodeMap.getNamedItem("Id");
                int n = Integer.valueOf(node3.getNodeValue());
                node3 = namedNodeMap.getNamedItem("PrettyName");
                String string2 = node3.getNodeValue();
                ojp ojp2 = new ojp();
                ojp2.setTextureName(string);
                ojp2.dyp(n);
                ojp2.buk(string2);
                arrayList.add(ojp2);
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "SFWB_REGIONMATERIALS [" + String.valueOf(lqo2) + "] is invalid!");
        }
        return arrayList;
    }
}

