// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pqk
implements ChangeListener {
    final /* synthetic */ ppv cbcf;

    pqk(ppv ppv2) {
        this.cbcf = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcf.cbbn.aab(this.cbcf.cbbp.getColor());
        this.cbcf.ade(new SFColorRGBA(this.cbcf.cbbp.getColor()));
    }
}

