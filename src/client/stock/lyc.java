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
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;
import spenefett.gamelogic.framework.object.structure.SFStructureModifierScope;
import spenefett.util.SFGamelogicInfo;

public class lyc {
    public static final nmk bilz = new nmk(0, 1, 0);
    public static final String bima = "SFCityElementAddOnInfo";
    public static final String bimb = "ItemResourceType";
    public static final String bimc = "SFAttributeBonus";
    public static final String bimd = "Scope";
    public static final String bime = "AttributeType";
    public static final String bimf = "Value";
    public static final String bimg = "TileConstraint";
    public static final String bimh = "SFValidStructure";
    public static final String bimi = "ResourceName";

    public void bkc(String string) {
        if (string == null) {
            throw new ach("filePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bilz);
        try {
            NodeList nodeList = document.getElementsByTagName(bima);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sel();
            dql dql2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                dql2 = null;
                try {
                    dql2 = this.ajb(nodeList.item(i));
                    string2 = SFGamelogicInfo.sby().dww(dql2.jko());
                    if (map2.containsKey(new Integer(dql2.jko()))) {
                        throw new acf("An obelisk with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(dql2.jko()), dql2);
                    continue;
                }
                catch (acf acf2) {
                    if (dql2 != null && string2 != null) {
                        throw new acf("Parsing of ObeliskInfo With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of ObeliskInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dql ajb(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(bimb);
        int n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
        if (n <= 0) {
            throw new aci("Attribute 'ItemResourceType' has invalid value [" + node2.getNodeValue() + "]");
        }
        dql dql2 = new dql();
        dql2.cde(n);
        dql2.abg(this.ajc(node));
        dql2.adb(this.ajd(node));
        return dql2;
    }

    private List ajc(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac(bimc, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            String string = namedNodeMap.getNamedItem(bimd).getNodeValue();
            SFStructureModifierScope sFStructureModifierScope = SFStructureModifierScope.valueOf(string);
            String string2 = namedNodeMap.getNamedItem(bimg).getNodeValue();
            SFTileRatingConstraint sFTileRatingConstraint = SFTileRatingConstraint.valueOf(string2);
            String string3 = namedNodeMap.getNamedItem(bime).getNodeValue();
            float f = Float.parseFloat(namedNodeMap.getNamedItem(bimf).getNodeValue());
            bbk bbk2 = new bbk(sFStructureModifierScope, string3, f, sFTileRatingConstraint);
            arrayList.add(bbk2);
        }
        return arrayList;
    }

    private List ajd(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac(bimh, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            String string = namedNodeMap.getNamedItem(bimi).getNodeValue();
            int n = SFGamelogicInfo.sby().arm(string);
            if (n <= 0) {
                throw new aci("Attribute 'ResourceName' has invalid value [" + string + "]");
            }
            arrayList.add(n);
        }
        return arrayList;
    }
}

