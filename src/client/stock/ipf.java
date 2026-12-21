// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class ipf
implements ndk {
    static final /* synthetic */ boolean arjy;
    final /* synthetic */ ipe arjz;

    ipf(ipe ipe2) {
        this.arjz = ipe2;
    }

    @Override
    public final void observeEvent() {
        if (!arjy && !this.arjz.Initialized) {
            throw new AssertionError();
        }
        if (!arjy && !this.arjz.arjm.skp()) {
            throw new AssertionError();
        }
        double d = this.arjz.arjr;
        double d2 = this.arjz.arjm.skv();
        if (!(arjy || d2 >= 0.0 && d2 <= d)) {
            throw new AssertionError((Object)(d2 + ", " + d));
        }
        double d3 = d2 / d;
        if (!(arjy || d3 >= 0.0 && d3 <= 1.0)) {
            throw new AssertionError(d3);
        }
        this.arjz.abf(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d3));
        this.arjz.arin.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d3));
    }

    static {
        arjy = !ipe.class.desiredAssertionStatus();
    }
}

