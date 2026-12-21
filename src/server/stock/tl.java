// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;

public class tl {
    public static final hhc ly = new hhc(0, 1, 0);

    public void aW(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFSkillRelationSet", node);
            if (list.isEmpty()) {
                return;
            }
            for (int i2 = 0; i2 < list.size(); ++i2) {
                try {
                    Node node2 = (Node)list.get(i2);
                    jla jla2 = this.q(node2);
                    if (lji.Lf(jla2.SkillType)) {
                        throw new iyg("A skillrelationset already exists for skill '" + hsj.bvK().getName(jla2.SkillType) + "'");
                    }
                    lji.a(jla2.SkillType, jla2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of skillrelationset node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private jla q(Node node) {
        Node node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("SkillType is invalid.");
        }
        List list = jqv.h("SFSkillRelation", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFSkillRelation' nodes found.");
        }
        dli[] dliArray = new dli[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            try {
                dliArray[i2] = this.r((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of skillrelation node " + i2 + " failed.", iyg2);
            }
        }
        jla jla2 = new jla(n2, dliArray);
        return jla2;
    }

    private dli r(Node node) {
        Node node2 = jqv.i("SFRelationName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFRelationName' has invalid value.");
        }
        SFSkillConstants$RelationTypes sFSkillConstants$RelationTypes = SFSkillConstants$RelationTypes.getRelationType(string);
        if (sFSkillConstants$RelationTypes == null) {
            throw new fwd("RelationName '" + string + "' is invalid.");
        }
        node2 = jqv.i("SFSkillName", node);
        int n2 = gwn.bJ(node2);
        if (n2 <= 0) {
            throw new fwd("RelatedSkillType is invalid.");
        }
        dli dli2 = new dli(sFSkillConstants$RelationTypes, n2);
        return dli2;
    }
}

