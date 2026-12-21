// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class qr
implements ChangeListener {
    final /* synthetic */ ayl Lp;

    qr(ayl ayl2) {
        this.Lp = ayl2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        ayl.a(this.Lp, new SFColorRGBA(ayl.b(this.Lp).getColor()));
        ayl.c(this.Lp).setColor(ayl.b(this.Lp).getColor());
    }
}

