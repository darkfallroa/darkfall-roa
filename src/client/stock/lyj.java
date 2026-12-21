// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class lyj {
    private static final nmk bimq = new nmk(0, 1, 0);

    public void bkh(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bimq);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFSkill", node);
            if (!list.isEmpty()) {
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    Node node2 = (Node)list.get(i);
                    Node node3 = lrq.aad("SFSkillName", node2);
                    String string2 = lrq.aay(node3);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'SFSkillName' has invalid value.");
                    }
                    Node node4 = lrq.aad("SFSkillLevel", node2);
                    float f = lrq.aba(node4);
                    if (f > 100.0f) {
                        throw new aci("Node 'SFSkillLevel' has too large value for skill '" + string2 + "'");
                    }
                    if (f < 1.0f) {
                        throw new aci("Node 'SFSkillLevel' has too small value for skill '" + string2 + "'");
                    }
                    bzt.aab(string2, f);
                }
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }
}

