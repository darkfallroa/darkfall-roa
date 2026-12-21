// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cwz {
    public final int UL;
    public final double aLe;

    private cwz() {
        this.UL = 0;
        this.aLe = 0.0;
    }

    public String getName() {
        return byg.ku(this.UL);
    }

    public cwz(int n2, double d2) {
        this.UL = n2;
        this.aLe = d2;
    }

    public String toString() {
        return "[" + String.format("%1.2f", this.aLe) + "] " + this.getName();
    }
}

