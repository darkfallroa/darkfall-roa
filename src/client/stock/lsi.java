// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsi {
    public static final nmk bhrp = new nmk(0, 1, 0);
    private lwx bhrq = new lwx();
    private SFListItemTree caw = SFGamelogicInfo.sbv();

    public void bgi(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrp);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFEffectToSpecialEffectParser", "loadEffectToSpecialEffectMap() No 'SFMapping' nodes found.");
                return;
            }
            Map map2 = SFGamelogicInfo.sco();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    Node node = nodeList.item(i);
                    int n = this.aca(node);
                    List list = lrq.aac("SFResourceSpecialEffectMapping", node);
                    if (list.isEmpty()) {
                        throw new acf("No 'SFResourceSpecialEffectMapping' nodes found for effect '" + this.caw.dww(n) + "'");
                    }
                    nja[] njaArray = new nja[list.size()];
                    for (int j = 0; j < list.size(); ++j) {
                        try {
                            njaArray[j] = this.acb((Node)list.get(j));
                            continue;
                        }
                        catch (acf acf2) {
                            throw new acf("Parsing of resourcespecialeffectmapping " + j + " failed for effect '" + this.caw.dww(n) + "'", acf2);
                        }
                    }
                    Integer n2 = new Integer(n);
                    if (map2.containsKey(n2)) {
                        throw new aco("A mapping for effect '" + this.caw.dww(n) + "' already exists in the map.");
                    }
                    map2.put(n2, njaArray);
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of effect " + i + " failed.", acf3);
                }
            }
        }
        catch (acf acf4) {
            throw new acf("Parsing of file '" + string + "' failed.", acf4);
        }
    }

    private int aca(Node node) {
        Node node2 = lrq.aad("SFEffectName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEffectName' has invalid value.");
        }
        int n = this.caw.arm(string);
        if (n <= 0) {
            throw new aci("EffectName '" + string + "' is invalid.");
        }
        return n;
    }

    private nja acb(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad("SFAttributeName", node);
        int n2 = this.bhrq.ahl(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFAttributeName' has invalid value.");
        }
        List list = lrq.aac("SFSpecialEffectName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFSpecialEffectName' nodes found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
        }
        int[] nArray = new int[list.size()];
        int n3 = nArray.length;
        for (int i = 0; i < n3; ++i) {
            node2 = (Node)list.get(i);
            String string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFSpecialEffectName' has invalid value.");
            }
            nArray[i] = SFSpecialEffectConstants.ago(string);
            if (nArray[i] > 0) continue;
            throw new aci("SpecialEffectName '" + string + "' is invalid.");
        }
        nja nja2 = new nja();
        nja2.ResourceType = n;
        nja2.AttributeType = n2;
        nja2.btpx = nArray;
        return nja2;
    }
}

