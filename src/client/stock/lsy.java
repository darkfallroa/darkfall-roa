// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lsy {
    private final nmk bhtj = new nmk(0, 1, 0);
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    private SFRequirementComposite acx(Node node) {
        List list = lrq.aac("Requirement", node);
        if (list.isEmpty()) {
            throw new acf("No 'Requirement' found for composite requirement.");
        }
        del[] delArray = new del[list.size()];
        int n = delArray.length;
        for (int i = 0; i < n; ++i) {
            try {
                delArray[i] = this.ada((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of requirement " + i + " failed.", acf2);
            }
        }
        SFRequirementComposite sFRequirementComposite = new SFRequirementComposite();
        sFRequirementComposite.Requirements = delArray;
        return sFRequirementComposite;
    }

    private SFRequirementForAttribute acy(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'Name' has invalid value.");
        }
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            throw new aci("AttributeName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "AttributeValue");
        if (f <= 0.0f) {
            throw new aci("Attribute 'AttributeValue' has invalid value.");
        }
        SFRequirementForAttribute sFRequirementForAttribute = new SFRequirementForAttribute();
        sFRequirementForAttribute.AttributeType = n;
        sFRequirementForAttribute.AttributeValue = f;
        return sFRequirementForAttribute;
    }

    private SFRequirementForSkill acz(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'Name' has invalid value.");
        }
        int n = this.kps.arm(string);
        if (n <= 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "SkillLevel");
        if (f <= 0.0f) {
            throw new aci("Attribute 'SkillLevel' has invalid value.");
        }
        SFRequirementForSkill sFRequirementForSkill = new SFRequirementForSkill();
        sFRequirementForSkill.SkillType = n;
        sFRequirementForSkill.SkillLevel = f;
        return sFRequirementForSkill;
    }

    private del ada(Node node) {
        String string = lrq.aaa(node, "Type");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'Type' has invalid value.");
        }
        if (string.equalsIgnoreCase("Attribute")) {
            return this.acy(node);
        }
        if (string.equalsIgnoreCase("Composite")) {
            return this.acx(node);
        }
        if (string.equalsIgnoreCase("Skill")) {
            return this.acz(node);
        }
        throw new aci("Node 'Type' has invalid value.");
    }

    private SFTrainingRule adb(Node node) {
        String string = lrq.aaa(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'SkillName' has invalid value.");
        }
        int n = this.kps.arm(string);
        if (n <= 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "TrainingCost");
        if (f <= 0.0f) {
            throw new aci("Attribute 'TrainingCost' has invalid value.");
        }
        List list = lrq.aac("Requirement", node);
        del[] delArray = null;
        if (!list.isEmpty()) {
            delArray = new del[list.size()];
            int n2 = delArray.length;
            for (int i = 0; i < n2; ++i) {
                try {
                    delArray[i] = this.ada((Node)list.get(i));
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of requirement " + i + " failed for skill '" + string + "'", acf2);
                }
            }
        }
        SFTrainingRule sFTrainingRule = new SFTrainingRule();
        sFTrainingRule.SkillType = n;
        sFTrainingRule.TrainingCost = f;
        sFTrainingRule.Requirements = delArray;
        return sFTrainingRule;
    }
}

