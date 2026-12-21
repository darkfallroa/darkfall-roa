// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeAction$Types;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeCondition;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeCondition$Types;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition$Shapes;
import spenefett.util.SFVector3;

public class rrx {
    public static final String cqls = "SFTriggerVolumeParser";
    private static final nmk cqlt = new nmk(0, 1);
    public static final String cqlu = "TriggerVolume";
    public static final String cqlv = "Condition";
    public static final String cqlw = "Action";
    public static final String cqlx = "Beacon";
    public static final String cqly = "Name";
    public static final String cqlz = "Shape";
    public static final String cqma = "X";
    public static final String cqmb = "Y";
    public static final String cqmc = "Z";
    public static final String cqmd = "Radius";
    public static final String cqme = "HalfWidth";
    public static final String cqmf = "HalfHeight";
    public static final String cqmg = "HalfDepth";
    public static final String cqmh = "RotationX";
    public static final String cqmi = "RotationY";
    public static final String cqmj = "RotationZ";
    public static final String cqmk = "Cooldown";
    public static final String cqml = "Enabled";
    public static final String cqmm = "Type";

    private rrx() {
    }

    public static List xqs() {
        Document document;
        ArrayList arrayList = ner.rzj();
        String string = "xml-files/server/triggervolume/triggervolumes.xml";
        try {
            document = lrq.bfw("xml-files/server/triggervolume/triggervolumes.xml");
            lrq.aaa(document, cqlt);
        }
        catch (acf acf2) {
            nhv.aav(3, cqls, "parseTriggerVolumes() No trigger volumes loaded from xml-files/server/triggervolume/triggervolumes.xml");
            return arrayList;
        }
        NodeList nodeList = document.getElementsByTagName(cqlu);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            SFTriggerVolumeDefinition sFTriggerVolumeDefinition = rrx.ana(node);
            if (sFTriggerVolumeDefinition == null) continue;
            if (!sFTriggerVolumeDefinition.xqo()) {
                nhv.aav(5, cqls, "parseTriggerVolumes() Skipping unusable volume: " + String.valueOf(sFTriggerVolumeDefinition));
                continue;
            }
            arrayList.add(sFTriggerVolumeDefinition);
            nhv.aav(3, cqls, "parseTriggerVolumes() Loaded " + String.valueOf(sFTriggerVolumeDefinition));
        }
        return arrayList;
    }

    public static SFTriggerVolumeDefinition ana(Node node) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return null;
        }
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = new SFTriggerVolumeDefinition();
        sFTriggerVolumeDefinition.Name = rrx.aaa(namedNodeMap, cqly, "");
        sFTriggerVolumeDefinition.cqlc = SFTriggerVolumeDefinition$Shapes.fromString(rrx.aaa(namedNodeMap, cqlz, "SPHERE"));
        if (sFTriggerVolumeDefinition.cqlc == null) {
            nhv.aav(5, cqls, "parseVolume() Unknown Shape on volume " + sFTriggerVolumeDefinition.Name);
            return null;
        }
        sFTriggerVolumeDefinition.Position = new SFVector3(rrx.aab(namedNodeMap, cqma, 0.0f), rrx.aab(namedNodeMap, cqmb, 0.0f), rrx.aab(namedNodeMap, cqmc, 0.0f));
        sFTriggerVolumeDefinition.Radius = rrx.aab(namedNodeMap, cqmd, 0.0f);
        sFTriggerVolumeDefinition.cqfx = rrx.aab(namedNodeMap, cqme, 0.0f);
        sFTriggerVolumeDefinition.cqld = rrx.aab(namedNodeMap, cqmf, 0.0f);
        sFTriggerVolumeDefinition.cqle = rrx.aab(namedNodeMap, cqmg, 0.0f);
        sFTriggerVolumeDefinition.Rotation = new SFVector3((float)Math.toRadians(rrx.aab(namedNodeMap, cqmh, 0.0f)), (float)Math.toRadians(rrx.aab(namedNodeMap, cqmi, 0.0f)), (float)Math.toRadians(rrx.aab(namedNodeMap, cqmj, 0.0f)));
        sFTriggerVolumeDefinition.cqlf = rrx.aab(namedNodeMap, cqmk, 0.0f);
        sFTriggerVolumeDefinition.Enabled = rrx.aaa(namedNodeMap, cqml, true);
        if (!(node instanceof Element)) {
            return sFTriggerVolumeDefinition;
        }
        Element element = (Element)node;
        NodeList nodeList = element.getElementsByTagName(cqlv);
        for (int i = 0; i < nodeList.getLength(); ++i) {
            SFTriggerVolumeCondition sFTriggerVolumeCondition = rrx.aap(nodeList.item(i), sFTriggerVolumeDefinition.Name);
            if (sFTriggerVolumeCondition == null) continue;
            sFTriggerVolumeDefinition.cqlj.add(sFTriggerVolumeCondition);
        }
        NodeList nodeList2 = element.getElementsByTagName(cqlw);
        for (int i = 0; i < nodeList2.getLength(); ++i) {
            SFTriggerVolumeAction sFTriggerVolumeAction = rrx.aaq(nodeList2.item(i), sFTriggerVolumeDefinition.Name);
            if (sFTriggerVolumeAction == null) continue;
            sFTriggerVolumeDefinition.cqlk.add(sFTriggerVolumeAction);
        }
        NodeList nodeList3 = element.getElementsByTagName(cqlx);
        if (nodeList3.getLength() > 0) {
            rrx.aaa(nodeList3.item(0), sFTriggerVolumeDefinition);
        }
        if (nodeList3.getLength() > 1) {
            nhv.aav(5, cqls, "parseVolume() Volume " + sFTriggerVolumeDefinition.Name + " has more than one Beacon; only the first is used");
        }
        for (int i = 0; i < sFTriggerVolumeDefinition.cqlk.size(); ++i) {
            if (((SFTriggerVolumeAction)sFTriggerVolumeDefinition.cqlk.get((int)i)).cqkn != SFTriggerVolumeAction$Types.DISSIPATE_BEACON || sFTriggerVolumeDefinition.cqlg != null) continue;
            nhv.aav(5, cqls, "parseVolume() Volume " + sFTriggerVolumeDefinition.Name + " has a DISSIPATE_BEACON action but no Beacon");
        }
        return sFTriggerVolumeDefinition;
    }

    private static void aaa(Node node, SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return;
        }
        sFTriggerVolumeDefinition.cqlg = rrx.aaa(namedNodeMap, cqly, null);
        if (sFTriggerVolumeDefinition.cqlg == null) {
            nhv.aav(5, cqls, "parseBeacon() The Beacon on volume " + sFTriggerVolumeDefinition.Name + " names no effect");
            return;
        }
        sFTriggerVolumeDefinition.cqlh = rrx.aaa(namedNodeMap, "DissipateName", null);
        sFTriggerVolumeDefinition.cqli = new SFVector3(rrx.aab(namedNodeMap, cqma, sFTriggerVolumeDefinition.Position.x), rrx.aab(namedNodeMap, cqmb, sFTriggerVolumeDefinition.Position.y), rrx.aab(namedNodeMap, cqmc, sFTriggerVolumeDefinition.Position.z));
    }

    private static SFTriggerVolumeCondition aap(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return null;
        }
        SFTriggerVolumeCondition$Types sFTriggerVolumeCondition$Types = SFTriggerVolumeCondition$Types.fromString(rrx.aaa(namedNodeMap, cqmm, null));
        if (sFTriggerVolumeCondition$Types == null) {
            nhv.aav(5, cqls, "parseCondition() Unknown condition Type on volume " + string);
            return null;
        }
        SFTriggerVolumeCondition sFTriggerVolumeCondition = new SFTriggerVolumeCondition(sFTriggerVolumeCondition$Types);
        sFTriggerVolumeCondition.ajkl = rrx.aab(namedNodeMap, "QuestID", -1);
        sFTriggerVolumeCondition.cqla = rrx.aab(namedNodeMap, "SubQuestIndex", -1);
        sFTriggerVolumeCondition.ResourceName = rrx.aaa(namedNodeMap, "ResourceName", null);
        sFTriggerVolumeCondition.Amount = rrx.aab(namedNodeMap, "Amount", 1);
        return sFTriggerVolumeCondition;
    }

    private static SFTriggerVolumeAction aaq(Node node, String string) {
        NamedNodeMap namedNodeMap = node.getAttributes();
        if (namedNodeMap == null) {
            return null;
        }
        SFTriggerVolumeAction$Types sFTriggerVolumeAction$Types = SFTriggerVolumeAction$Types.fromString(rrx.aaa(namedNodeMap, cqmm, null));
        if (sFTriggerVolumeAction$Types == null) {
            nhv.aav(5, cqls, "parseAction() Unknown action Type on volume " + string);
            return null;
        }
        SFTriggerVolumeAction sFTriggerVolumeAction = new SFTriggerVolumeAction(sFTriggerVolumeAction$Types);
        sFTriggerVolumeAction.Name = rrx.aaa(namedNodeMap, cqly, null);
        sFTriggerVolumeAction.cqko = rrx.aaa(namedNodeMap, "ClientName", null);
        sFTriggerVolumeAction.ajkl = rrx.aab(namedNodeMap, "QuestID", -1);
        sFTriggerVolumeAction.ResourceName = rrx.aaa(namedNodeMap, "ResourceName", null);
        sFTriggerVolumeAction.kym = rrx.aab(namedNodeMap, "Count", 1);
        sFTriggerVolumeAction.cqkp = rrx.aab(namedNodeMap, "ScatterRadius", 0.0f);
        if (namedNodeMap.getNamedItem("TargetX") != null || namedNodeMap.getNamedItem("TargetZ") != null) {
            sFTriggerVolumeAction.cqkr = new SFVector3(rrx.aab(namedNodeMap, "TargetX", 0.0f), rrx.aab(namedNodeMap, "TargetY", 0.0f), rrx.aab(namedNodeMap, "TargetZ", 0.0f));
        }
        sFTriggerVolumeAction.cqks = rrx.aab(namedNodeMap, "LaunchAngle", 35.0f);
        sFTriggerVolumeAction.cqkt = rrx.aab(namedNodeMap, "WaterCarry", 15.0f);
        sFTriggerVolumeAction.cqku = rrx.aab(namedNodeMap, "ClearanceHeight", 0.0f);
        sFTriggerVolumeAction.cqkv = rrx.aab(namedNodeMap, "ClearanceRun", 0.0f);
        if (namedNodeMap.getNamedItem("OffsetX") != null || namedNodeMap.getNamedItem("OffsetY") != null || namedNodeMap.getNamedItem("OffsetZ") != null) {
            sFTriggerVolumeAction.Offset = new SFVector3(rrx.aab(namedNodeMap, "OffsetX", 0.0f), rrx.aab(namedNodeMap, "OffsetY", 0.0f), rrx.aab(namedNodeMap, "OffsetZ", 0.0f));
        }
        sFTriggerVolumeAction.Duration = Math.max(0.0f, rrx.aab(namedNodeMap, "Duration", 3.0f));
        sFTriggerVolumeAction.cqkw = rrx.aab(namedNodeMap, "KeepQuestID", -1);
        sFTriggerVolumeAction.cqkx = rrx.aab(namedNodeMap, "KeepFromStep", 0);
        sFTriggerVolumeAction.cqkq = Math.max(0.0f, rrx.aab(namedNodeMap, "Delay", 0.0f));
        return sFTriggerVolumeAction;
    }

    private static String aaa(NamedNodeMap namedNodeMap, String string, String string2) {
        Node node = namedNodeMap.getNamedItem(string);
        if (node == null) {
            return string2;
        }
        String string3 = node.getNodeValue();
        if (string3 == null || string3.trim().isEmpty()) {
            return string2;
        }
        return string3.trim();
    }

    private static float aab(NamedNodeMap namedNodeMap, String string, float f) {
        String string2 = rrx.aaa(namedNodeMap, string, null);
        if (string2 == null) {
            return f;
        }
        try {
            return Float.parseFloat(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, cqls, "getFloat() " + string + " is not a number: " + string2);
            return f;
        }
    }

    private static int aab(NamedNodeMap namedNodeMap, String string, int n) {
        String string2 = rrx.aaa(namedNodeMap, string, null);
        if (string2 == null) {
            return n;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, cqls, "getInt() " + string + " is not a number: " + string2);
            return n;
        }
    }

    private static boolean aaa(NamedNodeMap namedNodeMap, String string, boolean bl) {
        String string2 = rrx.aaa(namedNodeMap, string, null);
        if (string2 == null) {
            return bl;
        }
        return Boolean.parseBoolean(string2);
    }
}

