// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class mya
extends AbstractAction {
    final /* synthetic */ mxv bobt;

    mya(mxv mxv2) {
        this.bobt = mxv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bobt.boaw.getText();
        String string2 = (String)this.bobt.bobi.getSelectedItem();
    }
}

