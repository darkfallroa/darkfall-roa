// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class drz
implements ChangeListener {
    private lza cpo;
    final /* synthetic */ drp aJc;

    public drz(drp drp2, lza lza2) {
        this.aJc = drp2;
        this.cpo = lza2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        Color color = this.cpo.getColor();
    }
}

