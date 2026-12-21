// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pnt
implements ChangeListener {
    final /* synthetic */ pnq caue;

    pnt(pnq pnq2) {
        this.caue = pnq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caue.acr(new SFColorRGBA(this.caue.catx.getColor()));
        this.caue.caty.aab(this.caue.catx.getColor());
    }
}

