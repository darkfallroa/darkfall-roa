// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class gab
implements ChangeListener {
    final /* synthetic */ irk hbE;

    gab(irk irk2) {
        this.hbE = irk2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        irk.a(this.hbE, new SFColorRGBA(irk.b(this.hbE).getColor()));
        irk.c(this.hbE).setColor(irk.b(this.hbE).getColor());
    }
}

