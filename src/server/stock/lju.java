// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lju {
    public static final hhc eln = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();

    public void rM(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFMapping");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwF();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    Node node = nodeList.item(i2);
                    String string2 = jqv.e(node, "ResourceName");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Attribute 'ResourceName' has invalid value.");
                    }
                    int n3 = this.ResourceTree.getType(string2);
                    if (n3 <= 0) {
                        throw new fwd("ResourceName '" + string2 + "' is invalid.");
                    }
                    String string3 = jqv.e(node, "SpecialEffectName");
                    if (string3 == null || string3.trim().equals("")) {
                        throw new fwd("Attribute 'SpecialEffectName' has invalid value for resource'" + string2 + "'");
                    }
                    int n4 = lut.Q(string3);
                    if (n4 <= 0) {
                        throw new fwd("SpecialEffectName '" + string3 + "' is invalid for resource'" + string2 + "'");
                    }
                    if (map2.containsKey(n3)) {
                        throw new arb("A mapping for resource '" + string2 + "' already exists in the ResourceToSpecialEffectMap.");
                    }
                    map2.put(n3, n4);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of mappingnode " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }
}

