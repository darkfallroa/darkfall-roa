// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cla {
    public final int pwx;
    public final double pwy;

    private cla() {
        this.pwx = 0;
        this.pwy = 0.0;
    }

    public String getName() {
        return nnk.dzk(this.pwx);
    }

    public cla(int n, double d) {
        this.pwx = n;
        this.pwy = d;
    }

    public String toString() {
        return "[" + String.format("%1.2f", this.pwy) + "] " + this.getName();
    }
}

