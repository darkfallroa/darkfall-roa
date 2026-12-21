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
import spenefett.util.SFGamelogicInfo;

public class lse {
    public static void qnq() {
        bkw bkw2 = SFGamelogicInfo.btdh;
        String string = "xml-files/client/chat/chatfilters.xml";
        Document document = lrq.bfw(string);
        NodeList nodeList = document.getElementsByTagName("Filter");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node = nodeList.item(i);
            blk blk2 = lse.abv(node);
            bkw2.aaa(blk2);
        }
    }

    private static String aah(Node node, String string) {
        if (node == null) {
            throw new acn("Can't get attribute " + string + " from null node");
        }
        Node node2 = node.getAttributes().getNamedItem(string);
        if (node2 == null) {
            throw new acn("Attribute " + string + " not found");
        }
        return node2.getNodeValue();
    }

    private static blk abv(Node node) {
        blk blk2 = new blk(SFGamelogicInfo.btdh, lse.aah(node, "TableName"));
        NodeList nodeList = node.getChildNodes();
        TreeMap treeMap = ner.rzt();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Object object = nodeList.item(i);
            if (!object.getNodeName().equals("Rule")) continue;
            blj blj2 = lse.abw((Node)object);
            int n = Integer.parseInt(lse.aah((Node)object, "Index"));
            treeMap.put(n, blj2);
        }
        for (Object object : treeMap.values()) {
            blk2.aaa((blj)object);
        }
        return blk2;
    }

    private static blj abw(Node node) {
        SFChatFilterRuleOption sFChatFilterRuleOption = SFChatFilterRuleOption.valueOf(lse.aah(node, "Option"));
        blj blj2 = new blj(sFChatFilterRuleOption);
        NodeList nodeList = node.getChildNodes();
        TreeMap treeMap = ner.rzt();
        TreeMap treeMap2 = ner.rzt();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            int n;
            Object object;
            Object object2 = nodeList.item(i);
            if (object2.getNodeName().equals("Match")) {
                object = lse.aby((Node)object2);
                n = Integer.parseInt(lse.aah((Node)object2, "Index"));
                treeMap2.put(n, object);
                continue;
            }
            if (!object2.getNodeName().equals("Action")) continue;
            object = lse.abx((Node)object2);
            n = Integer.parseInt(lse.aah((Node)object2, "Index"));
            treeMap.put(n, object);
        }
        for (Object object2 : treeMap.values()) {
            blj2.dwy().aaa((bkt)object2);
        }
        for (Object object2 : treeMap2.values()) {
            blj2.dwx().aaa((bky)object2);
        }
        return blj2;
    }

    private static bkt abx(Node node) {
        SFChatFilterActionType sFChatFilterActionType = SFChatFilterActionType.valueOf(lse.aah(node, "Type"));
        String string = lse.aah(node, "Variable");
        SFChatFilterPropertyID sFChatFilterPropertyID = string.isEmpty() ? null : SFChatFilterPropertyID.valueOf(string);
        String string2 = lse.aah(node, "Value");
        if (sFChatFilterActionType == null) {
            throw new acn("Invalid Type in Rule Action node");
        }
        return new bkt(SFGamelogicInfo.btdh, sFChatFilterActionType, sFChatFilterPropertyID, string2);
    }

    private static bky aby(Node node) {
        SFChatFilterMatchType sFChatFilterMatchType = SFChatFilterMatchType.valueOf(lse.aah(node, "Type"));
        boolean bl = Boolean.parseBoolean(lse.aah(node, "Inverted"));
        boolean bl2 = Boolean.parseBoolean(lse.aah(node, "CheckAllInSet"));
        String string = lse.aah(node, "Value");
        SFChatFilterPropertyID sFChatFilterPropertyID = SFChatFilterPropertyID.valueOf(lse.aah(node, "Variable"));
        return new bky(sFChatFilterMatchType, bl, sFChatFilterPropertyID, string, bl2);
    }
}

