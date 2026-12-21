// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class lyk {
    public static final nmk bimr = new nmk(0, 1, 0);
    public static final String bims = "SFDeployableObjectDefinitions";
    public static final String bimt = "SFDeployableObjectInfo";
    public static final String bimu = "ItemResourceType";
    public static final String bimv = "ResourceType";
    public static final String bimw = "MaxNumPrPlayer";
    public static final String bimx = "Global";
    public static final String bimy = "MaxPerTile";
    public static final String bimz = "MinDist";
    public static final String bina = "MinAcess";
    public static final String binb = "TTL";
    public static final String binc = "AnnotationResourceType";
    public static final String bind = "AnnotationText";
    public static final String bine = "RemovalSFX";

    public void bki(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bimr);
        try {
            NodeList nodeList = document.getElementsByTagName(bimt);
            if (nodeList.getLength() == 0) {
                return;
            }
            ark ark2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                ark2 = this.alc(nodeList.item(i));
                if (SFGamelogicInfo.sck().containsKey(ark2.bwy())) {
                    throw new acf("A ItemResourceType already exists with ResourceName='" + SFGamelogicInfo.sby().dww(ark2.bwy()));
                }
                if (SFGamelogicInfo.scl().containsKey(ark2.bwz())) {
                    throw new acf("A Resource already exists with ResourceName='" + SFGamelogicInfo.sby().dww(ark2.bwz()));
                }
                SFGamelogicInfo.sck().put(ark2.bwy(), ark2);
                SFGamelogicInfo.scl().put(ark2.bwz(), ark2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private ark alc(Node node) {
        Node node2;
        Node node3;
        NamedNodeMap namedNodeMap = node.getAttributes();
        ark ark2 = new ark();
        Node node4 = namedNodeMap.getNamedItem(bimu);
        assert (node4 != null);
        int n = SFGamelogicInfo.sby().arm(node4.getNodeValue());
        if (n <= 0) {
            throw new aci("Attribute 'ItemResourceType' has invalid value [" + node4.getNodeValue() + "]");
        }
        ark2.akh(n);
        Node node5 = namedNodeMap.getNamedItem(bimv);
        assert (node5 != null);
        int n2 = SFGamelogicInfo.sby().arm(node5.getNodeValue());
        if (n2 <= 0) {
            throw new aci("Attribute 'ResourceType' has invalid value [" + node5.getNodeValue() + "]");
        }
        ark2.aki(n2);
        Node node6 = namedNodeMap.getNamedItem(binc);
        if (node6 != null) {
            int n3 = SFGamelogicInfo.sby().arm(node6.getNodeValue());
            if (n2 <= 0) {
                throw new aci("Attribute 'AnnotationResourceType' has invalid value [" + node6.getNodeValue() + "]");
            }
            ark2.akl(n3);
            node3 = namedNodeMap.getNamedItem(bind);
            if (node3 != null) {
                ark2.aeq(node3.getNodeValue());
            } else {
                ark2.aeq(SFResourceConstants.brt(ark2.bwz()));
            }
        }
        if ((node2 = namedNodeMap.getNamedItem(bine)) != null) {
            int n4 = SFSpecialEffectConstants.ago(node2.getNodeValue());
            if (n2 <= 0) {
                throw new aci("Attribute 'RemovalSFX' has invalid value [" + node2.getNodeValue() + "]");
            }
            ark2.akm(n4);
        }
        node3 = namedNodeMap.getNamedItem(bimw);
        assert (node3 != null);
        int n5 = Integer.parseInt(node3.getNodeValue());
        ark2.akj(n5);
        Node node7 = namedNodeMap.getNamedItem(bimx);
        assert (node7 != null);
        boolean bl = Boolean.parseBoolean(node7.getNodeValue());
        ark2.aes(bl);
        Node node8 = namedNodeMap.getNamedItem(bimy);
        assert (node8 != null);
        int n6 = Integer.parseInt(node8.getNodeValue());
        ark2.akk(n6);
        Node node9 = namedNodeMap.getNamedItem(bimz);
        assert (node9 != null);
        float f = Float.parseFloat(node9.getNodeValue());
        ark2.setMinDistance(f);
        Node node10 = namedNodeMap.getNamedItem(bina);
        assert (node10 != null);
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(node10.getNodeValue());
        assert (sFPlayerAccessLevelType != null);
        ark2.aad(sFPlayerAccessLevelType);
        Node node11 = namedNodeMap.getNamedItem(binb);
        assert (node11 != null);
        float f2 = Float.parseFloat(node11.getNodeValue());
        ark2.abj(f2);
        return ark2;
    }
}

