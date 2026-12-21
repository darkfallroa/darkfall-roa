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

public class lul {
    public static final int bias = 0;
    public static final int biat = 1;
    public static final String[] biau = new String[]{"MESHOBJECT", "ANIMATEDOBJECT"};
    private final String biav = "ElevatorData";
    private final String biaw = "Points";
    private final String biax = "Point";
    private final String biay = "Position";
    private final String biaz = "Rotation";
    private final String biba = "Looping";
    private final String bibb = "MaxSpeed";
    private final String bibc = "Acceleration";
    private final String bibd = "PauseTime";

    public String aaq(lqo lqo2) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        assert (string != null);
        return this.big(string);
    }

    public String big(String string) {
        String string2 = "ShaderDefault.xml";
        if (!lqq.bey(string)) {
            return string2;
        }
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        string2 = this.aaj(document);
        return string2;
    }

    public String aaj(Document document) {
        String string = "ShaderDefault.xml";
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node != null) {
            node = lrq.aaa("RenderInformation", node);
            node = lrq.aaa("Shaders", node);
            Node node2 = lrq.aaa("ActiveVersion", node);
            String string2 = lrq.aay(node2);
            node = lrq.aaa(string2, node);
            boolean bl = lrq.abf(node = lrq.aaa("GlobalShader", node));
            if (bl) {
                string = lrq.aay(node);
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
    public String aar(lqo lqo2) {
        Object object = this.aaq(lqo2);
        assert (object != null);
        object = "xml/shader/" + (String)object;
        String string = null;
        if (!lqo2.exists()) return string;
        Document document = null;
        try {
            document = lrq.bfw((String)object);
            string = this.aak(document);
            if (string != null) return string;
        }
        catch (acn acn2) {
            return null;
        }
        return string;
    }

    public String aak(Document document) {
        String string = null;
        Node node = lrq.aaa("SFShader", (Node)document);
        if (node != null) {
            node = lrq.aaa("Shader", node);
            node = lrq.aaa("RenderEffect", node);
            string = lrq.aay(node);
        }
        return string;
    }

    public String aas(lqo lqo2) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        assert (string != null);
        return this.bih(string);
    }

    public String bih(String string) {
        if (!lqq.bey(string)) {
            return null;
        }
        String string2 = null;
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        string2 = this.aal(document);
        if (string2 == null) {
            // empty if block
        }
        return string2;
    }

    public String aal(Document document) {
        String string = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node != null) {
            node = lrq.aaa("RenderInformation", node);
            node = lrq.aaa("FileName", node);
            Node node2 = lrq.aaa("ActiveVersion", node);
            String string2 = lrq.aay(node2);
            node = lrq.aaa(string2, node);
            string = lrq.aay(node);
        }
        return string;
    }

    public String aam(Document document) {
        String string = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return null;
        }
        node = lrq.aaa("RenderInformation", node);
        if ((node = lrq.aaa("DynamicHitConfigFile", node)) == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string == null) {
            return null;
        }
        return string;
    }

    public List aan(Document document) {
        String[] stringArray = null;
        String[] stringArray2 = null;
        ArrayList arrayList = ner.rzj();
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node != null) {
            Object object;
            int n;
            node = lrq.aaa("RenderInformation", node);
            node = lrq.aaa("FileName", node);
            Node node2 = lrq.aaa("ActiveVersion", node);
            String string = lrq.aay(node2);
            Node node3 = lrq.aaa(string, node);
            stringArray = this.aep(lrq.aaa("Meshes", node3));
            stringArray2 = this.aep(lrq.aaa("Animations", node3));
            for (n = 0; n < stringArray2.length; ++n) {
                object = stringArray2[n];
                object = "sfa/" + (String)object;
                arrayList.add(object);
            }
            for (n = 0; n < stringArray.length; ++n) {
                object = stringArray[n];
                object = "sfa/" + (String)object;
                arrayList.add(object);
            }
        }
        return arrayList;
    }

    private String[] aep(Node node) {
        Node node2 = null;
        Node node3 = lrq.aaa("NumberOfSets", node);
        int n = lrq.abd(node3);
        String string = null;
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            string = "Set" + Integer.toString(i);
            node2 = lrq.aaa(string, node);
            stringArray[i] = lrq.aay(node2);
        }
        return stringArray;
    }

    public String[] aat(lqo lqo2) {
        String[] stringArray = null;
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return null;
            }
            stringArray = this.aao(document);
        }
        return stringArray;
    }

    public String[] aao(Document document) {
        String[] stringArray = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node != null) {
            node = lrq.aaa("RenderInformation", node);
            node = lrq.aaa("Shaders", node);
            Node node2 = lrq.aaa("NumberOfSubsets", node);
            int n = lrq.abd(node2);
            Node node3 = lrq.aaa("DefaultTextures", node);
            String string = null;
            String string2 = null;
            stringArray = new String[n];
            for (int i = 0; i < n; ++i) {
                string2 = "Subset" + Integer.toString(i);
                string = "Texture" + Integer.toString(0);
                node = lrq.aaa(string2, node3);
                node = lrq.aaa(string, node);
                stringArray[i] = lrq.aay(node);
            }
        }
        return stringArray;
    }

    public List aau(lqo lqo2) {
        List list = ner.rzj();
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return null;
            }
            list = this.aap(document);
        }
        return list;
    }

    public List aap(Document document) {
        ArrayList arrayList = ner.rzj();
        String string = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        Node node2 = null;
        if (node == null) {
            return arrayList;
        }
        node = lrq.aaa("CollisionInformation", node);
        Node node3 = lrq.aaa("StaticScheme", node = lrq.aaa("CollisionModelInformation", node));
        node2 = lrq.aaa("FileName", node3);
        if (node2 == null) {
            return arrayList;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        if ((string = (namedNodeMap = (node2 = lrq.aaa("FileName", node3 = lrq.aaa("DynamicScheme", node))).getAttributes()).getNamedItem("Value").getNodeValue()) != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        if ((string = (namedNodeMap = (node2 = lrq.aaa("FileName", node3 = lrq.aaa("AnimatedInfluenceScheme", node))).getAttributes()).getNamedItem("Value").getNodeValue()) != null) {
            arrayList.add(string);
            arrayList.add("partial/" + string);
        }
        return arrayList;
    }

    public String aav(lqo lqo2) {
        Object var2_2 = null;
        if (!lqo2.exists()) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return null;
        }
        return this.aaq(document);
    }

    public String aaq(Document document) {
        String string = null;
        Node node = lrq.aaa("SFObject", (Node)document);
        Node node2 = null;
        if (node == null) {
            return string;
        }
        node = lrq.aaa("CollisionInformation", node);
        Node node3 = lrq.aaa("StaticScheme", node = lrq.aaa("CollisionModelInformation", node));
        node2 = lrq.aaa("FileName", node3);
        if (node2 == null) {
            return string;
        }
        NamedNodeMap namedNodeMap = node2.getAttributes();
        string = namedNodeMap.getNamedItem("Value").getNodeValue();
        if (string == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "getCollisionFileForStaticScheme() : Static scheme collisionfilename is null.");
        }
        return string;
    }

    public void aab(lqo lqo2, int n) {
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return;
            }
            Node node = lrq.aaa("SFObject", (Node)document);
            if (node != null) {
                node = lrq.aaa("RenderInformation", node);
                String string = lrq.aay(node = lrq.aaa("ObjectType", node));
                if (string != null && !string.equals(biau[n])) {
                    node = this.aas(node);
                    node.setNodeValue(biau[n]);
                    lrr.aaa(document, lqo2);
                }
            }
        }
    }

    public dux bii(String string) {
        dux dux2 = null;
        if (!lqq.bfi(string)) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return null;
        }
        Node node = lrq.aaa("SFObject", (Node)document);
        Node node2 = null;
        boolean bl = false;
        if (node == null) {
            return null;
        }
        if ((node = lrq.aaa("Tint", node)) == null) {
            return null;
        }
        dux2 = new dux();
        SFColorRGBA sFColorRGBA = null;
        float f = 0.0f;
        node2 = lrq.aaa("TintColor", node);
        if (node2 != null) {
            sFColorRGBA = lrq.abl(node2);
            if (sFColorRGBA != null) {
                dux2.aak(sFColorRGBA);
            }
            bl = true;
        }
        if ((node2 = lrq.aaa("TintPower", node)) != null) {
            f = lrq.aba(node2);
            dux2.abu(f);
            bl = true;
        }
        if (!bl) {
            dux2 = null;
        }
        return dux2;
    }

    public Node aas(Node node) {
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

    public boolean aae(lqo lqo2, String string) {
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return false;
            }
            Node node = lrq.aaa("SFObject", (Node)document);
            if (node != null) {
                node = lrq.aaa("RenderInformation", node);
                node = lrq.aaa("FileName", node);
                Node node2 = lrq.aaa("ActiveVersion", node);
                String string2 = lrq.aay(node2);
                if ((node = lrq.aaa(string2, node)) == null) {
                    return false;
                }
                if ((node = this.aas(node)) == null) {
                    return false;
                }
                node.setNodeValue(string);
                lrr.aaa(document, lqo2);
            }
        }
        return true;
    }

    public void aab(lqo lqo2, boolean bl) {
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return;
            }
            Node node = lrq.aaa("SFObject", (Node)document);
            if (node != null) {
                node = lrq.aaa("RenderInformation", node);
                if ((node = lrq.aaa("Extras", node)) == null) {
                    return;
                }
                node = lrq.aaa("Veg", node);
                Node node2 = lqq.aat(node);
                node2.setNodeValue(Boolean.toString(bl));
                lrr.aaa(document, lqo2);
            }
        }
    }

    public void aaw(lqo lqo2) {
        if (lqo2.exists()) {
            Document document = null;
            try {
                document = lrq.aan(lqo2);
            }
            catch (acn acn2) {
                return;
            }
            Node node = lrq.aaa("SFObject", (Node)document);
            if (node != null) {
                lrs lrs2 = new lrs();
                Node node2 = lrq.aaa("Extras", node = lrq.aaa("RenderInformation", node));
                if (node2 != null) {
                    return;
                }
                node2 = document.createElement("Extras");
                node2.appendChild(lrs2.aaa(document, true, "Veg"));
                node2.appendChild(lrs2.aaa(document, true, "DetailTextures"));
                node.appendChild(node2);
                lrr.aaa(document, lqo2);
            }
        }
    }

    public float aax(lqo lqo2) {
        if (!lqo2.exists()) {
            return 0.0f;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return 0.0f;
        }
        float f = 0.0f;
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return 0.0f;
        }
        node = lrq.aaa("RenderInformation", node);
        node = lrq.aaa("VisibilityInformation", node);
        node = lrq.aaa("BoundingInformation", node);
        node = lrq.aaa("BoundingSphere", node);
        Node node2 = lrq.aaa("Radius", node);
        f = lrq.aba(node2);
        return f;
    }

    public String aay(lqo lqo2) {
        String string = null;
        if (!lqo2.exists()) {
            return null;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return null;
        }
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return null;
        }
        if ((node = lrq.aaa("GameInfo", node)) == null) {
            return null;
        }
        if ((node = lrq.aaa("ResourceType", node)) == null) {
            return null;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        string = node.getNodeValue();
        return string;
    }

    public void aaf(lqo lqo2, String string) {
        if (!lqo2.exists()) {
            return;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return;
        }
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return;
        }
        if ((node = lrq.aaa("GameInfo", node)) == null) {
            return;
        }
        if ((node = lrq.aaa("ResourceType", node)) == null) {
            return;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        node.setNodeValue(string);
        lrr.aaa(document, lqo2);
    }

    public void aaa(lqo lqo2, lqo lqo3, dwm dwm2) {
        if (!lqo2.exists()) {
            return;
        }
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return;
        }
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return;
        }
        if ((node = lrq.aaa("PhysicsInformation", node)) == null) {
            return;
        }
        Node node2 = lrq.aaa("ElevatorData", node);
        if (node2 != null) {
            node.removeChild(node2);
        }
        lrs lrs2 = new lrs();
        node2 = document.createElement("ElevatorData");
        node.appendChild(node2);
        Object object = dwm2.aaam;
        List list = dwm2.aaan;
        assert (object.size() == list.size());
        Element element = document.createElement("Points");
        node2.appendChild(element);
        for (int i = 0; i < object.size(); ++i) {
            SFVector3 sFVector3 = (SFVector3)object.get(i);
            SFVector3 sFVector32 = (SFVector3)list.get(i);
            Element element2 = document.createElement("Point");
            element2.setAttribute("Index", Integer.toString(i));
            element.appendChild(element2);
            Element element3 = lrs2.aaa(document, sFVector3, "Position");
            element2.appendChild(element3);
            Element element4 = lrs2.aaa(document, sFVector32, "Rotation");
            element2.appendChild(element4);
        }
        object = document.createElement("Looping");
        object.setAttribute("Value", Boolean.toString(dwm2.Looping));
        node2.appendChild((Node)object);
        object = document.createElement("MaxSpeed");
        object.setAttribute("Value", Float.toString(dwm2.puj));
        node2.appendChild((Node)object);
        object = document.createElement("Acceleration");
        object.setAttribute("Value", Float.toString(dwm2.Acceleration));
        node2.appendChild((Node)object);
        object = document.createElement("PauseTime");
        object.setAttribute("Value", Float.toString(dwm2.aaao));
        node2.appendChild((Node)object);
        lrr.aaa(document, lqo3);
    }

    public dwm bij(String string) {
        dwm dwm2 = new dwm();
        if (!lqq.bey(string)) {
            return dwm2;
        }
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return dwm2;
        }
        Node node = lrq.aaa("SFObject", (Node)document);
        if (node == null) {
            return dwm2;
        }
        if ((node = lrq.aaa("PhysicsInformation", node)) == null) {
            return dwm2;
        }
        Node node2 = lrq.aaa("ElevatorData", node);
        if (node2 == null) {
            return dwm2;
        }
        node = lrq.aaa("Looping", node2);
        if (node == null) {
            return dwm2;
        }
        NamedNodeMap namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string2 = node.getNodeValue();
        dwm2.Looping = Boolean.parseBoolean(string2);
        node = lrq.aaa("MaxSpeed", node2);
        if (node == null) {
            return dwm2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string3 = node.getNodeValue();
        dwm2.puj = Float.parseFloat(string3);
        node = lrq.aaa("Acceleration", node2);
        if (node == null) {
            return dwm2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string4 = node.getNodeValue();
        dwm2.Acceleration = Float.parseFloat(string4);
        node = lrq.aaa("PauseTime", node2);
        if (node == null) {
            return dwm2;
        }
        namedNodeMap = node.getAttributes();
        node = namedNodeMap.getNamedItem("Value");
        String string5 = node.getNodeValue();
        dwm2.aaao = Float.parseFloat(string5);
        node = lrq.aaa("Points", node2);
        if (node == null) {
            return dwm2;
        }
        List list = lrq.aac("Point", node);
        SFVector3[] sFVector3Array = new SFVector3[list.size()];
        SFVector3[] sFVector3Array2 = new SFVector3[list.size()];
        for (Node node3 : list) {
            namedNodeMap = node3.getAttributes();
            node = namedNodeMap.getNamedItem("Index");
            int n = Integer.parseInt(node.getNodeValue());
            node = lrq.aaa("Position", node3);
            sFVector3Array[n] = lrq.abh(node);
            node = lrq.aaa("Rotation", node3);
            sFVector3Array2[n] = lrq.abh(node);
        }
        dwm2.aaam = new ArrayList<SFVector3>(Arrays.asList(sFVector3Array));
        dwm2.aaan = new ArrayList<SFVector3>(Arrays.asList(sFVector3Array2));
        return dwm2;
    }
}

