// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class grq {
    public static final hhc eln = new hhc(0, 1, 0);
    private dux si = hsj.bvG();
    private dux ResourceTree = hsj.bvJ();

    public void kL(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            Node node = jqv.i("XML", document);
            List list = jqv.h("HostileLiquid", node);
            if (list.isEmpty()) {
                return;
            }
            Map map2 = hsj.bwH();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    jtk jtk2 = this.bE((Node)list.get(i2));
                    if (map2.containsKey(jtk2.ResourceType)) {
                        throw new arb("A hostileliquidinfo for resource '" + jtk2.getResourceName() + "' already exists.");
                    }
                    map2.put(jtk2.ResourceType, jtk2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private jtk bE(Node node) {
        assert (node != null);
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "DamageMagnitude");
        if (f2 >= 0.0f) {
            throw new fwd("Attribute 'DamageMagnitude' has invalid value.");
        }
        String string2 = jqv.e(node, "EffectName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'EffectName' has invalid value.");
        }
        int n3 = this.si.getType(string2);
        if (n3 <= 0) {
            throw new fwd("EffectName '" + string2 + "' is invalid.");
        }
        String string3 = jqv.e(node, "SpecialEffectName");
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Attribute 'SpecialEffectName' has invalid value.");
        }
        int n4 = lut.Q(string3);
        if (n4 <= 0) {
            throw new fwd("SpecialEffectName '" + string3 + "' is invalid.");
        }
        return new jtk(n2, f2, n3, n4);
    }
}

