// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class crv {
    private hhc bi = new hhc(0, 1);

    public Map fF(String string) {
        String string2 = "xml-files/client/cc_config/" + string;
        Document document = null;
        Map map2 = null;
        try {
            document = jqv.pK(string2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            assert (false);
            return null;
        }
        try {
            map2 = this.a(document, kqo.qK(string2));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string2 + "]", arb2);
        }
        return map2;
    }

    private Map a(Document document, String string) {
        Object object2;
        assert (document != null);
        Map map2 = kvs.cgz();
        Node node = jqv.f("SFCharacterFeatureSetConfig", document);
        if (node == null) {
            dkh.c(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            dkh.c(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + hhc2);
            assert (false);
            throw new arb("Could noe parse file [" + string + "]. Vrong Version [" + hhc2 + "]. Supported Version = " + this.bi);
        }
        String string2 = "ResourceList";
        List list = jqv.h(string2, node);
        if (list == null || list.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        for (Object object2 : list) {
            string2 = "Type";
            Node node2 = object2.getAttributes().getNamedItem(string2);
            if (node2 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node2.getNodeValue();
            string2 = "SFResourceName";
            List list2 = jqv.h(string2, (Node)object2);
            if (list2 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            ArrayList arrayList = kvs.cgy();
            for (Node node3 : list2) {
                if (node3 != null) {
                    arrayList.add(jqv.dJ(node3));
                }
                map2.put(string3, arrayList);
            }
        }
        List list3 = this.aQ(node);
        map2.put("DRESS_CLOTHES", list3);
        object2 = this.aR(node);
        map2.put("DRESS_FEATURES", object2);
        return map2;
    }

    private List aQ(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = "DressList";
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = jqv.h(string, node2);
            if (list2 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            for (Node node3 : list2) {
                if (node3 == null) continue;
                arrayList.add(jqv.dJ(node3));
            }
        }
        return arrayList;
    }

    private List aR(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = "DressFeatureList";
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            dkh.c(4, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            return arrayList;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = jqv.h(string, node2);
            if (list2 == null) {
                dkh.c(4, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                return arrayList;
            }
            Iterator iterator2 = list2.iterator();
            while (iterator2.hasNext()) {
                boolean bl2 = false;
                Node node3 = (Node)iterator2.next();
                if (node3 == null) continue;
                String string2 = jqv.dJ(node3);
                if (!string2.equals("")) {
                    int n2 = hsj.bvJ().getType(string2);
                    if (n2 <= 0) {
                        String string3 = "ResourceType < 0 for ResourceName = " + string2;
                        assert (false) : string3;
                        throw new arb("Could noe parse [" + string + "] Node. Invalid ResourceName = " + string2);
                    }
                } else {
                    if (bl2) {
                        assert (false) : "Empty resource string found more than once for this featureset. FIX PLEASE -> []";
                        continue;
                    }
                    bl2 = true;
                }
                arrayList.add(string2);
            }
        }
        return arrayList;
    }
}

