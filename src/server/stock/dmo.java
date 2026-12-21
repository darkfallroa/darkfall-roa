// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class dmo
extends AbstractAction {
    final /* synthetic */ cvi evC;

    dmo(cvi cvi2) {
        this.evC = cvi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        eoe eoe2 = (eoe)cvi.h(this.evC).getSelectedValue();
        if (eoe2 == null) {
            return;
        }
        int n2 = cvi.h(this.evC).getSelectedIndex();
        cvi.f(this.evC).remove(n2);
        cvi.g(this.evC).remove(n2);
    }
}

