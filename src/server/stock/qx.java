// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class qx
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qx(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.d(this.Lp, new SFColorRGBA(ayl.k(this.Lp).getColor()));
        ayl.l(this.Lp).setColor(ayl.k(this.Lp).getColor());
    }
}

