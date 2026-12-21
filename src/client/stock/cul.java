// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

class cul {
    public final int rog;
    public final int roh;
    public final double roi;
    public boolean roj = false;
    public boolean rok;

    public cul(cuk cuk2, int n, int n2, double d, boolean bl) {
        this.rog = n;
        this.roh = n2;
        this.roi = d;
        this.rok = bl;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillSessionInfo: Skill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.rog));
        stringBuilder.append("' SessionID=");
        stringBuilder.append(this.roh);
        stringBuilder.append(" TimeoutTime=");
        stringBuilder.append(this.roi);
        return stringBuilder.toString();
    }
}

