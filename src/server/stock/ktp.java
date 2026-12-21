// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ktp {
    public static final hhc ly = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();

    public void qX(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFResourceHarvestingInfo", node);
            if (list.isEmpty()) {
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    jhe jhe2 = this.eH((Node)list.get(i2));
                    if (lji.KV(jhe2.ResourceType)) {
                        throw new iyg("ResourceHarvestingInfo for resource '" + jhe2.getResourceName() + "' already exists.");
                    }
                    lji.a(jhe2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of resourceharvestinginfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private lfh eG(Node node) {
        String string = jqv.e(node, "ResourceName");
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("Attribute 'SFResourceName' has invalid value.");
        }
        int n3 = jqv.f(node, "Quantity");
        if (n3 < 1) {
            throw new fwd("Attribute 'Quantity' has invalid value.");
        }
        float f2 = jqv.g(node, "Probability");
        if (f2 <= 0.0f || f2 > 1.0f) {
            throw new fwd("Attribute 'Probability' has invalid value.");
        }
        lfh lfh2 = new lfh();
        lfh2.ResourceType = n2;
        lfh2.jW = n3;
        lfh2.Probability = f2;
        return lfh2;
    }

    private jhe eH(Node node) {
        String string = jqv.e(node, "ResourceName");
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("Attribute 'SFResourceName' has invalid value.");
        }
        List list = jqv.h("SFHarvestingItem", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFHarvestingItem' nodes found for resource '" + string + "'");
        }
        lfh[] lfhArray = new lfh[list.size()];
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                lfhArray[i2] = this.eG((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of harvestingitem " + i2 + " for resource '" + string + "' failed.", iyg2);
            }
        }
        float f2 = 0.0f;
        int n4 = lfhArray.length;
        for (n3 = 0; n3 < n4; ++n3) {
            f2 += lfhArray[n3].Probability;
        }
        if (f2 < 0.999995f) {
            throw new iyg("TotalProbability < 1.0");
        }
        if (f2 > 1.000005f) {
            throw new iyg("TotalProbability > 1.0");
        }
        jhe jhe2 = new jhe();
        jhe2.ResourceType = n2;
        jhe2.jzF = lfhArray;
        return jhe2;
    }
}

