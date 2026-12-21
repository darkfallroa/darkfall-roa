// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class aly
implements ChangeListener {
    final /* synthetic */ dxd aHr;

    aly(dxd dxd2) {
        this.aHr = dxd2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        dxd.a(this.aHr, new SFColor(dxd.a(this.aHr).getColor()));
        dxd.b(this.aHr).setColor(dxd.a(this.aHr).getColor());
    }
}

