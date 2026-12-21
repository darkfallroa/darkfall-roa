// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ro
implements ChangeListener {
    final /* synthetic */ cdi Md;

    ro(cdi cdi2) {
        this.Md = cdi2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        cdi.a(this.Md, cdi.c(this.Md).getValue());
    }
}

