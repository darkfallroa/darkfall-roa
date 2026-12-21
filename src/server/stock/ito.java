// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class ito {
    public static final hhc ly = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();

    public void on(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            NodeList nodeList = document.getElementsByTagName("Constraint");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwG();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    ecf ecf2 = this.do(nodeList.item(i2));
                    if (map2.containsKey(ecf2.ResourceType)) {
                        throw new iyg("A constraint for resource '" + ecf2.getResourceName() + "' already exists.");
                    }
                    map2.put(ecf2.ResourceType, ecf2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of constraint " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private ecf do(Node node) {
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "RepairDistance");
        if (f2 <= 0.0f) {
            throw new fwd("Attribute 'RepairDistance' has invalid value.");
        }
        float f3 = jqv.g(node, "UsableDistance");
        if (f3 <= 0.0f) {
            throw new fwd("Attribute 'UsableDistance' has invalid value.");
        }
        return new ecf(n2, f2, f3);
    }
}

