// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lvk {
    nmk hlo = new nmk(0, 1);

    public nmv bje(String string) {
        Document document = null;
        try {
            document = lrq.bfw("xml-files/object/animation/distancetimers/" + string);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aas(document, lqq.bfc(string));
    }

    private nmv aas(Document document, String string) {
        nmk nmk2;
        nmv nmv2 = null;
        Node node = lrq.aaa("SFAnimationDistanceTimerTemplate", (Node)document);
        if (node != null && (nmk2 = lrq.aab(document)).equals(this.hlo)) {
            nmv2 = this.agr(node);
            nmv2.avo(string);
        }
        return nmv2;
    }

    private nmv agr(Node node) {
        nmv nmv2 = new nmv();
        Node node2 = null;
        node2 = lrq.aaa("AnimationDistanceTimerList", node);
        NodeList nodeList = node2.getChildNodes();
        nmu nmu2 = null;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            node2 = nodeList.item(i);
            if (!node2.getNodeName().equals("AnimationDistanceTimer") || (nmu2 = this.ags(node2)) == null) continue;
            nmv2.aaa(nmu2);
        }
        return nmv2;
    }

    private nmu ags(Node node) {
        nmu nmu2 = new nmu();
        Node node2 = lrq.aaa("AnimationDistanceTimerType", node);
        if (node2 != null) {
            nmu2.dod(lrq.abd(node2));
        }
        if ((node2 = lrq.aaa("AnimationDistanceTimerSetName", node)) != null) {
            nmu2.blt(lrq.aay(node2));
        }
        if ((node2 = lrq.aaa("AnimationDistanceTimerDeltaTimePerUnit", node)) != null) {
            nmu2.aif(lrq.abc(node2));
        }
        return nmu2;
    }
}

