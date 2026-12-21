// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class dak {
    private List tcg;
    private double tch = -1.0;
    private double tci = 0.0;

    public List hzg() {
        return this.tcg;
    }

    public double hzh() {
        return this.tci;
    }

    public double hzi() {
        return this.tch;
    }

    public dak(List list, double d, double d2) {
        this.tcg = list;
        this.tch = d;
        this.tci = d2;
    }

    public boolean hzj() {
        niu niu2 = niu.six();
        float f = niu2.dxw(1);
        return (double)f <= this.tci;
    }

    public dak afd(double d) {
        return new dak(this.tcg, d, this.tci);
    }
}

