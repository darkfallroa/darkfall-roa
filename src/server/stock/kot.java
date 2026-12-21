// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class kot {
    protected int kFF = 2;
    protected String kFG = "";
    protected String kFH = "";
    protected ajo kFI = null;
    protected boolean bhw = false;

    public abstract int fa();

    public ajo cdF() {
        return this.kFI;
    }

    public void c(ajo ajo2) {
        if (this.kFI == null) {
            this.kFI = ajo2;
        } else {
            dkh.print("SFModulePipe: #ERROR#Cannot set new PipeKey!");
        }
    }

    public String cdG() {
        return this.kFG;
    }

    public void qy(String string) {
        this.kFG = string;
    }

    public String cdH() {
        return this.kFH;
    }

    public void qz(String string) {
        this.kFH = string;
    }

    public int getDirection() {
        return this.kFF;
    }

    protected void setDirection(int n2) {
        this.kFF = n2;
    }

    public void eO(boolean bl2) {
        this.bhw = bl2;
    }

    public boolean isLocked() {
        return this.bhw;
    }

    public abstract boolean isEmpty();

    public String toString() {
        return "SFModulePipe: Key = " + this.kFI + ", InModule= " + this.kFG + ", OutModule= " + this.kFH;
    }

    public Object aRn() {
        assert (false);
        return null;
    }
}

