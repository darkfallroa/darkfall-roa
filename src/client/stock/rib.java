// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public final class rib {
    private final Map cmyg = new LinkedHashMap();

    public rib(List list) {
        if (list == null) {
            return;
        }
        for (ric ric2 : list) {
            this.cmyg.put(rib.buz(ric2.cmyh), ric2);
        }
    }

    public static String buz(String string) {
        if (string == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        for (char c : string.toLowerCase().toCharArray()) {
            if (!Character.isLetterOrDigit(c)) continue;
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    public ric cjx(String string) {
        return (ric)this.cmyg.get(rib.buz(string));
    }

    public Collection wtf() {
        return Collections.unmodifiableCollection(this.cmyg.values());
    }

    public int size() {
        return this.cmyg.size();
    }

    public static rib wtg() {
        ArrayList<ric> arrayList = new ArrayList<ric>();
        String string = "xml-files/zones/cities.xml";
        Document document = lrq.bfx(string);
        if (document == null) {
            nhv.aav(5, "SFClanTaskHoldingPositions", "load() cannot parse " + string);
            return new rib(arrayList);
        }
        int n = 0;
        NodeList nodeList = document.getElementsByTagName("City");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string2;
            String string3 = ((Element)nodeList.item(i)).getAttribute("Filename");
            if (string3.isEmpty()) continue;
            Document document2 = lrq.bfx("xml-files/server/city/" + string3);
            Element element = document2 != null ? document2.getDocumentElement() : null;
            Element element2 = rih.aaf(rih.aaf(element, "SFPosition"), "SFVector3");
            String string4 = string2 = element != null ? element.getAttribute("Name") : "";
            if (element2 == null || string2.isEmpty()) {
                ++n;
                continue;
            }
            try {
                int n2 = element.getAttribute("Type").isEmpty() ? 0 : Integer.parseInt(element.getAttribute("Type").trim());
                arrayList.add(new ric(string2, n2, Float.parseFloat(element2.getAttribute("X")), Float.parseFloat(element2.getAttribute("Z"))));
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                ++n;
            }
        }
        nhv.aav(3, "SFClanTaskHoldingPositions", "load() " + arrayList.size() + " holding(s), " + n + " unreadable");
        return new rib(arrayList);
    }
}

