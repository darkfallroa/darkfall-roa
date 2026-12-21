// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dis {
    public final int xbn;
    public final int xbo;
    public final float xbp;

    public dis(int n, int n2, float f) {
        this.xbn = n;
        this.xbo = n2;
        this.xbp = f;
    }

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.xbo);
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.xbn);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSkillAmendment: Skill='");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("' Effect='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' Magnitude=");
        stringBuilder.append(this.xbp);
        return stringBuilder.toString();
    }
}

