// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class luc {
    public static final String bhzb = "FortressSystemTypeInfo";
    public static final String bhzc = "FortressSystem";
    public static final String bhzd = "Name";
    public static final String bhze = "VulnerabilityTime";
    public static final String cxgm = "MaintenancePoints";
    public static final String bhzf = "FortressSystemReward";
    public static final String cxgn = "FortressSystemRewardGroup";
    public static final String cxgo = "Weight";
    public static final String bhzg = "FortressSystemAttribute";
    public static final String bhzh = "ResourceType";
    public static final String bhzi = "EffectType";
    public static final String bhzj = "EffectValue";
    public static final String bhzk = "Probability";
    public static final String bhzl = "Min";
    public static final String bhzm = "Max";
    public static final nmk bhzn = new nmk(0, 2);

    public void bhz(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhzn);
        try {
            NodeList nodeList = document.getElementsByTagName(bhzc);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.seq();
            bvu bvu2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                bvu2 = null;
                bvu2 = this.aej(nodeList.item(i));
                assert (bvu2 != null);
                assert (!map2.containsKey(bvu2.fcn()));
                map2.put(bvu2.fcn(), bvu2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private bvu aej(Node node) {
        bvu bvu2 = new bvu();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bhzd);
        assert (node2 != null);
        bvu2.ala(node2.getNodeValue().toLowerCase());
        Node node3 = namedNodeMap.getNamedItem(bhze);
        assert (node3 != null);
        bvu2.alb(node3.getNodeValue());
        Node node4 = namedNodeMap.getNamedItem(cxgm);
        if (node4 != null) {
            int n = 0;
            try {
                n = Integer.parseInt(node4.getNodeValue().trim());
            }
            catch (NumberFormatException numberFormatException) {
                n = -1;
            }
            if (n < 0) {
                nhv.aav(5, "SFFortressSystemTypeInfoParser", "parseFortressSystemTypeInfo() " + bvu2.fcn() + ": invalid MaintenancePoints '" + node4.getNodeValue() + "' -- no maintenance points paid");
                n = 0;
            }
            bvu2.eyk(n);
        }
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Object object;
            Object object2;
            Node node5 = nodeList.item(i);
            assert (node5 != null);
            if (node5.getNodeName() == bhzf) {
                object2 = new bvs();
                namedNodeMap = node5.getAttributes();
                object = namedNodeMap.getNamedItem(bhzh);
                assert (object != null);
                String string = object.getNodeValue();
                int n = SFGamelogicInfo.sby().arm(string);
                assert (n > 0);
                if (n <= 0) {
                    nhv.aav(5, "SFFortressSystemTypeInfoParser", "parseFortressSystemTypeInfo() " + bvu2.fcn() + ": unknown reward resource '" + string + "' -- skipped");
                    continue;
                }
                ((bvs)object2).ayn(n);
                object = namedNodeMap.getNamedItem(bhzk);
                assert (object != null);
                ((bvs)object2).ags(Float.parseFloat(object.getNodeValue()));
                object = namedNodeMap.getNamedItem(bhzl);
                assert (object != null);
                ((bvs)object2).ayl(Integer.parseInt(object.getNodeValue()));
                object = namedNodeMap.getNamedItem(bhzm);
                ((bvs)object2).aym(Integer.parseInt(object.getNodeValue()));
                bvu2.aaa((bvs)object2);
            }
            if (cxgn.equals(node5.getNodeName()) && (object2 = this.aak(bvu2.fcn(), node5)) != null) {
                bvu2.aaa((rkg)object2);
            }
            if (node5.getNodeName() != bhzg) continue;
            namedNodeMap = node5.getAttributes();
            object2 = namedNodeMap.getNamedItem(bhzi);
            assert (object2 != null);
            object = object2.getNodeValue();
            int n = SFAttributeTypes.ace((String)object);
            assert (n > 0);
            bvu2.ayo(n);
            object2 = namedNodeMap.getNamedItem(bhzj);
            assert (object2 != null);
            String string = object2.getNodeValue();
            float f = Float.parseFloat(string);
            assert (f > 0.0f);
            bvu2.agt(f);
        }
        return bvu2;
    }

    private rkg aak(String string, Node node) {
        rkg rkg2 = new rkg();
        Node node2 = node.getAttributes().getNamedItem(bhzk);
        if (node2 != null) {
            float f = luc.aaa(node2, -1.0f);
            if (Float.isNaN(f) || f < 0.0f || f > 1.0f) {
                nhv.aav(5, "SFFortressSystemTypeInfoParser", "parseRewardGroup() " + string + ": invalid group Probability '" + node2.getNodeValue() + "' -- group dropped");
                return null;
            }
            rkg2.bfj(f);
        }
        long l = 0L;
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node3 = nodeList.item(i);
            if (!bhzf.equals(node3.getNodeName())) continue;
            NamedNodeMap namedNodeMap = node3.getAttributes();
            Node node4 = namedNodeMap.getNamedItem(bhzh);
            String string2 = node4 != null ? node4.getNodeValue() : null;
            int n = string2 != null ? SFGamelogicInfo.sby().arm(string2) : -1;
            int n2 = luc.aad(namedNodeMap.getNamedItem(bhzl), -1);
            int n3 = luc.aad(namedNodeMap.getNamedItem(bhzm), n2);
            int n4 = luc.aad(namedNodeMap.getNamedItem(cxgo), 1);
            if (n <= 0 || n2 < 1 || n3 < n2 || n4 < 0) {
                nhv.aav(5, "SFFortressSystemTypeInfoParser", "parseRewardGroup() " + string + ": bad reward '" + string2 + "' (type " + n + ", Min " + n2 + ", Max " + n3 + ", Weight " + n4 + ") -- skipped");
                continue;
            }
            bvs bvs2 = new bvs();
            bvs2.ayn(n);
            bvs2.ags(1.0f);
            bvs2.ayl(n2);
            bvs2.aym(n3);
            bvs2.ces(n4);
            rkg2.aaa(bvs2);
            l += (long)n4;
        }
        if (rkg2.fcm().isEmpty() || l <= 0L || l > Integer.MAX_VALUE) {
            nhv.aav(5, "SFFortressSystemTypeInfoParser", "parseRewardGroup() " + string + ": group has no valid rewards (" + rkg2.fcm().size() + " rewards, total weight " + l + ") -- dropped");
            return null;
        }
        return rkg2;
    }

    private static int aad(Node node, int n) {
        if (node == null) {
            return n;
        }
        try {
            return Integer.parseInt(node.getNodeValue().trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    private static float aaa(Node node, float f) {
        if (node == null) {
            return f;
        }
        try {
            return Float.parseFloat(node.getNodeValue().trim());
        }
        catch (NumberFormatException numberFormatException) {
            return f;
        }
    }
}

