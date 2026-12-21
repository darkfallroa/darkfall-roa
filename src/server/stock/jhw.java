// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jhw {
    public static final float jAC = 25.0f;
    public static final float jAD = 0.0f;
    public int SkillType = 0;
    public float SkillLevel = 0.0f;
    public float iVx = 0.0f;
    public boolean jAE = false;

    public jhw bQg() {
        jhw jhw2 = new jhw();
        jhw2.SkillType = this.SkillType;
        jhw2.SkillLevel = this.SkillLevel;
        jhw2.iVx = this.iVx;
        jhw2.jAE = this.jAE;
        return jhw2;
    }

    public final String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequiredSkill: SkillName='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' SkillLevel=");
        stringBuilder.append(this.SkillLevel);
        stringBuilder.append(" InheritancePortion=");
        stringBuilder.append(this.iVx);
        stringBuilder.append(" UseInCraftingCheck=");
        stringBuilder.append(this.jAE);
        return stringBuilder.toString();
    }
}

