// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hbi
extends hbj
implements ekp {
    private int nhn = -1;
    public SFGUID akfw;
    public cxr akfx;

    hbi() {
        super(24578);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID lqr() {
        return this.akfw;
    }

    public final void bjg(SFGUID sFGUID) {
        this.akfw = sFGUID;
    }

    public final cxr lqs() {
        return this.akfx;
    }

    public final void aae(cxr cxr2) {
        this.akfx = cxr2;
    }
}

