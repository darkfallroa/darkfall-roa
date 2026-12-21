// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class lts {
    public static final String bhvq = "SFCityList";
    public static final String bhvr = "City";
    public static final String bhvs = "Filename";
    nmk hlo = new nmk(0, 1);

    public List qop() {
        String string = "xml-files/zones/filtered_cities.xml";
        if (!lqq.bey(string)) {
            return this.qoq();
        }
        return this.bhk(string);
    }

    public List qoq() {
        String string = "xml-files/zones/cities.xml";
        return this.bhk(string);
    }

    private List bhk(String string) {
        assert (lqq.bey(string));
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aak(document, lqq.bfc(string));
    }

    private List aak(Document document, String string) {
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa(bhvq, (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return arrayList;
        }
        List list = lrq.aac(bhvr, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(bhvs);
            if (node3 != null) {
                String string2 = node3.getNodeValue();
                arrayList.add(string2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }

    public Map qor() {
        String string = "xml-files/zones/cities.xml";
        return this.bhq(string);
    }

    public List qos() {
        String string = "xml-files/zones/extra_cities.xml";
        ltt ltt2 = new ltt();
        ArrayList arrayList = ner.rzj();
        if (!lqq.bey(string)) {
            return arrayList;
        }
        List list = this.bhk(string);
        if (list == null) {
            return arrayList;
        }
        for (String string2 : list) {
            bml bml2 = ltt2.bhr(string2);
            if (bml2 == null) continue;
            arrayList.add(bml2);
        }
        return arrayList;
    }

    private Map bhq(String string) {
        ltt ltt2 = new ltt();
        Map map2 = ner.rzk();
        List list = this.bhk(string);
        if (list == null) {
            return map2;
        }
        for (String string2 : list) {
            bml bml2 = ltt2.bhr(string2);
            if (bml2 == null) continue;
            ngk ngk2 = SFDarkfallConfig.ajg(bml2.dxc());
            String string3 = SFDarkfallConfig.aag(ngk2).toLowerCase();
            List list2 = (List)map2.get(string3);
            if (list2 == null) {
                list2 = ner.rzj();
                map2.put(string3, list2);
            }
            list2.add(bml2);
        }
        return map2;
    }
}

