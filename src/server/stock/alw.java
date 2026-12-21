// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class alw
implements ChangeListener {
    final /* synthetic */ dxd aHr;

    alw(dxd dxd2) {
        this.aHr = dxd2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        dxd.c(this.aHr, new SFColor(dxd.e(this.aHr).getColor()));
        dxd.f(this.aHr).setColor(dxd.e(this.aHr).getColor());
    }
}

