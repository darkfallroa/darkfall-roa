// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class ppb
implements ChangeListener {
    final /* synthetic */ poz caxs;

    ppb(poz poz2) {
        this.caxs = poz2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caxs.aad(new SFColor(this.caxs.caxm.getColor()));
        this.caxs.caxh.aab(this.caxs.caxm.getColor());
    }
}

