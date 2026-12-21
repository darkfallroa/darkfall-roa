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

public class jkb {
    public static final String rm = "SFCityList";
    public static final String cge = "City";
    public static final String jHk = "Filename";
    hhc bi = new hhc(0, 1);

    public List nj() {
        String string = "xml-files/zones/filtered_cities.xml";
        if (!kqo.qG(string)) {
            return this.hm();
        }
        return this.L(string);
    }

    public List hm() {
        String string = "xml-files/zones/cities.xml";
        return this.L(string);
    }

    private List L(String string) {
        assert (kqo.qG(string));
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.b(document, kqo.qK(string));
    }

    private List b(Document document, String string) {
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            return arrayList;
        }
        List list = jqv.h(cge, node);
        for (Node node2 : list) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem(jHk);
            if (node3 != null) {
                String string2 = node3.getNodeValue();
                arrayList.add(string2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }

    public Map bRS() {
        String string = "xml-files/zones/cities.xml";
        return this.px(string);
    }

    public List bRT() {
        String string = "xml-files/zones/extra_cities.xml";
        aie aie2 = new aie();
        ArrayList arrayList = kvs.cgy();
        if (!kqo.qG(string)) {
            return arrayList;
        }
        List list = this.L(string);
        if (list == null) {
            return arrayList;
        }
        for (String string2 : list) {
            alr alr2 = aie2.cd(string2);
            if (alr2 == null) continue;
            arrayList.add(alr2);
        }
        return arrayList;
    }

    private Map px(String string) {
        aie aie2 = new aie();
        Map map2 = kvs.cgz();
        List list = this.L(string);
        if (list == null) {
            return map2;
        }
        for (String string2 : list) {
            alr alr2 = aie2.cd(string2);
            if (alr2 == null) continue;
            o o2 = hip.bX(alr2.zl());
            String string3 = hip.i(o2).toLowerCase();
            List list2 = (List)map2.get(string3);
            if (list2 == null) {
                list2 = kvs.cgy();
                map2.put(string3, list2);
            }
            list2.add(alr2);
        }
        return map2;
    }
}

