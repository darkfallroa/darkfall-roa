// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public abstract class dih {
    public final int xap;

    public dih(int n) {
        this.xap = n;
    }

    public final String isk() {
        return SFGamelogicInfo.sbz().dww(this.xap);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Skill='");
        stringBuilder.append(SFGamelogicInfo.sbz().dww(this.xap));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

