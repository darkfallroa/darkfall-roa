// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lvp {
    private nmk hlo = new nmk(0, 1);

    public nno bji(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/transitions/" + string);
        }
        catch (acn acn2) {
            return null;
        }
        nno nno2 = this.aav(document, lqq.bfc(string));
        if (nno2 == null) {
            // empty if block
        }
        return nno2;
    }

    public nno abk(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return null;
        }
        nno nno2 = this.aav(document, lqo2.getName());
        if (nno2 == null) {
            // empty if block
        }
        return nno2;
    }

    private nno aav(Document document, String string) {
        Node node;
        nmk nmk2;
        nno nno2 = null;
        Node node2 = lrq.aaa("SFAnimationTransitionTemplate", (Node)document);
        if (node2 != null && (nmk2 = lrq.aab(document)).equals(this.hlo) && (node = lrq.aaa("SFAnimationTransitionSet", node2)) != null && (nno2 = this.ahd(node)) != null) {
            nno2.btu(string);
        }
        return nno2;
    }

    public nno ahd(Node node) {
        nno nno2 = new nno();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        String string = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("Name")) {
                string = lrq.aay(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionList")) continue;
            List list = lrq.aac("Transition", node2);
            int n = list.size();
            for (int j = 0; j < n; ++j) {
                nno2.aab(this.ahe((Node)list.get(j)));
            }
        }
        nno2.setName(string);
        return nno2;
    }

    private nnn ahe(Node node) {
        int n = 0;
        int n2 = 0;
        boolean bl = false;
        boolean bl2 = false;
        String string = "no name";
        nnn nnn2 = new nnn();
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("TransitionFromSetID")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionToSetID")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionName")) {
                string = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUseAsReverse")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionData")) continue;
            this.aaa(nnn2, node2);
        }
        nnn2.dzo(n);
        nnn2.dzp(n2);
        nnn2.bpy(bl);
        nnn2.setName(string);
        return nnn2;
    }

    private void aaa(nnn nnn2, Node node) {
        int n = 0;
        int n2 = 0;
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.0;
        boolean bl = false;
        boolean bl2 = false;
        double d4 = 0.0;
        double d5 = 0.0;
        NodeList nodeList = node.getChildNodes();
        Node node2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (node2.getNodeName().equals("AnimationPartID")) {
                n = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionType")) {
                n2 = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionDuration")) {
                d = lrq.abc(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionDelayTime")) {
                d2 = lrq.abc(node2);
                continue;
            }
            if (node2.getNodeName().equals("AnimationStartPoint")) {
                d3 = lrq.abc(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUsePositionMultiplier")) {
                bl2 = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionUseSpeedMultiplier")) {
                bl = lrq.abf(node2);
                continue;
            }
            if (node2.getNodeName().equals("TransitionPositionMultiplier")) {
                d5 = lrq.abc(node2);
                continue;
            }
            if (!node2.getNodeName().equals("TransitionSpeedMultiplier")) continue;
            d4 = lrq.abc(node2);
        }
        nnn2.ajf(d3);
        nnn2.aji(d2);
        nnn2.ajj(d);
        nnn2.dzq(n2);
        nnn2.bpz(bl2);
        nnn2.bqa(bl);
        nnn2.ajg(d5);
        nnn2.ajh(d4);
    }
}

