// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzw
extends AbstractAction {
    final /* synthetic */ mzp boho;

    mzw(mzp mzp2) {
        this.boho = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.boho.bnxs.ruv();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.boho.bogi.setText(string);
    }
}

