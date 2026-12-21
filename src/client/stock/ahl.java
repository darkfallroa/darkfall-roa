// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ahl {
    public int dhv = 0;
    public double dhw = 0.0;

    public boolean equals(Object object) {
        if (object instanceof ahl) {
            ahl ahl2 = (ahl)object;
            if (ahl2.dhv == this.dhv) {
                return true;
            }
        }
        return false;
    }

    public void reset() {
        this.dhv = 0;
        this.dhw = 0.0;
    }

    public String toString() {
        return "SFEventPropertyTimer: PropertyID=" + this.dhv + " Timeout=" + this.dhw;
    }
}

