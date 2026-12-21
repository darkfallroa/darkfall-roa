// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fyd {
    private int Ys = 0;
    private int Yr = 0;

    public fyd(int n2, int n3) {
        this.Ys = n2;
        this.Yr = n3;
    }

    public fyd(fyd fyd2) {
        this.Ys = fyd2.Ys;
        this.Yr = fyd2.Yr;
    }

    public int aYG() {
        return this.Ys;
    }

    public int aYH() {
        return this.Yr;
    }

    public fyd aYI() {
        return new fyd(this.Ys, this.Yr);
    }

    public boolean equals(Object object) {
        fyd fyd2;
        return object instanceof fyd && this.Ys == (fyd2 = (fyd)object).aYG() && this.Yr == fyd2.aYH();
    }

    public int hashCode() {
        return this.Ys | this.Yr;
    }

    public String toString() {
        return "SFBobberKey: MovementMode=" + this.Ys + " PostureMode=" + this.Yr;
    }
}

