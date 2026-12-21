// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class alx
implements ChangeListener {
    final /* synthetic */ dxd aHr;

    alx(dxd dxd2) {
        this.aHr = dxd2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        dxd.b(this.aHr, new SFColor(dxd.c(this.aHr).getColor()));
        dxd.d(this.aHr).setColor(dxd.c(this.aHr).getColor());
    }
}

