// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class csw
extends czn {
    private double iX = 0.0;

    public csw() {
        super(5);
    }

    public double getValue() {
        return this.iX;
    }

    public void Y(double d2) {
        this.iX = d2;
    }

    public String toString() {
        return Double.toString(this.getValue());
    }
}

