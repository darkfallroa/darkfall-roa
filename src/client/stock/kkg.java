// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;

class kkg
implements ndk {
    static final /* synthetic */ boolean ayvl;
    final /* synthetic */ kkd ayvm;

    kkg(kkd kkd2) {
        this.ayvm = kkd2;
    }

    @Override
    public final void observeEvent() {
        if (!ayvl && !this.ayvm.Initialized) {
            throw new AssertionError();
        }
        SFRectangle sFRectangle = this.ayvm.ayvf.psk();
        this.ayvm.aaj(sFRectangle);
    }

    static {
        ayvl = !kkd.class.desiredAssertionStatus();
    }
}

