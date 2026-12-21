// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class xn
extends lnz {
    public static final hhc ly = new hhc(0, 1, 0);

    public void pm() {
        String string;
        fcv fcv2 = this.ResourceTree.pi(lft.lad);
        fcv fcv3 = this.ResourceTree.d(fcv2);
        while (fcv3 != null) {
            string = lft.Jk(fcv3.getType());
            this.h(fcv3.getType(), string);
            fcv3 = this.ResourceTree.e(fcv3);
        }
        fcv2 = this.ResourceTree.pi(lft.lae);
        fcv3 = this.ResourceTree.d(fcv2);
        while (fcv3 != null) {
            string = lft.Jk(fcv3.getType());
            this.h(fcv3.getType(), string);
            fcv3 = this.ResourceTree.e(fcv3);
        }
        fcv2 = this.ResourceTree.pi(lft.laf);
        fcv3 = this.ResourceTree.d(fcv2);
        while (fcv3 != null) {
            string = lft.Jk(fcv3.getType());
            this.h(fcv3.getType(), string);
            fcv3 = this.ResourceTree.e(fcv3);
        }
    }

    private void h(int n2, String string) {
        String string2 = "xml-files/server/resourcecontainers/chest inventory/" + string;
        if (!kqo.qG(string2)) {
            return;
        }
        try {
            Document document = jqv.pK(string2);
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            grv grv2 = new grv();
            grv2.ResourceType = n2;
            Node node2 = jqv.i("SFChestInventory", node);
            double d2 = jqv.g(node2, "MaxSpawnTime");
            if (d2 <= 0.0) {
                throw new fwd("Attribute 'MaxSpawnTime' has invalid value.");
            }
            double d3 = jqv.g(node2, "MinSpawnTime");
            if (d3 < 0.0) {
                throw new fwd("Attribute 'MinSpawnTime' has invalid value.");
            }
            if (d2 <= d3) {
                throw new iyg("MaximumSpawnTime <= MinimumSpawnTime.");
            }
            grv2.hCn = d2 * 60.0;
            grv2.hCo = d3 * 60.0;
            grv2.hCp = this.eQ(node2);
            Map map2 = hsj.bwD();
            if (map2.containsKey(grv2.ResourceType)) {
                throw new iyg("ChestInventoryInfo for resource '" + grv2.getResourceName() + "' already exists.");
            }
            map2.put(grv2.ResourceType, grv2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }
}

