// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyq {
    public static final nmk bipw = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bku(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bipw);
            NodeList nodeList = document.getElementsByTagName("Constraint");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.seg();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    dmn dmn2 = this.alj(nodeList.item(i));
                    if (map2.containsKey(dmn2.xot)) {
                        throw new acf("A constraint for resource '" + dmn2.getResourceName() + "' already exists.");
                    }
                    map2.put(dmn2.xot, dmn2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of constraint " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dmn alj(Node node) {
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "RepairDistance");
        if (f <= 0.0f) {
            throw new aci("Attribute 'RepairDistance' has invalid value.");
        }
        float f2 = lrq.aac(node, "UsableDistance");
        if (f2 <= 0.0f) {
            throw new aci("Attribute 'UsableDistance' has invalid value.");
        }
        return new dmn(n, f, f2);
    }
}

