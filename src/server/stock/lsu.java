// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lsu
implements dsu {
    private final eys ltB = new eys();
    private final eys[] ltC = new eys[]{new eys(), new eys()};
    private double aye;
    private double FrameTime;
    private int ltD;
    private int ltE;

    public final void b(double d2, double d3, int n2) {
        this.aye = d2;
        this.FrameTime = d3;
        this.ltD = n2;
        this.ltB.aKM();
        eys eys2 = this.ltC[this.ltE];
        this.ltE = this.ltE + 1 & 1;
        eys2.hV(true);
    }

    @Override
    public double auk() {
        return this.aye;
    }

    @Override
    public double aul() {
        return this.FrameTime;
    }

    @Override
    public int aum() {
        return this.ltD;
    }

    @Override
    public gve aun() {
        return this.ltB;
    }

    @Override
    public void a(hcz hcz2) {
        eys eys2 = this.ltC[this.ltE];
        if (eys2.a(hcz2)) {
            return;
        }
        eys2.a(true, hcz2);
    }
}

