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

public class gdk {
    public static final String rm = "GUI_Colors";
    hhc bi = new hhc(0, 1);

    public void R() {
        String string = "xml-files/client/gui/gui_colors.xml";
        if (!kqo.qG(string)) {
            return;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return;
        }
        this.q(document, kqo.qK(string));
    }

    private void q(Document document, String string) {
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f(rm, document);
        if (node == null) {
            assert (false);
            return;
        }
        hhc hhc2 = jqv.t(document);
        if (!hhc2.equals(this.bi)) {
            return;
        }
        Node node2 = jqv.f("COLOR_TEXT_HEADERS", node);
        if (node2 != null) {
            agd.arx = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("COLOR_TEXT_DESCRIPTIONS", node);
        if (node2 != null) {
            agd.ary = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("COLOR_TEXT_DEFAULT", node);
        if (node2 != null) {
            agd.arz = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_DEBUG", node);
        if (node2 != null) {
            agd.arE = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_DESCRIPTION", node);
        if (node2 != null) {
            agd.arF = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_HEAVY", node);
        if (node2 != null) {
            agd.arG = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_NORMAL", node);
        if (node2 != null) {
            agd.arH = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_MEDIUM", node);
        if (node2 != null) {
            agd.arI = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("TOOLTIP_COLOR_RED", node);
        if (node2 != null) {
            agd.arJ = this.bx(node2);
        } else assert (false);
        node2 = jqv.f("COLOR_TEXT_WINDOW_TITLE_FOCUSED", node);
        if (node2 != null) {
            agd.arw = this.bx(node2);
        } else assert (false);
    }

    private SFColorRGBA bx(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFColor")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("R");
                int n3 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("G");
                int n4 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("B");
                int n5 = Integer.parseInt(node.getNodeValue());
                return new SFColorRGBA(new Color(n3, n4, n5));
            }
        }
        return null;
    }
}

