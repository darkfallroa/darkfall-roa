// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jol {
    public final int SkillType;
    public final float SkillLevel;

    public jol(int n2, float f2) {
        this.SkillType = n2;
        this.SkillLevel = f2;
    }

    private jol() {
        this.SkillType = 0;
        this.SkillLevel = 0.0f;
    }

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

