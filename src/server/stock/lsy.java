// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class lsy
implements ChangeListener {
    final /* synthetic */ bcf lqI;

    lsy(bcf bcf2) {
        this.lqI = bcf2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bcf.a(this.lqI, new SFColorRGBA(bcf.h(this.lqI).getColor()));
        bcf.i(this.lqI).setColor(bcf.h(this.lqI).getColor());
    }
}

