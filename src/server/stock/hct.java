// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class hct {
    dkh Ua = dkh.aqz();
    hhc bi = new hhc(0, 1);

    public List bon() {
        Document document = null;
        try {
            document = jqv.pK("worldbuilder/wb_specialeffectlist.xml");
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            return null;
        }
        return this.b(document, kqo.qK("worldbuilder/wb_specialeffectlist.xml"));
    }

    private List b(Document document, String string) {
        List list = null;
        Node node = jqv.f("SpecialEffectListWorldbuilder", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return list;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            return list;
        }
        list = this.cf(node);
        return list;
    }

    private List cf(Node node) {
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h("SpecialEffect", node);
        for (Node node2 : list) {
            boolean bl2;
            asa asa2 = new asa();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "getSpecialEffects() : Name is null for SFX Node!");
                continue;
            }
            asa2.setName(node3.getNodeValue());
            Node node4 = namedNodeMap.getNamedItem("NeedSource");
            if (node4 != null && (bl2 = Boolean.parseBoolean(node4.getNodeValue()))) {
                asa2.by(true);
                dkh.c(0, this.getClass().getSimpleName(), "getSpecialEffects() : SFX [" + asa2 + "] needs a target!");
            }
            arrayList.add(asa2);
        }
        return arrayList;
    }
}

