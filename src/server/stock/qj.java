// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class qj
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qj(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.c(this.Lp, new SFColorRGBA(ayl.h(this.Lp).getColor()));
        ayl.i(this.Lp).setColor(ayl.h(this.Lp).getColor());
    }
}

