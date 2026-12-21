// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pot
implements ChangeListener {
    final /* synthetic */ pon cawy;

    pot(pon pon2) {
        this.cawy = pon2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cawy.acw(new SFColorRGBA(this.cawy.cawi.getColor()));
        this.cawy.cawh.aab(this.cawy.cawi.getColor());
    }
}

