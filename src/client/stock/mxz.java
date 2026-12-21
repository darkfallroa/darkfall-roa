// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mxz
extends AbstractAction {
    final /* synthetic */ mxv bobs;

    mxz(mxv mxv2) {
        this.bobs = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bobs.boaw.getText();
        String string2 = (String)this.bobs.bobi.getSelectedItem();
    }
}

