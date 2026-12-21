// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class dlz
extends AbstractAction {
    final /* synthetic */ cvi evC;

    dlz(cvi cvi2) {
        this.evC = cvi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        eoe[] eoeArray = cvi.f(this.evC).toArray(new eoe[cvi.f(this.evC).size()]);
        cvi.i(this.evC).a(eoeArray);
        this.evC.setVisible(false);
    }
}

