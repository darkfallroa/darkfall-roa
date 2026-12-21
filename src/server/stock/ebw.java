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
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

public class ebw {
    hhc bi = new hhc(0, 1);

    public Map fF(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/effects/" + string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.a(document, kqo.qK(string));
    }

    private Map a(Document document, String string) {
        Map map2 = null;
        Node node = jqv.f("SFAnimationEffects", document);
        if (node == null) {
            assert (false);
            return null;
        }
        hhc hhc2 = jqv.t(document);
        if (hhc2.equals(this.bi)) {
            map2 = this.bh(node);
        }
        return map2;
    }

    private Map bh(Node node) {
        Map map2 = kvs.cgz();
        Node node2 = null;
        node2 = jqv.f("EffectList", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("AnimationState")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("StateName");
            if (node3 == null) {
                assert (false);
                return map2;
            }
            String string = node3.getNodeValue();
            List list = jqv.h("Effect", node2);
            ArrayList arrayList = kvs.cgy();
            for (Node node4 : list) {
                eyb eyb2 = this.bi(node4);
                if (eyb2 == null) continue;
                arrayList.add(eyb2);
            }
            if (arrayList.isEmpty()) continue;
            map2.put(string, arrayList);
        }
        return map2;
    }

    private eyb bi(Node node) {
        Object object;
        eyb eyb2 = new eyb();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("EffectName");
        if (node2 != null) {
            object = node2.getNodeValue();
            int n2 = lut.Q((String)object);
            assert (n2 > 0);
            eyb2.rV(n2);
        }
        if ((node2 = namedNodeMap.getNamedItem("StartTime")) != null) {
            eyb2.setStartTime(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("BoneName")) != null) {
            eyb2.iB(node2.getNodeValue());
        }
        if ((object = jqv.dS(node2 = jqv.f("Offset", node))) != null) {
            eyb2.setOffset((SFVector3)object);
        } else {
            eyb2.setOffset(new SFVector3());
        }
        return eyb2;
    }

    public void a(String string, eyb eyb2, String string2) {
        assert (string != null && !string.equals(""));
        assert (string2 != null && !string2.equals(""));
        assert (eyb2 != null);
        Map map2 = this.fF(string2);
        assert (map2 != null);
        cno cno2 = new cno();
        List list = (List)map2.get(string);
        if (list == null) {
            list = kvs.cgy();
        }
        list.clear();
        list.add(eyb2);
        map2.put(string, list);
        if (!map2.isEmpty()) {
            cno2.b(map2, string2);
        }
    }
}

