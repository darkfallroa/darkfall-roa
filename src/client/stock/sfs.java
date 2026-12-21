// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class sfs {
    private boolean cvhb;
    private boolean cvhc;

    public boolean yks() {
        return this.cvhb || this.cvhc;
    }

    public void ykt() {
        this.cvhb = true;
        this.cvhc = false;
    }

    public boolean yku() {
        if (this.yks()) {
            return false;
        }
        this.cvhc = true;
        return true;
    }

    public boolean ykv() {
        if (!this.cvhc || this.cvhb) {
            return false;
        }
        this.clear();
        return true;
    }

    public void clear() {
        this.cvhb = false;
        this.cvhc = false;
    }
}

