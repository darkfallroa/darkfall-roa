// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFColorRGBA;

public class lue {
    public static final String biac = "GUI_Colors";
    nmk hlo = new nmk(0, 1);

    public void qoa() {
        String string = "xml-files/client/gui/gui_colors.xml";
        if (!lqq.bey(string)) {
            return;
        }
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return;
        }
        this.aaj(document, lqq.bfc(string));
    }

    private void aaj(Document document, String string) {
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa(biac, (Node)document);
        if (node == null) {
            assert (false);
            return;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.hlo)) {
            return;
        }
        Node node2 = lrq.aaa("TOOLTIP_COLOR_DEBUG", node);
        if (node2 != null) {
            jze.awlq = this.aem(node2);
        } else assert (false);
        node2 = lrq.aaa("TOOLTIP_COLOR_DESCRIPTION", node);
        if (node2 != null) {
            jze.awlr = this.aem(node2);
        } else assert (false);
        node2 = lrq.aaa("TOOLTIP_COLOR_HEAVY", node);
        if (node2 != null) {
            jze.awls = this.aem(node2);
        } else assert (false);
        node2 = lrq.aaa("TOOLTIP_COLOR_NORMAL", node);
        if (node2 != null) {
            jze.awlt = this.aem(node2);
        } else assert (false);
        node2 = lrq.aaa("TOOLTIP_COLOR_MEDIUM", node);
        if (node2 != null) {
            jze.awlu = this.aem(node2);
        } else assert (false);
        node2 = lrq.aaa("TOOLTIP_COLOR_RED", node);
        if (node2 != null) {
            jze.awly = this.aem(node2);
        } else assert (false);
    }

    private SFColorRGBA aem(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFColor")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("R");
                int n2 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("G");
                int n3 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("B");
                int n4 = Integer.parseInt(node.getNodeValue());
                return new SFColorRGBA(new Color(n2, n3, n4));
            }
        }
        return null;
    }
}

