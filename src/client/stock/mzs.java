// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mzs
extends AbstractAction {
    final /* synthetic */ mzp bohj;

    mzs(mzp mzp2) {
        this.bohj = mzp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bohj.bnxs.ruw();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.bohj.bogq.setText(string);
    }
}

