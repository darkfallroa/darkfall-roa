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
import spenefett.util.SFDarkfallConfig;

public class lqq {
    public static boolean bejt = true;
    private static final String beju = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    private static final String bejv = "terrain_";
    private static String bejw = null;

    private lqq() {
    }

    public static boolean qlx() {
        return bejt && (SFDarkfallConfig.sag() || SFDarkfallConfig.sah());
    }

    public static byte[] bev(String string) {
        string = lqq.bfe(string);
        if (lqq.qlx()) {
            return nsf.sum().readFile(string);
        }
        return lqq.bew(SFDarkfallConfig.bprg + "/" + string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static byte[] bew(String string) {
        assert (!lqq.qlx());
        string = string.toLowerCase();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(string));
            byte[] byArray = new byte[2048];
            int n = 0;
            while ((n = fileInputStream.read(byArray)) != -1) {
                byteArrayOutputStream.write(byArray, 0, n);
            }
            fileInputStream.close();
            byte[] byArray2 = byteArrayOutputStream.toByteArray();
            return byArray2;
        }
        catch (IOException iOException) {
            nhv.aav(5, "SFFileUtility", "loadFileDataAbsolute(): '" + string + "' " + String.valueOf(iOException));
            iOException.printStackTrace();
            byte[] byArray = null;
            return byArray;
        }
    }

    public static String bex(String string) {
        string = lqq.bfe(string);
        if (lqq.qlx()) {
            byte[] byArray = nsf.sum().readFile(string);
            if (byArray == null) {
                throw new FileNotFoundException(string);
            }
            return new String(byArray);
        }
        return lqq.bez(SFDarkfallConfig.bprg + "/" + string);
    }

    public static boolean bey(String string) {
        string = lqq.bfe(string);
        if (lqq.qlx()) {
            return nsf.sum().fileExists(string);
        }
        return new File(SFDarkfallConfig.bprg + "/" + string).exists();
    }

