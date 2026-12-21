// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dnh {
    public final int xrf;
    public final float xrg;

    public dnh(int n, float f) {
        this.xrf = n;
        this.xrg = f;
    }

    private dnh() {
        this.xrf = 0;
        this.xrg = 0.0f;
    }

    public String getSkillName() {
        return SFGamelogicInfo.sbz().dww(this.xrf);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("  ");
        stringBuilder.append(this.getSkillName());
        stringBuilder.append("  ");
        stringBuilder.append(this.xrg);
        return stringBuilder.toString();
    }
}

