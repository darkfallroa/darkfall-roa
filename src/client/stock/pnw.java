// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pnw
implements ChangeListener {
    final /* synthetic */ pnv caup;

    pnw(pnv pnv2) {
        this.caup = pnv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caup.act(new SFColorRGBA(this.caup.cauo.getColor()));
        this.caup.cauh.aab(this.caup.cauo.getColor());
    }
}

