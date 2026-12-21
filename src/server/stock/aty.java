// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class aty {
    public final int SkillType;

    public aty(int n2) {
        this.SkillType = n2;
    }

    public final String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Skill='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

