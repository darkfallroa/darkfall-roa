// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class pju {
    private nmk abms = new nmk(0, 3);
    private Node abmu;
    private NodeList caix;
    private Node caiy;
    private Document abh = null;
    private String caiz = "";
    private List abzz = ner.rzj();

    public List abu(lqo lqo2) {
        this.abzz.clear();
        try {
            this.abh = lrq.aan(lqo2);
            this.abmu = lrq.aaa("Services", (Node)this.abh);
            if (this.abmu != null) {
                List list = lrq.aac("ServiceTemplate", this.abmu);
                for (int i = 0; i < list.size(); ++i) {
                    Node node = (Node)list.get(i);
                    NodeList nodeList = node.getChildNodes();
                    ArrayList arrayList = ner.rzj();
                    for (int j = 0; j < nodeList.getLength(); ++j) {
                        String string;
                        if (nodeList.item(j).getNodeName().equals("ServiceName")) {
                            string = lrq.aay(nodeList.item(j));
                            arrayList.add(0, string);
                            continue;
                        }
                        if (nodeList.item(j).getNodeName().equals("ServiceTarget")) {
                            string = lrq.aay(nodeList.item(j));
                            arrayList.add(1, string);
                            continue;
                        }
                        if (!nodeList.item(j).getNodeName().equals("ServiceCost")) continue;
                        string = lrq.aay(nodeList.item(j));
                        arrayList.add(2, string);
                    }
                    this.abzz.add(arrayList);
                }
            }
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Parse Error");
        }
        return this.abzz;
    }
}

