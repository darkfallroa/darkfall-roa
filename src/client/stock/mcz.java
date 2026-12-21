// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class mcz {
    protected int bjfg = 2;
    protected String bjfh = "";
    protected String bjfi = "";
    protected ngg bjfj = null;
    protected boolean yug = false;

    public abstract int qtc();

    public ngg qte() {
        return this.bjfj;
    }

    public void aag(ngg ngg2) {
        if (this.bjfj == null) {
            this.bjfj = ngg2;
        } else {
            nhv.brk("SFModulePipe: #ERROR#Cannot set new PipeKey!");
        }
    }

    public String qtf() {
        return this.bjfh;
    }

    public void blo(String string) {
        this.bjfh = string;
    }

    public String qtg() {
        return this.bjfi;
    }

    public void blp(String string) {
        this.bjfi = string;
    }

    public int qrn() {
        return this.bjfg;
    }

    protected void dmi(int n) {
        this.bjfg = n;
    }

    public void aus(boolean bl) {
        this.yug = bl;
    }

    public boolean btd() {
        return this.yug;
    }

    public abstract boolean isEmpty();

    public String toString() {
        return "SFModulePipe: Key = " + String.valueOf(this.bjfj) + ", InModule= " + this.bjfh + ", OutModule= " + this.bjfi;
    }

    public Object qth() {
        assert (false);
        return null;
    }
}

