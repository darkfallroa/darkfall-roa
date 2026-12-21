// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lz {
    public int tj = 0;
    public double mM = 0.0;

    public boolean equals(Object object) {
        if (object instanceof lz) {
            lz lz2 = (lz)object;
            if (lz2.tj == this.tj) {
                return true;
            }
        }
        return false;
    }

    public void reset() {
        this.tj = 0;
        this.mM = 0.0;
    }

    public String toString() {
        return "SFEventPropertyTimer: PropertyID=" + this.tj + " Timeout=" + this.mM;
    }
}

