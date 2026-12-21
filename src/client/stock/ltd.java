// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ltd {
    private final nmk bhtq = new nmk(0, 1, 0);

    public void bhe(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            int n;
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bhtq);
            NodeList nodeList = document.getElementsByTagName("SFTargetGroup");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFTargetGroupParser", "loadTargetGroupMap() No 'SFTargetGroup' nodes found.");
                return;
            }
            int n2 = nodeList.getLength();
            for (n = 0; n < n2; ++n) {
                try {
                    dnw dnw2 = this.adg(nodeList.item(n));
                    dnw2.xtl = n + 1;
                    if (dho.byt(dnw2.xtl)) {
                        throw new acf("A targetgroup with grouptype=" + dnw2.xtl + " already exists.");
                    }
                    if (dho.ard(dnw2.xtm)) {
                        throw new acf("A targetgroup with groupname='" + dnw2.xtm + "' already exists.");
                    }
                    dho.aaa(dnw2.xtl, dnw2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of TargetGroup " + n + " failed.", acf2);
                }
            }
            n = dho.are("tg_Creatures And Structures");
            if (n <= 0) {
                throw new acf("Could not find targetgroup 'tg_Creatures And Structures'");
            }
            dho.wyi = n;
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dnw adg(Node node) {
        Node node2 = lrq.aad("SFGroupName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFGroupName' has invalid value.");
        }
        List list = lrq.aac("SFResourceName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFResourceName' nodes found for group '" + string + "'");
        }
        int[] nArray = new int[list.size()];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                Node node3 = (Node)list.get(i);
                nArray[i] = lxn.aix(node3);
                if (nArray[i] >= 0) continue;
                String string2 = lrq.aay(node3);
                throw new aci("Node 'SFResourceName' has invalid value: '" + string2 + "'");
            }
            catch (acf acf2) {
                throw new acf("Parsing of resourcename " + i + " failed for group '" + string + "'", acf2);
            }
        }
        dnw dnw2 = new dnw();
        dnw2.xtm = string;
        dnw2.ResourceTypes = nArray;
        return dnw2;
    }
}

