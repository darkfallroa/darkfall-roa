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
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFVector3;

public class lvl {
    nmk hlo = new nmk(0, 1);

    public Map bhp(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/effects/" + string);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aai(document, lqq.bfc(string));
    }

    private Map aai(Document document, String string) {
        Map map2 = null;
        Node node = lrq.aaa("SFAnimationEffects", (Node)document);
        if (node == null) {
            assert (false);
            return null;
        }
        nmk nmk2 = lrq.aab(document);
        if (nmk2.equals(this.hlo)) {
            map2 = this.agt(node);
        }
        return map2;
    }

    private Map agt(Node node) {
        Map map2 = ner.rzk();
        Node node2 = null;
        node2 = lrq.aaa("EffectList", node);
        NodeList nodeList = node2.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("AnimationState")) continue;
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("StateName");
            if (node3 == null) {
                assert (false);
                return map2;
            }
            String string = node3.getNodeValue();
            List list = lrq.aac("Effect", node2);
            ArrayList arrayList = ner.rzj();
            for (Node node4 : list) {
                nnf nnf2 = this.agu(node4);
                if (nnf2 == null) continue;
                arrayList.add(nnf2);
            }
            if (arrayList.isEmpty()) continue;
            map2.put(string, arrayList);
        }
        return map2;
    }

    private nnf agu(Node node) {
        Object object;
        nnf nnf2 = new nnf();
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("EffectName");
        if (node2 != null) {
            object = node2.getNodeValue();
            int n = SFSpecialEffectConstants.ago((String)object);
            assert (n > 0);
            nnf2.dyx(n);
        }
        if ((node2 = namedNodeMap.getNamedItem("StartTime")) != null) {
            nnf2.setStartTime(Float.parseFloat(node2.getNodeValue()));
        }
        if ((node2 = namedNodeMap.getNamedItem("BoneName")) != null) {
            nnf2.bqi(node2.getNodeValue());
        }
        if ((object = lrq.abh(node2 = lrq.aaa("Offset", node))) != null) {
            nnf2.setOffset((SFVector3)object);
        } else {
            nnf2.setOffset(new SFVector3());
        }
        return nnf2;
    }

    public void aaa(String string, nnf nnf2, String string2) {
        assert (string != null && !string.equals(""));
        assert (string2 != null && !string2.equals(""));
        assert (nnf2 != null);
        Map map2 = this.bhp(string2);
        assert (map2 != null);
        lwn lwn2 = new lwn();
        List list = (List)map2.get(string);
        if (list == null) {
            list = ner.rzj();
        }
        list.clear();
        list.add(nnf2);
        map2.put(string, list);
        if (!map2.isEmpty()) {
            lwn2.aaf(map2, string2);
        }
    }
}

