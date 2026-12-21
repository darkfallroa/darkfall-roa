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
import spenefett.util.SFGamelogicInfo;

public class ltk {
    public static final String bhun = "barber_resource_list.xml";
    public static final String bhuo = "EMPTY";
    public static final String bhup = "SFBarberResourceList";
    public static final String bhuq = "Race";
    public static final String bhur = "Value";
    public static final String bhus = "ResourceList";
    public static final String bhut = "Type";
    public static final String bhuu = "Resources";
    private nmk hlo = new nmk(0, 1);

    public Map qnz() {
        String string = "xml-files/client/resource/barber_resource_list.xml";
        Map map2 = ner.rzk();
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            assert (false);
            return null;
        }
        try {
            map2 = this.aag(document, lqq.bfc(string));
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
        return map2;
    }

    public List bhk(String string) {
        String string2 = "xml-files/client/resource/barber_resource_list.xml";
        return this.acf(string2, string);
    }

    private List acf(String string, String string2) {
        Document document = null;
        List list = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            nhv.aav(5, this.getClass().getName(), "Document Parse Exception: " + String.valueOf(acn2));
            assert (false);
            return null;
        }
        try {
            list = this.aad(document, lqq.bfc(string), string2);
        }
        catch (aco aco2) {
            throw new acn("Error Parsing SFFile [" + string + "]", aco2);
        }
        return list;
    }

    private List aad(Document document, String string, String string2) {
        assert (document != null);
        List list = ner.rzj();
        Node node = lrq.aaa(bhup, (Node)document);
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
        String string3 = bhuq;
        List list2 = lrq.aac(string3, node);
        if (list2 == null || list2.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string3 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string3 + "] Node");
        }
        for (Node node2 : list2) {
            string3 = bhur;
            Node node3 = node2.getAttributes().getNamedItem(string3);
            if (node3 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string3 + "]");
                assert (false);
                throw new aco("Could noe parse [" + string3 + "] Node");
            }
            if (!node3.getNodeValue().equalsIgnoreCase(string2)) continue;
            list = this.adl(node2);
            break;
        }
        return list;
    }

    private Map aag(Document document, String string) {
        assert (document != null);
        Map map2 = ner.rzk();
        Node node = lrq.aaa(bhup, (Node)document);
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
        String string2 = bhuq;
        List list = lrq.aac(string2, node);
        if (list == null || list.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
            assert (false);
            throw new aco("Could noe parse [" + string2 + "] Node");
        }
        for (Node node2 : list) {
            string2 = bhur;
            Node node3 = node2.getAttributes().getNamedItem(string2);
            if (node3 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string2 + "]");
                assert (false);
                throw new aco("Could noe parse [" + string2 + "] Node");
            }
            String string3 = node3.getNodeValue();
            map2.put(string3, this.adl(node2));
        }
        return map2;
    }

    private List adl(Node node) {
        ArrayList arrayList = ner.rzj();
        String string = bhus;
        List list = lrq.aac(string, node);
        if (list == null || list.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
            assert (false);
            throw new aco("Could noe parse [" + string + "] Node");
        }
        for (Node node2 : list) {
            String[] stringArray;
            string = bhut;
            Node node3 = node2.getAttributes().getNamedItem(string);
            if (node3 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            String string2 = node3.getNodeValue();
            string = bhuu;
            Node node4 = node2.getAttributes().getNamedItem(string);
            if (node4 == null) {
                nhv.aav(5, this.getClass().getName(), "traverseDocument() : Error getting node [" + string + "]");
                assert (false);
                throw new aco("Could noe parse [" + string + "] Node");
            }
            ArrayList arrayList2 = ner.rzj();
            StringTokenizer stringTokenizer = new StringTokenizer(node4.getNodeValue(), ",");
            while (stringTokenizer.hasMoreElements()) {
                stringArray = stringTokenizer.nextToken();
                if (stringArray.equals(bhuo)) {
                    stringArray = "";
                }
                arrayList2.add(stringArray);
            }
            stringArray = arrayList2.toArray(new String[arrayList2.size()]);
            nft nft2 = new nft(stringArray, 0, string2);
            arrayList.add(nft2);
        }
        return arrayList;
    }

    public Map bhl(String string) {
        String string2 = "xml-files/client/resource/barber_resource_list.xml";
        Map map2 = ner.rzk();
        List list = this.acf(string2, string);
        for (nft nft2 : list) {
            String[] stringArray = nft2.bszt;
            if (stringArray == null || stringArray.length <= 0) continue;
            int n = SFGamelogicInfo.sby().arm(stringArray[1]);
            int n2 = this.getLayerType(n).ordinal();
            map2.put(n2, nft2);
        }
        return map2;
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        if (njb2 == null) {
            return null;
        }
        return njb2.fnn();
    }
}

