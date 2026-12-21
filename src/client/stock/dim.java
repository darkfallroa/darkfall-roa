// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dim
extends dik {
    public final int xay;

    public dim(int n, double d, double d2, int n2) {
        super(n, d, d2);
        this.xay = n2;
    }

    public String ism() {
        return SFGamelogicInfo.sbz().dww(this.xay);
    }

    @Override
    public boolean bzg(int n) {
        return SFGamelogicInfo.sbz().adz(n, this.xay);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" BlockingSkill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.xay));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

