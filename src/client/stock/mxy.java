// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mxy
extends AbstractAction {
    final /* synthetic */ mxv bobr;

    mxy(mxv mxv2) {
        this.bobr = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bobr.boaw.getText();
        String string2 = (String)this.bobr.bobi.getSelectedItem();
    }
}

