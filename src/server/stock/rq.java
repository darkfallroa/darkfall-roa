// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class rq {
    public static final int Me = 0;
    public static final int Mf = 1;
    public static final String[] Mg = new String[]{"MESHOBJECT", "ANIMATEDOBJECT"};
    private final String Mh = "ElevatorData";
    private final String Mi = "Points";
    private final String Mj = "Point";
    private final String Mk = "Position";
    private final String Ml = "Rotation";
    private final String Mm = "Looping";
    private final String Mn = "MaxSpeed";
    private final String Mo = "Acceleration";
    private final String Mp = "PauseTime";

    public String k(jtz jtz2) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        assert (string != null);
        return this.aM(string);
    }

    public String aM(String string) {
        String string2 = "ShaderDefault.xml";
        if (!kqo.qG(string)) {
            return string2;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        string2 = this.b(document);
        return string2;
    }

    public String b(Document document) {
        String string = "ShaderDefault.xml";
        Node node = jqv.f("SFObject", document);
        if (node != null) {
            node = jqv.f("RenderInformation", node);
            node = jqv.f("Shaders", node);
            Node node2 = jqv.f("ActiveVersion", node);
            String string2 = jqv.dJ(node2);
            node = jqv.f(string2, node);
            boolean bl2 = jqv.dQ(node = jqv.f("GlobalShader", node));
            if (bl2) {
                string = jqv.dJ(node);
            } else {
                return string;
            }
        }
        return string;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String l(jtz jtz2) {
        String string = this.k(jtz2);
        assert (string != null);
        string = "xml/shader/" + string;
        String string2 = null;
        if (!jtz2.exists()) return string2;
        Document document = null;
        try {
            document = jqv.pK(string);
            string2 = this.c(document);
            if (string2 != null) return string2;
        }
        catch (kfc kfc2) {
            return null;
        }
        return string2;
    }

    public String c(Document document) {
        String string = null;
        Node node = jqv.f("SFShader", document);
        if (node != null) {
            node = jqv.f("Shader", node);
            node = jqv.f("RenderEffect", node);
            string = jqv.dJ(node);
        }
        return string;
    }

    public String m(jtz jtz2) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        assert (string != null);
        return this.aN(string);
    }

    public String aN(String string) {
        if (!kqo.qG(string)) {
            return null;
        }
        String string2 = null;
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        string2 = this.d(document);
        if (string2 == null) {
            // empty if block
        }
        return string2;
    }

    public String d(Document document) {
        String string = null;
        Node node = jqv.f("SFObject", document);
        if (node != null) {
            node = jqv.f("RenderInformation", node);
            node = jqv.f("FileName", node);
            Node node2 = jqv.f("ActiveVersion", node);
            String string2 = jqv.dJ(node2);
            node = jqv.f(string2, node);
            string = jqv.dJ(node);
        }
        return string;
    }

    public String e(Document document) {
        String string = null;
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return null;
        }
        node = jqv.f("RenderInformation", node);
        if ((node = jqv.f("DynamicHitConfigFile", node)) == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string == null) {
            return null;
        }
        return string;
    }

    public List f(Document document) {
        String[] stringArray = null;
        String[] stringArray2 = null;
        ArrayList arrayList = kvs.cgy();
        Node node = jqv.f("SFObject", document);
        if (node != null) {
            String string;
            int n2;
            node = jqv.f("RenderInformation", node);
            node = jqv.f("FileName", node);
            Node node2 = jqv.f("ActiveVersion", node);
            String string2 = jqv.dJ(node2);
            Node node3 = jqv.f(string2, node);
            stringArray = this.n(jqv.f("Meshes", node3));
            stringArray2 = this.n(jqv.f("Animations", node3));
            for (n2 = 0; n2 < stringArray2.length; ++n2) {
                string = stringArray2[n2];
                string = "sfa/" + string;
                arrayList.add(string);
            }
            for (n2 = 0; n2 < stringArray.length; ++n2) {
                string = stringArray[n2];
                string = "sfa/" + string;
                arrayList.add(string);
            }
        }
        return arrayList;
    }

    private String[] n(Node node) {
        Node node2 = null;
        Node node3 = jqv.f("NumberOfSets", node);
        int n2 = jqv.dO(node3);
        String string = null;
        String[] stringArray = new String[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            string = "Set" + Integer.toString(i2);
            node2 = jqv.f(string, node);
            stringArray[i2] = jqv.dJ(node2);
        }
        return stringArray;
    }

    public String[] n(jtz jtz2) {
        String[] stringArray = null;
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return null;
            }
            stringArray = this.g(document);
        }
        return stringArray;
    }

    public String[] g(Document document) {
        String[] stringArray = null;
        Node node = jqv.f("SFObject", document);
        if (node != null) {
            node = jqv.f("RenderInformation", node);
            node = jqv.f("Shaders", node);
            Node node2 = jqv.f("NumberOfSubsets", node);
            int n2 = jqv.dO(node2);
            Node node3 = jqv.f("DefaultTextures", node);
            String string = null;
            String string2 = null;
            stringArray = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                string2 = "Subset" + Integer.toString(i2);
                string = "Texture" + Integer.toString(0);
                node = jqv.f(string2, node3);
                node = jqv.f(string, node);
                stringArray[i2] = jqv.dJ(node);
            }
        }
        return stringArray;
    }

    public List o(jtz jtz2) {
        List list = kvs.cgy();
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return null;
            }
            list = this.h(document);
        }
        return list;
    }

    public List h(Document document) {
        ArrayList arrayList = kvs.cgy();
        String string = null;
        Node node = jqv.f("SFObject", document);
        Node node2 = null;
        if (node == null) {
            return arrayList;
        }
        node = jqv.f("CollisionInformation", node);
        Node node3 = jqv.f("StaticScheme", node = jqv.f("CollisionModelInformation", node));
        node2 = jqv.f("FileName", node3);
        if (node2 == null) {
            return arrayList;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        if ((string = (namedNodeMap = (node2 = jqv.f("FileName", node3 = jqv.f("DynamicScheme", node))).getAttributes()).getNamedItem("Value").getNodeValue()) != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        if ((string = (namedNodeMap = (node2 = jqv.f("FileName", node3 = jqv.f("AnimatedInfluenceScheme", node))).getAttributes()).getNamedItem("Value").getNodeValue()) != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        return arrayList;
    }

    public String p(jtz jtz2) {
        Object var2_2 = null;
        if (!jtz2.exists()) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return null;
        }
        return this.i(document);
    }

    public String i(Document document) {
        String string = null;
        Node node = jqv.f("SFObject", document);
        Node node2 = null;
        if (node == null) {
            return string;
        }
        node = jqv.f("CollisionInformation", node);
        Node node3 = jqv.f("StaticScheme", node = jqv.f("CollisionModelInformation", node));
        node2 = jqv.f("FileName", node3);
        if (node2 == null) {
            return string;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string == null) {
            dkh.c(4, this.getClass().getSimpleName(), "getCollisionFileForStaticScheme() : Static scheme collisionfilename is null.");
        }
        return string;
    }

    public void a(jtz jtz2, int n2) {
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return;
            }
            Node node = jqv.f("SFObject", document);
            if (node != null) {
                node = jqv.f("RenderInformation", node);
                String string = jqv.dJ(node = jqv.f("ObjectType", node));
                if (string != null && !string.equals(Mg[n2])) {
                    node = this.m(node);
                    node.setNodeValue(Mg[n2]);
                    gbw.b(document, jtz2);
                }
            }
        }
    }

    public bfy aO(String string) {
        bfy bfy2 = null;
        if (!kqo.qQ(string)) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return null;
        }
        Node node = jqv.f("SFObject", document);
        Node node2 = null;
        boolean bl2 = false;
        if (node == null) {
            return null;
        }
        if ((node = jqv.f("Tint", node)) == null) {
            return null;
        }
        bfy2 = new bfy();
        SFColorRGBA sFColorRGBA = null;
        float f2 = 0.0f;
        node2 = jqv.f("TintColor", node);
        if (node2 != null) {
            sFColorRGBA = jqv.dW(node2);
            if (sFColorRGBA != null) {
                bfy2.p(sFColorRGBA);
            }
            bl2 = true;
        }
        if ((node2 = jqv.f("TintPower", node)) != null) {
            f2 = jqv.dL(node2);
            bfy2.setPower(f2);
            bl2 = true;
        }
        if (!bl2) {
            bfy2 = null;
        }
        return bfy2;
    }

    public Node m(Node node) {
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

    public boolean a(jtz jtz2, String string) {
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return false;
            }
            Node node = jqv.f("SFObject", document);
            if (node != null) {
                node = jqv.f("RenderInformation", node);
                node = jqv.f("FileName", node);
                Node node2 = jqv.f("ActiveVersion", node);
                String string2 = jqv.dJ(node2);
                if ((node = jqv.f(string2, node)) == null) {
                    return false;
                }
                if ((node = this.m(node)) == null) {
                    return false;
                }
                node.setNodeValue(string);
                gbw.b(document, jtz2);
            }
        }
        return true;
    }

    public void a(jtz jtz2, boolean bl2) {
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return;
            }
            Node node = jqv.f("SFObject", document);
            if (node != null) {
                node = jqv.f("RenderInformation", node);
                if ((node = jqv.f("Extras", node)) == null) {
                    return;
                }
                node = jqv.f("Veg", node);
                Node node2 = kqo.eD(node);
                node2.setNodeValue(Boolean.toString(bl2));
                gbw.b(document, jtz2);
            }
        }
    }

    public void q(jtz jtz2) {
        if (jtz2.exists()) {
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (kfc kfc2) {
                return;
            }
            Node node = jqv.f("SFObject", document);
            if (node != null) {
                cuj cuj2 = new cuj();
                Node node2 = jqv.f("Extras", node = jqv.f("RenderInformation", node));
                if (node2 != null) {
                    return;
                }
                node2 = document.createElement("Extras");
                node2.appendChild(cuj2.a(document, true, "Veg"));
                node2.appendChild(cuj2.a(document, true, "DetailTextures"));
                node.appendChild(node2);
                gbw.b(document, jtz2);
            }
        }
    }

    public float r(jtz jtz2) {
        if (!jtz2.exists()) {
            return 0.0f;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return 0.0f;
        }
        float f2 = 0.0f;
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return 0.0f;
        }
        node = jqv.f("RenderInformation", node);
        node = jqv.f("VisibilityInformation", node);
        node = jqv.f("BoundingInformation", node);
        node = jqv.f("BoundingSphere", node);
        Node node2 = jqv.f("Radius", node);
        f2 = jqv.dL(node2);
        return f2;
    }

    public String s(jtz jtz2) {
        String string = null;
        if (!jtz2.exists()) {
            return null;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return null;
        }
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return null;
        }
        if ((node = jqv.f("GameInfo", node)) == null) {
            return null;
        }
        if ((node = jqv.f("ResourceType", node)) == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        string = node.getNodeValue();
        return string;
    }

    public void b(jtz jtz2, String string) {
        if (!jtz2.exists()) {
            return;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return;
        }
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return;
        }
        if ((node = jqv.f("GameInfo", node)) == null) {
            return;
        }
        if ((node = jqv.f("ResourceType", node)) == null) {
            return;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        node.setNodeValue(string);
        gbw.b(document, jtz2);
    }

    public void a(jtz jtz2, jtz jtz3, hfg hfg2) {
        if (!jtz2.exists()) {
            return;
        }
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            return;
        }
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return;
        }
        if ((node = jqv.f("PhysicsInformation", node)) == null) {
            return;
        }
        Node node2 = jqv.f("ElevatorData", node);
        if (node2 != null) {
            node.removeChild(node2);
        }
        cuj cuj2 = new cuj();
        node2 = document.createElement("ElevatorData");
        node.appendChild(node2);
        Object object = hfg2.eIC;
        List list = hfg2.hWx;
        assert (object.size() == list.size());
        Element element = document.createElement("Points");
        node2.appendChild(element);
        for (int i2 = 0; i2 < object.size(); ++i2) {
            SFVector3 sFVector3 = (SFVector3)object.get(i2);
            SFVector3 sFVector32 = (SFVector3)list.get(i2);
            Element element2 = document.createElement("Point");
            element2.setAttribute("Index", Integer.toString(i2));
            element.appendChild(element2);
            Element element3 = cuj2.a(document, sFVector3, "Position");
            element2.appendChild(element3);
            Element element4 = cuj2.a(document, sFVector32, "Rotation");
            element2.appendChild(element4);
        }
        object = document.createElement("Looping");
        object.setAttribute("Value", Boolean.toString(hfg2.Looping));
        node2.appendChild((Node)object);
        object = document.createElement("MaxSpeed");
        object.setAttribute("Value", Float.toString(hfg2.edO));
        node2.appendChild((Node)object);
        object = document.createElement("Acceleration");
        object.setAttribute("Value", Float.toString(hfg2.Acceleration));
        node2.appendChild((Node)object);
        object = document.createElement("PauseTime");
        object.setAttribute("Value", Float.toString(hfg2.eFW));
        node2.appendChild((Node)object);
        gbw.b(document, jtz3);
    }

    public hfg aP(String string) {
        hfg hfg2 = new hfg();
        if (!kqo.qG(string)) {
            return hfg2;
        }
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return hfg2;
        }
        Node node = jqv.f("SFObject", document);
        if (node == null) {
            return hfg2;
        }
        if ((node = jqv.f("PhysicsInformation", node)) == null) {
            return hfg2;
        }
        Node node2 = jqv.f("ElevatorData", node);
        if (node2 == null) {
            return hfg2;
        }
        node = jqv.f("Looping", node2);
        if (node == null) {
            return hfg2;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string2 = node.getNodeValue();
        hfg2.Looping = Boolean.parseBoolean(string2);
        node = jqv.f("MaxSpeed", node2);
        if (node == null) {
            return hfg2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string3 = node.getNodeValue();
        hfg2.edO = Float.parseFloat(string3);
        node = jqv.f("Acceleration", node2);
        if (node == null) {
            return hfg2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string4 = node.getNodeValue();
        hfg2.Acceleration = Float.parseFloat(string4);
        node = jqv.f("PauseTime", node2);
        if (node == null) {
            return hfg2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string5 = node.getNodeValue();
        hfg2.eFW = Float.parseFloat(string5);
        node = jqv.f("Points", node2);
        if (node == null) {
            return hfg2;
        }
        List list = jqv.h("Point", node);
        SFVector3[] sFVector3Array = new SFVector3[list.size()];
        SFVector3[] sFVector3Array2 = new SFVector3[list.size()];
        for (Node node3 : list) {
            namedNodeMap = node3.getAttributes();
            node = namedNodeMap.getNamedItem("Index");
            int n2 = Integer.parseInt(node.getNodeValue());
            node = jqv.f("Position", node3);
            sFVector3Array[n2] = jqv.dS(node);
            node = jqv.f("Rotation", node3);
            sFVector3Array2[n2] = jqv.dS(node);
        }
        hfg2.eIC = new ArrayList<SFVector3>(Arrays.asList(sFVector3Array));
        hfg2.hWx = new ArrayList<SFVector3>(Arrays.asList(sFVector3Array2));
        return hfg2;
    }
}

