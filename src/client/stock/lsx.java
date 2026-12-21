// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.util.SFGamelogicInfo;

public class lsx {
    public static final nmk bhti = new nmk(0, 1, 0);

    public void bhb(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhti);
        try {
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFSkillRelationSet", node);
            if (list.isEmpty()) {
                return;
            }
            for (int i = 0; i < list.size(); ++i) {
                try {
                    Node node2 = (Node)list.get(i);
                    dnl dnl2 = this.acv(node2);
                    if (dho.byr(dnl2.xrx)) {
                        throw new acf("A skillrelationset already exists for skill '" + SFGamelogicInfo.sbz().dww(dnl2.xrx) + "'");
                    }
                    dho.aaa(dnl2.xrx, dnl2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of skillrelationset node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dnl acv(Node node) {
        Node node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("SkillType is invalid.");
        }
        List list = lrq.aac("SFSkillRelation", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFSkillRelation' nodes found.");
        }
        dnk[] dnkArray = new dnk[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            try {
                dnkArray[i] = this.acw((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of skillrelation node " + i + " failed.", acf2);
            }
        }
        dnl dnl2 = new dnl(n, dnkArray);
        return dnl2;
    }

    private dnk acw(Node node) {
        Node node2 = lrq.aad("SFRelationName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFRelationName' has invalid value.");
        }
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            throw new aci("RelationName '" + string + "' is invalid.");
        }
        node2 = lrq.aad("SFSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("RelatedSkillType is invalid.");
        }
        dnk dnk2 = new dnk(sFSkillConstants$RelationTypes, n);
        return dnk2;
    }
}

