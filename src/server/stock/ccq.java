// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class ccq {
    dkh Ua = dkh.aqz();
    hhc bi = new hhc(0, 1);

    public List C(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.b(document, jtz2.getName());
    }

    private List b(Document document, String string) {
        List list = null;
        Node node = jqv.f("SFObjectPalette", document);
        if (node != null) {
            hhc hhc2 = jqv.t(document);
            if (hhc2.equals(this.bi)) {
                list = this.P(node);
            } else {
                dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
        }
        return list;
    }

    private List P(Node node) {
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h("PaletteFile", node);
        for (Node node2 : list) {
            String string = jqv.dJ(node2);
            if (string == null) continue;
            jtz jtz2 = new jtz(string);
            arrayList.add(jtz2);
        }
        return arrayList;
    }
}

