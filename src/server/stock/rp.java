// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class rp
implements ChangeListener {
    final /* synthetic */ cdi Md;

    rp(cdi cdi2) {
        this.Md = cdi2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        cdi.b(this.Md, cdi.d(this.Md).getValue());
    }
}

