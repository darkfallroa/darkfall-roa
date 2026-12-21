// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class lqa
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ ixe lqV;

    lqa(ixe ixe2) {
        this.lqV = ixe2;
    }

    @Override
    public final void w() {
        if (!s && !ixe.a(this.lqV)) {
            throw new AssertionError();
        }
        if (!s && !ixe.d(this.lqV).isStarted()) {
            throw new AssertionError();
        }
        double d2 = ixe.e(this.lqV);
        double d3 = ixe.d(this.lqV).atZ();
        if (!(s || d3 >= 0.0 && d3 <= d2)) {
            throw new AssertionError((Object)(d3 + ", " + d2));
        }
        double d4 = 1.0 - d3 / d2;
        if (!(s || d4 >= 0.0 && d4 <= 1.0)) {
            throw new AssertionError(d4);
        }
        this.lqV.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d4));
    }

    static {
        s = !ixe.class.desiredAssertionStatus();
    }
}

