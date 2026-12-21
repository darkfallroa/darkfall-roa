// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class lwr
implements ChangeListener {
    final /* synthetic */ kbo lzV;

    lwr(kbo kbo2) {
        this.lzV = kbo2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        kbo.e(this.lzV).gx(kbo.f(this.lzV).awL());
        if (kbo.f(this.lzV).awL()) {
            kbo.d(this.lzV).gs(false);
        }
        kbo.h(this.lzV).setEnabled(kbo.f(this.lzV).awL());
    }
}

