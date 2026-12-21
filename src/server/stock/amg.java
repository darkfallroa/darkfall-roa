// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class amg {
    public int SkillType = 0;
    public float SkillLevel = 0.0f;

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  ");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("  ");
        stringBuilder.append(this.SkillLevel);
        return stringBuilder.toString();
    }
}

