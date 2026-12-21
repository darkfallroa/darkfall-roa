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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class pxx {
    private nhv ajf = nhv.sgx();
    private Map cbtc = ner.rzk();
    private List cbtv = ner.rzj();
    private int cbtd = 0;
    private final String cbtw = "aventurine/";

    public void ugw() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "/xml-files/server/persistence/aventurine/ClientObject.xml");
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            // empty catch block
        }
        if (document != null) {
            this.aaa(document, "SFPosition", sFVector3);
            lrr.aaa(document, lqo2);
        }
    }

    private void aaa(Document document, String string, SFVector3 sFVector3) {
        Node node;
        boolean bl = false;
        if (document != null && (node = lrq.aaa(string, document)) != null) {
            Node node2 = this.aax(node);
            lwk lwk2 = new lwk();
            Element element = lwk2.aaa(document, sFVector3);
            node.replaceChild(element, node2);
        }
    }

    public Node aax(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFVector3")) continue;
                return node2;
            }
        }
        return null;
    }
}

