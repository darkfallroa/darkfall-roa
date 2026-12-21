// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

class kcf
implements ndk {
    static final /* synthetic */ boolean axnu;
    final /* synthetic */ kce axnv;

    kcf(kce kce2) {
        this.axnv = kce2;
    }

    @Override
    public final void observeEvent() {
        if (!axnu && !this.axnv.amkw) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList(this.axnv.axnr);
        for (ndk ndk2 : arrayList) {
            ndk2.observeEvent();
        }
        if (!this.axnv.axns) {
            this.axnv.axnp.aiv(this.axnv.axno.otz());
            this.axnv.axns = true;
        }
    }

    static {
        axnu = !kce.class.desiredAssertionStatus();
    }
}

