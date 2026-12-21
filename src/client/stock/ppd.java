// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class ppd
implements ChangeListener {
    final /* synthetic */ poz caxu;

    ppd(poz poz2) {
        this.caxu = poz2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caxu.aaf(new SFColor(this.caxu.caxo.getColor()));
        this.caxu.caxj.aab(this.caxu.caxo.getColor());
    }
}

