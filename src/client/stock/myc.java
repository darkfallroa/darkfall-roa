// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myc
extends AbstractAction {
    final /* synthetic */ mxv bobv;

    myc(mxv mxv2) {
        this.bobv = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bobv.boax.getText();
        if (string != null && string.trim() != "") {
            this.bobv.bnxs.bop(string);
        }
    }
}

