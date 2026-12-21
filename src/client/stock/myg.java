// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myg
extends AbstractAction {
    final /* synthetic */ mxv bobz;

    myg(mxv mxv2) {
        this.bobz = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.bobz.bobc.getSelectedItem();
        String string2 = this.bobz.boba.getText();
        String string3 = (String)this.bobz.bobd.getSelectedItem();
        String string4 = this.bobz.bobb.getText();
        this.bobz.bnxs.aab(string, string2, string3, string4);
    }
}

