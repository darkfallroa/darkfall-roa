// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rik {
    public static final String cmzo = "SFClientPropData";
    public static final String cmzp = "xml-files/common/clientprops" + File.separator;
    public static final String cmzq = cmzp + "props.xml";
    public static final String cmzr = cmzp + "index.xml";
    public static final float cmzs = 0.25f;
    public static final int cmzt = 64;
    public static final int cmzu = 65;

    private rik() {
    }

    public static Set wtu() {
        TreeSet<String> treeSet = new TreeSet<String>();
        Document document = rik.ckc(cmzq);
        if (document == null) {
            return treeSet;
        }
        NodeList nodeList = document.getElementsByTagName("Prop");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string = ((Element)nodeList.item(i)).getAttribute("File");
            if (string == null || string.trim().isEmpty()) continue;
            treeSet.add(rik.ckb(string));
        }
        return treeSet;
    }

    public static Map wtv() {
        HashMap<String, ril> hashMap = new HashMap<String, ril>();
        Document document = rik.ckc(cmzq);
        if (document == null) {
            return hashMap;
        }
        NodeList nodeList = document.getElementsByTagName("Prop");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Element element = (Element)nodeList.item(i);
            NodeList nodeList2 = element.getElementsByTagName("Light");
            if (nodeList2.getLength() == 0) continue;
            Element element2 = (Element)nodeList2.item(0);
            ril ril2 = new ril();
            ril2.Offset = new SFVector3(rik.aaa(element2, "X", 0.0f), rik.aaa(element2, "Y", 0.0f), rik.aaa(element2, "Z", 0.0f));
            ril2.Color = new SFColorRGBA(rik.aaa(element2, "R", ril2.Color.r), rik.aaa(element2, "G", ril2.Color.g), rik.aaa(element2, "B", ril2.Color.b), 1.0f);
            ril2.Radius = rik.aaa(element2, "Radius", ril2.Radius);
            ril2.zrr = rik.aaa(element2, "Intensity", ril2.zrr);
            ril2.cmzv = Math.max(0.0f, Math.min(1.0f, rik.aaa(element2, "Pulse", ril2.cmzv)));
            ril2.cmzw = Math.max(0.1f, rik.aaa(element2, "PulseSeconds", ril2.cmzw));
            ril2.bkxz = "SPELL".equalsIgnoreCase(element2.getAttribute("Kind")) ? 65 : 64;
            hashMap.put(rik.ckb(element.getAttribute("File")), ril2);
        }
        return hashMap;
    }

    public static List aaa(String string, Set set2, SFVector3 sFVector3, float f) {
        ArrayList<rin> arrayList = new ArrayList<rin>();
        String string2 = "level/" + string + ".lvl";
        if (!lqq.bey(string2)) {
            return arrayList;
        }
        byte[] byArray = lqq.bev(string2);
        if (byArray == null) {
            nhv.aav(5, cmzo, "readLevelPlacements() could not read " + string2);
            return arrayList;
        }
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        try {
            if (byteBuffer.remaining() < 28 || byteBuffer.get(0) != 83 || byteBuffer.get(1) != 70 || byteBuffer.get(2) != 76 || byteBuffer.get(3) != 86 || byteBuffer.getInt(4) != 2) {
                nhv.aav(5, cmzo, "readLevelPlacements() " + string2 + " is not a version 2 level");
                return arrayList;
            }
            int n = byteBuffer.getInt(24);
            byteBuffer.position(28);
            float f2 = f * f;
            for (int i = 0; i < n; ++i) {
                int n2;
                byteBuffer.getLong();
                byteBuffer.get();
                float f3 = byteBuffer.getFloat();
                float f4 = byteBuffer.getFloat();
                float f5 = byteBuffer.getFloat();
                float f6 = byteBuffer.getFloat();
                float f7 = byteBuffer.getFloat();
                float f8 = byteBuffer.getFloat();
                byteBuffer.getInt();
                int n3 = byteBuffer.getInt();
                if (n3 < 0 || n3 > byteBuffer.remaining()) {
                    nhv.aav(5, cmzo, "readLevelPlacements() " + string2 + " is damaged at object " + i + " of " + n);
                    break;
                }
                int n4 = byteBuffer.position();
                byteBuffer.position(n4 + n3);
                float f9 = f3 - sFVector3.x;
                float f10 = f4 - sFVector3.y;
                float f11 = f5 - sFVector3.z;
                if (f9 * f9 + f10 * f10 + f11 * f11 > f2) continue;
                for (n2 = n4 + n3; n2 > n4 && byteBuffer.get(n2 - 1) == 0; --n2) {
                }
                byte[] byArray2 = new byte[n2 - n4];
                for (int j = 0; j < byArray2.length; ++j) {
                    byArray2[j] = byteBuffer.get(n4 + j);
                }
                String string3 = rik.ckb(new String(byArray2, StandardCharsets.ISO_8859_1));
                if (string3.startsWith("/")) {
                    string3 = string3.substring(1);
                }
                if (string3.startsWith("xml/")) {
                    string3 = string3.substring(4);
                }
                if (!set2.contains(string3)) continue;
                rin rin2 = new rin();
                rin2.Tile = string;
                rin2.cmzx = string3;
                rin2.Position = new SFVector3(f3, f4, f5);
                rin2.Rotation = new nir(f6, f7, f8);
                arrayList.add(rin2);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, cmzo, "readLevelPlacements() " + string2 + ": " + String.valueOf(runtimeException));
        }
        return arrayList;
    }

    public static int cka(String string) {
        String string2 = "level/" + string + ".lvl";
        if (!lqq.bey(string2)) {
            return -1;
        }
        byte[] byArray = lqq.bev(string2);
        if (byArray == null) {
            return -1;
        }
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        try {
            if (byteBuffer.remaining() < 28 || byteBuffer.get(0) != 83 || byteBuffer.get(1) != 70 || byteBuffer.get(2) != 76 || byteBuffer.get(3) != 86 || byteBuffer.getInt(4) != 2) {
                return -1;
            }
            int n = byteBuffer.getInt(24);
            byteBuffer.position(28);
            for (int i = 0; i < n; ++i) {
                long l = byteBuffer.getLong();
                byte by = byteBuffer.get();
                byteBuffer.position(byteBuffer.position() + 28);
                int n2 = byteBuffer.getInt();
                if (n2 < 0 || n2 > byteBuffer.remaining()) {
                    return -1;
                }
                byteBuffer.position(byteBuffer.position() + n2);
                if (by == 0) continue;
                return SFGUID.fromLong(l).getObjectSpaceGUID();
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, cmzo, "readLevelSensorId() " + string2 + ": " + String.valueOf(runtimeException));
        }
        return -1;
    }

    public static Set wtw() {
        TreeSet<String> treeSet = new TreeSet<String>();
        Document document = rik.ckc(cmzr);
        if (document == null) {
            return treeSet;
        }
        NodeList nodeList = document.getElementsByTagName("Tile");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string = ((Element)nodeList.item(i)).getAttribute("Name");
            if (string == null || string.isEmpty()) continue;
            treeSet.add(string.toLowerCase());
        }
        return treeSet;
    }

    public static List wtx() {
        ArrayList<rim> arrayList = new ArrayList<rim>();
        Document document = rik.ckc(cmzr);
        if (document == null) {
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName("Tile");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Document document2;
            String string = ((Element)nodeList.item(i)).getAttribute("Name");
            if (string == null || string.isEmpty() || (document2 = rik.ckc(cmzp + string + ".xml")) == null) continue;
            NodeList nodeList2 = document2.getElementsByTagName("Prop");
            for (int j = 0; j < nodeList2.getLength(); ++j) {
                Element element = (Element)nodeList2.item(j);
                rim rim2 = new rim();
                rim2.Tile = string;
                rim2.cmzx = element.getAttribute("File");
                rim2.Position = new SFVector3(rik.aah(element, "X"), rik.aah(element, "Y"), rik.aah(element, "Z"));
                rim2.Rotation = new nir(rik.aah(element, "QX"), rik.aah(element, "QY"), rik.aah(element, "QZ"), rik.aah(element, "QW"));
                rim2.cmzy = new SFVector3(rik.aah(element, "AnchorX"), rik.aah(element, "AnchorY"), rik.aah(element, "AnchorZ"));
                arrayList.add(rim2);
            }
        }
        return arrayList;
    }

    public static SFVector3 aaa(List list, SFVector3 sFVector3, float f) {
        SFVector3 sFVector32 = null;
        float f2 = f;
        for (rim rim2 : list) {
            float f3 = rik.distance(rim2.cmzy, sFVector3);
            if (!(f3 <= f2)) continue;
            f2 = f3;
            sFVector32 = rim2.cmzy;
        }
        return sFVector32;
    }

    public static boolean aba(SFVector3 sFVector3, SFVector3 sFVector32) {
        return sFVector3 != null && sFVector32 != null && rik.distance(sFVector3, sFVector32) <= 0.25f;
    }

    public static void aac(String string, String string2, List list) {
        File file = new File(string + cmzp);
        File file2 = new File(file, string2 + ".xml");
        try {
            Serializable serializable;
            if (list.isEmpty()) {
                if (file2.exists() && !file2.delete()) {
                    nhv.aav(5, cmzo, "writeTile() Could not delete " + String.valueOf(file2));
                }
            } else {
                file.mkdirs();
                serializable = new StringBuilder();
                ((StringBuilder)serializable).append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n");
                ((StringBuilder)serializable).append("<!-- Written by the level bake (SFLevelConverter): the client-only props placed on this tile.\r\n");
                ((StringBuilder)serializable).append("     Do not edit; place the collection in the World Builder and makelevel the tile. -->\r\n");
                ((StringBuilder)serializable).append("<SFClientProps Tile=\"").append(string2).append("\">\r\n");
                for (Object object : list) {
                    ((StringBuilder)serializable).append(String.format(Locale.ROOT, "  <Prop File=\"%s\" X=\"%.4f\" Y=\"%.4f\" Z=\"%.4f\" QX=\"%.7f\" QY=\"%.7f\" QZ=\"%.7f\" QW=\"%.7f\" AnchorX=\"%.4f\" AnchorY=\"%.4f\" AnchorZ=\"%.4f\"/>\r\n", ((rim)object).cmzx, Float.valueOf(((rim)object).Position.x), Float.valueOf(((rim)object).Position.y), Float.valueOf(((rim)object).Position.z), Float.valueOf(((rim)object).Rotation.x), Float.valueOf(((rim)object).Rotation.y), Float.valueOf(((rim)object).Rotation.z), Float.valueOf(((rim)object).Rotation.btms), Float.valueOf(((rim)object).cmzy.x), Float.valueOf(((rim)object).cmzy.y), Float.valueOf(((rim)object).cmzy.z)));
                }
                ((StringBuilder)serializable).append("</SFClientProps>\r\n");
                rik.aac(file2, ((StringBuilder)serializable).toString());
            }
            serializable = new TreeSet();
            File[] fileArray = file.listFiles();
            if (fileArray != null) {
                for (Object object : fileArray) {
                    String string3 = ((File)object).getName();
                    if (!string3.endsWith(".xml") || string3.equals("index.xml") || string3.equals("props.xml")) continue;
                    serializable.add(string3.substring(0, string3.length() - 4));
                }
            }
            if (file.exists()) {
                Object object;
                object = new StringBuilder();
                ((StringBuilder)object).append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\r\n");
                ((StringBuilder)object).append("<!-- Written by the level bake: the tiles that have client-only props. -->\r\n");
                ((StringBuilder)object).append("<SFClientPropTiles>\r\n");
                Iterator iterator = serializable.iterator();
                while (iterator.hasNext()) {
                    String string4 = (String)iterator.next();
                    ((StringBuilder)object).append("  <Tile Name=\"").append(string4).append("\"/>\r\n");
                }
                ((StringBuilder)object).append("</SFClientPropTiles>\r\n");
                rik.aac(new File(file, "index.xml"), ((StringBuilder)object).toString());
            }
            nhv.aav(3, cmzo, "writeTile() " + string2 + ": " + list.size() + " client-only piece(s)");
        }
        catch (IOException iOException) {
            nhv.aav(5, cmzo, "writeTile() " + string2 + ": " + String.valueOf(iOException));
        }
    }

    public static String ckb(String string) {
        return string.trim().replace('\\', '/').toLowerCase(Locale.ROOT);
    }

    private static Document ckc(String string) {
        try {
            return lrq.bfw(string);
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static float aah(Element element, String string) {
        try {
            return Float.parseFloat(element.getAttribute(string));
        }
        catch (NumberFormatException numberFormatException) {
            return 0.0f;
        }
    }

    private static float aaa(Element element, String string, float f) {
        String string2 = element.getAttribute(string);
        if (string2 == null || string2.trim().isEmpty()) {
            return f;
        }
        try {
            return Float.parseFloat(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return f;
        }
    }

    private static float distance(SFVector3 sFVector3, SFVector3 sFVector32) {
        float f = sFVector3.x - sFVector32.x;
        float f2 = sFVector3.y - sFVector32.y;
        float f3 = sFVector3.z - sFVector32.z;
        return (float)Math.sqrt(f * f + f2 * f2 + f3 * f3);
    }

    private static void aac(File file, String string) {
        try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            outputStreamWriter.write(string);
        }
    }

    public static List wty() {
        return Collections.emptyList();
    }
}

