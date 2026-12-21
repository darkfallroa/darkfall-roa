// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TimeStepListTypes;
import spenefett.gamelogic.framework.object.skill.util.SFTimeStep$CheckTypes;

public class gjl {
    public static final hhc ly = new hhc(0, 1, 0);

    public void kz(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            Node node = jqv.i("XML", document);
            List list = jqv.h("SFTimeStepList", node);
            if (list.isEmpty()) {
                return;
            }
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    Node node2 = (Node)list.get(i2);
                    String string2 = jqv.k(node2, "Name");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Attribute 'Name' has invalid value.");
                    }
                    SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes = SFSkillConstants$TimeStepListTypes.getTimeStepListType(string2);
                    if (sFSkillConstants$TimeStepListTypes == null) {
                        throw new fwd("TimeStepListName '" + string2 + "' is invalid.");
                    }
                    List list2 = this.bA(node2);
                    if (lji.a(sFSkillConstants$TimeStepListTypes)) {
                        throw new iyg("A timesteplist already exists with type " + (Object)((Object)sFSkillConstants$TimeStepListTypes));
                    }
                    lji.a(sFSkillConstants$TimeStepListTypes, list2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of timesteplist node " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private List bA(Node node) {
        List list = jqv.h("SFTimeStep", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFTimeStep' nodes found.");
        }
        ArrayList arrayList = kvs.cgy();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                jbk jbk2 = this.bB((Node)list.get(i2));
                arrayList.add(jbk2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of propertyname node " + i2 + " failed.", iyg2);
            }
        }
        return arrayList;
    }

    private jbk bB(Node node) {
        float f2 = jqv.g(node, "MinValue");
        float f3 = jqv.g(node, "MaxValue");
        float f4 = jqv.g(node, "TimeStepValue");
        String string = jqv.e(node, "CheckType");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'CheckType' has invalid value.");
        }
        SFTimeStep$CheckTypes sFTimeStep$CheckTypes = SFTimeStep$CheckTypes.getCheckType(string);
        if (sFTimeStep$CheckTypes == null) {
            throw new fwd("CheckTypeName '" + string + "' is invalid.");
        }
        jbk jbk2 = new jbk(f2, f3, f4, sFTimeStep$CheckTypes);
        return jbk2;
    }
}

