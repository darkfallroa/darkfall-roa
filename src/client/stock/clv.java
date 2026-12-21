// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class clv {
    private int ResourceType;
    private int qbo;

    public final String gkk() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public final int gkl() {
        return this.ResourceType;
    }

    public final void bfd(int n) {
        this.ResourceType = n;
    }

    public int gkm() {
        return this.qbo;
    }

    public void bfe(int n) {
        this.qbo = n;
    }
}

