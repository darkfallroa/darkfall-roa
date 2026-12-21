// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nal
extends AbstractAction {
    final /* synthetic */ nai boit;

    nal(nai nai2) {
        this.boit = nai2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.boit.boih.getText();
        if (string != null && string.trim() != "") {
            this.boit.bnxs.bor(string);
        }
    }
}

