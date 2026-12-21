// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFColorRGBA;

public class dai {
    public static void amX() {
        int n2;
        hsj.ixV.clear();
        String string = "xml-files/client/chat/chatcolors.xml";
        Document document = jqv.pK(string);
        NodeList nodeList = document.getElementsByTagName("Color");
        TreeMap treeMap = kvs.cgJ();
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            Node node = nodeList.item(n2);
            try {
                ejn ejn2 = dai.aS(node);
                if (treeMap.containsKey(ejn2.foJ)) {
                    throw new iyg("Duplicate ListIndex " + ejn2.foJ + " in chat color config");
                }
                for (ejn ejn3 : treeMap.values()) {
                    if (ejn3.foI.charValue() != ejn2.foI.charValue()) continue;
                    throw new iyg("Duplicate ShortcutChar " + ejn2.foI + " in chat color config");
                }
                treeMap.put(ejn2.foJ, ejn2);
                continue;
            }
            catch (iyg iyg2) {
                throw new kfc(string, iyg2);
            }
        }
        if (treeMap.size() < 3) {
            throw new kfc(string, new iyg("Need to define at least 3 chat colors"));
        }
        n2 = 0;
        for (ejn ejn2 : treeMap.values()) {
            hsj.ixV.add(new ejn(ejn2.DisplayName, ejn2.Color, ejn2.foI, n2));
            ++n2;
        }
    }

    private static ejn aS(Node node) {
        int n2;
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("DisplayName");
        if (node2 == null) {
            throw new iyg("DisplayName attribute not found");
        }
        String string = node2.getNodeValue();
        node2 = namedNodeMap.getNamedItem("ShortcutChar");
        if (node2 == null) {
            throw new iyg("ShortcutChar attribute not found");
        }
        if (node2.getNodeValue().length() != 1) {
            throw new iyg("ShortcutChar attribute not a single character");
        }
        Character c2 = Character.valueOf(Character.toLowerCase(node2.getNodeValue().charAt(0)));
        node2 = namedNodeMap.getNamedItem("ListIndex");
        if (node2 == null) {
            throw new iyg("ListIndex attribute not found");
        }
        try {
            n2 = Integer.parseInt(node2.getNodeValue());
        }
        catch (NumberFormatException numberFormatException) {
            throw new iyg("ListIndex attribute not an integer");
        }
        node2 = namedNodeMap.getNamedItem("RGBA");
        if (node2 == null) {
            throw new iyg("RGBA attribute not found");
        }
        String string2 = node2.getNodeValue();
        if (string2.length() != 8 && string2.length() != 6) {
            throw new iyg("Color attribute not a RRGGBB[AA] value");
        }
        SFColorRGBA sFColorRGBA = dai.gl(string2);
        if (sFColorRGBA == null) {
            throw new iyg("Color attribute not a RRGGBB[AA] value");
        }
        return new ejn(string, sFColorRGBA, c2, n2);
    }

    public static SFColorRGBA gl(String string) {
        long l2;
        if (string.length() == 6) {
            string = string + "FF";
        }
        try {
            l2 = Long.parseLong(string, 16);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        float f2 = (float)(l2 >> 24 & 0xFFL) / 255.0f;
        float f3 = (float)(l2 >> 16 & 0xFFL) / 255.0f;
        float f4 = (float)(l2 >> 8 & 0xFFL) / 255.0f;
        float f5 = (float)(l2 & 0xFFL) / 255.0f;
        return new SFColorRGBA(f2, f3, f4, f5);
    }
}

