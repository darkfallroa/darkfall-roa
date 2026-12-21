// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dut
extends dzl {
    public int aeb;
    public int aec;
    public int aed;
    public int aee;
    public int aef;
    public int aeg;
    public ckx eHm = new ckx();

    @Override
    public Object clone() {
        dut dut2 = (dut)super.clone();
        dut2.eHm = (ckx)this.eHm.clone();
        return dut2;
    }

    public void a(abp abp2) {
        this.pb(abp2.aeb);
        this.pc(abp2.aec);
        this.pd(abp2.aed);
        this.pe(abp2.aee);
        this.pf(abp2.aef);
        this.pg(abp2.aeg);
    }

    public void pb(int n2) {
        this.aeb = n2;
        if (this.aeb > this.eHm.dIe) {
            this.eHm.dIe = this.aeb;
        }
    }

    public void pc(int n2) {
        this.aec = n2;
        if (this.aec > this.eHm.dIf) {
            this.eHm.dIf = this.aec;
        }
    }

    public void pd(int n2) {
        this.aed = n2;
        if (this.aed > this.eHm.dIg) {
            this.eHm.dIg = this.aed;
        }
    }

    public void pe(int n2) {
        this.aee = n2;
        if (this.aee > this.eHm.dIh) {
            this.eHm.dIh = this.aee;
        }
    }

    public void pf(int n2) {
        this.aef = n2;
        if (this.aef > this.eHm.dIi) {
            this.eHm.dIi = this.aef;
        }
    }

    public void pg(int n2) {
        this.aeg = n2;
        if (this.aeg > this.eHm.dIj) {
            this.eHm.dIj = this.aeg;
        }
    }
}

