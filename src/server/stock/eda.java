// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class eda {
    hhc bi = new hhc(0, 1);

    public acx hS(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/distancetimers/" + string);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.m(document, kqo.qK(string));
    }

    private acx m(Document document, String string) {
        hhc hhc2;
        acx acx2 = null;
        Node node = jqv.f("SFAnimationDistanceTimerTemplate", document);
        if (node != null && (hhc2 = jqv.t(document)).equals(this.bi)) {
            acx2 = this.bj(node);
            acx2.aL(string);
        }
        return acx2;
    }

    private acx bj(Node node) {
        acx acx2 = new acx();
        Node node2 = null;
        node2 = jqv.f("AnimationDistanceTimerList", node);
        NodeList nodeList = node2.getChildNodes();
        cuh cuh2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (!node2.getNodeName().equals("AnimationDistanceTimer") || (cuh2 = this.bk(node2)) == null) continue;
            acx2.a(cuh2);
        }
        return acx2;
    }

    private cuh bk(Node node) {
        cuh cuh2 = new cuh();
        Node node2 = jqv.f("AnimationDistanceTimerType", node);
        if (node2 != null) {
            cuh2.gP(jqv.dO(node2));
        }
        if ((node2 = jqv.f("AnimationDistanceTimerSetName", node)) != null) {
            cuh2.dI(jqv.dJ(node2));
        }
        if ((node2 = jqv.f("AnimationDistanceTimerDeltaTimePerUnit", node)) != null) {
            cuh2.I(jqv.dN(node2));
        }
        return cuh2;
    }
}

