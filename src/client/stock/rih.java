// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class rih {
    public static final int cmzc = 100;
    public static final int cmzd = 1123;
    private static volatile rih cmze;
    private final Map cmzf = new HashMap();
    private int cmzg = 0;
    private int cmzh = 0;
    private int cmzi = 0;

    public rih(Map map2) {
        if (map2 == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            for (rij rij2 : (List)entry.getValue()) {
                this.aaa((String)entry.getKey(), rij2);
            }
        }
    }

    private void aaa(String string, rij rij2) {
        String string2 = string.toLowerCase();
        ArrayList<rij> arrayList = (ArrayList<rij>)this.cmzf.get(string2);
        if (arrayList == null) {
            arrayList = new ArrayList<rij>();
            this.cmzf.put(string2, arrayList);
        }
        arrayList.add(rij2);
        ++this.cmzi;
    }

    public boolean isEmpty() {
        return this.cmzf.isEmpty();
    }

    public int wtn() {
        return this.cmzg;
    }

    public int wto() {
        return this.cmzh;
    }

    public int wtp() {
        return this.cmzi;
    }

    public Set wtq() {
        return Collections.unmodifiableSet(this.cmzf.keySet());
    }

    public float aaa(String string, float f, float f2, float f3) {
        List list = string != null ? (List)this.cmzf.get(string.toLowerCase()) : null;
        return list != null ? rih.aab(list, f, f2, f3) : 0.0f;
    }

    public Map abi(float f, float f2, float f3) {
        HashMap<String, Float> hashMap = new HashMap<String, Float>();
        for (Map.Entry entry : this.cmzf.entrySet()) {
            float f4 = rih.aab((List)entry.getValue(), f, f2, f3);
            if (!(f4 > 0.0f)) continue;
            hashMap.put((String)entry.getKey(), Float.valueOf(f4));
        }
        return hashMap;
    }

    private static float aab(List list, float f, float f2, float f3) {
        float f4 = f3 * f3;
        float f5 = 0.0f;
        for (rij rij2 : list) {
            float f6 = rij2.cmzl - f;
            float f7 = rij2.cmzm - f2;
            if (!(f6 * f6 + f7 * f7 <= f4)) continue;
            f5 += rij2.cmzn;
        }
        return f5;
    }

    public static void wtr() {
        cmze = rih.wtt();
    }

    public static rih wts() {
        return cmze;
    }

    public static rih wtt() {
        long l = System.currentTimeMillis();
        String string = "xml-files/zones/filtered_dynamic_objects_spawnpoints.xml";
        if (!lqq.bey(string)) {
            string = "xml-files/zones/dynamic_objects_spawnpoints.xml";
        }
        try {
            rih rih2 = new rih(null);
            Document document = lrq.bfx(string);
            if (document == null) {
                nhv.aav(5, "SFClanTaskSpawnAtlas", "load() cannot parse " + string + " -- Clan Capital rolls stay world-wide");
                return rih2;
            }
            HashMap<String, rii> hashMap = new HashMap<String, rii>();
            int n = 0;
            NodeList nodeList = document.getElementsByTagName("Level");
            for (int i = 0; i < nodeList.getLength(); ++i) {
                Element element = (Element)nodeList.item(i);
                int n2 = rih.aaa(rih.aaf(element, "Guid"), -1);
                NodeList nodeList2 = element.getElementsByTagName("SFLevelObjectSpawnPoint");
                for (int j = 0; j < nodeList2.getLength(); ++j) {
                    rii rii2;
                    ++rih2.cmzg;
                    if (n2 < 100 || n2 > 1123) continue;
                    Element element2 = (Element)nodeList2.item(j);
                    Element element3 = rih.aaf(rih.aaf(element2, "Position"), "SFVector3");
                    String string2 = rih.aaj(rih.aaf(element2, "DescriptionFilename"));
                    if (element3 == null || string2 == null) continue;
                    ++rih2.cmzh;
                    if (hashMap.containsKey(string2 = string2.substring(Math.max(string2.lastIndexOf(47), string2.lastIndexOf(92)) + 1))) {
                        rii2 = (rii)hashMap.get(string2);
                    } else {
                        rii2 = rii.cjz(string2);
                        hashMap.put(string2, rii2);
                        if (rii2 == null) {
                            ++n;
                        }
                    }
                    if (rii2 == null) continue;
                    float f = Float.parseFloat(element3.getAttribute("X"));
                    float f2 = Float.parseFloat(element3.getAttribute("Z"));
                    for (int k = 0; k < rii2.cmzj.size(); ++k) {
                        rih2.aaa((String)rii2.cmzj.get(k), new rij(f, f2, ((Float)rii2.cmzk.get(k)).floatValue()));
                    }
                }
            }
            nhv.aav(3, "SFClanTaskSpawnAtlas", "load() " + string + ": placed=" + rih2.cmzg + " surface=" + rih2.cmzh + " listings=" + rih2.cmzi + " mobs=" + rih2.cmzf.size() + " missingDefinitions=" + n + " in " + (System.currentTimeMillis() - l) + " ms");
            return rih2;
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFClanTaskSpawnAtlas", "load() failed reading " + string + ": " + String.valueOf(runtimeException) + " -- Clan Capital rolls stay world-wide");
            return new rih(null);
        }
    }

    static Element aaf(Element element, String string) {
        if (element == null) {
            return null;
        }
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node.getNodeType() != 1 || !string.equals(node.getNodeName())) continue;
            return (Element)node;
        }
        return null;
    }

    static List aag(Element element, String string) {
        ArrayList<Element> arrayList = new ArrayList<Element>();
        if (element == null) {
            return arrayList;
        }
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node.getNodeType() != 1 || !string.equals(node.getNodeName())) continue;
            arrayList.add((Element)node);
        }
        return arrayList;
    }

    static String aaj(Element element) {
        if (element == null) {
            return null;
        }
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node.getNodeType() != 1) continue;
            String string = ((Element)node).getAttribute("Value");
            return string.isEmpty() ? null : string;
        }
        return null;
    }

    static int aaa(Element element, int n) {
        String string = rih.aaj(element);
        if (string == null) {
            return n;
        }
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }
}

