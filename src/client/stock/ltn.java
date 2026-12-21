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
import spenefett.util.SFGamelogicInfo;

public class ltn {
    private nmk hlo = new nmk(0, 1);

    public Map bhp(String string) {
        String string2 = "xml-files/client/cc_config/" + string;
        Document document = null;
        Map map2 = null;
        try {
            document = lrq.bfw(string2);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            assert (false);
            return null;
        }
        try {
            map2 = this.aai(document, lqq.bfc(string2));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string2 + "]", aco2);
        }
        return map2;
    }

    private Map aai(Document document, String string) {
        Object object2;
        assert (document != null);
        Map map2 = ner.rzk();
        Node node = lrq.aaa("SFCharacterFeatureSetConfig", (Node)document);
        if (node == null) {
            nhv.aav(5, this.getClass().getName(), "SFFile [" + string + "] is invalid!");
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Rootnode is invalid");
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            nhv.aav(5, this.getClass().getName(), "Cannot Load. Wrong Version: " + String.valueOf(nmk2));
            assert (false);
            throw new aco("Could noe parse file [" + string + "]. Vrong Version [" + String.valueOf(nmk2) + "]. Supported Version = " + String.valueOf(this.hlo));
        }
        String string2 = "ResourceList";
        List list = lrq.aac(string2, node);
        if (list == null || list.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        for (Object object2 : list) {
            string2 = "Type";
            Node node2 = object2.getAttributes().getNamedItem(string2);
            if (node2 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node2.getNodeValue();
            string2 = "SFResourceName";
            List list2 = lrq.aac(string2, (Node)object2);
            if (list2 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            ArrayList arrayList = ner.rzj();
            for (Node node3 : list2) {
                if (node3 != null) {
                    arrayList.add(lrq.aay(node3));
                }
                map2.put(string3, arrayList);
            }
        }
        List list3 = this.adn(node);
        map2.put("DRESS_CLOTHES", list3);
        object2 = this.ado(node);
        map2.put("DRESS_FEATURES", object2);
        return map2;
    }

    private List adn(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "DressList";
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = lrq.aac(string, node2);
            if (list2 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            for (Node node3 : list2) {
                if (node3 == null) continue;
                arrayList.add(lrq.aay(node3));
            }
        }
        return arrayList;
    }

    private List ado(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = "DressFeatureList";
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            nhv.aav(4, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            return arrayList;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            string = "SFResourceName";
            Node node2 = (Node)iterator.next();
            List list2 = lrq.aac(string, node2);
            if (list2 == null) {
                nhv.aav(4, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                return arrayList;
            }
            Iterator iterator2 = list2.iterator();
            while (iterator2.hasNext()) {
                boolean bl = false;
                Node node3 = (Node)iterator2.next();
                if (node3 == null) continue;
                String string2 = lrq.aay(node3);
                if (!string2.equals("")) {
                    int n = SFGamelogicInfo.sby().arm(string2);
                    if (n <= 0) {
                        String string3 = "ResourceType < 0 for ResourceName = " + string2;
                        assert (false) : string3;
                        throw new aco("Could noe parse [" + string + "] Node. Invalid ResourceName = " + string2);
                    }
                } else {
                    if (bl) {
                        assert (false) : "Empty resource string found more than once for this featureset. FIX PLEASE -> []";
                        continue;
                    }
                    bl = true;
                }
                arrayList.add(string2);
            }
        }
        return arrayList;
    }
}

