// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofy
implements ChangeListener {
    final /* synthetic */ ofm bxbg;

    ofy(ofm ofm2) {
        this.bxbg = ofm2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxbg.bxap.bpw(this.bxbg.bxae.isSelected());
    }
}

