// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cgm {
    public final int SkillType;
    public final int EffectType;
    public final float Magnitude;

    public cgm(int n2, int n3, float f2) {
        this.SkillType = n2;
        this.EffectType = n3;
        this.Magnitude = f2;
    }

    public String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillAmendment: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' Effect='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' Magnitude=");
        stringBuilder.append(this.Magnitude);
        return stringBuilder.toString();
    }
}

