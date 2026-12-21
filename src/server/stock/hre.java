// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hre {
    protected static djs Out = djs.esX;
    private final lfp ivn;
    private final eys eCI = new eys();
    private final eys ivo = new eys();
    private double ivp;
    private double ivq;
    private double ivr;
    private final hcz hLY = new cvj(this);
    private final hcz hLZ = new cvg(this);

    public hre(dsu dsu2) {
        this.ivn = new lfp(dsu2);
    }

    public gve adX() {
        return this.eCI;
    }

    public gve adY() {
        return this.ivo;
    }

    public final boolean isStarted() {
        return this.ivn.isStarted();
    }

    public final void f(double d2, double d3, double d4) {
        assert (d4 >= 0.0);
        this.ivp = d2;
        this.ivq = d3;
        if (this.ivn.isStarted()) {
            if (!hkv.d(this.ivn.getDuration(), d4)) {
                this.ivn.stop();
                this.ivn.aM(d4);
            }
        } else {
            this.d(true);
            this.ivn.aM(d4);
        }
        assert (this.ivn.isStarted());
    }

    public final double buh() {
        return this.ivq;
    }

    public final void bui() {
        assert (this.ivn.isStarted());
        this.ivr = this.ivq;
        this.eCI.aKM();
        if (this.ivn.isStarted()) {
            this.stop();
            assert (!this.ivn.isStarted());
        }
        this.ivo.aKM();
        assert (!this.ivn.isStarted());
    }

    public final void stop() {
        assert (this.ivn.isStarted());
        this.ivn.stop();
        this.d(false);
        assert (!this.ivn.isStarted());
    }

    public final double aci() {
        assert (this.ivn.isStarted());
        return this.ivr;
    }

    private void d(boolean bl2) {
        this.ivn.adX().a(bl2, this.hLY);
        this.ivn.clf().a(bl2, this.hLZ);
    }

    static /* synthetic */ lfp a(hre hre2) {
        return hre2.ivn;
    }

    static /* synthetic */ double a(hre hre2, double d2) {
        hre2.ivr = d2;
        return hre2.ivr;
    }

    static /* synthetic */ double b(hre hre2) {
        return hre2.ivp;
    }

    static /* synthetic */ double c(hre hre2) {
        return hre2.ivq;
    }

    static /* synthetic */ eys d(hre hre2) {
        return hre2.eCI;
    }

    static /* synthetic */ eys e(hre hre2) {
        return hre2.ivo;
    }

    static /* synthetic */ void a(hre hre2, boolean bl2) {
        hre2.d(bl2);
    }
}

