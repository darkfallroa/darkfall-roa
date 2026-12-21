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
import spenefett.util.SFGamelogicInfo;

public class lsc {
    public static void qnn() {
        int n;
        SFGamelogicInfo.btdi.clear();
        String string = "xml-files/client/chat/chatcolors.xml";
        Document document = lrq.bfw(string);
        NodeList nodeList = document.getElementsByTagName("Color");
        TreeMap treeMap = ner.rzt();
        for (n = 0; n < nodeList.getLength(); ++n) {
            Node node = nodeList.item(n);
            try {
                hyi hyi2 = lsc.abu(node);
                if (treeMap.containsKey(hyi2.apco)) {
                    throw new acf("Duplicate ListIndex " + hyi2.apco + " in chat color config");
                }
                for (hyi hyi3 : treeMap.values()) {
                    if (hyi3.apcn.charValue() != hyi2.apcn.charValue()) continue;
                    throw new acf("Duplicate ShortcutChar " + hyi2.apcn + " in chat color config");
                }
                treeMap.put(hyi2.apco, hyi2);
                continue;
            }
            catch (acf acf2) {
                throw new acn(string, acf2);
            }
        }
        if (treeMap.size() < 3) {
            throw new acn(string, new acf("Need to define at least 3 chat colors"));
        }
        n = 0;
        for (hyi hyi2 : treeMap.values()) {
            SFGamelogicInfo.btdi.add(new hyi(hyi2.apcl, hyi2.apcm, hyi2.apcn, n));
            ++n;
        }
    }

    private static hyi abu(Node node) {
        int n;
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("DisplayName");
        if (node2 == null) {
            throw new acf("DisplayName attribute not found");
        }
        String string = node2.getNodeValue();
        node2 = namedNodeMap.getNamedItem("ShortcutChar");
        if (node2 == null) {
            throw new acf("ShortcutChar attribute not found");
        }
        if (node2.getNodeValue().length() != 1) {
            throw new acf("ShortcutChar attribute not a single character");
        }
        Character c = Character.valueOf(Character.toLowerCase(node2.getNodeValue().charAt(0)));
        node2 = namedNodeMap.getNamedItem("ListIndex");
        if (node2 == null) {
            throw new acf("ListIndex attribute not found");
        }
        try {
            n = Integer.parseInt(node2.getNodeValue());
        }
        catch (NumberFormatException numberFormatException) {
            throw new acf("ListIndex attribute not an integer");
        }
        node2 = namedNodeMap.getNamedItem("RGBA");
        if (node2 == null) {
            throw new acf("RGBA attribute not found");
        }
        String string2 = node2.getNodeValue();
        if (string2.length() != 8 && string2.length() != 6) {
            throw new acf("Color attribute not a RRGGBB[AA] value");
        }
        SFColorRGBA sFColorRGBA = lsc.bge(string2);
        if (sFColorRGBA == null) {
            throw new acf("Color attribute not a RRGGBB[AA] value");
        }
        return new hyi(string, sFColorRGBA, c, n);
    }

    public static SFColorRGBA bge(String object) {
        long l;
        if (((String)object).length() == 6) {
            object = (String)object + "FF";
        }
        try {
            l = Long.parseLong((String)object, 16);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        float f = (float)(l >> 24 & 0xFFL) / 255.0f;
        float f2 = (float)(l >> 16 & 0xFFL) / 255.0f;
        float f3 = (float)(l >> 8 & 0xFFL) / 255.0f;
        float f4 = (float)(l & 0xFFL) / 255.0f;
        return new SFColorRGBA(f, f2, f3, f4);
    }
}

