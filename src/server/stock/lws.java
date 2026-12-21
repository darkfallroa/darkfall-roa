// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class lws
implements ChangeListener {
    final /* synthetic */ kbo lzV;

    lws(kbo kbo2) {
        this.lzV = kbo2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        kbo.c(this.lzV, kbo.c(this.lzV).getValue());
    }
}

