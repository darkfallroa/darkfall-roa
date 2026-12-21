// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class cih {
    public static final hhc ly = new hhc(0, 1, 0);

    public void fk(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwb();
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                try {
                    Node node = nodeList.item(i2);
                    int n2 = this.aH(node);
                    List list = jqv.h("SFResourceSpecialEffectMapping", node);
                    if (list.isEmpty()) {
                        throw new iyg("No 'SFResourceSpecialEffectMapping' nodes found for event '" + aid.dQ(n2) + "'");
                    }
                    eu[] euArray = new eu[list.size()];
                    for (int i3 = 0; i3 < list.size(); ++i3) {
                        try {
                            euArray[i3] = this.aI((Node)list.get(i3));
                            continue;
                        }
                        catch (iyg iyg2) {
                            throw new iyg("Parsing of mapping " + i3 + " failed for event '" + aid.dQ(n2) + "'", iyg2);
                        }
                    }
                    Integer n3 = new Integer(n2);
                    if (map2.containsKey(n3)) {
                        throw new arb("A mapping for event '" + aid.dQ(n2) + "' already exists in the map.");
                    }
                    map2.put(n3, euArray);
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of event " + i2 + " failed.", iyg3);
                }
            }
        }
        catch (iyg iyg4) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg4);
        }
    }

    private int aH(Node node) {
        Node node2 = jqv.i("SFEventName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFEventName' has invalid value.");
        }
        int n2 = aid.cc(string);
        if (n2 <= 0) {
            throw new fwd("EventName '" + string + "' is invalid.");
        }
        return n2;
    }

    private eu aI(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        List list = jqv.h("SFSpecialEffectName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFSpecialEffectName' nodes found for resource '" + hsj.bvJ().getName(n2) + "'");
        }
        int[] nArray = new int[list.size()];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            node2 = (Node)list.get(i2);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("Node 'SFSpecialEffectName' has invalid value.");
            }
            nArray[i2] = lut.Q(string);
            if (nArray[i2] > 0) continue;
            throw new fwd("SpecialEffectName '" + string + "' is invalid.");
        }
        eu eu2 = new eu();
        eu2.ResourceType = n2;
        eu2.hW = nArray;
        return eu2;
    }
}

