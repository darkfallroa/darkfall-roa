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

public class lsk {
    public static final nmk bhrs = new nmk(0, 1, 0);

    public void bgk(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrs);
        try {
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scp();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    Node node = nodeList.item(i);
                    int n = this.acc(node);
                    List list = lrq.aac("SFResourceSpecialEffectMapping", node);
                    if (list.isEmpty()) {
                        throw new acf("No 'SFResourceSpecialEffectMapping' nodes found for event '" + bsf.amb(n) + "'");
                    }
                    nji[] njiArray = new nji[list.size()];
                    for (int j = 0; j < list.size(); ++j) {
                        try {
                            njiArray[j] = this.acd((Node)list.get(j));
                            continue;
                        }
                        catch (acf acf2) {
                            throw new acf("Parsing of mapping " + j + " failed for event '" + bsf.amb(n) + "'", acf2);
                        }
                    }
                    Integer n2 = new Integer(n);
                    if (map2.containsKey(n2)) {
                        throw new aco("A mapping for event '" + bsf.amb(n) + "' already exists in the map.");
                    }
                    map2.put(n2, njiArray);
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of event " + i + " failed.", acf3);
                }
            }
        }
        catch (acf acf4) {
            throw new acf("Parsing of file '" + string + "' failed.", acf4);
        }
    }

    private int acc(Node node) {
        Node node2 = lrq.aad("SFEventName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFEventName' has invalid value.");
        }
        int n = bsf.akl(string);
        if (n <= 0) {
            throw new aci("EventName '" + string + "' is invalid.");
        }
        return n;
    }

    private nji acd(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        List list = lrq.aac("SFSpecialEffectName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFSpecialEffectName' nodes found for resource '" + SFGamelogicInfo.sby().dww(n) + "'");
        }
        int[] nArray = new int[list.size()];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            node2 = (Node)list.get(i);
            String string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("Node 'SFSpecialEffectName' has invalid value.");
            }
            nArray[i] = SFSpecialEffectConstants.ago(string);
            if (nArray[i] > 0) continue;
            throw new aci("SpecialEffectName '" + string + "' is invalid.");
        }
        nji nji2 = new nji();
        nji2.ResourceType = n;
        nji2.btpx = nArray;
        return nji2;
    }
}

