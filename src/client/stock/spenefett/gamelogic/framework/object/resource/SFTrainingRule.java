// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="TrainingRule")
public class SFTrainingRule
implements Comparable {
    public static final String TYPE_ATTRIBUTE = "Attribute";
    public static final String TYPE_COMPOSITE = "Composite";
    public static final String TYPE_RESOURCE = "Resource";
    public static final String TYPE_SKILL = "Skill";
    public static final String[] Types = new String[]{"Attribute", "Composite", "Resource", "Skill"};
    @XStreamAlias(value="SkillType")
    public int SkillType = 0;
    @XStreamAlias(value="SkillTypeName")
    public String SkillTypeName;
    @XStreamAlias(value="TrainingCost")
    public float TrainingCost = 0.0f;
    @XStreamAlias(value="Requirements")
    public del[] Requirements = null;

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFTrainingRule: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' TrainingCost=");
        stringBuilder.append(this.TrainingCost);
        return stringBuilder.toString();
    }

    public int compareTo(Object object) {
        assert (object instanceof SFTrainingRule);
        SFTrainingRule sFTrainingRule = (SFTrainingRule)object;
        return this.getSkillName().compareTo(sFTrainingRule.getSkillName());
    }
}

