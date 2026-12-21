// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class hxo {
    private hhc bA = new hhc(0, 3);
    private Node VF;
    private NodeList cmh;
    private Node iEY;
    private Document pf = null;
    private String iEZ = "";
    private List fH = kvs.cgy();

    public List ae(jtz jtz2) {
        this.fH.clear();
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f("Services", this.pf);
            if (this.VF != null) {
                List list = jqv.h("ServiceTemplate", this.VF);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    Node node = (Node)list.get(i2);
                    NodeList nodeList = node.getChildNodes();
                    ArrayList arrayList = kvs.cgy();
                    for (int i3 = 0; i3 < nodeList.getLength(); ++i3) {
                        String string;
                        if (nodeList.item(i3).getNodeName().equals("ServiceName")) {
                            string = jqv.dJ(nodeList.item(i3));
                            arrayList.add(0, string);
                            continue;
                        }
                        if (nodeList.item(i3).getNodeName().equals("ServiceTarget")) {
                            string = jqv.dJ(nodeList.item(i3));
                            arrayList.add(1, string);
                            continue;
                        }
                        if (!nodeList.item(i3).getNodeName().equals("ServiceCost")) continue;
                        string = jqv.dJ(nodeList.item(i3));
                        arrayList.add(2, string);
                    }
                    this.fH.add(arrayList);
                }
            }
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Parse Error");
        }
        return this.fH;
    }
}

