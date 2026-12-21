// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nkq
implements Comparable {
    private final nkr btyx;
    private final boolean btyy;
    private final nfo btyz = new nfo();
    private double ogo;
    private double Duration;
    private boolean ypm;

    public nkq(nkr nkr2, boolean bl) {
        assert (nkr2 != null);
        this.btyx = nkr2;
        this.btyy = bl;
    }

    public final boolean skx() {
        return this.btyy;
    }

    public final double sky() {
        return this.ogo;
    }

    public final double skz() {
        return this.Duration;
    }

    public final void aiv(double d) {
        this.Duration = d;
    }

    public final boolean sla() {
        return this.ypm;
    }

    public final ndi slb() {
        return this.btyz;
    }

    public final void aiw(double d) {
        assert (!this.ypm);
        this.Duration = d;
        this.ogo = this.btyx.btzc.ryj() + this.Duration;
        this.btyx.aab(this);
        this.ypm = true;
    }

    public final void aix(double d) {
        if (this.ypm) {
            this.slc();
        }
        this.aiw(d);
    }

    public final void slc() {
        assert (this.ypm);
        this.btyx.aac(this);
        this.ypm = false;
    }

    public final int aaa(nkq nkq2) {
        double d = this.ogo - nkq2.ogo;
        if (d < 0.0) {
            return -1;
        }
        if (d > 0.0) {
            return 1;
        }
        return 0;
    }

    protected final void sld() {
        this.btyz.say();
        if (this.btyy) {
            this.ogo = this.btyx.btzc.ryj() + this.Duration;
        }
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((nkq)object);
    }
}

