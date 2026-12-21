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

public class kmf {
    public static final String bv = "SFXML";
    public static final String kAn = "PrimaryResourceType";
    public static final String kAo = "MineRegrowRate";
    public static final String kAp = "MineMaxQuantity";
    public static final String kAq = "PrimaryResourceTypeMaxDeliver";
    public static final String kAr = "MineResourceInitialValue";
    public static final String kAs = "SecondaryResourceTypesMaxDeliver";
    public static final String kAt = "SecondaryResourceTypeRandomChance";
    public static final String kAu = "SecondaryResourceType";
    public static final String kkA = "SFMineInfo";
    public static final hhc ly = new hhc(0, 1, 0);

    public void qs(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(kkA);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwy();
            adc adc2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                adc2 = null;
                try {
                    adc2 = this.ez(nodeList.item(i2));
                    string2 = hsj.bvJ().getName(adc2.tL());
                    if (map2.containsKey(new Integer(adc2.tL()))) {
                        throw new iyg("A Mine with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(adc2.tL()), adc2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (adc2 != null && string2 != null) {
                        throw new iyg("Parsing of Mine With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of Mine " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private adc ez(Node node) {
        String string;
        Object object;
        String string2;
        String string3 = this.b(node, "SFResourceName", true);
        int n2 = hsj.bvJ().getType(string3);
        if (n2 < 0) {
            throw new fwd("Node 'SFResourceName' has invalid value [" + string3 + "]");
        }
        adc adc2 = new adc();
        adc2.dg(n2);
        int n3 = this.b(node, kAp);
        float f2 = this.a(node, kAo);
        float f3 = this.a(node, kAq);
        float f4 = this.a(node, kAr);
        float f5 = this.a(node, kAs);
        float f6 = this.a(node, kAt);
        assert (n3 != 0);
        assert (f2 != 0.0f);
        assert (f3 != 0.0f);
        assert (f4 != 0.0f);
        adc2.aJ(n3);
        adc2.aG(f2);
        adc2.aF(f3);
        adc2.aE(f4);
        int n4 = 0;
        ArrayList arrayList = kvs.cgy();
        while ((string2 = this.b(node, (String)(object = kAn + n4), false)) != null) {
            int n5 = hsj.bvJ().getType(string2);
            arrayList.add(n5);
            ++n4;
        }
        assert (n4 > 0) : "Need ATLEAST 1 primary resourcetype!";
        adc2.q(arrayList);
        n4 = 0;
        object = kvs.cgy();
        while ((string = this.b(node, string2 = kAu + n4, false)) != null) {
            int n6 = hsj.bvJ().getType(string);
            object.add(n6);
            ++n4;
        }
        adc2.p((List)object);
        if (!object.isEmpty()) {
            assert (f5 != 0.0f);
            assert (f6 != 0.0f);
        }
        adc2.aI(f5);
        adc2.aH(f6);
        return adc2;
    }

    private String b(Node node, String string, boolean bl2) {
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            if (bl2) {
                throw new fwd("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = jqv.dJ(node2);
        if ((string2 == null || string2.trim().equals("")) && bl2) {
            throw new fwd("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private float a(Node node, String string) {
        Node node2 = jqv.i(string, node);
        float f2 = jqv.dL(node2);
        return f2;
    }

    private int b(Node node, String string) {
        Node node2 = jqv.i(string, node);
        int n2 = jqv.dO(node2);
        return n2;
    }

    public boolean qt(String string) {
        String string2 = "xml-files/server/gamelogicinfo/mineinfotemplate.xml";
        Document document = jqv.pK(string2);
        jqv.c(document, ly);
        string2 = "xml-files/server/gamelogicinfo/mineinfolist.xml";
        Document document2 = jqv.pK(string2);
        jqv.c(document2, ly);
        try {
            if (this.e(string, document2)) {
                return false;
            }
            Node node = jqv.f(bv, document);
            Node node2 = jqv.f(kkA, node);
            if (node2 == null) {
                return false;
            }
            Node node3 = jqv.f("SFResourceName", node2);
            if (node3 == null) {
                throw new fwd("Node 'SFResourceName' does not exist.");
            }
            Node node4 = this.m(node3);
            node4.setNodeValue(string);
            Node node5 = jqv.f(bv, document2);
            Node node6 = document2.importNode(node2, true);
            node5.appendChild(node6);
            gbw.p(document2, hip.igT + string2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
        return true;
    }

    private boolean e(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName(kkA);
        if (nodeList.getLength() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            try {
                String string2 = this.b(nodeList.item(i2), "SFResourceName", true);
                if (!string.equalsIgnoreCase(string2)) continue;
                return true;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of Mine " + i2 + " failed.", iyg2);
            }
        }
        return false;
    }

    public Node m(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }
}

