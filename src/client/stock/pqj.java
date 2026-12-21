// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pqj
implements ChangeListener {
    final /* synthetic */ ppv cbce;

    pqj(ppv ppv2) {
        this.cbce = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbce.add(new SFColorRGBA(this.cbce.cbbo.getColor()));
        this.cbce.cbbm.aab(this.cbce.cbbo.getColor());
    }
}

