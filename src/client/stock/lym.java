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
import spenefett.util.SFGamelogicInfo;

public class lym {
    public static final String binh = "SFXML";
    public static final String bini = "SFHouseInfo";
    public static final String binj = "SFDoorXML";
    public static final String bink = "SFDoorOpenSpecialEffect";
    public static final String binl = "SFDoorCloseSpecialEffect";
    public static final String binm = "DeedResourceType";
    public static final nmk binn = new nmk(0, 1, 0);

    public void bkp(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, binn);
        try {
            NodeList nodeList = document.getElementsByTagName(bini);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sek();
            cvr cvr2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                cvr2 = null;
                try {
                    cvr2 = this.ald(nodeList.item(i));
                    string2 = SFGamelogicInfo.sby().dww(cvr2.hiu());
                    if (map2.containsKey(new Integer(cvr2.hiu()))) {
                        throw new acf("A House with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(cvr2.hiu()), cvr2);
                    continue;
                }
                catch (acf acf2) {
                    if (cvr2 != null && string2 != null) {
                        throw new acf("Parsing of HouseInfo With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of HouseInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cvr ald(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem(binm);
        int n = SFGamelogicInfo.sby().arm(node2.getNodeValue());
        if (n <= 0) {
            throw new aci("Attribute 'DeedResourceType' has invalid value [" + node2.getNodeValue() + "]");
        }
        String string = this.aae(node, "SFResourceName", true);
        int n2 = SFGamelogicInfo.sby().arm(string);
        if (n2 <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value [" + string + "]");
        }
        cvr cvr2 = new cvr();
        cvr2.bkg(n2);
        cvr2.bkh(n);
        String string2 = this.aae(node, bink, true);
        String string3 = this.aae(node, binl, true);
        String string4 = this.aae(node, binj, true);
        cvr2.aot(string4);
        int n3 = SFSpecialEffectConstants.ago(string2);
        if (n3 <= 0) {
            throw new aci("Node 'SFDoorOpenSpecialEffect' has invalid value [" + string2 + "]");
        }
        int n4 = SFSpecialEffectConstants.ago(string3);
        if (n4 <= 0) {
            throw new aci("Node 'SFDoorCloseSpecialEffect' has invalid value [" + string3 + "]");
        }
        cvr2.bke(n3);
        cvr2.bkf(n4);
        return cvr2;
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
}

