// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class kxc
implements ndk {
    static final /* synthetic */ boolean basc;
    final /* synthetic */ kxb basd;

    kxc(kxb kxb2) {
        this.basd = kxb2;
    }

    @Override
    public final void observeEvent() {
        if (!this.basd.Initialized) {
            return;
        }
        double d = this.basd.baqm.skn();
        double d2 = d * (double)this.basd.axfv.ozm();
        d2 = Math.abs(Math.sin(d2));
        float f = (float)d2;
        if ((f *= 1.5f) > 1.0f) {
            f = 1.0f;
        }
        if (!(basc || f >= 0.0f && f <= 1.0f)) {
            throw new AssertionError();
        }
        this.basd.baql.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
    }

    static {
        basc = !kxb.class.desiredAssertionStatus();
    }
}

