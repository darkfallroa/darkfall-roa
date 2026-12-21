// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterActionType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterMatchType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class kxb {
    public static void cia() {
        hbw hbw2 = hsj.ixU;
        String string = "xml-files/client/chat/chatfilters.xml";
        Document document = jqv.pK(string);
        NodeList nodeList = document.getElementsByTagName("Filter");
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node = nodeList.item(i2);
            hle hle2 = kxb.eM(node);
            hbw2.a(hle2);
        }
    }

    private static String getAttribute(Node node, String string) {
        if (node == null) {
            throw new kfc("Can't get attribute " + string + " from null node");
        }
        Node node2 = node.getAttributes().getNamedItem(string);
        if (node2 == null) {
            throw new kfc("Attribute " + string + " not found");
        }
        return node2.getNodeValue();
    }

    private static hle eM(Node node) {
        hle hle2 = new hle(hsj.ixU, kxb.getAttribute(node, "TableName"));
        NodeList nodeList = node.getChildNodes();
        TreeMap treeMap = kvs.cgJ();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Object object = nodeList.item(i2);
            if (!object.getNodeName().equals("Rule")) continue;
            xa xa2 = kxb.eN((Node)object);
            int n2 = Integer.parseInt(kxb.getAttribute((Node)object, "Index"));
            treeMap.put(n2, xa2);
        }
        for (Object object : treeMap.values()) {
            hle2.a((xa)object);
        }
        return hle2;
    }

    private static xa eN(Node node) {
        SFChatFilterRuleOption sFChatFilterRuleOption = SFChatFilterRuleOption.valueOf(kxb.getAttribute(node, "Option"));
        xa xa2 = new xa(sFChatFilterRuleOption);
        NodeList nodeList = node.getChildNodes();
        TreeMap treeMap = kvs.cgJ();
        TreeMap treeMap2 = kvs.cgJ();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            int n2;
            Object object;
            Object object2 = nodeList.item(i2);
            if (object2.getNodeName().equals("Match")) {
                object = kxb.eP((Node)object2);
                n2 = Integer.parseInt(kxb.getAttribute((Node)object2, "Index"));
                treeMap2.put(n2, object);
                continue;
            }
            if (!object2.getNodeName().equals("Action")) continue;
            object = kxb.eO((Node)object2);
            n2 = Integer.parseInt(kxb.getAttribute((Node)object2, "Index"));
            treeMap.put(n2, object);
        }
        for (Object object2 : treeMap.values()) {
            xa2.oX().a((adh)object2);
        }
        for (Object object2 : treeMap2.values()) {
            xa2.oW().a((dgx)object2);
        }
        return xa2;
    }

    private static adh eO(Node node) {
        SFChatFilterActionType sFChatFilterActionType = SFChatFilterActionType.valueOf(kxb.getAttribute(node, "Type"));
        String string = kxb.getAttribute(node, "Variable");
        SFChatFilterPropertyID sFChatFilterPropertyID = string.isEmpty() ? null : SFChatFilterPropertyID.valueOf(string);
        String string2 = kxb.getAttribute(node, "Value");
        if (sFChatFilterActionType == null) {
            throw new kfc("Invalid Type in Rule Action node");
        }
        return new adh(hsj.ixU, sFChatFilterActionType, sFChatFilterPropertyID, string2);
    }

    private static dgx eP(Node node) {
        SFChatFilterMatchType sFChatFilterMatchType = SFChatFilterMatchType.valueOf(kxb.getAttribute(node, "Type"));
        boolean bl2 = Boolean.parseBoolean(kxb.getAttribute(node, "Inverted"));
        boolean bl3 = Boolean.parseBoolean(kxb.getAttribute(node, "CheckAllInSet"));
        String string = kxb.getAttribute(node, "Value");
        SFChatFilterPropertyID sFChatFilterPropertyID = SFChatFilterPropertyID.valueOf(kxb.getAttribute(node, "Variable"));
        return new dgx(sFChatFilterMatchType, bl2, sFChatFilterPropertyID, string, bl3);
    }
}

