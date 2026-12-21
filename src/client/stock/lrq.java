// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParser;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lrq {
    protected static DocumentBuilder bens = null;
    protected static SAXParser bent = null;

    protected lrq() {
    }

    public static DocumentBuilderFactory vub() {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            documentBuilderFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        }
        catch (Exception exception) {
            // empty catch block
        }
        documentBuilderFactory.setXIncludeAware(false);
        documentBuilderFactory.setExpandEntityReferences(false);
        return documentBuilderFactory;
    }

    private static void qng() {
        if (bens == null) {
            try {
                bens = lrq.vub().newDocumentBuilder();
                String string = bens.getClass().getCanonicalName();
                if (!string.startsWith("com.sun.")) assert (false);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Document aaa(InputSource inputSource) {
        if (bens == null) {
            lrq.qng();
        }
        try {
            Document document = null;
            DocumentBuilder documentBuilder = bens;
            synchronized (documentBuilder) {
                document = bens.parse(inputSource);
                bens.reset();
            }
            return document;
        }
        catch (SAXException sAXException) {
            bens.reset();
            throw new acn("<unknown>", sAXException);
        }
        catch (IOException iOException) {
            bens.reset();
            throw new acn("<unknown>", iOException);
        }
    }

    private static Document bfv(String string) {
        byte[] byArray = nsf.sum().readFile(string);
        if (byArray == null) {
            throw new acn(string);
        }
        return lrq.aaa(new InputSource(new ByteArrayInputStream(byArray)));
    }

    public static Document bfw(String string) {
        string = lqq.bfe(string);
        if (lqq.qlx()) {
            return lrq.bfv(string);
        }
        return lrq.aan(new lqo(SFDarkfallConfig.bprg + "/" + string));
    }

    public static Document bfx(String string) {
        try {
            return lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
    }

    public static Document bfy(String string) {
        try {
            return lrq.aaa(new InputSource(new StringReader(string)));
        }
        catch (acn acn2) {
            return null;
        }
    }

    @Deprecated
    public static Document aam(lqo lqo2) {
        if (!lqq.qlx()) {
            return lrq.aan(lqo2);
        }
        String string = lqq.bfg(lqo2.getAbsolutePath());
        if (string == null) {
            return lrq.aan(lqo2);
        }
        int n = string.lastIndexOf(".");
        if (n <= 0 || !string.substring(n).equalsIgnoreCase(".xml")) {
            throw new acn("SFFile [" + string + "] has wrong extension.");
        }
        return lrq.bfw(string);
    }

    public static Document aan(lqo lqo2) {
        String string = lqq.bfe(lqo2.getAbsolutePath());
        lqo2 = lqq.bfd(string);
        Document document = null;
        int n = lqo2.getAbsolutePath().lastIndexOf(".");
        if (n <= 0 || !lqo2.getAbsolutePath().substring(n).equalsIgnoreCase(".xml")) {
            throw new acn("SFFile [" + lqo2.getAbsolutePath() + "] has wrong extension.");
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(lqo2);
            document = lrq.aaa(new InputSource(fileInputStream));
            fileInputStream.close();
        }
        catch (IOException iOException) {
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            }
            catch (IOException iOException2) {
                iOException.printStackTrace(System.err);
            }
            throw new acn(lqo2.getAbsolutePath(), iOException);
        }
        return document;
    }

    public static void aaa(Document document, nmk nmk2) {
        nmk nmk3 = lrq.aab(document);
        if (nmk3 == null) {
            throw new acn("No 'VersionInformation' node found.");
        }
        if (!nmk2.aab(nmk3)) {
            throw new acf("Too old version of document: " + String.valueOf(nmk3));
        }
    }

    public static String aay(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFString")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                Node node3 = namedNodeMap.getNamedItem("Value");
                if (node3 != null) {
                    return node3.getNodeValue();
                }
                return null;
            }
        }
        return null;
    }

    public static String aaz(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("#cdata-section")) continue;
                return node2.getNodeValue();
            }
        }
        return "";
    }

    public static float aba(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFFloat")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Float.parseFloat(node.getNodeValue());
            }
        }
        return 0.0f;
    }

    public static SFSize abb(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFDimension")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Width");
                int n2 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("Height");
                int n3 = Integer.parseInt(node.getNodeValue());
                SFSize sFSize = new SFSize(n2, n3);
                return sFSize;
            }
        }
        return null;
    }

    public static double abc(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFDouble")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Double.parseDouble(node.getNodeValue());
            }
        }
        return 0.0;
    }

    public static int abd(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Integer.parseInt(node.getNodeValue());
            }
        }
        return 0;
    }

    public static long abe(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFLong")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Long.parseLong(node.getNodeValue());
            }
        }
        return 0L;
    }

    public static boolean abf(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equalsIgnoreCase("SFBool")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                Boolean bl = Boolean.valueOf(node.getNodeValue());
                return bl;
            }
        }
        return false;
    }

    public static SFVector2 abg(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFVector2")) continue;
                SFVector2 sFVector2 = new SFVector2();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                sFVector2.setX(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                sFVector2.setY(Float.parseFloat(node.getNodeValue()));
                return sFVector2;
            }
        }
        return null;
    }

    public static SFVector3 abh(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFVector3")) continue;
                SFVector3 sFVector3 = new SFVector3();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                sFVector3.setX(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                sFVector3.setY(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Z");
                sFVector3.setZ(Float.parseFloat(node.getNodeValue()));
                return sFVector3;
            }
        }
        return null;
    }

    public static ngl abi(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger3")) continue;
                ngl ngl2 = new ngl();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                ngl2.dlh(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                ngl2.dli(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Z");
                ngl2.dxe(Integer.parseInt(node.getNodeValue()));
                return ngl2;
            }
        }
        return null;
    }

    public static ngk abj(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFInteger2")) continue;
                ngk ngk2 = new ngk();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                ngk2.dlh(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                ngk2.dli(Integer.parseInt(node.getNodeValue()));
                return ngk2;
            }
        }
        return null;
    }

    public static SFColor abk(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFColor")) continue;
                SFColor sFColor = new SFColor();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("R");
                sFColor.setR(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("G");
                sFColor.setG(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("B");
                sFColor.setB(Float.parseFloat(node.getNodeValue()));
                return sFColor;
            }
        }
        return null;
    }

    public static SFColorRGBA abl(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFColor")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("R");
                float f = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("G");
                float f2 = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("B");
                float f3 = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("A");
                float f4 = Float.parseFloat(node.getNodeValue());
                return new SFColorRGBA(f, f2, f3, f4);
            }
        }
        return null;
    }

    public static SFGameTime abm(Node node) {
        Node node2;
        if (node != null && (node2 = lrq.aaa("SFTime", node)) != null) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("TotalTime");
            float f = Float.parseFloat(node3.getNodeValue());
            assert (f >= 0.0f) : "TotalTime is invalid!";
            node3 = namedNodeMap.getNamedItem("FrameTime");
            float f2 = Float.parseFloat(node3.getNodeValue());
            assert (f2 >= 0.0f) : "FrameTime is invalid!";
            node3 = namedNodeMap.getNamedItem("TickCount");
            int n = Integer.parseInt(node3.getNodeValue());
            assert (n >= 0) : "TickCount is invalid!";
            SFGameTime sFGameTime = new SFGameTime(f2, f, n, 0);
            return sFGameTime;
        }
        return null;
    }

    public static nmk aab(Document document) {
        nmk nmk2 = null;
        NodeList nodeList = document.getElementsByTagName("VersionInformation");
        Node node = null;
        try {
            node = nodeList.item(0);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (node != null) {
            try {
                nmk2 = lrq.abn(node);
            }
            catch (acf acf2) {
                return null;
            }
        }
        return nmk2;
    }

    public static nmk abn(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("Minor");
        if (node2 == null) {
            throw new ace(node, "Minor");
        }
        Node node3 = namedNodeMap.getNamedItem("Major");
        if (node3 == null) {
            throw new ace(node, "Major");
        }
        Node node4 = namedNodeMap.getNamedItem("Incremental");
        if (node4 != null) {
            return new nmk(Integer.parseInt(node3.getNodeValue()), Integer.parseInt(node2.getNodeValue()), Integer.parseInt(node4.getNodeValue()));
        }
        return new nmk(Integer.parseInt(node3.getNodeValue()), Integer.parseInt(node2.getNodeValue()));
    }

    public static Node aaa(String string, Document document) {
        if (document != null && string != null) {
            NodeList nodeList = document.getElementsByTagName(string);
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                if (!nodeList.item(i).getNodeName().equals(string)) continue;
                return nodeList.item(i);
            }
        }
        return null;
    }

    public static Node aaa(String string, String string2, String string3, Node node) {
        if (node != null && string != null && string2 != null && string3 != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                String string4;
                Node node2;
                if (!nodeList.item(i).getNodeName().equals(string) || (node2 = nodeList.item(i)).getAttributes() == null || node2.getAttributes().getNamedItem(string2) == null || !(string4 = (node2 = node2.getAttributes().getNamedItem(string2)).getNodeValue()).equals(string3)) continue;
                return nodeList.item(i);
            }
        }
        return null;
    }

    public static Node aaa(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                if (!nodeList.item(i).getNodeName().equals(string)) continue;
                return nodeList.item(i);
            }
        }
        return null;
    }

    public static Node aab(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                Node node2;
                Node node3 = nodeList.item(i);
                if (node3.getNodeName().equals(string)) {
                    return node3;
                }
                if (!node3.hasChildNodes() || (node2 = lrq.aab(string, node3)) == null || !node2.getNodeName().equals(string)) continue;
                return node2;
            }
        }
        return null;
    }

    public static List aac(String string, Node node) {
        ArrayList arrayList = ner.rzj();
        if (node != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals(string)) continue;
                arrayList.add(nodeList.item(i));
            }
        }
        return arrayList;
    }

    public static Node aad(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                if (!nodeList.item(i).getNodeName().equals(string)) continue;
                return nodeList.item(i);
            }
        }
        throw new acf("'" + string + "' was not found");
    }

    public static Node aae(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                if (!nodeList.item(i).getNodeName().equals(string)) continue;
                return nodeList.item(i);
            }
        }
        return null;
    }

    public static SFGUID abo(Node node) {
        if (node == null) {
            return null;
        }
        Node node2 = lrq.aaa("SFGUID", node);
        if (node2 == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        node2 = namedNodeMap.getNamedItem("NodeID");
        int n = Integer.parseInt(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("ObjectSpaceGuid");
        int n2 = Integer.parseInt(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("ObjectGuid");
        int n3 = Integer.parseInt(node2.getNodeValue());
        return new SFGUID(n, n2, n3);
    }

    public static nir abp(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                node2 = nodeList.item(i);
                if (!node2.getNodeName().equals("SFQuaternion")) continue;
                nir nir2 = new nir();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                nir2.setX(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                nir2.setY(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Z");
                nir2.setZ(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("W");
                nir2.ayb(Float.parseFloat(node.getNodeValue()));
                return nir2;
            }
        }
        return null;
    }

    public static final String aaa(Node node, String string) {
        Node node2;
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node3 = node2 = namedNodeMap == null ? null : namedNodeMap.getNamedItem(string);
        if (node2 == null) {
            throw new aco("Node '" + node.getNodeName() + "' does not contain attribute '" + string + "'");
        }
        return node2.getNodeValue();
    }

    public static final int aab(Node node, String string) {
        String string2 = lrq.aaa(node, string);
        try {
            return Integer.valueOf(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new aco("Attribute '" + string + "' does not contain a valid integer value");
        }
    }

    public static final float aac(Node node, String string) {
        String string2 = lrq.aaa(node, string);
        try {
            return Float.valueOf(string2).floatValue();
        }
        catch (NumberFormatException numberFormatException) {
            throw new aco("Attribute '" + string + "' does not contain a valid float value");
        }
    }

    public static final boolean aad(Node node, String string) {
        String string2 = lrq.aaa(node, string);
        return Boolean.valueOf(string2);
    }

    public static final Object aaa(Node node, String string, Class clazz) {
        String string2 = lrq.aaa(node, string);
        if (clazz.isAssignableFrom(String.class)) {
            return string2;
        }
        if (clazz.isAssignableFrom(Integer.class)) {
            return Integer.valueOf(string2);
        }
        if (clazz.isAssignableFrom(Float.class)) {
            return Float.valueOf(string2);
        }
        if (clazz.isAssignableFrom(Boolean.class)) {
            return Boolean.valueOf(string2);
        }
        throw new acr("unknown class: " + clazz.getName());
    }

    public static final boolean aae(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return false;
        }
        return namedNodeMap.getNamedItem(string) != null;
    }

    public static final String aaf(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return null;
        }
        Node node2 = namedNodeMap.getNamedItem(string);
        if (node2 == null) {
            return null;
        }
        return node2.getNodeValue();
    }

    public static int abq(Node node) {
        if (node != null) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem("SFGUID");
            return Integer.parseInt(node.getNodeValue());
        }
        throw new aco("Could not parse SFGUID");
    }

    public static String aag(Node node, String string) {
        if (node != null) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem(string);
            return node.getNodeValue();
        }
        throw new aco("Could not parse " + string);
    }

    public static SFVector3 abr(Node node) {
        if (node == null) {
            throw new aco("Error parsing Node");
        }
        Node node2 = null;
        SFVector3 sFVector3 = new SFVector3();
        NamedNodeMap namedNodeMap = node.getAttributes();
        node2 = namedNodeMap.getNamedItem("SFType");
        if (!node.getNodeValue().equals("SFVector3")) {
            throw new aco("Error partsing node [" + node.getNodeName() + "], SFType did not match [SFVector3]");
        }
        node2 = namedNodeMap.getNamedItem("X");
        sFVector3.setX(Float.parseFloat(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("Y");
        sFVector3.setY(Float.parseFloat(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("Z");
        sFVector3.setZ(Float.parseFloat(node2.getNodeValue()));
        return sFVector3;
    }

    public static DocumentBuilder qnh() {
        return bens;
    }
}

