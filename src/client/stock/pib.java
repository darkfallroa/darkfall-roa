// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pib
implements ChangeListener {
    final /* synthetic */ pia cafq;

    pib(pia pia2) {
        this.cafq = pia2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cafq.acq(new SFColorRGBA(this.cafq.cafl.getColor()));
        this.cafq.cafn.aab(this.cafq.cafl.getColor());
    }
}

