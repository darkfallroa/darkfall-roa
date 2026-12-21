// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dbh
implements ChangeListener {
    private lza cpo;
    final /* synthetic */ dxd aHr;

    public dbh(dxd dxd2, lza lza2) {
        this.aHr = dxd2;
        this.cpo = lza2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        Color color = this.cpo.getColor();
        dkh.c(3, "Color!", "New Color is:" + color);
    }
}

