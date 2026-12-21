// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bel {
    public static final String bv = "SFXML";
    public static final String cmp = "SFHouseInfo";
    public static final String cmq = "SFDoorXML";
    public static final String cmr = "SFDoorOpenSpecialEffect";
    public static final String cms = "SFDoorCloseSpecialEffect";
    public static final String cmt = "DeedResourceType";
    public static final hhc ly = new hhc(0, 1, 0);

    public void dG(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(cmp);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwK();
            ank ank2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                ank2 = null;
                try {
                    ank2 = this.B(nodeList.item(i2));
                    string2 = hsj.bvJ().getName(ank2.An());
                    if (map2.containsKey(new Integer(ank2.An()))) {
                        throw new iyg("A House with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(ank2.An()), ank2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (ank2 != null && string2 != null) {
                        throw new iyg("Parsing of HouseInfo With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of HouseInfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private ank B(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(cmt);
        int n2 = hsj.bvJ().getType(node2.getNodeValue());
        if (n2 <= 0) {
            throw new fwd("Attribute 'DeedResourceType' has invalid value [" + node2.getNodeValue() + "]");
        }
        String string = this.b(node, "SFResourceName", true);
        int n3 = hsj.bvJ().getType(string);
        if (n3 <= 0) {
            throw new fwd("Node 'SFResourceName' has invalid value [" + string + "]");
        }
        ank ank2 = new ank();
        ank2.ex(n3);
        ank2.ey(n2);
        String string2 = this.b(node, cmr, true);
        String string3 = this.b(node, cms, true);
        String string4 = this.b(node, cmq, true);
        ank2.cr(string4);
        int n4 = lut.Q(string2);
        if (n4 <= 0) {
            throw new fwd("Node 'SFDoorOpenSpecialEffect' has invalid value [" + string2 + "]");
        }
        int n5 = lut.Q(string3);
        if (n5 <= 0) {
            throw new fwd("Node 'SFDoorCloseSpecialEffect' has invalid value [" + string3 + "]");
        }
        ank2.ev(n4);
        ank2.ew(n5);
        return ank2;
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
}

