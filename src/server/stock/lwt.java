// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class lwt
implements ChangeListener {
    final /* synthetic */ kbo lzV;

    lwt(kbo kbo2) {
        this.lzV = kbo2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        kbo.e(this.lzV).gw(kbo.d(this.lzV).awL());
        if (kbo.d(this.lzV).awL()) {
            kbo.f(this.lzV).gs(false);
        }
        kbo.g(this.lzV).setEnabled(kbo.d(this.lzV).awL());
    }
}

