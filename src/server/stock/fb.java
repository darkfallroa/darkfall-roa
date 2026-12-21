// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class fb
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ins hh;

    fb(ins ins2) {
        this.hh = ins2;
    }

    @Override
    public final void w() {
        double d2 = ins.a(this.hh).atZ();
        double d3 = d2 * (double)this.hh.fvt.btd();
        d3 = Math.abs(Math.sin(d3));
        float f2 = (float)d3;
        if ((f2 *= 1.5f) > 1.0f) {
            f2 = 1.0f;
        }
        if (!(s || f2 >= 0.0f && f2 <= 1.0f)) {
            throw new AssertionError();
        }
        ins.b(this.hh).b(new SFColorRGBA(1.0f, 1.0f, 1.0f, f2));
    }

    static {
        s = !ins.class.desiredAssertionStatus();
    }
}

