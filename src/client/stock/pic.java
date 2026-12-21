// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pic
implements ChangeListener {
    final /* synthetic */ pia cafr;

    pic(pia pia2) {
        this.cafr = pia2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cafr.baj(this.cafr.cafp.cod());
    }
}

