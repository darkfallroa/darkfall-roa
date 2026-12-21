// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dek {
    public static final float ubp = 2000.0f;
    public static final float ubq = 0.0f;
    public int SkillType = 0;
    public float SkillLevel = 0.0f;
    public float ubr = 0.0f;
    public boolean ubs = false;

    public dek igf() {
        dek dek2 = new dek();
        dek2.SkillType = this.SkillType;
        dek2.SkillLevel = this.SkillLevel;
        dek2.ubr = this.ubr;
        dek2.ubs = this.ubs;
        return dek2;
    }

    public final String igg() {
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequiredSkill: SkillName='");
        stringBuilder.append(this.igg());
        stringBuilder.append("' SkillLevel=");
        stringBuilder.append(this.SkillLevel);
        stringBuilder.append(" InheritancePortion=");
        stringBuilder.append(this.ubr);
        stringBuilder.append(" UseInCraftingCheck=");
        stringBuilder.append(this.ubs);
        return stringBuilder.toString();
    }
}

