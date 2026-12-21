// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TimeStepListTypes;
import spenefett.gamelogic.framework.object.skill.util.SFTimeStep;
import spenefett.gamelogic.framework.object.skill.util.SFTimeStep$CheckTypes;

public class ltg {
    public static final nmk bhua = new nmk(0, 1, 0);

    public void bhi(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhua);
        try {
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFTimeStepList", node);
            if (list.isEmpty()) {
                return;
            }
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    Node node2 = (Node)list.get(i);
                    String string2 = lrq.aag(node2, "Name");
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Attribute 'Name' has invalid value.");
                    }
                    SFSkillConstants$TimeStepListTypes sFSkillConstants$TimeStepListTypes = SFSkillConstants$TimeStepListTypes.getTimeStepListType(string2);
                    if (sFSkillConstants$TimeStepListTypes == null) {
                        throw new aci("TimeStepListName '" + string2 + "' is invalid.");
                    }
                    List list2 = this.adh(node2);
                    if (dho.aaa(sFSkillConstants$TimeStepListTypes)) {
                        throw new acf("A timesteplist already exists with type " + String.valueOf((Object)sFSkillConstants$TimeStepListTypes));
                    }
                    dho.aaa(sFSkillConstants$TimeStepListTypes, list2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of timesteplist node " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private List adh(Node node) {
        List list = lrq.aac("SFTimeStep", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFTimeStep' nodes found.");
        }
        ArrayList arrayList = ner.rzj();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                SFTimeStep sFTimeStep = this.adi((Node)list.get(i));
                arrayList.add(sFTimeStep);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of propertyname node " + i + " failed.", acf2);
            }
        }
        return arrayList;
    }

    private SFTimeStep adi(Node node) {
        float f = lrq.aac(node, "MinValue");
        float f2 = lrq.aac(node, "MaxValue");
        float f3 = lrq.aac(node, "TimeStepValue");
        String string = lrq.aaa(node, "CheckType");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'CheckType' has invalid value.");
        }
        SFTimeStep$CheckTypes sFTimeStep$CheckTypes = SFTimeStep$CheckTypes.getCheckType(string);
        if (sFTimeStep$CheckTypes == null) {
            throw new aci("CheckTypeName '" + string + "' is invalid.");
        }
        SFTimeStep sFTimeStep = new SFTimeStep(f, f2, f3, sFTimeStep$CheckTypes);
        return sFTimeStep;
    }
}

