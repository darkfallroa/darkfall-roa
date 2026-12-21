// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class amz
implements ChangeListener {
    final /* synthetic */ drp aJc;

    amz(drp drp2) {
        this.aJc = drp2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        drp.a(this.aJc, new SFColorRGBA(drp.a(this.aJc).getColor()));
        drp.b(this.aJc).setColor(drp.a(this.aJc).getColor());
    }
}

