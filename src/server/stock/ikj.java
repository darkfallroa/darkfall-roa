// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ikj {
    public int SkillType = 0;
    public boolean iUD = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillCheckInfo: SkillType='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("' SkillAlwaysFails=");
        stringBuilder.append(this.iUD);
        return stringBuilder.toString();
    }
}

