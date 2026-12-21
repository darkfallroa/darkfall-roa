// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class lye {
    private hhc bi = new hhc(0, 1);
    public static List lBC = kvs.cgy();
    public static List lBD = kvs.cgy();

    public void R() {
        String string = "xml-files/client/cc_config/equipment.xml";
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            assert (false);
            return;
        }
        try {
            this.q(document, kqo.qK(string));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
    }

    private void q(Document document, String string) {
        assert (document != null);
        Node node = jqv.f("SFCharacterFeatureSetConfig", document);
        if (node == null) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        this.eW(node);
        this.eX(node);
    }

    private void eW(Node node) {
        String string = "DressList";
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = kvs.cgy();
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = jqv.h(string, node2);
            if (list2 == null) {
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            for (Node node3 : list2) {
                if (node3 == null) continue;
                arrayList.add(jqv.dJ(node3));
            }
            lBD.add(arrayList);
        }
    }

    private void eX(Node node) {
        String string = "DressFeatureList";
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ArrayList arrayList = kvs.cgy();
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = jqv.h(string, node2);
            if (list2 == null) {
                // empty if block
            }
            if (list2 != null) {
                for (Node node3 : list2) {
                    if (node3 == null) continue;
                    arrayList.add(jqv.dJ(node3));
                }
            }
            lBC.add(arrayList);
        }
    }

    public List crX() {
        return lBD;
    }

    public List crY() {
        return lBC;
    }

    public static List crZ() {
        return (List)lBD.get(new Random().nextInt(lBD.size()));
    }

    public static List csa() {
        return (List)lBC.get(new Random().nextInt(lBC.size()));
    }
}

