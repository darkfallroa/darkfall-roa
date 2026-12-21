// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class lss {
    private final nmk bhtb = new nmk(0, 1, 0);

    public void bgw(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhtb);
            NodeList nodeList = document.getElementsByTagName("SFBlockingGroup");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    dnb dnb2 = this.acp(nodeList.item(i));
                    if (dho.aaa(dnb2.xqb)) {
                        throw new acf("A blockinggroup with blockinggrouptype " + String.valueOf((Object)dnb2.xqb) + " already exists.");
                    }
                    dho.aaa(dnb2.xqb, dnb2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of blockinggroup " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dnb acp(Node node) {
        Node node2 = lrq.aad("SFGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFGroupName' has invalid value.");
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(string);
        if (sFSkillConstants$BlockingGroupTypes == null) {
            throw new aci("BlockingGroupName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFSkillName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFSkillName' nodes found for blockinggroup '" + string + "'");
        }
        int[] nArray = new int[list.size()];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                Node node3 = (Node)list.get(i);
                nArray[i] = lyt.alm(node3);
                if (nArray[i] >= 0) continue;
                String string2 = lrq.aay(node3);
                throw new aci("Node 'SFSkillName' has invalid value: '" + string2 + "'");
            }
            catch (acf acf2) {
                throw new acf("Parsing of skillname " + i + " failed for blockinggroup '" + string + "'", acf2);
            }
        }
        return new dnb(sFSkillConstants$BlockingGroupTypes, nArray);
    }
}

