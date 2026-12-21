// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="SkillRequirement")
public class SFRequirementForSkill
extends del {
    @XStreamAlias(value="SkillType")
    public int SkillType = 0;
    @XStreamAlias(value="SkillTypeName")
    public String SkillTypeName;
    @XStreamAlias(value="SkillTypeLevel")
    public float SkillLevel = 0.0f;

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequirementForSkill: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' SkillLevel=");
        stringBuilder.append(this.SkillLevel);
        return stringBuilder.toString();
    }
}

