// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

public class ery {
    public static final String FILENAME = "barber_resource_list.xml";
    public static final String fzt = "EMPTY";
    public static final String bv = "SFBarberResourceList";
    public static final String fzu = "Race";
    public static final String fzv = "Value";
    public static final String fzw = "ResourceList";
    public static final String fzx = "Type";
    public static final String fzy = "Resources";
    private hhc bi = new hhc(0, 1);

    public Map aHD() {
        String string = "xml-files/client/resource/barber_resource_list.xml";
        Map map2 = kvs.cgz();
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            assert (false);
            return null;
        }
        try {
            map2 = this.o(document, kqo.qK(string));
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
        return map2;
    }

    public List L(String string) {
        String string2 = "xml-files/client/resource/barber_resource_list.xml";
        return this.v(string2, string);
    }

    private List v(String string, String string2) {
        Document document = null;
        List list = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
            assert (false);
            return null;
        }
        try {
            list = this.d(document, kqo.qK(string), string2);
        }
        catch (arb arb2) {
            throw new kfc("Error Parsing SFFile [" + string + "]", arb2);
        }
        return list;
    }

    private List d(Document document, String string, String string2) {
        assert (document != null);
        List list = kvs.cgy();
        Node node = jqv.f(bv, document);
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
        String string3 = fzu;
        List list2 = jqv.h(string3, node);
        if (list2 == null || list2.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string3 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string3 + "] Node");
        }
        for (Node node2 : list2) {
            string3 = fzv;
            Node node3 = node2.getAttributes().getNamedItem(string3);
            if (node3 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string3 + "]");
                assert (false);
                throw new arb("Could noe parse [" + string3 + "] Node");
            }
            if (!node3.getNodeValue().equalsIgnoreCase(string2)) continue;
            list = this.bp(node2);
            break;
        }
        return list;
    }

    private Map o(Document document, String string) {
        assert (document != null);
        Map map2 = kvs.cgz();
        Node node = jqv.f(bv, document);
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
        String string2 = fzu;
        List list = jqv.h(string2, node);
        if (list == null || list.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new arb("Could noe parse [" + string2 + "] Node");
        }
        for (Node node2 : list) {
            string2 = fzv;
            Node node3 = node2.getAttributes().getNamedItem(string2);
            if (node3 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new arb("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node3.getNodeValue();
            map2.put(string3, this.bp(node2));
        }
        return map2;
    }

    private List bp(Node node) {
        ArrayList arrayList = kvs.cgy();
        String string = fzw;
        List list = jqv.h(string, node);
        if (list == null || list.isEmpty()) {
            dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            assert (false);
            throw new arb("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            String[] stringArray;
            string = fzx;
            Node node3 = node2.getAttributes().getNamedItem(string);
            if (node3 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            String string2 = node3.getNodeValue();
            string = fzy;
            Node node4 = node2.getAttributes().getNamedItem(string);
            if (node4 == null) {
                dkh.c(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new arb("Could noe parse [" + string + "] Node");
            }
            ArrayList arrayList2 = kvs.cgy();
            StringTokenizer stringTokenizer = new StringTokenizer(node4.getNodeValue(), ",");
            while (stringTokenizer.hasMoreElements()) {
                stringArray = stringTokenizer.nextToken();
                if (stringArray.equals(fzt)) {
                    stringArray = "";
                }
                arrayList2.add(stringArray);
            }
            stringArray = arrayList2.toArray(new String[arrayList2.size()]);
            ecd ecd2 = new ecd(stringArray, 0, string2);
            arrayList.add(ecd2);
        }
        return arrayList;
    }

    public Map ip(String string) {
        String string2 = "xml-files/client/resource/barber_resource_list.xml";
        Map map2 = kvs.cgz();
        List list = this.v(string2, string);
        for (ecd ecd2 : list) {
            String[] stringArray = ecd2.fdT;
            if (stringArray == null || stringArray.length <= 0) continue;
            int n2 = hsj.bvJ().getType(stringArray[1]);
            int n3 = this.getLayerType(n2).ordinal();
            map2.put(n3, ecd2);
        }
        return map2;
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        cex cex2 = (cex)hsj.bvJ().pi(n2);
        if (cex2 == null) {
            return null;
        }
        return cex2.zr();
    }
}

