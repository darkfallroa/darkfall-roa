// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class kqo {
    public static boolean kHw = true;
    private static final String av = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private static final String bbN = "terrain_";
    private static String kHx = null;

    private kqo() {
    }

    public static boolean ceI() {
        return kHw && (hip.bqz() || hip.bqA());
    }

    public static byte[] qD(String string) {
        string = kqo.qM(string);
        if (kqo.ceI()) {
            return cze.ams().readFile(string);
        }
        return kqo.qE(hip.igS + "/" + string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static byte[] qE(String string) {
        assert (!kqo.ceI());
        string = string.toLowerCase();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(string));
            byte[] byArray = new byte[2048];
            int n2 = 0;
            while ((n2 = fileInputStream.read(byArray)) != -1) {
                byteArrayOutputStream.write(byArray, 0, n2);
            }
            fileInputStream.close();
            byte[] byArray2 = byteArrayOutputStream.toByteArray();
            return byArray2;
        }
        catch (IOException iOException) {
            dkh.c(5, "SFFileUtility", "loadFileDataAbsolute(): '" + string + "' " + iOException);
            iOException.printStackTrace();
            byte[] byArray = null;
            return byArray;
        }
    }

    public static String qF(String string) {
        string = kqo.qM(string);
        if (kqo.ceI()) {
            byte[] byArray = cze.ams().readFile(string);
            if (byArray == null) {
                throw new FileNotFoundException(string);
            }
            return new String(byArray);
        }
        return kqo.qH(hip.igS + "/" + string);
    }

    public static boolean qG(String string) {
        string = kqo.qM(string);
        if (kqo.ceI()) {
            return cze.ams().fileExists(string);
        }
        return new File(hip.igS + "/" + string).exists();
    }

    public static String qH(String string) {
        string = string.toLowerCase();
        StringBuilder stringBuilder = new StringBuilder(2048);
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader(string);
            bufferedReader = new BufferedReader(fileReader);
            char[] cArray = new char[2048];
            int n2 = 0;
            while ((n2 = bufferedReader.read(cArray)) != -1) {
                stringBuilder.append(cArray, 0, n2);
            }
            bufferedReader.close();
        }
        catch (IOException iOException) {
            throw iOException;
        }
        finally {
            if (fileReader != null) {
                fileReader.close();
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        }
        return stringBuilder.toString();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void c(jtz jtz2, String string) {
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(jtz2));
            printWriter.write(string);
        }
        catch (IOException iOException) {
            System.out.println("Error saving to SFFile: " + jtz2.getName() + " , Exception: " + iOException);
        }
        finally {
            if (printWriter != null) {
                printWriter.close();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void c(jtz jtz2, jtz jtz3) {
        boolean bl2;
        FileChannel fileChannel = null;
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        jtz jtz4 = jtz2.bUC();
        if (jtz4.exists() || !(bl2 = kqo.ap(jtz4))) {
            // empty if block
        }
        try {
            fileChannel = new FileInputStream(jtz3).getChannel();
            abstractInterruptibleChannel = new FileOutputStream(jtz2).getChannel();
            long l2 = ((FileChannel)abstractInterruptibleChannel).transferFrom(fileChannel, 0L, fileChannel.size());
            if (l2 != fileChannel.size()) {
                // empty if block
            }
        }
        catch (IOException iOException) {
        }
        finally {
            try {
                if (fileChannel != null) {
                    fileChannel.close();
                }
                if (abstractInterruptibleChannel != null) {
                    abstractInterruptibleChannel.close();
                }
            }
            catch (IOException iOException) {}
        }
        jtz2.setLastModified(jtz3.lastModified());
    }

    public static boolean ap(jtz jtz2) {
        boolean bl2 = true;
        if (!jtz2.bUC().exists()) {
            bl2 = kqo.ap(jtz2.bUC());
        }
        if (!jtz2.exists()) {
            bl2 = jtz2.mkdir();
            if (!bl2) {
                // empty if block
            }
            return bl2;
        }
        return true;
    }

    public static String qI(String string) {
        return kqo.ac(string, ".xml");
    }

    public static String ac(String string, String string2) {
        int n2 = string.lastIndexOf(".");
        if (n2 != -1) {
            if (!string.substring(n2).equalsIgnoreCase(string2)) {
                string = string + string2;
            }
        } else {
            string = string + string2;
        }
        return string;
    }

    public static String qJ(String string) {
        if (string.endsWith(".xml")) {
            return string.substring(0, string.indexOf("."));
        }
        return string;
    }

    public static String qK(String string) {
        String string2 = string.toLowerCase().replace('\\', '/');
        int n2 = string2.lastIndexOf(47);
        if (n2 >= 0) {
            string2 = string2.substring(n2 + 1);
        }
        return string2;
    }

    public static void a(jtz jtz2, FileFilter fileFilter, List list, boolean bl2) {
        if (jtz2.isDirectory()) {
            jtz[] jtzArray = null;
            if (fileFilter == null) {
                jtzArray = jtz2.bUB();
            } else {
                if (fileFilter.accept(jtz2)) {
                    list.add(jtz2);
                }
                jtzArray = jtz2.a(fileFilter);
            }
            if (bl2) {
                for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                    kqo.a(jtzArray[i2], fileFilter, list, bl2);
                }
            } else {
                for (int i3 = 0; i3 < jtzArray.length; ++i3) {
                    list.add(jtzArray[i3]);
                }
            }
        } else {
            list.add(jtz2);
        }
    }

    public static void a(jtz jtz2, FileFilter fileFilter, Map map2, boolean bl2) {
        String string;
        if (jtz2.isDirectory()) {
            jtz[] jtzArray;
            jtz[] jtzArray2 = jtzArray = fileFilter == null ? jtz2.bUB() : jtz2.a(fileFilter);
            if (bl2) {
                for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                    kqo.a(jtzArray[i2], fileFilter, map2, bl2);
                }
            } else {
                for (int i3 = 0; i3 < jtzArray.length; ++i3) {
                    String string2 = kqo.aq(jtzArray[i3]);
                    if (string2 == null) continue;
                    map2.put(string2, jtzArray[i3]);
                }
            }
        } else if (fileFilter.accept(jtz2) && (string = kqo.aq(jtz2)) != null) {
            map2.put(string, jtz2);
        }
    }

    private static String aq(jtz jtz2) {
        String string = jtz2.getParent();
        String string2 = string.substring(string.lastIndexOf("\\") + 1, string.length());
        return string2;
    }

    public static jtz b(jtz jtz2, String string, boolean bl2) {
        Object var3_3 = null;
        string = string.toLowerCase();
        if (!jtz2.isDirectory()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        kqo.a(jtz2, null, arrayList, bl2);
        for (jtz jtz3 : arrayList) {
            if (!jtz3.getName().equalsIgnoreCase(string)) continue;
            return jtz3;
        }
        return null;
    }

    public static jtz[] a(jtz jtz2, FilenameFilter filenameFilter) {
        jtz[] jtzArray = jtz2.a(filenameFilter);
        System.out.println("NrOfMathing Files: " + jtzArray.length);
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            if (jtzArray[i2].isDirectory()) continue;
            System.out.println("FileName = " + jtzArray[i2].getName());
        }
        return jtzArray;
    }

    public static void e(jtz jtz2, boolean bl2) {
        if (jtz2.exists()) {
            if (bl2) {
                kqo.g(jtz2, null);
            } else {
                jtz2.delete();
            }
        }
    }

    public static boolean ar(jtz jtz2) {
        return kqo.g(jtz2, null);
    }

    public static void as(jtz jtz2) {
        assert (jtz2.isDirectory());
        jtz[] jtzArray = jtz2.bUB();
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            if (jtzArray[i2].isDirectory()) {
                kqo.g(jtzArray[i2]);
                continue;
            }
            if (!jtzArray[i2].getName().toLowerCase().endsWith(".xml")) continue;
            jtzArray[i2].delete();
        }
    }

    private static void g(File file) {
        if (file.getName().equals(".svn")) {
            return;
        }
        if (file.exists()) {
            File[] fileArray = file.listFiles();
            for (int i2 = 0; i2 < fileArray.length; ++i2) {
                if (fileArray[i2].isDirectory()) {
                    kqo.g(fileArray[i2]);
                    continue;
                }
                if (!fileArray[i2].getName().toLowerCase().endsWith(".xml")) continue;
                fileArray[i2].delete();
            }
            file.delete();
        }
    }

    private static boolean g(jtz jtz2, String string) {
        boolean bl2 = true;
        if (jtz2.isDirectory()) {
            jtz[] jtzArray = jtz2.bUB();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                if (string != null && jtzArray[i2].isDirectory() && jtzArray[i2].getName().equalsIgnoreCase(string)) {
                    return bl2;
                }
                bl2 = kqo.g(jtzArray[i2], string);
                if (bl2) continue;
                return bl2;
            }
        }
        if (jtz2.delete()) {
            System.out.println("Removed: " + jtz2.getAbsolutePath());
            return true;
        }
        return false;
    }

    public static jtz qL(String string) {
        string = kqo.qM(string);
        return new jtz(string);
    }

    public static final String qM(String string) {
        if (kHx == null && !(kHx = hip.igS.toLowerCase().replace('\\', '/')).endsWith("/")) {
            kHx = kHx + "/";
        }
        String string2 = string.toLowerCase().replace('\\', '/');
        if (kqo.ceI() && string2.startsWith(kHx)) {
            string2 = string2.substring(kHx.length());
        }
        if (!kqo.ceI() || !string2.equals(string)) {
            // empty if block
        }
        string2 = string2.toLowerCase().replace("//", "/");
        return string2;
    }

    public static final boolean qN(String string) {
        if (kHx == null && !(kHx = hip.igS.toLowerCase().replace('\\', '/')).endsWith("/")) {
            kHx = kHx + "/";
        }
        if ((string = string.toLowerCase().replace('\\', '/').replace("./", "")).startsWith(kHx)) {
            return false;
        }
        return !string.startsWith("/") && !string.startsWith(".") && !string.startsWith("dfdata");
    }

    public static final String qO(String string) {
        if (kHx == null && !(kHx = hip.igS.toLowerCase().replace('\\', '/')).endsWith("/")) {
            kHx = kHx + "/";
        }
        if (!(string = string.toLowerCase().replace('\\', '/').replace("./", "")).startsWith(kHx)) {
            return null;
        }
        string = string.substring(kHx.length());
        return string;
    }

    public static final String qP(String string) {
        string = kHx + string;
        return string;
    }

    public static final boolean ad(String string, String string2) {
        String string3 = string;
        string3 = string3.replace("/", "//");
        string3 = string3.replace("\\", "//");
        return string3.equalsIgnoreCase(string2);
    }

    public static boolean qQ(String string) {
        if (kqo.qN(string)) {
            return kqo.qL(hip.igT + string).exists();
        }
        return kqo.qL(string).exists();
    }

    public static String qR(String string) {
        int n2 = string.lastIndexOf("/");
        if (n2 != -1) {
            string = string.substring(n2 + 1);
        }
        if ((n2 = string.lastIndexOf(46)) != -1) {
            string = string.substring(0, n2);
        }
        if (string.contains("/")) {
            n2 = string.lastIndexOf("/");
            if (n2 != -1) {
                string = string.substring(n2 + 1);
            }
            if ((n2 = string.lastIndexOf(46)) != -1) {
                string = string.substring(0, n2);
            }
        }
        return string;
    }

    public static void at(jtz jtz2) {
        kqo.g(jtz2, "wb-backup/".substring(0, "wb-backup/".lastIndexOf("/")));
    }

    public static Node m(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node eD(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFBool")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node bm(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node eE(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFFloat")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node eF(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFDouble")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aJ(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFVector3")) continue;
                return node2;
            }
        }
        return null;
    }

    public static boolean cI(String string) {
        String string2 = kqo.qR(string);
        if (!(string2 = string2.toLowerCase()).startsWith(bbN)) {
            return false;
        }
        return Pattern.matches(av, string2 = string2.substring(bbN.length()));
    }

    public static boolean b(jtz jtz2, int n2) {
        Object var2_2 = null;
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return false;
            }
            Node node = jqv.f("SFObjectSpace", document);
            if (node != null) {
                List list = jqv.h("SFWorldMeshObject", node);
                for (Node node2 : list) {
                    node = jqv.f("DescriptionFilename", node2);
                    String string = jqv.dJ(node);
                    if (!string.toLowerCase().startsWith("terrain/terrain_") || node == null) continue;
                    node = jqv.f("ResourceType", node2);
                    if (node == null) {
                        cuj cuj2 = new cuj();
                        Element element = cuj2.c(document, n2, "ResourceType");
                        node2.appendChild(element);
                    } else {
                        if ((node = kqo.bm(node)) == null) {
                            return false;
                        }
                        node.setNodeValue(Integer.toString(n2));
                    }
                    gbw.b(document, jtz2);
                }
            }
        }
        return true;
    }
}

