// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.proxy;

import dfhost.frontend.Guid;
import dfhost.proxy.ProxyCodec;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class Roa64SpawnMarkers {
    public static final int PROXY = 1982;
    private static final int[] CATEGORIES = new int[]{20111, 20108, 20109, 20110, 20112};
    private static final int BOSS = 20113;
    private static final int DUNGEON = 20114;
    private final List<byte[]> payloads;
    public final int placements;
    public final int empty;

    private Roa64SpawnMarkers(List<byte[]> list, int n, int n2) {
        this.payloads = Collections.unmodifiableList(list);
        this.placements = n;
        this.empty = n2;
    }

    public int size() {
        return this.payloads.size();
    }

    public byte[] payload(int n) {
        return this.payloads.get(n);
    }

    public static long destination(int n) {
        return Guid.make(n, 33, 3);
    }

    private static Element child(Element element, String string) {
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !string.equals(node.getNodeName())) continue;
            return (Element)node;
        }
        return null;
    }

    private static Element required(Element element, String string) throws IOException {
        Element element2 = Roa64SpawnMarkers.child(element, string);
        if (element2 == null) {
            throw new IOException("Missing " + string + " in " + element.getTagName());
        }
        return element2;
    }

    private static String value(Element element, String string) throws IOException {
        Element element2 = Roa64SpawnMarkers.required(element, string);
        for (Node node = element2.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !((Element)node).hasAttribute("Value")) continue;
            return ((Element)node).getAttribute("Value");
        }
        throw new IOException("Missing Value in " + string);
    }

    private static float finite(String string) throws IOException {
        float f = Float.parseFloat(string);
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            throw new IOException("Non-finite spawn coordinate/value");
        }
        return f;
    }

    private static File below(File file, String string) throws IOException {
        File file2 = new File(file, string).getCanonicalFile();
        if (!file2.getPath().startsWith(file.getCanonicalPath() + File.separator)) {
            throw new IOException("Spawn path outside data root: " + string);
        }
        return file2;
    }

    static Monster monster(DocumentBuilder documentBuilder, File file, String string) throws Exception {
        Element element = documentBuilder.parse(Roa64SpawnMarkers.below(file, string.toLowerCase(Locale.ROOT) + ".xml")).getDocumentElement();
        Monster monster = new Monster();
        NodeList nodeList = element.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element2;
            if (!(nodeList.item(i) instanceof Element) || Roa64SpawnMarkers.child(element2 = (Element)nodeList.item(i), "SFAttributeName") == null) continue;
            String string2 = Roa64SpawnMarkers.value(element2, "SFAttributeName");
            if ("Display Name".equals(string2)) {
                monster.name = Roa64SpawnMarkers.value(element2, "SFValue");
            }
            if (!"Health".equals(string2)) continue;
            monster.health = Roa64SpawnMarkers.finite(Roa64SpawnMarkers.value(element2, "SFValue"));
        }
        if (monster.name == null || monster.name.length() == 0 || monster.health <= 0.0f) {
            throw new IOException("Missing monster display name/health: " + string);
        }
        String string3 = string.toLowerCase(Locale.ROOT);
        monster.boss = string3.equals("r_dragon ice") || string3.equals("r_dragon fire") || string3.equals("r_demon") || string3.equals("r_devil") || string3.equals("r_kraken");
        return monster;
    }

    static int category(float f, boolean bl, float f2) {
        if (f2 <= -1000.0f) {
            return 20114;
        }
        if (bl) {
            return 20113;
        }
        return CATEGORIES[f > 700.0f ? 4 : (f > 400.0f ? 3 : (f > 300.0f ? 2 : (f > 150.0f ? 1 : 0)))];
    }

    public static Roa64SpawnMarkers load(File file) throws Exception {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        documentBuilderFactory.setXIncludeAware(false);
        documentBuilderFactory.setExpandEntityReferences(false);
        DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
        File file2 = new File(file, "xml-files/zones");
        File file3 = new File(file, "xml-files/object/spawnpoint");
        File file4 = new File(file, "xml-files/server/resource");
        String string = System.getProperty("dfhost.roa64.spawnTable", "dynamic_objects_spawnpoints.xml");
        Element element = documentBuilder.parse(Roa64SpawnMarkers.below(file2, string)).getDocumentElement();
        NodeList nodeList = element.getElementsByTagName("Level");
        ArrayList<byte[]> arrayList = new ArrayList<byte[]>();
        HashMap<String, Monster> hashMap = new HashMap<String, Monster>();
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element2 = (Element)nodeList.item(i);
            int n3 = Integer.parseInt(Roa64SpawnMarkers.value(element2, "Guid"));
            if (n3 == 1502 || n3 == 1504 || n3 == 1505 || n3 == 1508) continue;
            NodeList nodeList2 = element2.getElementsByTagName("SFLevelObjectSpawnPoint");
            for (int j = 0; j < nodeList2.getLength(); ++j) {
                Element element3 = (Element)nodeList2.item(j);
                ++n;
                String string2 = Roa64SpawnMarkers.value(element3, "DescriptionFilename");
                Element element4 = documentBuilder.parse(Roa64SpawnMarkers.below(file3, string2)).getDocumentElement();
                Element element5 = Roa64SpawnMarkers.required(element4, "SpawnPointMOBSNumber");
                int n4 = Integer.parseInt(Roa64SpawnMarkers.value(element5, "SpawnPointMOBSNumberMax"));
                NodeList nodeList3 = Roa64SpawnMarkers.required(element4, "ResourceSpawnList").getElementsByTagName("ResourceSpawn");
                if (n4 == 0 || nodeList3.getLength() == 0) {
                    ++n2;
                    continue;
                }
                if (n4 < 0 || nodeList3.getLength() > 1000) {
                    throw new IOException("Invalid spawn population: " + string2);
                }
                Element element6 = Roa64SpawnMarkers.required(Roa64SpawnMarkers.required(element3, "Position"), "SFVector3");
                float f = Roa64SpawnMarkers.finite(element6.getAttribute("X"));
                float f2 = Roa64SpawnMarkers.finite(element6.getAttribute("Y"));
                float f3 = Roa64SpawnMarkers.finite(element6.getAttribute("Z"));
                float f4 = Roa64SpawnMarkers.finite(Roa64SpawnMarkers.value(element4, "Radius"));
                if (f4 <= 0.0f) {
                    throw new IOException("Invalid spawn radius: " + string2);
                }
                long l = Guid.make(101, 33, n);
                String[] stringArray = new String[nodeList3.getLength()];
                int[] nArray = new int[stringArray.length];
                Monster monster = null;
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    Element element7 = (Element)nodeList3.item(i2);
                    String string3 = Roa64SpawnMarkers.value(element7, "SFResourceName");
                    String string4 = string3.toLowerCase(Locale.ROOT);
                    Monster monster2 = (Monster)hashMap.get(string4);
                    if (monster2 == null) {
                        monster2 = Roa64SpawnMarkers.monster(documentBuilder, file4, string3);
                        hashMap.put(string4, monster2);
                    }
                    stringArray[i2] = monster2.name;
                    nArray[i2] = Integer.parseInt(Roa64SpawnMarkers.value(element7, "SpawnPointResourceSpawnProbability"));
                    if (nArray[i2] < 0 || nArray[i2] > 100) {
                        throw new IOException("Invalid spawn probability: " + string2);
                    }
                    if (monster != null && !(monster2.health > monster.health)) continue;
                    monster = monster2;
                }
                arrayList.add(Roa64SpawnMarkers.encode(l, f, f2, f3, f4, n4, monster.name, stringArray, nArray, Roa64SpawnMarkers.category(monster.health, monster.boss, f2)));
            }
        }
        if (arrayList.isEmpty() || arrayList.size() > 20000) {
            throw new IOException("Unexpected marker population: " + arrayList.size());
        }
        return new Roa64SpawnMarkers(arrayList, n, n2);
    }

    static byte[] encode(long l, float f, float f2, float f3, float f4, int n, String string, String[] stringArray, int[] nArray, int n2) throws Exception {
        return Roa64SpawnMarkers.encode(l, f, f2, f3, f4, n, string, stringArray, nArray, n2, 0);
    }

    static byte[] encode(long l, float f, float f2, float f3, float f4, int n, String string, String[] stringArray, int[] nArray, int n2, int n3) throws Exception {
        ProxyCodec.Sink sink = new ProxyCodec.Sink(256);
        sink.i32(Float.floatToRawIntBits(f4));
        sink.u8(0);
        ProxyCodec.writeString(sink, string);
        sink.u16(240);
        sink.u64(l);
        sink.i32(n3);
        sink.u16(stringArray.length);
        for (String string3 : stringArray) {
            ProxyCodec.writeString(sink, string3);
        }
        sink.u16(65535);
        sink.i32(n);
        sink.u16(278);
        sink.i32(Float.floatToRawIntBits(f));
        sink.i32(Float.floatToRawIntBits(f2));
        sink.i32(Float.floatToRawIntBits(f3));
        sink.u16(nArray.length);
        for (int n4 : nArray) {
            sink.i32(n4);
        }
        sink.i32(n2);
        return sink.toByteArray();
    }

    static final class Monster {
        String name;
        float health;
        boolean boss;

        Monster() {
        }
    }
}

