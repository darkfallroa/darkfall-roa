// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.structure.SFStructureModifierScope;

public class kdd {
    public static final String bv = "SFXML";
    public static final String kkk = "SFStructureSpawnUpSpecialEffect";
    public static final String kkl = "SFStructureSpawnDownSpecialEffect";
    public static final String kkm = "SFStructureSpawnUpLargeSpecialEffect";
    public static final String kkn = "SFStructureSpawnDownLargeSpecialEffect";
    public static final String kko = "SFStructureEndSpawningUpSpecialEffect";
    public static final String kkp = "SFStructureDestroySpecialEffect";
    public static final String kkq = "SFStructureDamageSpecialEffect";
    public static final String kkr = "SFStructureSFXSpecialEffect";
    public static final String kks = "SFStructureSpawnUpSingleSpecialEffect";
    public static final String kkt = "SFStructureSpawnDownSingleSpecialEffect";
    public static final String kku = "SFStructureDamageLevelChangeSpecialEffect";
    public static final String kkv = "SFStructureEndSpawningDownSpecialEffect";
    public static final String kkw = "SFAttributeBonus";
    public static final String kkx = "Scope";
    public static final String kky = "AttributeType";
    public static final String kkz = "Value";
    public static final String kkA = "SFMineInfo";
    public static final String kkB = "SFStructureInfo";
    public static final String kkC = "SFGateMesh";
    public static final hhc ly = new hhc(0, 1, 0);

    public void qe(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(kkB);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwx();
            ld ld2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                ld2 = null;
                try {
                    ld2 = this.eq(nodeList.item(i2));
                    string2 = ld2.hp();
                    if (map2.containsKey(new Integer(ld2.ho()))) {
                        throw new iyg("A Structure with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(ld2.ho()), ld2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (ld2 != null && string2 != null) {
                        throw new iyg("Parsing of Structure With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of Structure " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private ld eq(Node node) {
        Object object;
        Object object2;
        String string = this.b(node, "SFResourceName", true);
        int n2 = hsj.bvJ().getType(string);
        if (n2 < 0) {
            throw new fwd("Node 'SFResourceName' has invalid value [" + string + "]");
        }
        ld ld2 = new ld();
        ld2.P(string);
        ld2.ay(n2);
        String string2 = this.b(node, kkk, true);
        String string3 = this.b(node, kkl, true);
        String string4 = this.b(node, kko, true);
        String string5 = this.b(node, kkp, true);
        String string6 = this.b(node, kkm, true);
        String string7 = this.b(node, kkn, true);
        String string8 = this.b(node, kks, true);
        String string9 = this.b(node, kkt, true);
        String string10 = this.b(node, kkv, true);
        String string11 = this.b(node, kku, true);
        String string12 = this.b(node, kkC, false);
        ld2.aG(lut.Q(string8));
        ld2.aH(lut.Q(string9));
        ld2.aJ(lut.Q(string10));
        ld2.aI(lut.Q(string11));
        ld2.aC(lut.Q(string2));
        ld2.aB(lut.Q(string3));
        ld2.aF(lut.Q(string6));
        ld2.aE(lut.Q(string7));
        ld2.aA(lut.Q(string4));
        ld2.az(lut.Q(string5));
        ld2.R(string12);
        int n3 = 0;
        while ((object2 = this.b(node, (String)(object = kkq + n3), false)) != null) {
            ld2.O((String)object2);
            ++n3;
        }
        n3 = 0;
        while ((object2 = this.b(node, (String)(object = kkr + n3), false)) != null) {
            ld2.N((String)object2);
            ++n3;
        }
        object = jqv.h(kkw, node);
        object2 = object.iterator();
        while (object2.hasNext()) {
            Node node2 = (Node)object2.next();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            String string13 = namedNodeMap.getNamedItem(kkx).getNodeValue();
            String string14 = namedNodeMap.getNamedItem(kky).getNodeValue();
            float f2 = Float.parseFloat(namedNodeMap.getNamedItem(kkz).getNodeValue());
            SFStructureModifierScope sFStructureModifierScope = SFStructureModifierScope.valueOf(string13);
            assert (string13 != null);
            hjo hjo2 = new hjo(sFStructureModifierScope, string14, f2);
            ld2.a(hjo2);
        }
        object2 = jqv.i(kkA, node);
        boolean bl2 = jqv.dQ((Node)object2);
        ld2.G(bl2);
        return ld2;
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

    public void qf(String string) {
        String string2 = "xml-files/gamelogicinfo/structuresinfolist.xml";
        Document document = jqv.pK(string2);
        jqv.c(document, ly);
        try {
            Node node = this.d(string, document);
            if (node == null) {
                throw new iyg("Could not find The Node to remove (" + string + ")");
            }
            node.getParentNode().removeChild(node);
            gbw.p(document, hip.igT + string2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }

    public boolean s(String string, boolean bl2) {
        String string2 = "structtemplate.xml";
        return this.b(string, bl2, string2);
    }

    public boolean b(String string, boolean bl2, String string2) {
        String string3 = "xml-files/worldbuilder/structure-templates/" + string2;
        Document document = jqv.pK(string3);
        jqv.c(document, ly);
        string3 = "xml-files/gamelogicinfo/structuresinfolist.xml";
        Document document2 = jqv.pK(string3);
        jqv.c(document2, ly);
        try {
            Node node;
            Node node2;
            Node node3 = this.d(string, document2);
            if (node3 != null) {
                if (!bl2) {
                    return false;
                }
                node3.getParentNode().removeChild(node3);
            }
            if ((node2 = jqv.f(kkB, node = jqv.f(bv, document))) == null) {
                return false;
            }
            Node node4 = jqv.f("SFResourceName", node2);
            if (node4 == null) {
                throw new fwd("Node 'SFResourceName' does not exist.");
            }
            Node node5 = this.m(node4);
            node5.setNodeValue(string);
            Node node6 = jqv.f(bv, document2);
            Node node7 = document2.importNode(node2, true);
            node6.appendChild(node7);
            gbw.p(document2, hip.igT + string3);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string3 + "' failed.", iyg2);
        }
        return true;
    }

    private Node d(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName(kkB);
        if (nodeList.getLength() == 0) {
            return null;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            try {
                String string2 = this.b(nodeList.item(i2), "SFResourceName", true);
                if (!string.equalsIgnoreCase(string2)) continue;
                return nodeList.item(i2);
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of Structure " + i2 + " failed.", iyg2);
            }
        }
        return null;
    }

    public Node m(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem(kkz);
                return node;
            }
        }
        return null;
    }
}

