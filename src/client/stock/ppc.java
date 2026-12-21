// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColor;

class ppc
implements ChangeListener {
    final /* synthetic */ poz caxt;

    ppc(poz poz2) {
        this.caxt = poz2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caxt.aae(new SFColor(this.caxt.caxn.getColor()));
        this.caxt.caxi.aab(this.caxt.caxn.getColor());
    }
}

