// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cvz
extends ild {
    private int SkillType = 0;

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    @Override
    public ild akU() {
        cvz cvz2 = new cvz();
        cvz2.id(this.iVx);
        cvz2.au(this.SkillType);
        return cvz2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFXPHeirSkill: InheritancePortion=");
        stringBuilder.append(this.iVx);
        stringBuilder.append(" SkillType='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

