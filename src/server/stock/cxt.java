// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cxt {
    public int SkillType = 0;
    public int egi = 0;
    public boolean egj = false;

    public boolean ai(int n2, int n3) {
        return this.SkillType == n2 && this.egi == n3;
    }

    public boolean equals(Object object) {
        if (object instanceof cxt) {
            cxt cxt2 = (cxt)object;
            return this.ai(cxt2.SkillType, cxt2.egi);
        }
        return false;
    }

    public String toString() {
        assert (this.SkillType >= 0);
        assert (this.egi > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillFunctionRule: Skill='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("' SkillFunction='");
        stringBuilder.append(dzg.nv(this.egi));
        stringBuilder.append("' ShowDebug=");
        stringBuilder.append(this.egj);
        return stringBuilder.toString();
    }
}

