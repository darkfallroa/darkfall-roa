// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class ciz {
    private dkh Ua = dkh.aqz();
    private Map dGv = kvs.cgz();
    private List dGw = kvs.cgy();
    private int dGx = 0;
    private final String dGy = "aventurine/";

    public void aes() {
        jtz jtz2 = new jtz(hip.igT + "/" + "xml-files/server/persistence/" + "aventurine/" + "ClientObject.xml");
        SFVector3 sFVector3 = act.agL;
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        if (document != null) {
            this.a(document, "SFPosition", sFVector3);
            gbw.b(document, jtz2);
        }
    }

    private void a(Document document, String string, SFVector3 sFVector3) {
        Node node;
        boolean bl2 = false;
        if (document != null && (node = jqv.c(string, document)) != null) {
            Node node2 = this.aJ(node);
            krm krm2 = new krm();
            Element element = krm2.a(document, sFVector3);
            node.replaceChild(element, node2);
        }
    }

    public Node aJ(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFVector3")) continue;
                return node2;
            }
        }
        return null;
    }
}

