// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Cursor;
import java.util.Vector;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bct {
    protected static final Cursor bBm = new Cursor(3);
    protected static final Cursor bBn = new Cursor(0);
    private static hhc bBo = new hhc(0, 3);

    public static Vector i(String string, String string2) {
        Vector<Object> vector = new Vector<Object>();
        jtz jtz2 = new jtz(string);
        Document document = null;
        try {
            document = jqv.al(jtz2);
            Node node = jqv.f(string2, document);
            if (node != null) {
                if (string2.equals("SFInteractionInventory")) {
                    NodeList nodeList = node.getChildNodes();
                    for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                        Node node2 = nodeList.item(i2);
                        if (!node2.getNodeName().equals("SFItemRepresentation")) continue;
                        node2 = jqv.f("SFResourceName", node2);
                        String string3 = jqv.dJ(node2);
                        vector.add(string3);
                    }
                } else if (string2.equals("SFLootInventory")) {
                    node = jqv.f(string2, document);
                    Node node3 = jqv.f("ResourceList", node);
                    NodeList nodeList = node3.getChildNodes();
                    for (int i3 = 0; i3 < nodeList.getLength(); ++i3) {
                        node3 = nodeList.item(i3);
                        NodeList nodeList2 = node3.getChildNodes();
                        for (int i4 = 0; i4 < nodeList2.getLength(); ++i4) {
                            String string4 = nodeList2.item(i4).getNodeName();
                            if (string4.equals("SFResourceName")) {
                                String string5 = jqv.dJ(nodeList2.item(i4));
                                vector.add(string5);
                                continue;
                            }
                            if (string4.equals("ChanceOfDrop")) {
                                float f2 = jqv.dL(nodeList2.item(i4));
                                vector.add(String.valueOf(f2));
                                continue;
                            }
                            if (!string4.equals("Number")) continue;
                            int n2 = jqv.dO(nodeList2.item(i4));
                            vector.add(n2);
                        }
                    }
                }
            }
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        return vector;
    }

    public static void a(String string, Component component, String string2) {
        component.setCursor(bBm);
        cuj cuj2 = new cuj();
        Document document = cuj2.ajB();
        Element element = cuj2.a(document, string2, bBo);
        document.appendChild(element);
        gbw.b(document, new jtz(string));
        component.setCursor(bBn);
    }

    public static void dy(String string) {
    }

    public static boolean y(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
            Node node = jqv.f("SFResource", document);
            if (node != null) {
                return true;
            }
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        return false;
    }
}

