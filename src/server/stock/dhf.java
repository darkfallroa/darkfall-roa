// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class dhf {
    public static final String rm = "FortressSystemTypeInfo";
    public static final String ere = "FortressSystem";
    public static final String erf = "Name";
    public static final String erg = "VulnerabilityTime";
    public static final String erh = "FortressSystemReward";
    public static final String eri = "ResourceType";
    public static final String erj = "Probability";
    public static final String erk = "Min";
    public static final String erl = "Max";
    public static final hhc bi = new hhc(0, 2);

    public void gy(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, bi);
        try {
            NodeList nodeList = document.getElementsByTagName(ere);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwO();
            lhc lhc2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                lhc2 = null;
                lhc2 = this.aT(nodeList.item(i2));
                assert (lhc2 != null);
                assert (!map2.containsKey(lhc2.X()));
                map2.put(lhc2.X(), lhc2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private lhc aT(Node node) {
        lhc lhc2 = new lhc();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(erf);
        assert (node2 != null);
        lhc2.i(node2.getNodeValue().toLowerCase());
        Node node3 = namedNodeMap.getNamedItem(erg);
        assert (node3 != null);
        lhc2.rD(node3.getNodeValue());
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node4 = nodeList.item(i2);
            assert (node4 != null);
            if (node4.getNodeName() != erh) continue;
            dgm dgm2 = new dgm();
            namedNodeMap = node4.getAttributes();
            Node node5 = namedNodeMap.getNamedItem(eri);
            assert (node5 != null);
            String string = node5.getNodeValue();
            int n2 = hsj.bvJ().getType(string);
            assert (n2 > 0);
            dgm2.nL(n2);
            node5 = namedNodeMap.getNamedItem(erj);
            assert (node5 != null);
            dgm2.eO(Float.parseFloat(node5.getNodeValue()));
            node5 = namedNodeMap.getNamedItem(erk);
            assert (node5 != null);
            dgm2.nJ(Integer.parseInt(node5.getNodeValue()));
            node5 = namedNodeMap.getNamedItem(erl);
            dgm2.nK(Integer.parseInt(node5.getNodeValue()));
            lhc2.a(dgm2);
        }
        return lhc2;
    }
}

