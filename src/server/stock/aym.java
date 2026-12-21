// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class aym {
    public static final hhc ly = new hhc(0, 1, 0);
    public static final String bqd = "SFDeployableObjectDefinitions";
    public static final String bqe = "SFDeployableObjectInfo";
    public static final String bqf = "ItemResourceType";
    public static final String aiN = "ResourceType";
    public static final String bqg = "MaxNumPrPlayer";
    public static final String bqh = "Global";
    public static final String bqi = "MaxPerTile";
    public static final String bqj = "MinDist";
    public static final String bqk = "MinAcess";
    public static final String bql = "TTL";
    public static final String bqm = "AnnotationResourceType";
    public static final String bqn = "AnnotationText";
    public static final String bqo = "RemovalSFX";

    public void cW(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(bqe);
            if (nodeList.getLength() == 0) {
                return;
            }
            iwp iwp2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                iwp2 = this.z(nodeList.item(i2));
                if (hsj.bvW().containsKey(iwp2.bKT())) {
                    throw new iyg("A ItemResourceType already exists with ResourceName='" + hsj.bvJ().getName(iwp2.bKT()));
                }
                if (hsj.bvX().containsKey(iwp2.br())) {
                    throw new iyg("A Resource already exists with ResourceName='" + hsj.bvJ().getName(iwp2.br()));
                }
                hsj.bvW().put(iwp2.bKT(), iwp2);
                hsj.bvX().put(iwp2.br(), iwp2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private iwp z(Node node) {
        Node node2;
        Node node3;
        NamedNodeMap namedNodeMap = node.getAttributes();
        iwp iwp2 = new iwp();
        Node node4 = namedNodeMap.getNamedItem(bqf);
        assert (node4 != null);
        int n2 = hsj.bvJ().getType(node4.getNodeValue());
        if (n2 <= 0) {
            throw new fwd("Attribute 'ItemResourceType' has invalid value [" + node4.getNodeValue() + "]");
        }
        iwp2.Ei(n2);
        Node node5 = namedNodeMap.getNamedItem(aiN);
        assert (node5 != null);
        int n3 = hsj.bvJ().getType(node5.getNodeValue());
        if (n3 <= 0) {
            throw new fwd("Attribute 'ResourceType' has invalid value [" + node5.getNodeValue() + "]");
        }
        iwp2.S(n3);
        Node node6 = namedNodeMap.getNamedItem(bqm);
        if (node6 != null) {
            int n4 = hsj.bvJ().getType(node6.getNodeValue());
            if (n3 <= 0) {
                throw new fwd("Attribute 'AnnotationResourceType' has invalid value [" + node6.getNodeValue() + "]");
            }
            iwp2.El(n4);
            node3 = namedNodeMap.getNamedItem(bqn);
            if (node3 != null) {
                iwp2.oN(node3.getNodeValue());
            } else {
                iwp2.oN(lft.Jn(iwp2.br()));
            }
        }
        if ((node2 = namedNodeMap.getNamedItem(bqo)) != null) {
            int n5 = lut.Q(node2.getNodeValue());
            if (n3 <= 0) {
                throw new fwd("Attribute 'RemovalSFX' has invalid value [" + node2.getNodeValue() + "]");
            }
            iwp2.Em(n5);
        }
        node3 = namedNodeMap.getNamedItem(bqg);
        assert (node3 != null);
        int n6 = Integer.parseInt(node3.getNodeValue());
        iwp2.Ej(n6);
        Node node7 = namedNodeMap.getNamedItem(bqh);
        assert (node7 != null);
        boolean bl2 = Boolean.parseBoolean(node7.getNodeValue());
        iwp2.mw(bl2);
        Node node8 = namedNodeMap.getNamedItem(bqi);
        assert (node8 != null);
        int n7 = Integer.parseInt(node8.getNodeValue());
        iwp2.Ek(n7);
        Node node9 = namedNodeMap.getNamedItem(bqj);
        assert (node9 != null);
        float f2 = Float.parseFloat(node9.getNodeValue());
        iwp2.setMinDistance(f2);
        Node node10 = namedNodeMap.getNamedItem(bqk);
        assert (node10 != null);
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(node10.getNodeValue());
        assert (sFPlayerAccessLevelType != null);
        iwp2.c(sFPlayerAccessLevelType);
        Node node11 = namedNodeMap.getNamedItem(bql);
        assert (node11 != null);
        float f3 = Float.parseFloat(node11.getNodeValue());
        iwp2.ir(f3);
        return iwp2;
    }
}

