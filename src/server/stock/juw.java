// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class juw
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    juw(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.e(this.Lp, new SFColorRGBA(ayl.n(this.Lp).getColor()));
        ayl.o(this.Lp).setColor(ayl.n(this.Lp).getColor());
    }
}

