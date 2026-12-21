// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;

public class dxo {
    private static final Map eJH = kvs.cgz();
    private static final String eJI = "spawnlinkedgroups.xml";

    public static void axp() {
        Object object;
        Object object2;
        Object object322;
        HashSet hashSet = new HashSet();
        hashSet.addAll(dxo.axq());
        File file = new File(hip.igT + "xml-files/object/spawnpoint/");
        String[] stringArray = file.list(new jka());
        HashSet<String> hashSet2 = new HashSet<String>(Arrays.asList(stringArray));
        HashSet<Object> hashSet3 = new HashSet<Object>();
        for (Object object322 : hashSet) {
            object2 = ((qk)object322).mi().iterator();
            while (object2.hasNext()) {
                object = (String)object2.next();
                if (hashSet2.contains(object)) continue;
                object2.remove();
            }
            if (((qk)object322).mi().size() <= 1) continue;
            hashSet3.add(object322);
        }
        Object object4 = null;
        object322 = DocumentBuilderFactory.newInstance();
        object2 = ((DocumentBuilderFactory)object322).newDocumentBuilder();
        object = ((DocumentBuilder)object2).getDOMImplementation();
        Element element = null;
        object4 = object.createDocument(null, "SpawnLinkedGroups", null);
        Element element2 = object4.getDocumentElement();
        for (qk qk2 : hashSet3) {
            element = object4.createElementNS(null, "LinkedGroup");
            element.setAttributeNS(null, "Value", qk2.mj().toString());
            for (String string : qk2.mi()) {
                Element element3 = object4.createElementNS(null, "SFString");
                element3.setAttributeNS(null, "Value", string);
                element.appendChild(element3);
            }
            element2.appendChild(element);
        }
        gbw.b((Document)object4, new jtz(hip.igT + "xml-files/object/spawnpoint/" + "links" + "/" + eJI));
    }

    public static qk hF(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(".xml");
        return (qk)eJH.get(stringBuilder.toString());
    }

    public static Collection axq() {
        return eJH.values();
    }

    static {
        Document document = jqv.pL("xml-files/object/spawnpoint/links/spawnlinkedgroups.xml");
        assert (document != null);
        Node node = jqv.f("SpawnLinkedGroups", document);
        NodeList nodeList = node.getChildNodes();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node2 = nodeList.item(i2);
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if (namedNodeMap == null || namedNodeMap.getLength() == 0) continue;
            Node node3 = namedNodeMap.getNamedItem("Value");
            SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType = null;
            if (node3 != null) {
                sFAILinkedSpawnpointsGroup$LinkType = SFAILinkedSpawnpointsGroup$LinkType.getType(node3.getNodeValue());
            }
            NodeList nodeList2 = node2.getChildNodes();
            ArrayList arrayList = kvs.cgy();
            for (int i3 = 0; i3 < nodeList2.getLength(); ++i3) {
                node2 = nodeList2.item(i3);
                namedNodeMap = node2.getAttributes();
                if (namedNodeMap == null || namedNodeMap.getLength() == 0 || (node3 = namedNodeMap.getNamedItem("Value")) == null) continue;
                arrayList.add(node3.getNodeValue());
            }
            if (arrayList.isEmpty()) continue;
            qk qk2 = new qk(arrayList, sFAILinkedSpawnpointsGroup$LinkType);
            for (String string : arrayList) {
                if (eJH.containsKey(string)) {
                    assert (false);
                    continue;
                }
                eJH.put(string, qk2);
            }
        }
    }
}

