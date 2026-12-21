// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class lc {
    private final hhc ly = new hhc(0, 1, 0);

    public void M(String string) {
        if (string == null) {
            throw new cml("FileName is null.");
        }
        try {
            int n2;
            Document document = jqv.pK(string);
            jqv.c(document, this.ly);
            NodeList nodeList = document.getElementsByTagName("SFTargetGroup");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFTargetGroupParser", "loadTargetGroupMap() No 'SFTargetGroup' nodes found.");
                return;
            }
            int n3 = nodeList.getLength();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    bks bks2 = this.h(nodeList.item(n2));
                    bks2.cAv = n2 + 1;
                    if (lji.Lh(bks2.cAv)) {
                        throw new iyg("A targetgroup with grouptype=" + bks2.cAv + " already exists.");
                    }
                    if (lji.rK(bks2.cAw)) {
                        throw new iyg("A targetgroup with groupname='" + bks2.cAw + "' already exists.");
                    }
                    lji.a(bks2.cAv, bks2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of TargetGroup " + n2 + " failed.", iyg2);
                }
            }
            n2 = lji.rL("tg_Creatures And Structures");
            if (n2 <= 0) {
                throw new iyg("Could not find targetgroup 'tg_Creatures And Structures'");
            }
            lji.llJ = n2;
        }
        catch (iyg iyg3) {
            throw new haf("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private bks h(Node node) {
        Node node2 = jqv.i("SFGroupName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFGroupName' has invalid value.");
        }
        List list = jqv.h("SFResourceName", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFResourceName' nodes found for group '" + string + "'");
        }
        int[] nArray = new int[list.size()];
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node3 = (Node)list.get(i2);
                nArray[i2] = keo.es(node3);
                if (nArray[i2] >= 0) continue;
                String string2 = jqv.dJ(node3);
                throw new fwd("Node 'SFResourceName' has invalid value: '" + string2 + "'");
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of resourcename " + i2 + " failed for group '" + string + "'", iyg2);
            }
        }
        bks bks2 = new bks();
        bks2.cAw = string;
        bks2.ResourceTypes = nArray;
        return bks2;
    }
}

