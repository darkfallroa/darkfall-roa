// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hdz
implements Comparable {
    private final bkv cvq;
    private final boolean hVu;
    private final eys hVv = new eys();
    private double btd;
    private double Duration;
    private boolean aAG;

    public hdz(bkv bkv2, boolean bl2) {
        assert (bkv2 != null);
        this.cvq = bkv2;
        this.hVu = bl2;
    }

    public final boolean isPeriodic() {
        return this.hVu;
    }

    public final double boZ() {
        return this.btd;
    }

    public final double getDuration() {
        return this.Duration;
    }

    public final void setDuration(double d2) {
        this.Duration = d2;
    }

    public final boolean isStarted() {
        return this.aAG;
    }

    public final gve bpa() {
        return this.hVv;
    }

    public final void aM(double d2) {
        assert (!this.aAG);
        this.Duration = d2;
        this.btd = this.cvq.JP.auk() + this.Duration;
        this.cvq.a(this);
        this.aAG = true;
    }

    public final void aN(double d2) {
        if (this.aAG) {
            this.stop();
        }
        this.aM(d2);
    }

    public final void stop() {
        assert (this.aAG);
        this.cvq.b(this);
        this.aAG = false;
    }

    public final int c(hdz hdz2) {
        double d2 = this.btd - hdz2.btd;
        if (d2 < 0.0) {
            return -1;
        }
        if (d2 > 0.0) {
            return 1;
        }
        return 0;
    }

    protected final void bpb() {
        this.hVv.aKM();
        if (this.hVu) {
            this.btd = this.cvq.JP.auk() + this.Duration;
        }
    }
}

