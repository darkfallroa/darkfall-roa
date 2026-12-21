// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class qh
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qh(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.b(this.Lp, new SFColorRGBA(ayl.e(this.Lp).getColor()));
        ayl.f(this.Lp).setColor(ayl.e(this.Lp).getColor());
    }
}

