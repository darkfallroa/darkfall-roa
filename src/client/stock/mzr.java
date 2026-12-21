// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzr
extends AbstractAction {
    final /* synthetic */ mzp bohi;

    mzr(mzp mzp2) {
        this.bohi = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bohi.bnxs.ruv();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.bohi.bogp.setText(string);
    }
}

