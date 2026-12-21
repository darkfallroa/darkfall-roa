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

public class pvd {
    protected static final Cursor cbpq = new Cursor(3);
    protected static final Cursor cbpr = new Cursor(0);
    private static nmk bidg = new nmk(0, 3);

    public static Vector ado(String string, String string2) {
        Vector<Object> vector = new Vector<Object>();
        lqo lqo2 = new lqo(string);
        Document document = null;
        try {
            document = lrq.aan(lqo2);
            Node node = lrq.aaa(string2, (Node)document);
            if (node != null) {
                if (string2.equals("SFInteractionInventory")) {
                    NodeList nodeList = node.getChildNodes();
                    for (int i = 0; i < nodeList.getLength(); ++i) {
                        Node node2 = nodeList.item(i);
                        if (!node2.getNodeName().equals("SFItemRepresentation")) continue;
                        node2 = lrq.aaa("SFResourceName", node2);
                        String string3 = lrq.aay(node2);
                        vector.add(string3);
                    }
                } else if (string2.equals("SFLootInventory")) {
                    node = lrq.aaa(string2, (Node)document);
                    Node node3 = lrq.aaa("ResourceList", node);
                    NodeList nodeList = node3.getChildNodes();
                    for (int i = 0; i < nodeList.getLength(); ++i) {
                        node3 = nodeList.item(i);
                        NodeList nodeList2 = node3.getChildNodes();
                        for (int j = 0; j < nodeList2.getLength(); ++j) {
                            String string4 = nodeList2.item(j).getNodeName();
                            if (string4.equals("SFResourceName")) {
                                String string5 = lrq.aay(nodeList2.item(j));
                                vector.add(string5);
                                continue;
                            }
                            if (string4.equals("ChanceOfDrop")) {
                                float f = lrq.aba(nodeList2.item(j));
                                vector.add(String.valueOf(f));
                                continue;
                            }
                            if (!string4.equals("Number")) continue;
                            int n = lrq.abd(nodeList2.item(j));
                            vector.add(n);
                        }
                    }
                }
            }
        }
        catch (acn acn2) {
            // empty catch block
        }
        return vector;
    }

    public static void aaa(String string, Component component, String string2) {
        component.setCursor(cbpq);
        lrs lrs2 = new lrs();
        Document document = lrs2.qnj();
        Element element = lrs2.aaa(document, string2, bidg);
        document.appendChild(element);
        lrr.aaa(document, new lqo(string));
        component.setCursor(cbpr);
    }

    public static void byj(String string) {
    }

    public static boolean ace(lqo lqo2) {
        Document document = null;
        try {
            document = lrq.aan(lqo2);
            Node node = lrq.aaa("SFResource", (Node)document);
            if (node != null) {
                return true;
            }
        }
        catch (acn acn2) {
            // empty catch block
        }
        return false;
    }
}

