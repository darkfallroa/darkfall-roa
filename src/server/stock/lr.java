// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lr {
    public static final hhc ly = new hhc(0, 1, 0);
    private kkn sh = new kkn();
    private dux si = hsj.bvG();

    public void T(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFEffectToSpecialEffectParser", "loadEffectToSpecialEffectMap() No 'SFMapping' nodes found.");
                return;
            }
            Map map2 = hsj.bwa();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                try {
                    Node node = nodeList.item(i2);
                    int n2 = this.i(node);
                    List list = jqv.h("SFResourceSpecialEffectMapping", node);
                    if (list.isEmpty()) {
                        throw new iyg("No 'SFResourceSpecialEffectMapping' nodes found for effect '" + this.si.getName(n2) + "'");
                    }
                    lqo[] lqoArray = new lqo[list.size()];
                    for (int i3 = 0; i3 < list.size(); ++i3) {
                        try {
                            lqoArray[i3] = this.j((Node)list.get(i3));
                            continue;
                        }
                        catch (iyg iyg2) {
                            throw new iyg("Parsing of resourcespecialeffectmapping " + i3 + " failed for effect '" + this.si.getName(n2) + "'", iyg2);
                        }
                    }
                    Integer n3 = new Integer(n2);
                    if (map2.containsKey(n3)) {
                        throw new arb("A mapping for effect '" + this.si.getName(n2) + "' already exists in the map.");
                    }
                    map2.put(n3, lqoArray);
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of effect " + i2 + " failed.", iyg3);
                }
            }
        }
        catch (iyg iyg4) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg4);
        }
    }

    private int i(Node node) {
        Node node2 = jqv.i("SFEffectName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEffectName' has invalid value.");
        }
        int n2 = this.si.getType(string);
        if (n2 <= 0) {
            throw new fwd("EffectName '" + string + "' is invalid.");
        }
        return n2;
    }

    private lqo j(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i("SFAttributeName", node);
        int n3 = this.sh.bP(node2);
        if (n3 <= 0) {
            throw new fwd("Node 'SFAttributeName' has invalid value.");
        }
        List list = jqv.h("SFSpecialEffectName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFSpecialEffectName' nodes found for resource '" + hsj.bvJ().getName(n2) + "'");
        }
        int[] nArray = new int[list.size()];
        int n4 = nArray.length;
        for (int i2 = 0; i2 < n4; ++i2) {
            node2 = (Node)list.get(i2);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFSpecialEffectName' has invalid value.");
            }
            nArray[i2] = lut.Q(string);
            if (nArray[i2] > 0) continue;
            throw new fwd("SpecialEffectName '" + string + "' is invalid.");
        }
        lqo lqo2 = new lqo();
        lqo2.ResourceType = n2;
        lqo2.AttributeType = n3;
        lqo2.hW = nArray;
        return lqo2;
    }
}

