// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myb
extends AbstractAction {
    final /* synthetic */ mxv bobu;

    myb(mxv mxv2) {
        this.bobu = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bobu.boaw.getText();
        if (string != null && string.trim() != "") {
            this.bobu.bnxs.boo(string);
        }
    }
}

