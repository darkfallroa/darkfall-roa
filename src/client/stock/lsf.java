// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsf {
    public static final nmk bhra = new nmk(0, 1, 0);
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public void bgf(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bhra);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("Skill", node);
            if (list.isEmpty()) {
                throw new acf("No 'Skill' nodes found.");
            }
            Set set2 = SFGamelogicInfo.sei();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    String string2 = lrq.aaa((Node)list.get(i), "Name");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Attribute 'Name' has invalid value.");
                    }
                    int n2 = this.kps.arm(string2);
                    if (n2 <= 0) {
                        throw new aci("SkillName '" + string2 + "' is invalid.");
                    }
                    if (set2.contains(n2)) {
                        throw new aco("Skill '" + string2 + "' already exists.");
                    }
                    set2.add(n2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }
}

