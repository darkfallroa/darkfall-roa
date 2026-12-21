// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class blx
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eqs cDU;

    blx(eqs eqs2) {
        this.cDU = eqs2;
    }

    @Override
    public final void w() {
        if (!eqs.a(this.cDU)) {
            return;
        }
        double d2 = eqs.b(this.cDU).atZ();
        double d3 = d2 * (double)this.cDU.fvt.btd();
        d3 = Math.abs(Math.sin(d3));
        float f2 = (float)d3;
        if ((f2 *= 1.5f) > 1.0f) {
            f2 = 1.0f;
        }
        if (!(s || f2 >= 0.0f && f2 <= 1.0f)) {
            throw new AssertionError();
        }
        eqs.c(this.cDU).b(new SFColorRGBA(1.0f, 1.0f, 1.0f, f2));
    }

    static {
        s = !eqs.class.desiredAssertionStatus();
    }
}

