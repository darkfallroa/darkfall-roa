// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lfp {
    private final dsj aER;
    private final eys eCI = new eys();
    private final eys kXL = new eys();
    private final hcz hLY = new gyj(this);
    private double Duration;

    public lfp(dsu dsu2) {
        this.aER = new dsj(dsu2);
    }

    public final boolean isStarted() {
        return this.aER.isStarted();
    }

    public final void aM(double d2) {
        this.Duration = d2;
        if (!this.aER.isStarted()) {
            this.oF(true);
            this.aER.start();
        }
        assert (this.aER.isStarted());
    }

    public final void stop() {
        if (this.aER.isStarted()) {
            this.oF(false);
            this.aER.stop();
            assert (!this.aER.isStarted());
        }
    }

    public final gve adX() {
        return this.eCI;
    }

    public final gve clf() {
        return this.kXL;
    }

    public final double getDuration() {
        return this.Duration;
    }

    public final double atY() {
        return this.aER.atY();
    }

    public final double atZ() {
        double d2 = this.aER.atZ();
        if (d2 > this.Duration) {
            d2 = this.Duration;
        }
        return d2;
    }

    protected void uq() {
        assert (this.isStarted());
        this.eCI.aKM();
    }

    protected void clg() {
        assert (!this.isStarted());
        this.kXL.aKM();
    }

    private void oF(boolean bl2) {
        this.aER.adX().a(bl2, this.hLY);
    }

    static /* synthetic */ dsj a(lfp lfp2) {
        return lfp2.aER;
    }

    static /* synthetic */ double b(lfp lfp2) {
        return lfp2.Duration;
    }
}

