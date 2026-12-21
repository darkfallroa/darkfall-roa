// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fpb
extends fpc
implements ekp {
    private int nhn = -1;
    public SFGUID ahxc;
    public cvk ahxd;

    fpb() {
        super(25346);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public final SFGUID lcj() {
        return this.ahxc;
    }

    public final void bhk(SFGUID sFGUID) {
        this.ahxc = sFGUID;
    }

    public final cvk lck() {
        return this.ahxd;
    }

    public final void aae(cvk cvk2) {
        this.ahxd = cvk2;
    }
}

