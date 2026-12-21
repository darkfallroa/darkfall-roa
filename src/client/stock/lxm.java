// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxm {
    public static final nmk bikn = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private String biko = "NONE";

    public void bjv(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bikn);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFResourceHarvestingInfo", node);
            if (list.isEmpty()) {
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    deq deq2 = this.aiv((Node)list.get(i));
                    if (dho.byf(deq2.ResourceType)) {
                        // empty if block
                    }
                    dho.aaa(this.biko, deq2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of resourceharvestinginfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private ddx aiu(Node node) {
        String string = lrq.aaa(node, "ResourceName");
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("Attribute 'SFResourceName' has invalid value.");
        }
        int n2 = lrq.aab(node, "Quantity");
        if (n2 < 1) {
            throw new aci("Attribute 'Quantity' has invalid value.");
        }
        float f = lrq.aac(node, "Probability");
        if (f <= 0.0f || f > 1.0f) {
            throw new aci("Attribute 'Probability' has invalid value.");
        }
        ddx ddx2 = new ddx();
        ddx2.ResourceType = n;
        ddx2.gjm = n2;
        ddx2.Probability = f;
        return ddx2;
    }

    private deq aiv(Node node) {
        int n;
        deq deq2 = new deq();
        String string = lrq.aaa(node, "ResourceName");
        this.biko = lrq.aaa(node, "AreaName");
        if (this.biko == null || this.biko.equals("")) {
            this.biko = "NONE";
        }
        if ((n = this.ResourceTree.arm(string)) <= 0) {
            throw new aci("Attribute 'SFResourceName' has invalid value.");
        }
        List list = lrq.aac("SFHarvestingItem", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFHarvestingItem' nodes found for resource '" + string + "'");
        }
        ddx[] ddxArray = new ddx[list.size()];
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            try {
                ddxArray[i] = this.aiu((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of harvestingitem " + i + " for resource '" + string + "' failed.", acf2);
            }
        }
        float f = 0.0f;
        int n3 = ddxArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            f += ddxArray[n2].Probability;
        }
        if (f < 0.999995f) {
            throw new acf("TotalProbability < 1.0");
        }
        if (f > 1.000005f) {
            throw new acf("TotalProbability > 1.0");
        }
        deq2.ResourceType = n;
        deq2.vjm.put(this.biko, ddxArray);
        return deq2;
    }
}

