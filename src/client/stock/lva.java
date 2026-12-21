// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class lva {
    nhv ajf = nhv.sgx();
    nmk hlo = new nmk(0, 1);

    public List qph() {
        Document document = null;
        try {
            document = lrq.bfw("worldbuilder/wb_specialeffectlist.xml");
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            return null;
        }
        return this.aak(document, lqq.bfc("worldbuilder/wb_specialeffectlist.xml"));
    }

    private List aak(Document document, String string) {
        List list = null;
        Node node = lrq.aaa("SpecialEffectListWorldbuilder", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFANIMATIONPART_TEMPLATE [" + string + "] is invalid!");
            return list;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            return list;
        }
        list = this.agk(node);
        return list;
    }

    private List agk(Node node) {
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac("SpecialEffect", node);
        for (Node node2 : list) {
            boolean bl;
            pbo pbo2 = new pbo();
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("Name");
            if (node3 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "getSpecialEffects() : Name is null for SFX Node!");
                continue;
            }
            pbo2.setName(node3.getNodeValue());
            Node node4 = namedNodeMap.getNamedItem("NeedSource");
            if (node4 != null && (bl = Boolean.parseBoolean(node4.getNodeValue()))) {
                pbo2.bsa(true);
                nhv.aav(0, this.getClass().getSimpleName(), "getSpecialEffects() : SFX [" + String.valueOf(pbo2) + "] needs a target!");
            }
            arrayList.add(pbo2);
        }
        return arrayList;
    }
}

