// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myf
extends AbstractAction {
    final /* synthetic */ mxv boby;

    myf(mxv mxv2) {
        this.boby = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.boby.bobc.getSelectedItem();
        String string2 = this.boby.boba.getText();
        String string3 = (String)this.boby.bobd.getSelectedItem();
        String string4 = this.boby.bobb.getText();
        this.boby.bnxs.aaa(string, string2, string3, string4);
    }
}

