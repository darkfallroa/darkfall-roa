// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzq
extends AbstractAction {
    final /* synthetic */ mzp bohh;

    mzq(mzp mzp2) {
        this.bohh = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bohh.bnxs.ruv();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.bohh.boga.setText(string);
    }
}

