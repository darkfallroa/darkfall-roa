// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyf {
    public static final nmk bimm = new nmk(0, 1, 0);
    private lyg bimn = new lyg(true);
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public void bkd(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bimm);
            NodeList nodeList = document.getElementsByTagName("Mapping");
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFCommonConstraintMappingParser", "parseCommonConstraintMappings() No 'Mapping' nodes found.");
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    dmk dmk2 = this.ajf(nodeList.item(i));
                    if (dho.byb(dmk2.xof)) {
                        throw new acf("A mapping for skill '" + dmk2.getSkillName() + "' already exists.");
                    }
                    dho.aaa(dmk2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of mapping " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dmk ajf(Node node) {
        String string = lrq.aaa(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'SkillName' has invalid value.");
        }
        int n = this.kps.arm(string);
        if (n <= 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        List list = lrq.aac("SFConstraint", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFConstraint' nodes found.");
        }
        axn[] axnArray = new axn[list.size()];
        int n2 = axnArray.length;
        for (int i = 0; i < n2; ++i) {
            try {
                axnArray[i] = this.bimn.ajg((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Constraint " + i + " could not be parsed for skill '" + this.kps.dww(n) + "'", acf2);
            }
        }
        return new dmk(n, axnArray);
    }
}

