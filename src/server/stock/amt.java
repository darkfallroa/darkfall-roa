// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class amt
implements ChangeListener {
    final /* synthetic */ drp aJc;

    amt(drp drp2) {
        this.aJc = drp2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        drp.b(this.aJc, new SFColorRGBA(drp.c(this.aJc).getColor()));
        drp.d(this.aJc).setColor(drp.c(this.aJc).getColor());
    }
}

