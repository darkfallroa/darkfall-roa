// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aff
extends fnb {
    private int SkillType = -1;

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    public String getSkillName() {
        return hsj.bvK().getName(this.SkillType);
    }

    @Override
    public String getFunctionName() {
        return dzg.nv(this.bt);
    }

    @Override
    public int compareTo(Object object) {
        if (object instanceof aff) {
            aff aff2 = (aff)object;
            if (aff2.gQ() == this.SkillType) {
                if (this.bt < aff2.getFunctionType()) {
                    return -1;
                }
                if (this.bt > aff2.getFunctionType()) {
                    return 1;
                }
                return 0;
            }
            if (this.SkillType < aff2.gQ()) {
                return -1;
            }
            return 1;
        }
        dkh.c(5, "SFSkillFunctionCode", "compareTo() Object is not a SFSkillFunctionCode. It's a " + object.getClass().getName());
        assert (false);
        return -1;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof aff) {
            aff aff2 = (aff)object;
            return aff2.gQ() == this.SkillType && aff2.getFunctionType() == this.bt;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillFunctionCode: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' SkillFunction='");
        stringBuilder.append(this.getFunctionName());
        stringBuilder.append("' '");
        stringBuilder.append(this.aRh());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

