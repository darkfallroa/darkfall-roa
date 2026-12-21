// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lbp
extends jac
implements hbm {
    public SFGUID fip = null;
    public SFGUID eKK = null;
    public int fiq = 0;
    public int bu = -1;
    public int dFM = -1;

    lbp() {
        super(17409);
    }

    public SFGUID aBJ() {
        return this.fip;
    }

    public void gb(SFGUID sFGUID) {
        this.fip = sFGUID;
    }

    public SFGUID aBI() {
        return this.eKK;
    }

    public void ga(SFGUID sFGUID) {
        this.eKK = sFGUID;
    }

    public int aBH() {
        return this.fiq;
    }

    public void qf(int n2) {
        this.fiq = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int getRaceType() {
        return this.dFM;
    }

    public void IM(int n2) {
        this.dFM = n2;
    }
}

