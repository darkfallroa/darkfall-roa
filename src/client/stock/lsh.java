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
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsh {
    public static final nmk bhrn = new nmk(0, 1, 0);
    private SFListItemTree caw = SFGamelogicInfo.sbv();

    public void bgh(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhrn);
        try {
            this.aaf(document);
            this.aag(document);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private void aaf(Document document) {
        assert (document != null);
        NodeList nodeList = document.getElementsByTagName("SFEffectMapping");
        if (nodeList.getLength() == 0) {
            return;
        }
        Map map2 = SFGamelogicInfo.sdh();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            try {
                Node node = nodeList.item(i);
                Node node2 = lrq.aad("SFEffectName", node);
                String string = lrq.aay(node2);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFEffectName' has invalid value.");
                }
                int n = this.caw.arm(string);
                if (n <= 0) {
                    throw new aci("EffectName '" + string + "' is invalid.");
                }
                node2 = lrq.aad("SFParameterCount", node);
                int n2 = lrq.abd(node2);
                if (n2 <= 0) {
                    throw new aci("Node 'SFParameterCount' has invalid value.");
                }
                List list = lrq.aac("SFChatMessage", node);
                if (list.isEmpty()) {
                    throw new acf("No 'SFChatMessage' nodes found for effect '" + this.caw.dww(n) + "'");
                }
                String[] stringArray = new String[list.size()];
                for (int j = 0; j < list.size(); ++j) {
                    try {
                        stringArray[j] = lrq.aay((Node)list.get(j));
                        if (stringArray[j] != null && !stringArray[j].trim().equals("")) continue;
                        throw new acf("ChatMessage " + j + " has invalid value.");
                    }
                    catch (acf acf2) {
                        throw new acf("Parsing of chatmessage " + j + " failed for effect '" + this.caw.dww(n) + "'", acf2);
                    }
                }
                nhk nhk2 = new nhk(stringArray, n2);
                Integer n3 = new Integer(n);
                if (map2.containsKey(n3)) {
                    throw new aco("A mapping for effect '" + this.caw.dww(n) + "' already exists in the map.");
                }
                map2.put(n3, nhk2);
                continue;
            }
            catch (acf acf3) {
                throw new acf("Parsing of effect " + i + " failed.", acf3);
            }
        }
    }

    private void aag(Document document) {
        assert (document != null);
        NodeList nodeList = document.getElementsByTagName("SFEventMapping");
        if (nodeList.getLength() == 0) {
            return;
        }
        Map map2 = SFGamelogicInfo.sdh();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            try {
                Node node = nodeList.item(i);
                Node node2 = lrq.aad("SFChatEventName", node);
                String string = lrq.aay(node2);
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'SFChatEventName' has invalid value.");
                }
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(string);
                if (sFChatConstants$ChatNotificationType == null) {
                    throw new aci("NotificationType '" + string + "' is invalid.");
                }
                node2 = lrq.aad("SFParameterCount", node);
                int n = lrq.abd(node2);
                if (n < 0) {
                    throw new aci("Node 'SFParameterCount' has invalid value.");
                }
                List list = lrq.aac("SFChatMessage", node);
                if (list.isEmpty()) {
                    throw new acf("No 'SFChatMessage' nodes found for chateventtype '" + String.valueOf((Object)sFChatConstants$ChatNotificationType) + "'");
                }
                String[] stringArray = new String[list.size()];
                for (int j = 0; j < list.size(); ++j) {
                    try {
                        stringArray[j] = lrq.aay((Node)list.get(j));
                        if (stringArray[j] != null && !stringArray[j].trim().equals("")) continue;
                        throw new acf("ChatMessage " + j + " has invalid value.");
                    }
                    catch (acf acf2) {
                        throw new acf("Parsing of chatmessage " + j + " failed for chateventtype '" + String.valueOf((Object)sFChatConstants$ChatNotificationType) + "'", acf2);
                    }
                }
                nhk nhk2 = new nhk(stringArray, n);
                Integer n2 = new Integer(sFChatConstants$ChatNotificationType.ordinal());
                if (map2.containsKey(n2)) {
                    throw new aco("A mapping for chateventtype '" + String.valueOf((Object)sFChatConstants$ChatNotificationType) + "' already exists in the map.");
                }
                map2.put(n2, nhk2);
                continue;
            }
            catch (acf acf3) {
                throw new acf("Parsing of effect " + i + " failed.", acf3);
            }
        }
    }
}

