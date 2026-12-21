// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class fwt
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ eha gXi;

    fwt(eha eha2) {
        this.gXi = eha2;
    }

    @Override
    public final void w() {
        double d2 = eha.a(this.gXi).atZ();
        this.gXi.cM().byg.getClass();
        double d3 = d2 * 5.0;
        d3 = Math.sin(d3);
        d3 = Math.abs(d3);
        float f2 = (float)d3;
        f2 *= 1.5f;
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (!(s || f2 >= 0.0f && f2 <= 1.0f)) {
            throw new AssertionError();
        }
        eha.b(this.gXi).b(new SFColorRGBA(1.0f, 1.0f, 1.0f, f2));
    }

    static {
        s = !eha.class.desiredAssertionStatus();
    }
}