    public static String bez(String string) {
        string = string.toLowerCase();
        StringBuilder stringBuilder = new StringBuilder(2048);
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader(string);
            bufferedReader = new BufferedReader(fileReader);
            char[] cArray = new char[2048];
            int n = 0;
            while ((n = bufferedReader.read(cArray)) != -1) {
                stringBuilder.append(cArray, 0, n);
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
    public static void aab(lqo lqo2, String string) {
        try (PrintWriter printWriter = null;){
            printWriter = new PrintWriter(new FileWriter(lqo2));
            printWriter.write(string);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(lqo lqo2, lqo lqo3) {
        boolean bl;
        FileChannel fileChannel = null;
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        lqo lqo4 = lqo2.qlu();
        if (lqo4.exists() || !(bl = lqq.aag(lqo4))) {
            // empty if block
        }
        try {
            fileChannel = new FileInputStream(lqo3).getChannel();
            abstractInterruptibleChannel = new FileOutputStream(lqo2).getChannel();
            long l = ((FileChannel)abstractInterruptibleChannel).transferFrom(fileChannel, 0L, fileChannel.size());
            if (l != fileChannel.size()) {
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
        lqo2.setLastModified(lqo3.lastModified());
    }

    public static boolean aag(lqo lqo2) {
        boolean bl = true;
        if (!lqo2.qlu().exists()) {
            bl = lqq.aag(lqo2.qlu());
        }
        if (!lqo2.exists()) {
            bl = lqo2.mkdir();
            if (!bl) {
                // empty if block
            }
            return bl;
        }
        return true;
    }

    public static String bfa(String string) {
        return lqq.aca(string, ".xml");
    }

    public static String aca(String object, String string) {
        int n = ((String)object).lastIndexOf(".");
        if (n != -1) {
            if (!((String)object).substring(n).equalsIgnoreCase(string)) {
                object = (String)object + string;
            }
        } else {
            object = (String)object + string;
        }
        return object;
    }

    public static String bfb(String string) {
        if (string.endsWith(".xml")) {
            return string.substring(0, string.indexOf("."));
        }
        return string;
    }

    public static String bfc(String string) {
        String string2 = string.toLowerCase().replace('\\', '/');
        int n = string2.lastIndexOf(47);
        if (n >= 0) {
            string2 = string2.substring(n + 1);
        }
        return string2;
    }

    public static void aaa(lqo lqo2, FileFilter fileFilter, List list, boolean bl) {
        if (lqo2.isDirectory()) {
            lqo[] lqoArray = null;
            if (fileFilter == null) {
                lqoArray = lqo2.qlt();
            } else {
                if (fileFilter.accept(lqo2)) {
                    list.add(lqo2);
                }
                lqoArray = lqo2.aaa(fileFilter);
            }
            if (bl) {
                for (int i = 0; i < lqoArray.length; ++i) {
                    lqq.aaa(lqoArray[i], fileFilter, list, bl);
                }
            } else {
                for (int i = 0; i < lqoArray.length; ++i) {
                    list.add(lqoArray[i]);
                }
            }
        } else {
            list.add(lqo2);
        }
    }

    public static void aaa(lqo lqo2, FileFilter fileFilter, Map map2, boolean bl) {
        String string;
        if (lqo2.isDirectory()) {
            lqo[] lqoArray;
            lqo[] lqoArray2 = lqoArray = fileFilter == null ? lqo2.qlt() : lqo2.aaa(fileFilter);
            if (bl) {
                for (int i = 0; i < lqoArray.length; ++i) {
                    lqq.aaa(lqoArray[i], fileFilter, map2, bl);
                }
            } else {
                for (int i = 0; i < lqoArray.length; ++i) {
                    String string2 = lqq.aah(lqoArray[i]);
                    if (string2 == null) continue;
                    map2.put(string2, lqoArray[i]);
                }
            }
        } else if (fileFilter.accept(lqo2) && (string = lqq.aah(lqo2)) != null) {
            map2.put(string, lqo2);
        }
    }

    private static String aah(lqo lqo2) {
        String string = lqo2.getParent();
        String string2 = string.substring(string.lastIndexOf("\\") + 1, string.length());
        return string2;
    }

    public static lqo aaa(lqo lqo2, String string, boolean bl) {
        Object var3_3 = null;
        string = string.toLowerCase();
        if (!lqo2.isDirectory()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        lqq.aaa(lqo2, null, arrayList, bl);
        for (lqo lqo3 : arrayList) {
            if (!lqo3.getName().equalsIgnoreCase(string)) continue;
            return lqo3;
        }
        return null;
    }

    public static lqo[] aaa(lqo lqo2, FilenameFilter filenameFilter) {
        lqo[] lqoArray = lqo2.aaa(filenameFilter);
        System.out.println("NrOfMathing Files: " + lqoArray.length);
        for (int i = 0; i < lqoArray.length; ++i) {
            if (lqoArray[i].isDirectory()) continue;
            System.out.println("FileName = " + lqoArray[i].getName());
        }
        return lqoArray;
    }

    public static void aaa(lqo lqo2, boolean bl) {
        if (lqo2.exists()) {
            if (bl) {
                lqq.aac(lqo2, null);
            } else {
                lqo2.delete();
            }
        }
    }

    public static boolean aai(lqo lqo2) {
        return lqq.aac(lqo2, null);
    }

    public static void aaj(lqo lqo2) {
        assert (lqo2.isDirectory());
        lqo[] lqoArray = lqo2.qlt();
        for (int i = 0; i < lqoArray.length; ++i) {
            if (lqoArray[i].isDirectory()) {
                lqq.aad(lqoArray[i]);
                continue;
            }
            if (!lqoArray[i].getName().toLowerCase().endsWith(".xml")) continue;
            lqoArray[i].delete();
        }
    }

    private static void aad(File file) {
        if (file.getName().equals(".svn")) {
            return;
        }
        if (file.exists()) {
            File[] fileArray = file.listFiles();
            for (int i = 0; i < fileArray.length; ++i) {
                if (fileArray[i].isDirectory()) {
                    lqq.aad(fileArray[i]);
                    continue;
                }
                if (!fileArray[i].getName().toLowerCase().endsWith(".xml")) continue;
                fileArray[i].delete();
            }
            file.delete();
        }
    }

    private static boolean aac(lqo lqo2, String string) {
        boolean bl = true;
        if (lqo2.isDirectory()) {
            lqo[] lqoArray = lqo2.qlt();
            for (int i = 0; i < lqoArray.length; ++i) {
                if (string != null && lqoArray[i].isDirectory() && lqoArray[i].getName().equalsIgnoreCase(string)) {
                    return bl;
                }
                bl = lqq.aac(lqoArray[i], string);
                if (bl) continue;
                return bl;
            }
        }
        if (lqo2.delete()) {
            System.out.println("Removed: " + lqo2.getAbsolutePath());
            return true;
        }
        return false;
    }

    public static lqo bfd(String string) {
        string = lqq.bfe(string);
        return new lqo(string);
    }

    public static final String bfe(String string) {
        if (bejw == null && !(bejw = SFDarkfallConfig.bprg.toLowerCase().replace('\\', '/')).endsWith("/")) {
            bejw = bejw + "/";
        }
        String string2 = string.toLowerCase().replace('\\', '/');
        if (lqq.qlx() && string2.startsWith(bejw)) {
            string2 = string2.substring(bejw.length());
        }
        if (!lqq.qlx() || !string2.equals(string)) {
            // empty if block
        }
        string2 = string2.toLowerCase().replace("//", "/");
        return string2;
    }

    public static final boolean bff(String string) {
        if (bejw == null && !(bejw = SFDarkfallConfig.bprg.toLowerCase().replace('\\', '/')).endsWith("/")) {
            bejw = bejw + "/";
        }
        if ((string = string.toLowerCase().replace('\\', '/').replace("./", "")).startsWith(bejw)) {
            return false;
        }
        return !string.startsWith("/") && !string.startsWith(".") && !string.startsWith("dfdata");
    }

    public static final String bfg(String string) {
        if (bejw == null && !(bejw = SFDarkfallConfig.bprg.toLowerCase().replace('\\', '/')).endsWith("/")) {
            bejw = bejw + "/";
        }
        if (!(string = string.toLowerCase().replace('\\', '/').replace("./", "")).startsWith(bejw)) {
            return null;
        }
        string = string.substring(bejw.length());
        return string;
    }

    public static final String bfh(String object) {
        object = bejw + (String)object;
        return object;
    }

    public static final boolean acb(String string, String string2) {
        String string3 = string;
        string3 = string3.replace("/", "//");
        string3 = string3.replace("\\", "//");
        return string3.equalsIgnoreCase(string2);
    }

    public static boolean bfi(String string) {
        if (lqq.bff(string)) {
            return lqq.bfd(SFDarkfallConfig.bprh + string).exists();
        }
        return lqq.bfd(string).exists();
    }

    public static String bfj(String string) {
        int n = string.lastIndexOf("/");
        if (n != -1) {
            string = string.substring(n + 1);
        }
        if ((n = string.lastIndexOf(46)) != -1) {
            string = string.substring(0, n);
        }
        if (string.contains("/")) {
            n = string.lastIndexOf("/");
            if (n != -1) {
                string = string.substring(n + 1);
            }
            if ((n = string.lastIndexOf(46)) != -1) {
                string = string.substring(0, n);
            }
        }
        return string;
    }

    public static void aak(lqo lqo2) {
        lqq.aac(lqo2, "wb-backup/".substring(0, "wb-backup/".lastIndexOf("/")));
    }

    public static Node aas(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aat(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFBool")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aau(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aav(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFFloat")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aaw(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFDouble")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return node;
            }
        }
        return null;
    }

    public static Node aax(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFVector3")) continue;
                return node2;
            }
        }
        return null;
    }

    public static boolean bfk(String string) {
        String string2 = lqq.bfj(string);
        if (!(string2 = string2.toLowerCase()).startsWith(bejv)) {
            return false;
        }
        return Pattern.matches(beju, string2 = string2.substring(bejv.length()));
    }

    public static boolean aaa(lqo lqo2, int n) {
        Object var2_2 = null;
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return false;
            }
            Node node = lrq.aaa("SFObjectSpace", (Node)document);
            if (node != null) {
                List list = lrq.aac("SFWorldMeshObject", node);
                for (Node node2 : list) {
                    node = lrq.aaa("DescriptionFilename", node2);
                    String string = lrq.aay(node);
                    if (!string.toLowerCase().startsWith("terrain/terrain_") || node == null) continue;
                    node = lrq.aaa("ResourceType", node2);
                    if (node == null) {
                        lrs lrs2 = new lrs();
                        Element element = lrs2.aaa(document, n, "ResourceType");
                        node2.appendChild(element);
                    } else {
                        if ((node = lqq.aau(node)) == null) {
                            return false;
                        }
                        node.setNodeValue(Integer.toString(n));
                    }
                    lrr.aaa(document, lqo2);
                }
            }
        }
        return true;
    }
}

