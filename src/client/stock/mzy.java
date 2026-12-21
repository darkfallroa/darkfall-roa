// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzy
extends AbstractAction {
    final /* synthetic */ mzp bohq;

    mzy(mzp mzp2) {
        this.bohq = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bohq.bnxs.ruw();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.bohq.bogl.setText(string);
    }
}

