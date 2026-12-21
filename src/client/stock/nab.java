// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nab
extends AbstractAction {
    final /* synthetic */ mzp boht;

    nab(mzp mzp2) {
        this.boht = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.boht.bnxs.ruu();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.boht.bogo.setText(string);
    }
}

