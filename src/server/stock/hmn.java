// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class hmn {
    private dkh Ua = dkh.aqz();
    private hhc bi = new hhc(0, 1);

    public List aa(jtz jtz2) {
        ArrayList arrayList = kvs.cgy();
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        Node node = jqv.f("SFRegionMaterials", document);
        if (node != null) {
            List list = jqv.h("SFRegion", node);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Node node2 = (Node)list.get(i2);
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("OriginalTexture");
                String string = node3.getNodeValue();
                node3 = namedNodeMap.getNamedItem("Id");
                int n2 = Integer.valueOf(node3.getNodeValue());
                node3 = namedNodeMap.getNamedItem("PrettyName");
                String string2 = node3.getNodeValue();
                gsa gsa2 = new gsa();
                gsa2.setTextureName(string);
                gsa2.setId(n2);
                gsa2.cv(string2);
                arrayList.add(gsa2);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "SFWB_REGIONMATERIALS [" + jtz2 + "] is invalid!");
        }
        return arrayList;
    }
}

