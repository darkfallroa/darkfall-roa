// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class itr {
    public static final hhc ly = new hhc(0, 1, 0);
    private dux si = hsj.bvG();

    public void oo(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            this.r(document);
            this.s(document);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private void r(Document document) {
        assert (document != null);
        NodeList nodeList = document.getElementsByTagName("SFEffectMapping");
        if (nodeList.getLength() == 0) {
            return;
        }
        Map map2 = hsj.bws();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            try {
                Node node = nodeList.item(i2);
                Node node2 = jqv.i("SFEffectName", node);
                String string = jqv.dJ(node2);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFEffectName' has invalid value.");
                }
                int n2 = this.si.getType(string);
                if (n2 <= 0) {
                    throw new fwd("EffectName '" + string + "' is invalid.");
                }
                node2 = jqv.i("SFParameterCount", node);
                int n3 = jqv.dO(node2);
                if (n3 <= 0) {
                    throw new fwd("Node 'SFParameterCount' has invalid value.");
                }
                List list = jqv.h("SFChatMessage", node);
                if (list.isEmpty()) {
                    throw new iyg("No 'SFChatMessage' nodes found for effect '" + this.si.getName(n2) + "'");
                }
                String[] stringArray = new String[list.size()];
                for (int i3 = 0; i3 < list.size(); ++i3) {
                    try {
                        stringArray[i3] = jqv.dJ((Node)list.get(i3));
                        if (stringArray[i3] != null && !stringArray[i3].trim().equals("")) continue;
                        throw new iyg("ChatMessage " + i3 + " has invalid value.");
                    }
                    catch (iyg iyg2) {
                        throw new iyg("Parsing of chatmessage " + i3 + " failed for effect '" + this.si.getName(n2) + "'", iyg2);
                    }
                }
                ltm ltm2 = new ltm(stringArray, n3);
                Integer n4 = new Integer(n2);
                if (map2.containsKey(n4)) {
                    throw new arb("A mapping for effect '" + this.si.getName(n2) + "' already exists in the map.");
                }
                map2.put(n4, ltm2);
                continue;
            }
            catch (iyg iyg3) {
                throw new iyg("Parsing of effect " + i2 + " failed.", iyg3);
            }
        }
    }

    private void s(Document document) {
        assert (document != null);
        NodeList nodeList = document.getElementsByTagName("SFEventMapping");
        if (nodeList.getLength() == 0) {
            return;
        }
        Map map2 = hsj.bws();
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            try {
                Node node = nodeList.item(i2);
                Node node2 = jqv.i("SFChatEventName", node);
                String string = jqv.dJ(node2);
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'SFChatEventName' has invalid value.");
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(string);
                if (sFChatConstants$ChatNotificationType == null) {
                    throw new fwd("NotificationType '" + string + "' is invalid.");
                }
                node2 = jqv.i("SFParameterCount", node);
                int n2 = jqv.dO(node2);
                if (n2 < 0) {
                    throw new fwd("Node 'SFParameterCount' has invalid value.");
                }
                List list = jqv.h("SFChatMessage", node);
                if (list.isEmpty()) {
                    throw new iyg("No 'SFChatMessage' nodes found for chateventtype '" + (Object)((Object)sFChatConstants$ChatNotificationType) + "'");
                }
                String[] stringArray = new String[list.size()];
                for (int i3 = 0; i3 < list.size(); ++i3) {
                    try {
                        stringArray[i3] = jqv.dJ((Node)list.get(i3));
                        if (stringArray[i3] != null && !stringArray[i3].trim().equals("")) continue;
                        throw new iyg("ChatMessage " + i3 + " has invalid value.");
                    }
                    catch (iyg iyg2) {
                        throw new iyg("Parsing of chatmessage " + i3 + " failed for chateventtype '" + (Object)((Object)sFChatConstants$ChatNotificationType) + "'", iyg2);
                    }
                }
                ltm ltm2 = new ltm(stringArray, n2);
                Integer n3 = new Integer(sFChatConstants$ChatNotificationType.ordinal());
                if (map2.containsKey(n3)) {
                    throw new arb("A mapping for chateventtype '" + (Object)((Object)sFChatConstants$ChatNotificationType) + "' already exists in the map.");
                }
                map2.put(n3, ltm2);
                continue;
            }
            catch (iyg iyg3) {
                throw new iyg("Parsing of effect " + i2 + " failed.", iyg3);
            }
        }
    }
}

