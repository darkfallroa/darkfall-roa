// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;

public class bkf {
    private final hhc ly = new hhc(0, 1, 0);

    public void dV(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SFBlockingGroup");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    dbd dbd2 = this.G(nodeList.item(i2));
                    if (lji.a(dbd2.emb)) {
                        throw new iyg("A blockinggroup with blockinggrouptype " + (Object)((Object)dbd2.emb) + " already exists.");
                    }
                    lji.a(dbd2.emb, dbd2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of blockinggroup " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private dbd G(Node node) {
        Node node2 = jqv.i("SFGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFGroupName' has invalid value.");
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(string);
        if (sFSkillConstants$BlockingGroupTypes == null) {
            throw new fwd("BlockingGroupName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFSkillName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFSkillName' nodes found for blockinggroup '" + string + "'");
        }
        int[] nArray = new int[list.size()];
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node3 = (Node)list.get(i2);
                nArray[i2] = gwn.bJ(node3);
                if (nArray[i2] >= 0) continue;
                String string2 = jqv.dJ(node3);
                throw new fwd("Node 'SFSkillName' has invalid value: '" + string2 + "'");
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of skillname " + i2 + " failed for blockinggroup '" + string + "'", iyg2);
            }
        }
        return new dbd(sFSkillConstants$BlockingGroupTypes, nArray);
    }
}

