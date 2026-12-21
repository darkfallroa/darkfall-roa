// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dbu
extends dzl {
    public int emr;
    public int ems;
    public int emt;
    public int emu;
    public eom emv = new eom();

    @Override
    public Object clone() {
        dbu dbu2 = (dbu)super.clone();
        dbu2.emv = (eom)this.emv.clone();
        return dbu2;
    }

    public void nh(int n2) {
        this.emr = n2;
        this.emv.qY(n2);
    }

    public void ni(int n2) {
        this.ems = n2;
        this.emv.qZ(n2);
    }

    public void nj(int n2) {
        this.emt = n2;
        this.emv.ra(n2);
    }

    public void nk(int n2) {
        this.emu = n2;
        this.emv.rb(n2);
    }
}

