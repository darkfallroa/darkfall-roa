// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFRequirementComposite;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;

public class hkm {
    private final hhc ly = new hhc(0, 1, 0);
    private dux Xl = hsj.bvK();

    private SFRequirementComposite cV(Node node) {
        List list = jqv.h("Requirement", node);
        if (list.isEmpty()) {
            throw new iyg("No 'Requirement' found for composite requirement.");
        }
        kjq[] kjqArray = new kjq[list.size()];
        int n2 = kjqArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                kjqArray[i2] = this.cY((Node)list.get(i2));
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of requirement " + i2 + " failed.", iyg2);
            }
        }
        SFRequirementComposite sFRequirementComposite = new SFRequirementComposite();
        sFRequirementComposite.Requirements = kjqArray;
        return sFRequirementComposite;
    }

    private SFRequirementForAttribute cW(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'Name' has invalid value.");
        }
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            throw new fwd("AttributeName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "AttributeValue");
        if (f2 <= 0.0f) {
            throw new fwd("Attribute 'AttributeValue' has invalid value.");
        }
        SFRequirementForAttribute sFRequirementForAttribute = new SFRequirementForAttribute();
        sFRequirementForAttribute.AttributeType = n2;
        sFRequirementForAttribute.AttributeValue = f2;
        return sFRequirementForAttribute;
    }

    private SFRequirementForSkill cX(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'Name' has invalid value.");
        }
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "SkillLevel");
        if (f2 <= 0.0f) {
            throw new fwd("Attribute 'SkillLevel' has invalid value.");
        }
        SFRequirementForSkill sFRequirementForSkill = new SFRequirementForSkill();
        sFRequirementForSkill.SkillType = n2;
        sFRequirementForSkill.SkillLevel = f2;
        return sFRequirementForSkill;
    }

    private kjq cY(Node node) {
        String string = jqv.e(node, "Type");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'Type' has invalid value.");
        }
        if (string.equalsIgnoreCase("Attribute")) {
            return this.cW(node);
        }
        if (string.equalsIgnoreCase("Composite")) {
            return this.cV(node);
        }
        if (string.equalsIgnoreCase("Skill")) {
            return this.cX(node);
        }
        throw new fwd("Node 'Type' has invalid value.");
    }

    private SFTrainingRule cZ(Node node) {
        String string = jqv.e(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'SkillName' has invalid value.");
        }
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "TrainingCost");
        if (f2 <= 0.0f) {
            throw new fwd("Attribute 'TrainingCost' has invalid value.");
        }
        List list = jqv.h("Requirement", node);
        kjq[] kjqArray = null;
        if (!list.isEmpty()) {
            kjqArray = new kjq[list.size()];
            int n3 = kjqArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    kjqArray[i2] = this.cY((Node)list.get(i2));
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of requirement " + i2 + " failed for skill '" + string + "'", iyg2);
                }
            }
        }
        SFTrainingRule sFTrainingRule = new SFTrainingRule();
        sFTrainingRule.SkillType = n2;
        sFTrainingRule.TrainingCost = f2;
        sFTrainingRule.Requirements = kjqArray;
        return sFTrainingRule;
    }
}

