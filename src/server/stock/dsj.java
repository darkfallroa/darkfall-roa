// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dsj {
    private static final djs Out = djs.esX;
    private final dsu JP;
    private final eys eCI = new eys();
    private boolean aAG;
    private double TimeStarted;
    private final hcz eCJ = new fag(this);

    public dsj(dsu dsu2) {
        assert (dsu2 != null);
        this.JP = dsu2;
    }

    public final gve adX() {
        return this.eCI;
    }

    public final boolean isStarted() {
        return this.aAG;
    }

    public final void setStarted(boolean bl2) {
        assert (bl2 != this.aAG);
        this.aAG = bl2;
        this.aua();
    }

    public final void start() {
        this.setStarted(true);
    }

    public final void stop() {
        this.setStarted(false);
    }

    public final void reset() {
        this.TimeStarted = this.JP.auk();
    }

    public final double atY() {
        return this.TimeStarted;
    }

    public final double atZ() {
        double d2 = this.JP.auk() - this.TimeStarted;
        assert (d2 >= 0.0);
        return d2;
    }

    protected void aua() {
        this.JP.aun().a(this.aAG, this.eCJ);
        if (this.aAG) {
            this.reset();
        }
    }

    protected void uq() {
        assert (this.aAG);
        this.eCI.aKM();
    }

    static /* synthetic */ boolean a(dsj dsj2) {
        return dsj2.aAG;
    }

    static /* synthetic */ dsu b(dsj dsj2) {
        return dsj2.JP;
    }

    static /* synthetic */ double c(dsj dsj2) {
        return dsj2.TimeStarted;
    }

    static {
        kax.bz(Out);
    }
}

