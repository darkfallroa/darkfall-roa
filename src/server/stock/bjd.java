// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class bjd {
    public static final hhc ly = new hhc(0, 1, 0);
    private chk cvh = new chk(true);
    private dux Xl = hsj.bvK();

    public void dS(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        try {
            Document document = jqv.pK(string);
            jqv.c(document, ly);
            NodeList nodeList = document.getElementsByTagName("Mapping");
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFCommonConstraintMappingParser", "parseCommonConstraintMappings() No 'Mapping' nodes found.");
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    cmp cmp2 = this.F(nodeList.item(i2));
                    if (lji.KR(cmp2.SkillType)) {
                        throw new iyg("A mapping for skill '" + cmp2.getSkillName() + "' already exists.");
                    }
                    lji.a(cmp2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of mapping " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private cmp F(Node node) {
        String string = jqv.e(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'SkillName' has invalid value.");
        }
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        List list = jqv.h("SFConstraint", node);
        if (list.isEmpty()) {
            throw new fwd("No 'SFConstraint' nodes found.");
        }
        lfn[] lfnArray = new lfn[list.size()];
        int n3 = lfnArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            try {
                lfnArray[i2] = this.cvh.Q((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Constraint " + i2 + " could not be parsed for skill '" + this.Xl.getName(n2) + "'", iyg2);
            }
        }
        return new cmp(n2, lfnArray);
    }
}

