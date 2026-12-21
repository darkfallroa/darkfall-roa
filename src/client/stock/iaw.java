// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class iaw
implements ndk {
    static final /* synthetic */ boolean apmb;
    final /* synthetic */ iav apmc;

    iaw(iav iav2) {
        this.apmc = iav2;
    }

    @Override
    public final void observeEvent() {
        double d = this.apmc.apkk.skn();
        double d2 = d * (double)this.apmc.axfv.ozm();
        d2 = Math.abs(Math.sin(d2));
        float f = (float)d2;
        if ((f *= 1.5f) > 1.0f) {
            f = 1.0f;
        }
        if (!(apmb || f >= 0.0f && f <= 1.0f)) {
            throw new AssertionError();
        }
        this.apmc.apki.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
    }

    static {
        apmb = !iav.class.desiredAssertionStatus();
    }
}

