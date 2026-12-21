// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class iip {
    private hhc bi = new hhc(0, 1);

    public ijv nF(String string) {
        Document document = null;
        try {
            document = jqv.pK("xml-files/object/animation/transitions/" + string);
        }
        catch (kfc kfc2) {
            return null;
        }
        ijv ijv2 = this.u(document, kqo.qK(string));
        if (ijv2 == null) {
            // empty if block
        }
        return ijv2;
    }

    public ijv ah(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return null;
        }
        ijv ijv2 = this.u(document, jtz2.getName());
        if (ijv2 == null) {
            // empty if block
        }
        return ijv2;
    }

    private ijv u(Document document, String string) {
        Node node;
        hhc hhc2;
        ijv ijv2 = null;
        Node node2 = jqv.f("SFAnimationTransitionTemplate", document);
        if (node2 != null && (hhc2 = jqv.t(document)).equals(this.bi) && (node = jqv.f("SFAnimationTransitionSet", node2)) != null && (ijv2 = this.dh(node)) != null) {
            ijv2.nL(string);
        }
        return ijv2;
    }

    public ijv dh(Node node) {
        ijv ijv2 = new ijv();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("Name")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionList")) continue;
            List list = jqv.h("Transition", node2);
            int n2 = list.size();
            for (int i3 = 0; i3 < n2; ++i3) {
                ijv2.b(this.di((Node)list.get(i3)));
            }
        }
        ijv2.setName(string);
        return ijv2;
    }

    private hsb di(Node node) {
        int n2 = 0;
        int n3 = 0;
        boolean bl2 = false;
        boolean bl3 = false;
        String string = "no name";
        hsb hsb2 = new hsb();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("TransitionFromSetID")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionToSetID")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionName")) {
                string = jqv.dJ(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUseAsReverse")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionData")) continue;
            this.a(hsb2, node2);
        }
        hsb2.At(n2);
        hsb2.Au(n3);
        hsb2.ly(bl2);
        hsb2.setName(string);
        return hsb2;
    }

    private void a(hsb hsb2, Node node) {
        int n2 = 0;
        int n3 = 0;
        double d2 = 0.0;
        double d3 = 0.0;
        double d4 = 0.0;
        boolean bl2 = false;
        boolean bl3 = false;
        double d5 = 0.0;
        double d6 = 0.0;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            node2 = nodeList.item(i2);
            if (node2.getNodeName().equals("AnimationPartID")) {
                n2 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionType")) {
                n3 = jqv.dO(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionDuration")) {
                d2 = jqv.dN(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionDelayTime")) {
                d3 = jqv.dN(node2);
                continue;
            }
            if (node2.getNodeName().equals("AnimationStartPoint")) {
                d4 = jqv.dN(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUsePositionMultiplier")) {
                bl3 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUseSpeedMultiplier")) {
                bl2 = jqv.dQ(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionPositionMultiplier")) {
                d6 = jqv.dN(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionSpeedMultiplier")) continue;
            d5 = jqv.dN(node2);
        }
        hsb2.ak(d4);
        hsb2.aj(d3);
        hsb2.ai(d2);
        hsb2.pB(n3);
        hsb2.gx(bl3);
        hsb2.gw(bl2);
        hsb2.am(d6);
        hsb2.al(d5);
    }
}

