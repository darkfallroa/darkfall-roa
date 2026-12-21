// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class hxb
implements ndk {
    final /* synthetic */ hxa aoyj;

    hxb(hxa hxa2) {
        this.aoyj = hxa2;
    }

    @Override
    public final void observeEvent() {
        double d = this.aoyj.aoyb.skn() * 4.0;
        boolean bl = false;
        if (d > 1.0) {
            this.aoyj.aoyb.skl();
            d = 1.0;
            bl = true;
        }
        this.aoyj.aoyh.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d));
        if (bl) {
            this.aoyj.mqq();
        }
    }
}

