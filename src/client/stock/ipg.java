// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class ipg
implements ndk {
    static final /* synthetic */ boolean arka;
    final /* synthetic */ ipe arkb;

    ipg(ipe ipe2) {
        this.arkb = ipe2;
    }

    @Override
    public final void observeEvent() {
        if (!arka && !this.arkb.Initialized) {
            throw new AssertionError();
        }
        if (!arka && !this.arkb.arjn.skp()) {
            throw new AssertionError();
        }
        double d = this.arkb.arjs;
        double d2 = this.arkb.arjn.skv();
        if (!(arka || d2 >= 0.0 && d2 <= d)) {
            throw new AssertionError((Object)(d2 + ", " + d));
        }
        double d3 = 1.0 - d2 / d;
        if (!(arka || d3 >= 0.0 && d3 <= 1.0)) {
            throw new AssertionError(d3);
        }
        this.arkb.abf(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d3));
        this.arkb.arin.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d3));
    }

    static {
        arka = !ipe.class.desiredAssertionStatus();
    }
}

