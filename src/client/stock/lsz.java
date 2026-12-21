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
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.util.SFDarkfallConfig;

public class lsz {
    private static final Map bhtk = ner.rzk();
    private static final String bhtl = "spawnlinkedgroups.xml";

    public static void qns() {
        Object object;
        Object object2;
        Object object322;
        HashSet hashSet = new HashSet();
        hashSet.addAll(lsz.qnt());
        File file = new File(SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/");
        String[] stringArray = file.list(new lta());
        HashSet<String> hashSet2 = new HashSet<String>(Arrays.asList(stringArray));
        HashSet<Object> hashSet3 = new HashSet<Object>();
        for (Object object322 : hashSet) {
            object2 = ((SFAILinkedSpawnpointsGroup)object322).dhn().iterator();
            while (object2.hasNext()) {
                object = (String)object2.next();
                if (hashSet2.contains(object)) continue;
                object2.remove();
            }
            if (((SFAILinkedSpawnpointsGroup)object322).dhn().size() <= 1) continue;
            hashSet3.add(object322);
        }
        Object object4 = null;
        object322 = DocumentBuilderFactory.newInstance();
        object2 = ((DocumentBuilderFactory)object322).newDocumentBuilder();
        object = ((DocumentBuilder)object2).getDOMImplementation();
        Element element = null;
        object4 = object.createDocument(null, "SpawnLinkedGroups", null);
        Element element2 = object4.getDocumentElement();
        for (SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup : hashSet3) {
            element = object4.createElementNS(null, "LinkedGroup");
            element.setAttributeNS(null, "Value", sFAILinkedSpawnpointsGroup.dho().toString());
            for (String string : sFAILinkedSpawnpointsGroup.dhn()) {
                Element element3 = object4.createElementNS(null, "SFString");
                element3.setAttributeNS(null, "Value", string);
                element.appendChild(element3);
            }
            element2.appendChild(element);
        }
        lrr.aaa((Document)object4, new lqo(SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/links/spawnlinkedgroups.xml"));
    }

    public static SFAILinkedSpawnpointsGroup bhc(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(".xml");
        return (SFAILinkedSpawnpointsGroup)bhtk.get(stringBuilder.toString());
    }

    public static Collection qnt() {
        return bhtk.values();
    }

    static {
        Document document = lrq.bfx("xml-files/object/spawnpoint/links/spawnlinkedgroups.xml");
        assert (document != null);
        Node node = lrq.aaa("SpawnLinkedGroups", (Node)document);
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            NamedNodeMap namedNodeMap = node2.getAttributes();
            if (namedNodeMap == null || namedNodeMap.getLength() == 0) continue;
            Node node3 = namedNodeMap.getNamedItem("Value");
            SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType = null;
            if (node3 != null) {
                sFAILinkedSpawnpointsGroup$LinkType = SFAILinkedSpawnpointsGroup$LinkType.getType(node3.getNodeValue());
            }
            NodeList nodeList2 = node2.getChildNodes();
            ArrayList arrayList = ner.rzj();
            for (int j = 0; j < nodeList2.getLength(); ++j) {
                node2 = nodeList2.item(j);
                namedNodeMap = node2.getAttributes();
                if (namedNodeMap == null || namedNodeMap.getLength() == 0 || (node3 = namedNodeMap.getNamedItem("Value")) == null) continue;
                arrayList.add(node3.getNodeValue());
            }
            if (arrayList.isEmpty()) continue;
            SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup = new SFAILinkedSpawnpointsGroup(arrayList, sFAILinkedSpawnpointsGroup$LinkType);
            for (String string : arrayList) {
                if (bhtk.containsKey(string)) {
                    assert (false);
                    continue;
                }
                bhtk.put(string, sFAILinkedSpawnpointsGroup);
            }
        }
    }
}

