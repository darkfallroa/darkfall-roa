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
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class jqv {
    protected static DocumentBuilder jOk = null;

    protected jqv() {
    }

    private static void bTI() {
        if (jOk == null) {
            try {
                jOk = DocumentBuilderFactory.newInstance().newDocumentBuilder();
                String string = jOk.getClass().getCanonicalName();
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
    public static Document a(InputSource inputSource) {
        if (jOk == null) {
            jqv.bTI();
        }
        try {
            Document document = null;
            DocumentBuilder documentBuilder = jOk;
            synchronized (documentBuilder) {
                document = jOk.parse(inputSource);
                jOk.reset();
            }
            return document;
        }
        catch (SAXException sAXException) {
            jOk.reset();
            throw new kfc("<unknown>", sAXException);
        }
        catch (IOException iOException) {
            jOk.reset();
            throw new kfc("<unknown>", iOException);
        }
    }

    private static Document pJ(String string) {
        byte[] byArray = cze.ams().readFile(string);
        if (byArray == null) {
            throw new kfc(string);
        }
        return jqv.a(new InputSource(new ByteArrayInputStream(byArray)));
    }

    public static Document pK(String string) {
        string = kqo.qM(string);
        if (kqo.ceI()) {
            return jqv.pJ(string);
        }
        return jqv.al(new jtz(hip.igS + "/" + string));
    }

    public static Document pL(String string) {
        try {
            return jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
    }

    public static Document pM(String string) {
        try {
            return jqv.a(new InputSource(new StringReader(string)));
        }
        catch (kfc kfc2) {
            return null;
        }
    }

    @Deprecated
    public static Document ak(jtz jtz2) {
        if (!kqo.ceI()) {
            return jqv.al(jtz2);
        }
        String string = kqo.qO(jtz2.getAbsolutePath());
        if (string == null) {
            return jqv.al(jtz2);
        }
        int n2 = string.lastIndexOf(".");
        if (n2 <= 0 || !string.substring(n2).equalsIgnoreCase(".xml")) {
            throw new kfc("SFFile [" + string + "] has wrong extension.");
        }
        return jqv.pK(string);
    }

    public static Document al(jtz jtz2) {
        String string = kqo.qM(jtz2.getAbsolutePath());
        jtz2 = kqo.qL(string);
        Document document = null;
        int n2 = jtz2.getAbsolutePath().lastIndexOf(".");
        if (n2 <= 0 || !jtz2.getAbsolutePath().substring(n2).equalsIgnoreCase(".xml")) {
            throw new kfc("SFFile [" + jtz2.getAbsolutePath() + "] has wrong extension.");
        }
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(jtz2);
            document = jqv.a(new InputSource(fileInputStream));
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
            throw new kfc(jtz2.getAbsolutePath(), iOException);
        }
        return document;
    }

    public static void c(Document document, hhc hhc2) {
        hhc hhc3 = jqv.t(document);
        if (hhc3 == null) {
            throw new kfc("No 'VersionInformation' node found.");
        }
        if (!hhc2.b(hhc3)) {
            throw new iyg("Too old version of document: " + hhc3);
        }
    }

    public static String dJ(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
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

    public static String dK(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("#cdata-section")) continue;
                return node2.getNodeValue();
            }
        }
        return "";
    }

    public static float dL(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFFloat")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Float.parseFloat(node.getNodeValue());
            }
        }
        return 0.0f;
    }

    public static SFSize dM(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFDimension")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Width");
                int n3 = Integer.parseInt(node.getNodeValue());
                node = namedNodeMap.getNamedItem("Height");
                int n4 = Integer.parseInt(node.getNodeValue());
                SFSize sFSize = new SFSize(n3, n4);
                return sFSize;
            }
        }
        return null;
    }

    public static double dN(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFDouble")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Double.parseDouble(node.getNodeValue());
            }
        }
        return 0.0;
    }

    public static int dO(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Integer.parseInt(node.getNodeValue());
            }
        }
        return 0;
    }

    public static long dP(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFLong")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                return Long.parseLong(node.getNodeValue());
            }
        }
        return 0L;
    }

    public static boolean dQ(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equalsIgnoreCase("SFBool")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("Value");
                Boolean bl2 = Boolean.valueOf(node.getNodeValue());
                return bl2;
            }
        }
        return false;
    }

    public static SFVector2 dR(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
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

    public static SFVector3 dS(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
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

    public static n dT(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger3")) continue;
                n n3 = new n();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                n3.a(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                n3.b(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Z");
                n3.c(Integer.parseInt(node.getNodeValue()));
                return n3;
            }
        }
        return null;
    }

    public static o dU(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFInteger2")) continue;
                o o2 = new o();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                o2.a(Integer.parseInt(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                o2.b(Integer.parseInt(node.getNodeValue()));
                return o2;
            }
        }
        return null;
    }

    public static SFColor dV(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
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

    public static SFColorRGBA dW(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFColor")) continue;
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("R");
                float f2 = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("G");
                float f3 = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("B");
                float f4 = Float.parseFloat(node.getNodeValue());
                node = namedNodeMap.getNamedItem("A");
                float f5 = Float.parseFloat(node.getNodeValue());
                return new SFColorRGBA(f2, f3, f4, f5);
            }
        }
        return null;
    }

    public static SFGameTime dX(Node node) {
        Node node2;
        if (node != null && (node2 = jqv.f("SFTime", node)) != null) {
            NamedNodeMap namedNodeMap = node2.getAttributes();
            Node node3 = namedNodeMap.getNamedItem("TotalTime");
            float f2 = Float.parseFloat(node3.getNodeValue());
            assert (f2 >= 0.0f) : "TotalTime is invalid!";
            node3 = namedNodeMap.getNamedItem("FrameTime");
            float f3 = Float.parseFloat(node3.getNodeValue());
            assert (f3 >= 0.0f) : "FrameTime is invalid!";
            node3 = namedNodeMap.getNamedItem("TickCount");
            int n2 = Integer.parseInt(node3.getNodeValue());
            assert (n2 >= 0) : "TickCount is invalid!";
            SFGameTime sFGameTime = new SFGameTime(f3, f2, n2, 0);
            return sFGameTime;
        }
        return null;
    }

    public static hhc t(Document document) {
        hhc hhc2 = null;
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
                hhc2 = jqv.dY(node);
            }
            catch (iyg iyg2) {
                return null;
            }
        }
        return hhc2;
    }

    public static hhc dY(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node2 = namedNodeMap.getNamedItem("Minor");
        if (node2 == null) {
            throw new fhw(node, "Minor");
        }
        Node node3 = namedNodeMap.getNamedItem("Major");
        if (node3 == null) {
            throw new fhw(node, "Major");
        }
        Node node4 = namedNodeMap.getNamedItem("Incremental");
        if (node4 != null) {
            return new hhc(Integer.parseInt(node3.getNodeValue()), Integer.parseInt(node2.getNodeValue()), Integer.parseInt(node4.getNodeValue()));
        }
        return new hhc(Integer.parseInt(node3.getNodeValue()), Integer.parseInt(node2.getNodeValue()));
    }

    public static Node c(String string, Document document) {
        if (document != null && string != null) {
            NodeList nodeList = document.getElementsByTagName(string);
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!nodeList.item(i2).getNodeName().equals(string)) continue;
                return nodeList.item(i2);
            }
        }
        return null;
    }

    public static Node a(String string, String string2, String string3, Node node) {
        if (node != null && string != null && string2 != null && string3 != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string4;
                Node node2;
                if (!nodeList.item(i2).getNodeName().equals(string) || (node2 = nodeList.item(i2)).getAttributes() == null || node2.getAttributes().getNamedItem(string2) == null || !(string4 = (node2 = node2.getAttributes().getNamedItem(string2)).getNodeValue()).equals(string3)) continue;
                return nodeList.item(i2);
            }
        }
        return null;
    }

    public static Node f(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!nodeList.item(i2).getNodeName().equals(string)) continue;
                return nodeList.item(i2);
            }
        }
        return null;
    }

    public static Node g(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                Node node2;
                Node node3 = nodeList.item(i2);
                if (node3.getNodeName().equals(string)) {
                    return node3;
                }
                if (!node3.hasChildNodes() || (node2 = jqv.g(string, node3)) == null || !node2.getNodeName().equals(string)) continue;
                return node2;
            }
        }
        return null;
    }

    public static List h(String string, Node node) {
        ArrayList arrayList = kvs.cgy();
        if (node != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals(string)) continue;
                arrayList.add(nodeList.item(i2));
            }
        }
        return arrayList;
    }

    public static Node i(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!nodeList.item(i2).getNodeName().equals(string)) continue;
                return nodeList.item(i2);
            }
        }
        throw new iyg("'" + string + "' was not found");
    }

    public static Node j(String string, Node node) {
        if (node != null && string != null && node.hasChildNodes()) {
            NodeList nodeList = node.getChildNodes();
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!nodeList.item(i2).getNodeName().equals(string)) continue;
                return nodeList.item(i2);
            }
        }
        return null;
    }

    public static SFGUID dZ(Node node) {
        if (node == null) {
            return null;
        }
        Node node2 = jqv.f("SFGUID", node);
        if (node2 == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        node2 = namedNodeMap.getNamedItem("NodeID");
        int n2 = Integer.parseInt(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("ObjectSpaceGuid");
        int n3 = Integer.parseInt(node2.getNodeValue());
        node2 = namedNodeMap.getNamedItem("ObjectGuid");
        int n4 = Integer.parseInt(node2.getNodeValue());
        return new SFGUID(n2, n3, n4);
    }

    public static jei ea(Node node) {
        if (node != null) {
            NodeList nodeList = node.getChildNodes();
            Node node2 = null;
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                node2 = nodeList.item(i2);
                if (!node2.getNodeName().equals("SFQuaternion")) continue;
                jei jei2 = new jei();
                NamedNodeMap namedNodeMap = node2.getAttributes();
                node = namedNodeMap.getNamedItem("X");
                jei2.setX(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Y");
                jei2.setY(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("Z");
                jei2.setZ(Float.parseFloat(node.getNodeValue()));
                node = namedNodeMap.getNamedItem("W");
                jei2.iF(Float.parseFloat(node.getNodeValue()));
                return jei2;
            }
        }
        return null;
    }

    public static final String e(Node node, String string) {
        Node node2;
        NamedNodeMap namedNodeMap = node.getAttributes();
        Node node3 = node2 = namedNodeMap == null ? null : namedNodeMap.getNamedItem(string);
        if (node2 == null) {
            throw new arb("Node '" + node.getNodeName() + "' does not contain attribute '" + string + "'");
        }
        return node2.getNodeValue();
    }

    public static final int f(Node node, String string) {
        String string2 = jqv.e(node, string);
        try {
            return Integer.valueOf(string2);
        }
        catch (NumberFormatException numberFormatException) {
            throw new arb("Attribute '" + string + "' does not contain a valid integer value");
        }
    }

    public static final float g(Node node, String string) {
        String string2 = jqv.e(node, string);
        try {
            return Float.valueOf(string2).floatValue();
        }
        catch (NumberFormatException numberFormatException) {
            throw new arb("Attribute '" + string + "' does not contain a valid float value");
        }
    }

    public static final boolean h(Node node, String string) {
        String string2 = jqv.e(node, string);
        return Boolean.valueOf(string2);
    }

    public static final Object a(Node node, String string, Class clazz) {
        String string2 = jqv.e(node, string);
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
        throw new haf("unknown class: " + clazz.getName());
    }

    public static final boolean i(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return false;
        }
        return namedNodeMap.getNamedItem(string) != null;
    }

    public static final String j(Node node, String string) {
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

    public static int eb(Node node) {
        if (node != null) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem("SFGUID");
            return Integer.parseInt(node.getNodeValue());
        }
        throw new arb("Could not parse SFGUID");
    }

    public static String k(Node node, String string) {
        if (node != null) {
            NamedNodeMap namedNodeMap = node.getAttributes();
            node = namedNodeMap.getNamedItem(string);
            return node.getNodeValue();
        }
        throw new arb("Could not parse " + string);
    }

    public static SFVector3 ec(Node node) {
        if (node == null) {
            throw new arb("Error parsing Node");
        }
        Node node2 = null;
        SFVector3 sFVector3 = new SFVector3();
        NamedNodeMap namedNodeMap = node.getAttributes();
        node2 = namedNodeMap.getNamedItem("SFType");
        if (!node.getNodeValue().equals("SFVector3")) {
            throw new arb("Error partsing node [" + node.getNodeName() + "], SFType did not match [" + "SFVector3" + "]");
        }
        node2 = namedNodeMap.getNamedItem("X");
        sFVector3.setX(Float.parseFloat(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("Y");
        sFVector3.setY(Float.parseFloat(node2.getNodeValue()));
        node2 = namedNodeMap.getNamedItem("Z");
        sFVector3.setZ(Float.parseFloat(node2.getNodeValue()));
        return sFVector3;
    }

    public static DocumentBuilder bTJ() {
        return jOk;
    }
}

