// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgk
extends kfe
implements hbm {
    public int bu = -1;
    public SFGUID Xd = null;
    public fwj hXb = null;

    hgk() {
        super(19458);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID pR() {
        return this.Xd;
    }

    public void aw(SFGUID sFGUID) {
        this.Xd = sFGUID;
    }

    public fwj bpJ() {
        return this.hXb;
    }

    public void d(fwj fwj2) {
        this.hXb = fwj2;
    }
}

