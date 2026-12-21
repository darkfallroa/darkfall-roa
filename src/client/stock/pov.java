// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pov
implements ChangeListener {
    final /* synthetic */ pon caxa;

    pov(pon pon2) {
        this.caxa = pon2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caxa.acx(new SFColorRGBA(this.caxa.cawl.getColor()));
        this.caxa.cawk.aab(this.caxa.cawl.getColor());
    }
}

