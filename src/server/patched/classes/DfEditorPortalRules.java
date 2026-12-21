// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFVector3;

final class DfEditorPortalRules {
    private static final Pattern OPTIONS = Pattern.compile("worldbuilder-trigger (use|walk) (default|[0-9]{1,2})");
    private static Map<String, Rule> rules;

    static Map<String, Rule> all() {
        if (rules != null) {
            return rules;
        }
        LinkedHashMap<String, Rule> linkedHashMap = new LinkedHashMap<String, Rule>();
        try {
            if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
                File file = new File("dfdata/xml-files/zones/dynamic_objects_portals.xml");
                DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
                documentBuilderFactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
                documentBuilderFactory.setExpandEntityReferences(false);
                NodeList nodeList = documentBuilderFactory.newDocumentBuilder().parse(file).getElementsByTagName("SFLevelObjectPortal");
                block2: for (int i = 0; i < nodeList.getLength(); ++i) {
                    Element element = (Element)nodeList.item(i);
                    for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
                        int n;
                        Matcher matcher;
                        if (node.getNodeType() != 8 || !(matcher = OPTIONS.matcher(node.getNodeValue().trim())).matches()) continue;
                        boolean bl = matcher.group(1).equals("walk");
                        int n2 = n = matcher.group(2).equals("default") ? -1 : Integer.parseInt(matcher.group(2));
                        if (n > 60) continue block2;
                        Element element2 = DfEditorPortalRules.find(DfEditorPortalRules.find(element, "NeedsKey"), "SFBool");
                        Element element3 = DfEditorPortalRules.find(DfEditorPortalRules.find(element, "KeyResource"), "SFString");
                        if (bl && (element2 != null && Boolean.parseBoolean(element2.getAttribute("Value").trim()) || element3 != null && !element3.getAttribute("Value").trim().isEmpty())) continue block2;
                        String string = DfEditorPortalRules.find(DfEditorPortalRules.find(element, "DisplayName"), "SFString").getAttribute("Value");
                        SFVector3 sFVector3 = DfEditorPortalRules.vec(DfEditorPortalRules.find(DfEditorPortalRules.find(element, "Position"), "SFVector3"));
                        Element element4 = DfEditorPortalRules.find(element, "Targets");
                        NodeList nodeList2 = element4.getElementsByTagName("SFVector3");
                        if (nodeList2.getLength() == 0) continue block2;
                        SFVector3[] sFVector3Array = new SFVector3[nodeList2.getLength()];
                        for (int j = 0; j < nodeList2.getLength(); ++j) {
                            sFVector3Array[j] = DfEditorPortalRules.vec((Element)nodeList2.item(j));
                        }
                        linkedHashMap.put("editor-xml-" + i, new Rule(string, sFVector3, sFVector3Array, bl, n));
                        continue block2;
                    }
                }
            }
            HostBridge.hostLog("world-edit: loaded " + linkedHashMap.size() + " portal trigger rules");
        }
        catch (Exception exception) {
            linkedHashMap.clear();
            HostBridge.hostLog("world-edit: portal trigger rules failed: " + exception);
        }
        rules = linkedHashMap;
        return rules;
    }

    static Rule forPortal(Object object) {
        if (!(object instanceof dqt)) {
            return null;
        }
        dqt dqt2 = (dqt)object;
        if (dqt2.bu() == null) {
            return null;
        }
        SFVector3 sFVector3 = dqt2.bu().getPosition();
        for (Rule rule : DfEditorPortalRules.all().values()) {
            if (!rule.name.equals(dqt2.bMQ()) || !(SFVector3.distanceSquared((SFVector3)sFVector3, (SFVector3)rule.gate) < 0.04f)) continue;
            return rule;
        }
        return null;
    }

    private static Element find(Element element, String string) {
        if (element != null) {
            for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
                if (node.getNodeType() != 1 || !node.getNodeName().equals(string)) continue;
                return (Element)node;
            }
        }
        return null;
    }

    private static SFVector3 vec(Element element) {
        return new SFVector3(Float.parseFloat(element.getAttribute("X")), Float.parseFloat(element.getAttribute("Y")), Float.parseFloat(element.getAttribute("Z")));
    }

    private DfEditorPortalRules() {
    }

    static final class Rule {
        final String name;
        final SFVector3 gate;
        final SFVector3[] targets;
        final boolean walk;
        final int seconds;

        Rule(String string, SFVector3 sFVector3, SFVector3[] sFVector3Array, boolean bl, int n) {
            this.name = string;
            this.gate = sFVector3;
            this.targets = sFVector3Array;
            this.walk = bl;
            this.seconds = n;
        }
    }
}

