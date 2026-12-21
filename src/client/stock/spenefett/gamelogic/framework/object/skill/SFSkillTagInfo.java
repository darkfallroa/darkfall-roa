// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="SkillTagInfo")
public class SFSkillTagInfo {
    @XStreamAlias(value="SkillType")
    public int SkillType = 0;
    @XStreamAlias(value="SkillTypeName")
    public String SkillTypeName;
    @XStreamAlias(value="Category")
    public Set Category = new HashSet();
    @XStreamAlias(value="School")
    public Set School = new HashSet();
    @XStreamAlias(value="WeaponType")
    public Set WeaponType = new HashSet();
    @XStreamAlias(value="Effect")
    public Set Effect = new HashSet();
    @XStreamAlias(value="DamageType")
    public Set DamageType = new HashSet();
    @XStreamAlias(value="Target")
    public Set Target = new HashSet();
    @XStreamAlias(value="CooldownGroup")
    public Set CooldownGroup = new HashSet();
    @XStreamAlias(value="IsActive")
    public boolean atox = false;

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        return "SFSkillTagInfo: Skill='" + this.getSkillName() + "'";
    }
}

