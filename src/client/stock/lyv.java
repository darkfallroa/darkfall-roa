// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.structure.SFStructureModifierScope;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lyv {
    public static final String biqj = "SFXML";
    public static final String biqk = "SFStructureSpawnUpSpecialEffect";
    public static final String biql = "SFStructureSpawnDownSpecialEffect";
    public static final String biqm = "SFStructureSpawnUpLargeSpecialEffect";
    public static final String biqn = "SFStructureSpawnDownLargeSpecialEffect";
    public static final String biqo = "SFStructureEndSpawningUpSpecialEffect";
    public static final String biqp = "SFStructureDestroySpecialEffect";
    public static final String biqq = "SFStructureDamageSpecialEffect";
    public static final String biqr = "SFStructureSFXSpecialEffect";
    public static final String biqs = "SFStructureSpawnUpSingleSpecialEffect";
    public static final String biqt = "SFStructureSpawnDownSingleSpecialEffect";
    public static final String biqu = "SFStructureDamageLevelChangeSpecialEffect";
    public static final String biqv = "SFStructureEndSpawningDownSpecialEffect";
    public static final String biqw = "SFAttributeBonus";
    public static final String biqx = "Scope";
    public static final String biqy = "AttributeType";
    public static final String biqz = "Value";
    public static final String bira = "SFMineInfo";
    public static final String birb = "SFStructureInfo";
    public static final String birc = "SFGateMesh";
    public static final String cdav = "SFActivationBuffKey";
    public static final String cdaw = "SFActivationCost";
    public static final nmk bird = new nmk(0, 1, 0);

    public void bkv(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bird);
        try {
            NodeList nodeList = document.getElementsByTagName(birb);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdp();
            bbl bbl2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                bbl2 = null;
                try {
                    bbl2 = this.alz(nodeList.item(i));
                    string2 = bbl2.coj();
                    if (map2.containsKey(new Integer(bbl2.coi()))) {
                        throw new acf("A Structure with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(bbl2.coi()), bbl2);
                    continue;
                }
                catch (acf acf2) {
                    if (bbl2 != null && string2 != null) {
                        throw new acf("Parsing of Structure With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of Structure " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private bbl alz(Node node) {
        Object object;
        Object object2;
        String string = this.aae(node, "SFResourceName", true);
        int n = SFGamelogicInfo.sby().arm(string);
        if (n < 0) {
            throw new aci("Node 'SFResourceName' has invalid value [" + string + "]");
        }
        bbl bbl2 = new bbl();
        bbl2.agn(string);
        bbl2.aqs(n);
        String string2 = this.aae(node, biqk, true);
        String string3 = this.aae(node, biql, true);
        String string4 = this.aae(node, biqo, true);
        String string5 = this.aae(node, biqp, true);
        String string6 = this.aae(node, biqm, true);
        String string7 = this.aae(node, biqn, true);
        String string8 = this.aae(node, biqs, true);
        String string9 = this.aae(node, biqt, true);
        String string10 = this.aae(node, biqv, true);
        String string11 = this.aae(node, biqu, true);
        String string12 = this.aae(node, birc, false);
        bbl2.ara(SFSpecialEffectConstants.ago(string8));
        bbl2.arb(SFSpecialEffectConstants.ago(string9));
        bbl2.ard(SFSpecialEffectConstants.ago(string10));
        bbl2.arc(SFSpecialEffectConstants.ago(string11));
        bbl2.aqw(SFSpecialEffectConstants.ago(string2));
        bbl2.aqv(SFSpecialEffectConstants.ago(string3));
        bbl2.aqz(SFSpecialEffectConstants.ago(string6));
        bbl2.aqy(SFSpecialEffectConstants.ago(string7));
        bbl2.aqu(SFSpecialEffectConstants.ago(string4));
        bbl2.aqt(SFSpecialEffectConstants.ago(string5));
        bbl2.agp(string12);
        String string13 = this.aae(node, cdav, false);
        bbl2.bzg(string13);
        String string14 = this.aae(node, cdaw, false);
        if (string14 != null) {
            bbl2.eep(Integer.parseInt(string14.trim()));
        }
        int n2 = 0;
        while ((object2 = this.aae(node, (String)(object = biqq + n2), false)) != null) {
            bbl2.agm((String)object2);
            ++n2;
        }
        n2 = 0;
        while ((object2 = this.aae(node, (String)(object = biqr + n2), false)) != null) {
            bbl2.agl((String)object2);
            ++n2;
        }
        object = lrq.aac(biqw, node);
        object2 = object.iterator();
        while (object2.hasNext()) {
            Node node2 = (Node)object2.next();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            String string15 = namedNodeMap.getNamedItem(biqx).getNodeValue();
            String string16 = namedNodeMap.getNamedItem(biqy).getNodeValue();
            float f = Float.parseFloat(namedNodeMap.getNamedItem(biqz).getNodeValue());
            SFStructureModifierScope sFStructureModifierScope = SFStructureModifierScope.valueOf(string15);
            assert (string15 != null);
            bbk bbk2 = new bbk(sFStructureModifierScope, string16, f);
            bbl2.aaa(bbk2);
        }
        object2 = lrq.aad(bira, node);
        boolean bl = lrq.abf((Node)object2);
        bbl2.afr(bl);
        return bbl2;
    }

    private String aae(Node node, String string, boolean bl) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            if (bl) {
                throw new aci("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = lrq.aay(node2);
        if ((string2 == null || string2.trim().equals("")) && bl) {
            throw new aci("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    public void bkw(String string) {
        String string2 = "xml-files/gamelogicinfo/structuresinfolist.xml";
        Document document = lrq.bfw(string2);
        lrq.aaa(document, bird);
        try {
            Node node = this.aac(string, document);
            if (node == null) {
                throw new acf("Could not find The Node to remove (" + string + ")");
            }
            node.getParentNode().removeChild(node);
            lrr.aaa(document, SFDarkfallConfig.bprh + string2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    public boolean aaw(String string, boolean bl) {
        String string2 = "structtemplate.xml";
        return this.aac(string, bl, string2);
    }

    public boolean aac(String string, boolean bl, String string2) {
        Object object = "xml-files/worldbuilder/structure-templates/" + string2;
        Document document = lrq.bfw((String)object);
        lrq.aaa(document, bird);
        object = "xml-files/gamelogicinfo/structuresinfolist.xml";
        Document document2 = lrq.bfw((String)object);
        lrq.aaa(document2, bird);
        try {
            Node node;
            Node node2;
            Node node3 = this.aac(string, document2);
            if (node3 != null) {
                if (!bl) {
                    return false;
                }
                node3.getParentNode().removeChild(node3);
            }
            if ((node2 = lrq.aaa(birb, node = lrq.aaa(biqj, (Node)document))) == null) {
                return false;
            }
            Node node4 = lrq.aaa("SFResourceName", node2);
            if (node4 == null) {
                throw new aci("Node 'SFResourceName' does not exist.");
            }
            Node node5 = this.aas(node4);
            node5.setNodeValue(string);
            Node node6 = lrq.aaa(biqj, (Node)document2);
            Node node7 = document2.importNode(node2, true);
            node6.appendChild(node7);
            lrr.aaa(document2, SFDarkfallConfig.bprh + (String)object);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + (String)object + "' failed.", acf2);
        }
        return true;
    }

    private Node aac(String string, Document document) {
        NodeList nodeList = document.getElementsByTagName(birb);
        if (nodeList.getLength() == 0) {
            return null;
        }
        for (int i = 0; i < nodeList.getLength(); ++i) {
            try {
                String string2 = this.aae(nodeList.item(i), "SFResourceName", true);
                if (!string.equalsIgnoreCase(string2)) continue;
                return nodeList.item(i);
            }
            catch (acf acf2) {
                throw new acf("Parsing of Structure " + i + " failed.", acf2);
            }
        }
        return null;
    }

    public Node aas(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem(biqz);
                return node;
            }
        }
        return null;
    }
}

