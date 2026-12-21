// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class tf {
    private hhc bi = new hhc(0, 1);

    public List t(jtz jtz2) {
        hhc hhc2;
        ArrayList arrayList = kvs.cgy();
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return null;
        }
        Node node = jqv.f("SFFileDumpList", document);
        if (node != null && (hhc2 = jqv.t(document)).equals(this.bi)) {
            List list = jqv.h("SFFile", node);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                Node node2 = (Node)list.get(i2);
                jtz jtz3 = new jtz(hip.igT + jqv.dJ(node2));
                if (!jtz3.exists()) continue;
                arrayList.add(jtz3);
            }
        }
        return arrayList;
    }
}

