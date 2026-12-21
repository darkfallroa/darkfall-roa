// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class gwy {
    public static final xr bK = xr.Xf;
    private final lfp hLX;
    private final hcz hLY = new gxm(this);
    private final hcz hLZ = new gxn(this);
    private iiv bd;
    private int hMa;
    private double Duration;
    private double hMb;
    private float hMc;
    private float hMd;

    public gwy(dsu dsu2) {
        this.hLX = new lfp(dsu2);
    }

    public final void a(eqi eqi2, int n2, double d2, float f2, float f3) {
        assert (this.bd == null);
        assert (eqi2 != null);
        assert ((double)n2 > 0.0);
        assert (d2 > 0.0);
        this.bd = new iiv(null);
        this.s(eqi2);
        this.hMa = n2;
        this.hMb = d2;
        this.hMc = f2;
        this.hMd = f3;
        this.bd.T(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.hMc));
        this.Duration = (double)this.hMa * this.hMb;
        assert (this.Duration > 0.0);
        this.hLX.aM(this.Duration);
        this.d(true);
    }

    private void s(eqi eqi2) {
        if (eqi2 instanceof ifs) {
            ifs ifs2 = (ifs)eqi2;
            this.bd.a(true, ifs2);
        }
        if (eqi2 instanceof alc) {
            for (eqi eqi3 : ((alc)eqi2).yk()) {
                this.s(eqi3);
            }
        }
    }

    private void detach() {
        this.d(false);
        this.bd.cleanup();
        this.bd = null;
    }

    private void d(boolean bl2) {
        this.hLX.adX().a(bl2, this.hLY);
        this.hLX.clf().a(bl2, this.hLZ);
    }

    static /* synthetic */ lfp a(gwy gwy2) {
        return gwy2.hLX;
    }

    static /* synthetic */ iiv b(gwy gwy2) {
        return gwy2.bd;
    }

    static /* synthetic */ double c(gwy gwy2) {
        return gwy2.Duration;
    }

    static /* synthetic */ double d(gwy gwy2) {
        return gwy2.hMb;
    }

    static /* synthetic */ float e(gwy gwy2) {
        return gwy2.hMc;
    }

    static /* synthetic */ float f(gwy gwy2) {
        return gwy2.hMd;
    }

    static /* synthetic */ void g(gwy gwy2) {
        gwy2.detach();
    }
}

