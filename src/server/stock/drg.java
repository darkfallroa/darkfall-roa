// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class drg {
    public static final hhc eln = new hhc(0, 1, 0);
    private dux Xl = hsj.bvK();

    public void gP(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            Node node = jqv.i("XML", document);
            List list = jqv.h("Skill", node);
            if (list.isEmpty()) {
                throw new iyg("No 'Skill' nodes found.");
            }
            Set set = hsj.bwI();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    String string2 = jqv.e((Node)list.get(i2), "Name");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Attribute 'Name' has invalid value.");
                    }
                    int n3 = this.Xl.getType(string2);
                    if (n3 <= 0) {
                        throw new fwd("SkillName '" + string2 + "' is invalid.");
                    }
                    if (set.contains(n3)) {
                        throw new arb("Skill '" + string2 + "' already exists.");
                    }
                    set.add(n3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }
}

