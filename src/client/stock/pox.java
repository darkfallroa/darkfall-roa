// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pox
implements ChangeListener {
    final /* synthetic */ pon caxc;

    pox(pon pon2) {
        this.caxc = pon2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caxc.acy(new SFColorRGBA(this.caxc.cawo.getColor()));
        this.caxc.cawn.aab(this.caxc.cawo.getColor());
    }
}

