// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class iig
extends lnz {
    public static final hhc ly = new hhc(0, 1, 0);

    public iig() {
    }

    public iig(kkn kkn2) {
        super(kkn2);
    }

    public void bES() {
        fcv fcv2 = this.ResourceTree.pi(lft.laR);
        String string = lft.Jl(fcv2.getType());
        this.H(fcv2.getType(), string);
        fcv fcv3 = this.ResourceTree.d(fcv2);
        while (fcv3 != null) {
            string = lft.Jl(fcv3.getType());
            this.H(fcv3.getType(), string);
            fcv3 = this.ResourceTree.e(fcv3);
        }
    }

    private void nE(String string) {
        int n2 = lft.rv(string);
        if (n2 <= 0) {
            throw new cml("File '" + string + "' has invalid name.");
        }
        this.H(n2, string);
    }

    private void H(int n2, String string) {
        String string2 = "xml-files/server/resourcecontainers/treasure map inventory/" + string;
        try {
            Map map2;
            Document document = jqv.pK(string2);
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            ftm ftm2 = new ftm();
            ftm2.ResourceType = n2;
            Node node2 = jqv.f("SFTreasureMapInventory", node);
            if (node2 != null) {
                ftm2.gUh = this.eQ(node2);
            }
            if ((map2 = hsj.bww()).containsKey(ftm2.ResourceType)) {
                throw new iyg("TreasureMapInventoryInfo for resource '" + ftm2.getResourceName() + "' already exists.");
            }
            map2.put(ftm2.ResourceType, ftm2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }
}

