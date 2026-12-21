// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class lup {
    nhv ajf = nhv.sgx();
    nmk hlo = new nmk(0, 1);

    public List abg(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aak(document, lqo2.getName());
    }

    private List aak(Document document, String string) {
        List list = null;
        Node node = lrq.aaa("SFObjectPalette", (Node)document);
        if (node != null) {
            nmk nmk2 = lrq.aab(document);
            if (nmk2.equals(this.hlo)) {
                list = this.agg(node);
            } else {
                nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
        }
        return list;
    }

    private List agg(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac("PaletteFile", node);
        for (Node node2 : list) {
            String string = lrq.aay(node2);
            if (string == null) continue;
            lqo lqo2 = new lqo(string);
            arrayList.add(lqo2);
        }
        return arrayList;
    }
}

