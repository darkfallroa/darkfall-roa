// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class gxm
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gwy hMF;

    gxm(gwy gwy2) {
        this.hMF = gwy2;
    }

    @Override
    public final void w() {
        if (!s && !gwy.a(this.hMF).isStarted()) {
            throw new AssertionError();
        }
        if (!s && gwy.b(this.hMF) == null) {
            throw new AssertionError();
        }
        double d2 = gwy.a(this.hMF).atZ();
        if (!(s || d2 >= 0.0 && d2 <= gwy.c(this.hMF))) {
            throw new AssertionError();
        }
        double d3 = Math.cos(d2 / gwy.d(this.hMF) * Math.PI);
        if (!(s || d3 >= -1.0 && d3 <= 1.0)) {
            throw new AssertionError();
        }
        d3 = (1.0 + d3) / 2.0;
        d3 = (double)gwy.e(this.hMF) + d3 * (double)(gwy.f(this.hMF) - gwy.e(this.hMF));
        if (!(s || d3 >= (double)gwy.e(this.hMF) && d3 <= (double)gwy.f(this.hMF))) {
            throw new AssertionError();
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d3, true);
        gwy.b(this.hMF).T(sFColorRGBA);
    }

    static {
        s = !gwy.class.desiredAssertionStatus();
    }
}

