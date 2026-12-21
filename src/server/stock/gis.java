// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class gis {
    public final int SkillType;
    public final int hQ;
    public final double dze;
    public boolean hps = false;
    final /* synthetic */ fjr hpt;

    public gis(fjr fjr2, int n2, int n3, double d2) {
        this.hpt = fjr2;
        this.SkillType = n2;
        this.hQ = n3;
        this.dze = d2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillSessionInfo: Skill='");
        stringBuilder.append(hsj.bvK().getName(this.SkillType));
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.hQ);
        stringBuilder.append(" TimeoutTime=");
        stringBuilder.append(this.dze);
        return stringBuilder.toString();
    }
}

